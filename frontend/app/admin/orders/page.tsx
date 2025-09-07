'use client';
import { useEffect, useState } from 'react';
import { apiFetch, getRole } from '../../../lib/api';

export default function AdminOrdersPage() {
  const [orders, setOrders] = useState<any[]>([]);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    if (getRole() !== 'ADMIN') { setError('Only ADMIN can view orders'); return; }
    apiFetch('/admin/orders').then(setOrders).catch(err => setError(err.message));
  }, []);

  return (
    <div>
      <h1 className="text-2xl font-semibold mb-4">All Orders</h1>
      {error && <div className="text-red-700">{error}</div>}
      <div className="space-y-3">
        {orders.map(o => (
          <div key={o.id} className="bg-white p-3 rounded shadow">
            <div className="font-medium">Order #{o.id} — ${o.totalAmount}</div>
            <div className="text-sm opacity-80">{o.createdAt}</div>
            <ul className="list-disc ml-5 mt-2">
              {o.items?.map((it:any) => (
                <li key={it.id}>{it.product?.name || 'Product'} × {it.quantity} @ ${it.priceAtPurchase}</li>
              ))}
            </ul>
          </div>
        ))}
      </div>
    </div>
  );
}
