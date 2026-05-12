var input = require('fs').readFileSync('/dev/stdin', 'utf8');
var lines = input.split('\n');

/**
 * Escreva a sua solução aqui
 * Code your solution here
 * Escriba su solución aquí
 */

const POINTS_AGAINST_CCW = 1;
const POINTS_AGAINST_CW = 2;
const CCW_NEIGHBOR = { G: 'R', R: 'B', B: 'G' };
const COLOR_NAMES = { R: 'red', G: 'green', B: 'blue' };
const TRIPLE_TIE = 'trempate';
const DOUBLE_TIE = 'empate';

function pointsForMove(mover, opponent) {
  return CCW_NEIGHBOR[mover] === opponent ? POINTS_AGAINST_CCW : POINTS_AGAINST_CW;
}

function decideWinner(scores) {
  const ranking = Object.entries(scores).sort((a, b) => b[1] - a[1]);
  const [first, second, third] = ranking;
  if (first[1] === second[1] && second[1] === third[1]) return TRIPLE_TIE;
  if (first[1] === second[1]) return DOUBLE_TIE;
  return COLOR_NAMES[first[0]];
}

const trimmed = lines.map(line => line.trim()).filter(line => line !== '');
let cursor = 0;
const caseCount = parseInt(trimmed[cursor++]);
const output = [];

for (let testCase = 0; testCase < caseCount; testCase++) {
  const plays = parseInt(trimmed[cursor++]);
  const scores = { R: 0, G: 0, B: 0 };
  for (let play = 0; play < plays; play++) {
    const [mover, opponent] = trimmed[cursor++].split(' ');
    scores[mover] += pointsForMove(mover, opponent);
  }
  output.push(decideWinner(scores));
}

console.log(output.join('\n'));
