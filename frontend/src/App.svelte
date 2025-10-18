<script>
    import MatchHistory from './lib/MatchHistory.svelte';
    import PlayerCard from './lib/PlayerCard.svelte';
    import { onMount } from 'svelte';
    import { getLast15MatchHistory } from './playerApi';
    import { calculateTimeAgo } from './lib/statsCalc';


    let matches = [];
    const playerName = "lucx1403";
    let modeAll = false;

    async function fetchMatches() {
      try {
        let rawMatches = await getLast15MatchHistory(playerName, modeAll);
        matches = calculateTimeAgo(rawMatches);
      } catch (err) {
          console.error(err);
      }
    }

    onMount(() => {
      fetchMatches();
      const interval = setInterval(fetchMatches, 15000);
      return () => clearInterval(interval);
    }
  );

  $: if (modeAll !== undefined) {
    fetchMatches();
  }
  
</script>
<svelte:head>
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" />
</svelte:head>

<main class="vh-100 text-white d-flex flex-column align-items-center py-5">
  <h1 class="mb-4 text-center tracker">ApexTracker</h1>

  <div class="mb-5">
    {#if matches.length > 0}
    <PlayerCard 
      playerName={matches[0].name} 
      rp={matches[0].rankedPoints} 
      kills={matches[0].kills} 
    />
    {/if}
  </div>
  <div class="w-75 form-check form-switch switch">
      <input class="form-check-input" type="checkbox" id="flexSwitchCheckDefault" bind:checked={modeAll}>
      <label class="form-check-label " for="flexSwitchCheckDefault">All Matchhistory</label>
    </div>
  <div class="w-75 table-container">

    <MatchHistory {matches} />
  </div>
</main>

<style>
  main {
    background-color: rgb(24, 23, 23);
  }

  .tracker {
    color: rgb(112, 112, 185);
    font-weight: 1000;
    font-size: 4rem;
  }

  .table-container {
    overflow-x: auto;
    max-width: 100vw;  
  }

  .switch {
    color:rgb(78, 78, 116);
    font-size: 1.5rem;
    display: flex;
    justify-content: flex-end;
  }

  .form-check-input {
    margin-right: 0.5rem;
  }

</style>
