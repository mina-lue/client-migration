<template>
  <v-app>
    <v-container>
      <h1 class="mb-4">Client Migration Tool</h1>

      <!-- Legacy Clients -->
      <v-card class="mb-6">
        <v-card-title>Legacy Clients</v-card-title>
        <v-data-table
          :headers="headers"
          :items="legacyClients"
          item-key="id"
        >
          <!-- Migrated column -->
          <template v-slot:item.migrated="{ item }">
            <v-chip :color="item.migrated ? 'green' : 'grey'">
              {{ item.migrated ? "Yes" : "No" }}
            </v-chip>
          </template>

          <!-- Actions column -->
          <template v-slot:item.actions="{ item }">
            <v-btn
              color="primary"
              size="small"
              :disabled="item.migrated"
              @click="migrate(item.id)"
            >
              Migrate
            </v-btn>
          </template>
        </v-data-table>
      </v-card>

      <!-- Migrated Clients -->
      <v-card>
        <v-card-title>Migrated Clients</v-card-title>
        <v-list>
          <v-list-item
            v-for="client in migratedClients"
            :key="client.id"
          >
            {{ client.name }}
          </v-list-item>
        </v-list>
      </v-card>
    </v-container>

    <v-snackbar v-model="snackbar" :color="snackbarColor" timeout="3000">
      {{ snackbarText }}
    </v-snackbar>
  </v-app>
</template>


<script>
import {
  getLegacyClients,
  getNewClients,
  migrateClient,
} from "../services/clientService";

export default {
  name: "HomeView",
  data() {
    return {
      legacyClients: [],
      migratedClients: [],
      snackbar: false,
      snackbarText: "",
      snackbarColor: "success",
      headers: [
        { title: "ID", key: "id" },
        { title: "Name", key: "name" },
        { title: "Migrated", key: "migrated" },
        { title: "Actions", key: "actions" },
      ],
    };
  },
  mounted() {
    this.loadClients();
  },
  methods: {
    async loadClients() {
      const legacyResponse = await getLegacyClients();
      const newResponse = await getNewClients();

      this.legacyClients = legacyResponse.data;
      this.migratedClients = newResponse.data;
    },

    async migrate(id) {
      try {
        await migrateClient(id);
        this.snackbarText = `Client ${id} migrated successfully`;
        this.snackbarColor = "success";
        this.snackbar = true;
        await this.loadClients();
      } catch (error) {
        this.snackbarText =
          error.response?.data || "Migration failed";
        this.snackbarColor = "error";
        this.snackbar = true;
      }
    },
  },
};
</script>

