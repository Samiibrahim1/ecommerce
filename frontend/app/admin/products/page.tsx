'use client';
import { useCart } from '../../../lib/store';
import { apiFetch } from '../../../lib/api';
import { useState } from 'react';

export default function CartPage() {
  const { items, setQuantity, remove, clear } = useCart();
  const [message, setMessage] = useState<string | null>(null);
  const [error, setError] = useState<string | null>(null);

  const placeOrder = async () => {
    setMessage(null); setError(null);
    try {
      const payload = { items: items.map(i => ({ productId: i.product.id, quantity: i.quantity })) };
      const res = await apiFetch('/orders', { method: 'POST', body: JSON.stringify(payload) });
      setMessage(`Order #${res.id} placed! Total: $${res.totalAmount}`);
      clear();
    } catch (err: any) { setError(err.message || 'Failed'); }
  };

  const total = items.reduce((sum, i) => sum + i.product.price * i.quantity, 0);

  return (
    <div>
      <h1 className="text-2xl font-semibold mb-4">Cart</h1>
      {items.length === 0 && <div>Your cart is empty.</div>}
      <div className="space-y-3">
        {items.map(i => (
          <div key={i.product.id} className="bg-white p-3 rounded shadow flex items-center justify-between">
            <div>
              <div className="font-medium">{i.product.name}</div>
              <div className="text-sm">${i.product.price}</div>
            </div>
            <div className="flex items-center gap-2">
              <input type="number" min={1} value={i.quantity} onChange={e=>setQuantity(i.product.id, parseInt(e.target.value || '1'))} className="w-16 border rounded p-1"/>
              <button onClick={() => remove(i.product.id)}>Remove</button>
            </div>
          </div>
        ))}
      </div>
      {items.length > 0 && (
        <div className="mt-4 space-y-2">
          <div className="text-lg">Total: ${total.toFixed(2)}</div>
          <button onClick={placeOrder}>Place Order</button>
        </div>
      )}
      {message && <div className="mt-3 text-green-700">{message}</div>}
      {error && <div className="mt-3 text-red-700">{error}</div>}
    </div>
  );
}
