import { create } from 'zustand';

export type Product = { id: number; name: string; price: number; stock: number };
export type CartItem = { product: Product; quantity: number };

type CartState = {
  items: CartItem[];
  add: (product: Product) => void;
  remove: (productId: number) => void;
  setQuantity: (productId: number, qty: number) => void;
  clear: () => void;
};

export const useCart = create<CartState>((set, get) => ({
  items: [],
  add: (product) => {
    const items = get().items.slice();
    const idx = items.findIndex(i => i.product.id === product.id);
    if (idx >= 0) items[idx].quantity += 1;
    else items.push({ product, quantity: 1 });
    set({ items });
  },
  remove: (productId) => set({ items: get().items.filter(i => i.product.id !== productId) }),
  setQuantity: (productId, qty) => {
    const items = get().items.slice();
    const idx = items.findIndex(i => i.product.id === productId);
    if (idx >= 0) { items[idx].quantity = Math.max(1, qty); set({ items }); }
  },
  clear: () => set({ items: [] }),
}));
