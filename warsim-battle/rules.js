"use strict";

const dragons = [
  { name: "Ember Drake", hp: [100, 50], strength: [75, 30], agility: [50, 20] },
  { name: "Mountain Wyrm", hp: [250, 75], strength: [175, 70], agility: [20, 20] },
  { name: "Storm Wyvern", hp: [150, 50], strength: [75, 30], agility: [150, 50] }
];
const powers = [
  { name: "Fire Breath", damage: 50, cost: 20, threshold: 50, divisor: 10, strengthDivisor: 10 },
  { name: "Frost Ray", damage: 70, cost: 30, threshold: 55, divisor: 9, strengthDivisor: 8, critical: 90, bonus: 10 },
  { name: "Thunder Roar", damage: 110, cost: 50, threshold: 58, divisor: 8, strengthDivisor: 7, critical: 95, bonus: 20 }
];
const wards = [
  { name: "Mist Ward", protection: 30, critical: 0, loss: [0, 1] },
  { name: "Rune Ward", protection: 50, critical: 75, loss: [5, 10] },
  { name: "Crystal Ward", protection: 70, critical: 95, loss: [6, 12] }
];
const moves = ["Spark", "Surge", "Ancient Fury"];
const rollRange = ([min, count], rng = Math.random) => min + Math.floor(rng() * count);

function createFighter(dragon, power, ward, rng = Math.random) {
  const hp = rollRange(dragon.hp, rng);
  return {
    name: dragon.name, hp, maxHp: hp,
    strength: rollRange(dragon.strength, rng),
    agility: rollRange(dragon.agility, rng),
    power, ward: { ...ward }
  };
}

function strike(attacker, defender, move, rng = Math.random) {
  if (!Number.isInteger(move) || move < 1 || move > 3) throw new RangeError("Invalid move");
  const power = attacker.power;
  const roll = rollRange([1, 100], rng);
  const threshold = power.threshold + Math.floor(power.cost / power.divisor)
    + move * 2 - Math.floor(attacker.agility / power.divisor);
  const raw = roll < threshold ? 0 : power.damage
    + Math.floor(attacker.strength / power.strengthDivisor)
    + (roll >= power.critical ? power.bonus : 0) + (move - 1) * 15;
  const absorbed = Math.min(raw, Math.floor(defender.ward.protection / 10));
  const damage = raw - absorbed;
  defender.hp = Math.max(0, defender.hp - damage);
  if (damage > 0 && damage >= defender.ward.critical) {
    const loss = defender.ward.critical ? rollRange(defender.ward.loss, rng) : Math.floor(damage / 20);
    defender.ward.protection = Math.max(0, defender.ward.protection - loss);
  }
  return { damage, absorbed };
}
