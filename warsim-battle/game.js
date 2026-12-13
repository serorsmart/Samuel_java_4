"use strict";

const byId = id => document.getElementById(id);
const setup = byId("setup");
const arena = byId("arena");
const attacks = byId("attacks");
const replay = byId("replay");
const music = byId("music");
const options = { Dragon: dragons, Power: powers, Ward: wards };
let champion, rival, round;

for (const [name, entries] of Object.entries(options)) {
  const label = document.createElement("label");
  label.textContent = name;
  const select = document.createElement("select");
  select.name = name;
  entries.forEach((entry, index) => select.add(new Option(entry.name, index)));
  label.append(select);
  byId("choices").append(label);
}

function renderFighters() {
  const cards = [[champion, "Champion"], [rival, "Rival"]].map(([fighter, side]) => {
    const card = document.createElement("article");
    card.className = "fighter";
    const heading = document.createElement("h3");
    heading.textContent = side + " · " + fighter.name;
    const stats = document.createElement("p");
    stats.textContent = fighter.power.name + " · " + fighter.ward.name + " (" + fighter.ward.protection + ")";
    const health = document.createElement("p");
    health.textContent = fighter.hp + " / " + fighter.maxHp + " HP";
    const meter = document.createElement("progress");
    meter.max = fighter.maxHp;
    meter.value = fighter.hp;
    meter.setAttribute("aria-label", side + " health");
    card.append(heading, stats, health, meter);
    return card;
  });
  byId("fighters").replaceChildren(...cards);
  byId("round").textContent = "Round " + round;
}

setup.addEventListener("submit", event => {
  event.preventDefault();
  const selections = new FormData(setup);
  const sets = Object.entries(options);
  champion = createFighter(...sets.map(([name, entries]) => entries[Number(selections.get(name))]));
  rival = createFighter(...sets.map(([, entries]) => entries[rollRange([0, entries.length])]));
  round = 1;
  byId("journal").replaceChildren();
  byId("result").textContent = "";
  setup.hidden = true;
  arena.hidden = false;
  replay.hidden = true;
  attacks.hidden = false;
  renderFighters();
  byId("round").focus();
});

function takeTurn(side, attacker, defender, move) {
  const { damage, absorbed } = strike(attacker, defender, move);
  const event = document.createElement("li");
   let outcome = "missed";

  if (damage > 0) {
    outcome = `${damage} damage, ${absorbed} absorbed`;
  } else if (absorbed > 0) {
    outcome = `blocked by ${defender.ward.name}`;
  }
  event.textContent = "Round " + round + " · " + side + " " + attacker.name
    + " used " + attacker.power.name + " (" + moves[move - 1] + "): "
    + outcome + ". " + defender.name + " has " + defender.hp + " HP.";
  byId("journal").prepend(event);
}

attacks.addEventListener("click", event => {
  const button = event.target.closest("button[data-shot]");
  if (!button || attacks.hidden || !champion.hp || !rival.hp) return;
  takeTurn("Champion", champion, rival, Number(button.dataset.shot));
  if (rival.hp) takeTurn("Rival", rival, champion, rollRange([1, 3]));
  if (champion.hp && rival.hp) {
    round++;
    renderFighters();
    return;
  }
  renderFighters();
  byId("result").textContent = champion.hp ? "Victory! Your champion rules the realm." : "Defeat. The rival claims the realm.";
  attacks.hidden = true;
  replay.hidden = false;
  replay.focus();
});

replay.addEventListener("click", () => {
  arena.hidden = true;
  setup.hidden = false;
  setup.querySelector("select").focus();
});

let audio, musicTimer;
function playMotif() {
  const melody = [147, 220, 196, 175, 165, 196, 131, 147];
  melody.forEach((pitch, index) => {
    const time = audio.currentTime + index * 0.48;
    const note = audio.createOscillator();
    const volume = audio.createGain();
    note.type = "triangle";
    note.frequency.value = pitch;
    volume.gain.setValueAtTime(0.001, time);
    volume.gain.exponentialRampToValueAtTime(0.07, time + 0.04);
    volume.gain.exponentialRampToValueAtTime(0.001, time + 0.45);
    note.connect(volume).connect(audio.destination);
    note.start(time);
    note.stop(time + 0.46);
  });
}

music.addEventListener("click", async () => {
  music.disabled = true;
  try {
    if (musicTimer !== undefined) {
      clearInterval(musicTimer);
      musicTimer = undefined;
      await audio.close();
      music.textContent = "Music: off";
      music.setAttribute("aria-pressed", "false");
    } else {
      audio = new AudioContext();
      await audio.resume();
      playMotif();
      musicTimer = setInterval(playMotif, 4200);
      music.textContent = "Music: on";
      music.setAttribute("aria-pressed", "true");
    }
  } catch {
    music.textContent = "Music unavailable";
    music.setAttribute("aria-pressed", "false");
  } finally {
    music.disabled = false;
  }
});
