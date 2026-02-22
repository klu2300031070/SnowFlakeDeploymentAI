import axios from "axios";

const API = axios.create({
  baseURL: "http://localhost:2026/api/snowflake"
});

export const optimizeQuery = (sqlQuery) => {
  return API.post("/optimize", { sqlQuery });
};