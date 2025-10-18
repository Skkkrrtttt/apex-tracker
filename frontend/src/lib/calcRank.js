import unranked from '../assets/unranked.png'
import diamond3 from '../assets/diamond3.png'
import diamond2 from '../assets/diamond2.png'
import diamond1 from '../assets/diamond1.png'
import master from '../assets/master.png'

export function calculateRank(rankedPoints) {
  if (rankedPoints <= 0) return unranked;
  if (rankedPoints < 14000) return diamond3;  
  if (rankedPoints < 15000) return diamond2;
  if (rankedPoints < 16000) return diamond1;
  return master;

}