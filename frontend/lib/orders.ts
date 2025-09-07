import { apiFetch } from "./api";

export async function placeOrder(orderData: any) {
  return await apiFetch("/api/orders", {
    method: "POST",
    headers: {
      "Authorization": `Bearer ${localStorage.getItem("token")}`,
      "Content-Type": "application/json",
    },
    body: JSON.stringify(orderData),
  });
}
