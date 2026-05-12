var input = require('fs').readFileSync('/dev/stdin', 'utf8');
var lines = input.split('\n');

/**
 * Escreva a sua solução aqui
 * Code your solution here
 * Escriba su solución aquí
 */

const MARY_CODE = 0;
const TERMINATOR = 0;

function countWinners(results) {
  let mary = 0;
  let john = 0;
  for (const result of results) {
    if (result === MARY_CODE) mary++;
    else john++;
  }
  return { mary, john };
}

const trimmed = lines.map(line => line.trim()).filter(line => line !== '');
const output = [];
let cursor = 0;

while (cursor < trimmed.length) {
  const rounds = parseInt(trimmed[cursor++]);
  if (rounds === TERMINATOR) break;
  const results = trimmed[cursor++].split(' ').map(Number);
  const { mary, john } = countWinners(results);
  output.push(`Mary won ${mary} times and John won ${john} times`);
}

console.log(output.join('\n'));
