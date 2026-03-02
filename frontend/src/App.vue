<template>
  <div class="container">
    <h1>Vaccine Tracker</h1>

    <form @submit.prevent="addRecord">
      <input v-model="form.patientName" placeholder="Patient Name" required />
      <input v-model="form.vaccineName" placeholder="Vaccine Name" required />
      <input type="date" v-model="form.dateTaken" required />
      <input type="number" v-model="form.doseNumber" placeholder="Dose Number" required />
      <input type="number" v-model="form.boosterAfterDays" placeholder="Booster After (Days)" required />
      <button type="submit">Add Record</button>
    </form>

    <table>
      <thead>
        <tr>
          <th>Patient</th>
          <th>Vaccine</th>
          <th>Date Taken</th>
          <th>Dose</th>
          <th>Booster Days</th>
          <th>Next Due</th>
          <th>Action</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="record in records" :key="record.id">
          <td>{{ record.patientName }}</td>
          <td>{{ record.vaccineName }}</td>
          <td>{{ record.dateTaken }}</td>
          <td>{{ record.doseNumber }}</td>
          <td>{{ record.boosterAfterDays }}</td>
          <td>{{ record.nextDueDate }}</td>
          <td>
            <button @click="deleteRecord(record.id)">Delete</button>
          </td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<script>
import axios from "axios";

export default {
  data() {
    return {
      form: {
        patientName: "",
        vaccineName: "",
        dateTaken: "",
        doseNumber: "",
        boosterAfterDays: ""
      },
      records: []
    };
  },
  methods: {
    async fetchRecords() {
      const res = await axios.get("http://localhost:8080/api/vaccines");
      this.records = res.data;
    },
    async addRecord() {
      await axios.post("http://localhost:8080/api/vaccines", this.form);
      this.form = {
        patientName: "",
        vaccineName: "",
        dateTaken: "",
        doseNumber: "",
        boosterAfterDays: ""
      };
      this.fetchRecords();
    },
    async deleteRecord(id) {
      await axios.delete(`http://localhost:8080/api/vaccines/${id}`);
      this.fetchRecords();
    }
  },
  mounted() {
    this.fetchRecords();
  }
};
</script>

<style>
.container {
  max-width: 900px;
  margin: auto;
  padding: 20px;
  font-family: Arial;
}

form {
  display: grid;
  gap: 10px;
  margin-bottom: 20px;
}

input, button {
  padding: 8px;
}

table {
  width: 100%;
  border-collapse: collapse;
}

th, td {
  border: 1px solid #ddd;
  padding: 8px;
}

button {
  cursor: pointer;
}

button {
  background-color: #4CAF50;
  color: white;
  border: none;
}

button:hover {
  opacity: 0.8;
}
</style>