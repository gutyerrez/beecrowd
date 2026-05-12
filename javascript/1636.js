var input = require('fs').readFileSync('/dev/stdin', 'utf8');
var lines = input.split('\n');

/**
 * Escreva a sua solução aqui
 * Code your solution here
 * Escriba su solución aquí
 */

const TERMINATOR = 0;
const FIRST_VALUE = 3;
const SECOND_VALUE = 1;
const PERMUTATION_START = 3;
const OFFSET_FORWARD = 2;
const OFFSET_BACKWARD = -2;
const TAIL_ODD_OFFSET = -1;
const TAIL_EVEN_OFFSET = -2;

function writePermutation(size) {
  const parts = new Array(size);
  parts[0] = FIRST_VALUE;
  parts[1] = SECOND_VALUE;

  for (let i = PERMUTATION_START; i <= size; i++) {
    parts[i - 1] = i % 2 === 1 ? i + OFFSET_FORWARD : i + OFFSET_BACKWARD;
  }

  if (size % 2 === 1) {
    parts[size - 1] = size + TAIL_ODD_OFFSET;
  } else {
    parts[size - 1] = size + TAIL_EVEN_OFFSET;
    parts[size - 2] = size;
  }

  console.log(parts.join(' '));
}

const tokens = input.trim().split(/\s+/);

for (let i = 0; i < tokens.length; i++) {
  const size = Number(tokens[i]);
  if (size === TERMINATOR) break;
  writePermutation(size);
}
