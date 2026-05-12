var input = require('fs').readFileSync('/dev/stdin', 'utf8');
var lines = input.split('\n');

/**
 * Escreva a sua solução aqui
 * Code your solution here
 * Escriba su solución aquí
 */

const TERMINATOR = 0;
const APP_LIST_OFFSET = 1;

function parseAppSet(line) {
  const parts = line.split(' ');
  const count = parseInt(parts[0]);
  return new Set(parts.slice(APP_LIST_OFFSET, count + APP_LIST_OFFSET));
}

function shareAnyApp(serverApps, clientApps) {
  for (const app of clientApps) {
    if (serverApps.has(app)) return true;
  }
  return false;
}

const trimmed = lines.map(line => line.trim()).filter(line => line !== '');
const output = [];
let cursor = 0;

while (cursor < trimmed.length) {
  const [serverCount, clientCount] = trimmed[cursor++].split(' ').map(Number);
  if (serverCount === TERMINATOR && clientCount === TERMINATOR) break;

  const servers = [];
  for (let i = 0; i < serverCount; i++) {
    servers.push(parseAppSet(trimmed[cursor++]));
  }

  let totalConnections = 0;
  for (let i = 0; i < clientCount; i++) {
    const clientApps = parseAppSet(trimmed[cursor++]);
    for (const serverApps of servers) {
      if (shareAnyApp(serverApps, clientApps)) totalConnections++;
    }
  }

  output.push(totalConnections);
}

console.log(output.join('\n'));
