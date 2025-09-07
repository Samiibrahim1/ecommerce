'use client';
import { useState } from 'react';
import { apiFetch } from '../../lib/api';
import { useRouter } from 'next/navigation';

export default function RegisterPage() {
  const [username, setUsername] = useState(''); const [password, setPassword] = useState('');
  const [error, setError] = useState<string | null>(null);
  const router = useRouter();

  const submit = async (e: React.FormEvent) => {
    e.preventDefault(); setError(null);
    try {
      const res = await apiFetch('/auth/register', { method: 'POST', body: JSON.stringify({ username, password }) });
      localStorage.setItem('token', res.token);
      localStorage.setItem('role', res.role);
      localStorage.setItem('username', res.username);
      router.push('/');
    } catch (err: any) { setError(err.message || 'Register failed'); }
  };

  return (
    <div className="max-w-sm bg-white p-6 rounded shadow">
      <h1 className="text-xl font-semibold mb-3">Register</h1>
      {error && <div className="mb-2 text-red-600 text-sm">{error}</div>}
      <form onSubmit={submit} className="space-y-3">
        <input value={username} onChange={e=>setUsername(e.target.value)} placeholder="Username" className="w-full border rounded p-2" />
        <input type="password" value={password} onChange={e=>setPassword(e.target.value)} placeholder="Password" className="w-full border rounded p-2" />
        <button type="submit">Create account</button>
      </form>
    </div>
  );
}
