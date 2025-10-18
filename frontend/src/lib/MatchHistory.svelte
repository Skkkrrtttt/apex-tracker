<script>
    import { Table } from '@sveltestrap/sveltestrap';
    import { calculateTimeAgo } from './statsCalc';
    export let matches = [];

</script>


<Table striped bordered hover responsive>
  <thead>
    <tr class="table-dark">
      <th>TimeAgo</th>
      <th>RP</th>
      <th>RP Änderung</th>
      <th>Kills</th>
      <th>Time</th>
    </tr>
  </thead>
  <tbody>
    {#each matches as match (match.id)}
      <tr class="table-dark">
        <td>{match.timeAgo}</td>
        <td>{match.rankedPoints}</td>
        <td class={match.rpChange > 0 ? 'win' : match.rpChange < 0 ? 'loss': 'neutral'}>{match.rpChange > 0 ? '+' + match.rpChange : match.rpChange}</td>
        <td>{match.kills}</td>
        <td>{match.lastUpdateTime}</td>
      </tr>
    {/each}
  </tbody>
  
</Table>

<style>
  th, td {
    text-align: center;
    color: #eee;
    font-size: 1.2rem;     
    font-weight: 600;        
    padding: 1rem 0.5rem;    
  }

  tr {
    height: 3rem;             
  }

  .win {
    color: darkgreen;
    font-weight: 700;
  }

  .loss {
    color: brown;
    font-weight: 700;
  }

  .neutral {
    color: #ccc;
  }

  thead tr {
    background-color: #333; 
  }
</style>