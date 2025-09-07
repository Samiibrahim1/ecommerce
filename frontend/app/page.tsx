'use client';
import { useEffect, useState } from 'react';
import { apiFetch } from '../lib/api';
import { useCart, Product } from '../lib/store';

export default function HomePage() {
  const [products, setProducts] = useState<Product[]>([]);
  const add = useCart(s => s.add);

  useEffect(() => { apiFetch('/products').then(setProducts).catch(console.error); }, []);

  return (
    <div>
      <h1 className="text-2xl font-semibold mb-4">Catalog</h1>
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
        {products.map(p => (
          <div key={p.id} className="bg-white p-4 rounded shadow">
            <div className="font-medium">{p.name}</div>
            <div className="text-sm">${p.price}</div>
            {p.stock === 0 ? (
              <div className="mt-2 inline-block text-xs px-2 py-1 bg-red-100 text-red-700 rounded">Out of stock</div>
            ) : (
              <button className="mt-2" onClick={() => add(p)}>Add to cart</button>
            )}
          </div>
        ))}
      </div>
    </div>
  );
}
