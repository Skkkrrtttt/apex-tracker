import unranked from '../assets/unranked.png'
import gold1 from '../assets/gold1.png'
import platinum4 from '../assets/platinum4.png'
import platinum3 from '../assets/platinum3.png'
import platinum2 from '../assets/platinum2.png'
import platinum1 from '../assets/platinum1.png'
import diamond4 from '../assets/diamond3.png'
import diamond3 from '../assets/diamond3.png'
import diamond2 from '../assets/diamond2.png'
import diamond1 from '../assets/diamond1.png'
import master from '../assets/master.png'

export function calculateRank(rankedPoints) {
  if (rankedPoints <= 0) return unranked;
  if (rankedPoints < 8000) return gold1;
  if (rankedPoints < 9000) return platinum4;
  if (rankedPoints < 10000) return platinum3;
  if (rankedPoints < 11000) return platinum2;
  if (rankedPoints < 12000) return platinum1;
  if (rankedPoints < 13000) return diamond4;
  if (rankedPoints < 14000) return diamond3;  
  if (rankedPoints < 15000) return diamond2;
  if (rankedPoints < 16000) return diamond1;
  return master;
}