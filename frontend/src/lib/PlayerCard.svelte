<script lang="ts">
  import { Card, CardBody, CardImg } from '@sveltestrap/sveltestrap'
  import Diamond2 from '../assets/diamond2.png';
  import { calculateRank } from './calcRank';

  export let playerName;
  export let rp;
  export let kills;
</script>


<Card class="text-center vh-auto bg-dark text-white" style="width: 30rem; heigth: auto; border: 0.25rem solid rgb(153, 153, 235)3 ; ">
  {#if Diamond2}
    <CardImg src={calculateRank(rp)} alt="Rank Icon" top class="rounded-circle mx-auto mt-3" style="width: 10rem; height: 10rem; object-fit: cover;" />
  {/if}

  <CardBody>
    <h5 class="mt-3 mb-1 stats name">{playerName}</h5>
    <p class="mb-0 stats rp">{rp.toLocaleString()} rp</p>
    <p class="mb-0 stats kills">{kills.toLocaleString()} kills</p>
  </CardBody>
</Card>

<style>
    .stats{
        font-weight: bolder;
        font-size:xx-large;
    }

    .name{
        color: rgb(153, 153, 235);
        font-style:oblique;
    }

    .rp{
        color: rgb(85, 126, 123);
        font-variant: small-caps;
    }

    .kills{
        color: rgb(70, 117, 136);
        font-variant: small-caps;
    }
</style>