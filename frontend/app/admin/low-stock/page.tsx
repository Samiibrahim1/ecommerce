'use client';
import { useEffect, useState } from 'react';
import { apiFetch, getRole } from '../../../lib/api';

export default function LowStockPage() {
  const [items, setItems] = useState<any[]>([]);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    if (getRole() !== 'ADMIN') { setError('Only ADMIN can view low stock'); return; }
    apiFetch('/admin/low-stock').then(setItems).catch(err => setError(err.message));
  }, []);

  return (
    <div>
      <h1 className="text-2xl font-semibold mb-4">Low Stock (&lt; 5)</h1>
      {error && <div className="text-red-700">{error}</div>}
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
        {items.map(p => (
          <div key={p.id} className="bg-white p-4 rounded shadow">
            <div className="font-medium">{p.name}</div>
            <div>Stock: {p.stock}</div>
          </div>
        ))}
      </div>
    </div>
  );
}
