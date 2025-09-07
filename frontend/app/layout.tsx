import '../styles/globals.css';
import Link from 'next/link';

export const metadata = { title: 'Mini Ecommerce', description: 'Challenge' };

export default function RootLayout({ children }: { children: React.ReactNode }) {
  return (
    <html lang="en">
      <body>
        <nav className="border-b bg-white">
          <div className="container flex gap-4 py-3 items-center">
            <Link href="/">Home</Link>
            <Link href="/cart">Cart</Link>
            <Link href="/login">Login</Link>
            <Link href="/register">Register</Link>
            <Link href="/admin/products"> Add Product</Link>
            <Link href="/admin/orders"> Orders</Link>
            <Link href="/admin/low-stock">Low Stock</Link>
          </div>
        </nav>
        <main className="container py-6">{children}</main>
      </body>
    </html>
  );
}
