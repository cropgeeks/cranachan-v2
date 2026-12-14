<template>
  <div class="container text-light">
    <b-row>
      <h1 class="p-0">Results</h1>
    </b-row>
    <b-row>
      <table v-if="this.jsonData != []">
        <b-tr>
          <b-tr v-if="this.jsonData[0].gene != ''">Gene</b-tr>
          <b-th>Chromosome</b-th>
          <b-th>Start</b-th>
          <b-th>End</b-th>
          <b-th># SNPs</b-th>
          <b-th>VCF</b-th>
        </b-tr>
        <b-tr v-for="result in this.jsonData" v-bind:key="result.vcfName">
          <b-tr v-if="result.gene != ''">{{result.gene}}</b-tr>
          <b-td>{{result.chromosome}}</b-td>
          <b-td>{{result.start.toLocaleString()}}</b-td>
          <b-td>{{result.end.toLocaleString()}}</b-td>
          <b-td>{{result.noSNPs.toLocaleString()}}</b-td>
          <b-td><a :href="createLink(result.folder, result.vcfName)"> Get {{result.vcfName}}</a></b-td>
          <b-td></b-td>
        </b-tr>
      </table>
    </b-row>
    <p>Flapjack file download: <a :href="createLink(this.jsonData[0].folder, this.jsonData[0].FJName)"> Get {{this.jsonData[0].FJName}}</a></p>
  </div>
</template>

<script>
import axios from 'axios';
export default {
  data() {
    return {
      jsonData: []
    }
  },

  mounted() {
    if(this.$route.params.jsonData !== undefined && this.$route.params.jsonData !== null) {
      this.jsonData = this.$route.params.jsonData;
    }
  },

  methods: {
    createLink: function(folder, name) {
      var link = axios.defaults.baseURL + "download/" + folder + "/" + name;
      return link
    }
  }

}
</script>

<style>

</style>