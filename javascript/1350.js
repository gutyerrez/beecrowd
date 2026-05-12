var input = require('fs').readFileSync('/dev/stdin', 'utf8');
var lines = input.split('\n');

/**
 * Escreva a sua solução aqui
 * Code your solution here
 * Escriba su solución aquí
 */

const TERMINATOR = 0;
const SAME_GROUP = 0;
const OPPOSITE_GROUP = 1;
const SENTENCE_PATTERN = /^Sentence (\d+) is (true|false)\.$/;

function findRoot(parent, parity, node) {
  if (parent[node] === node) return node;
  const root = findRoot(parent, parity, parent[node]);
  parity[node] ^= parity[parent[node]];
  parent[node] = root;
  return root;
}

function union(parent, parity, a, b, relation) {
  const rootA = findRoot(parent, parity, a);
  const parityA = parity[a];
  const rootB = findRoot(parent, parity, b);
  const parityB = parity[b];
  if (rootA === rootB) return (parityA ^ parityB) === relation;
  parent[rootA] = rootB;
  parity[rootA] = parityA ^ parityB ^ relation;
  return true;
}

function parseSentence(line) {
  const match = line.trim().match(SENTENCE_PATTERN);
  return {
    referenced: Number(match[1]),
    relation: match[2] === 'true' ? SAME_GROUP : OPPOSITE_GROUP,
  };
}

function countMaxTrueSentences(totalSentences, parent, parity) {
  const counts = Array.from({ length: totalSentences + 1 }, () => [0, 0]);
  for (let i = 1; i <= totalSentences; i++) {
    const root = findRoot(parent, parity, i);
    counts[root][parity[i]]++;
  }
  let total = 0;
  for (let i = 1; i <= totalSentences; i++) {
    if (parent[i] === i) {
      total += Math.max(counts[i][SAME_GROUP], counts[i][OPPOSITE_GROUP]);
    }
  }
  return total;
}

const output = [];
let cursor = 0;

while (cursor < lines.length) {
  const totalSentences = Number(lines[cursor++]);
  if (totalSentences === TERMINATOR) break;

  const parent = Array.from({ length: totalSentences + 1 }, (_, idx) => idx);
  const parity = new Array(totalSentences + 1).fill(0);
  let consistent = true;

  for (let i = 1; i <= totalSentences; i++) {
    const { referenced, relation } = parseSentence(lines[cursor++]);
    if (consistent && !union(parent, parity, i, referenced, relation)) {
      consistent = false;
    }
  }

  output.push(consistent ? String(countMaxTrueSentences(totalSentences, parent, parity)) : 'Inconsistent');
}

console.log(output.join('\n'));
