import React, {useState} from 'react'
import api from '../api/axios'
import { useNavigate } from 'react-router-dom'

export default function Register(){
  const [name, setName] = useState('')
  const [email, setEmail] = useState('')
  const [password, setPassword] = useState('')
  const navigate = useNavigate()

  async function submit(e){
    e.preventDefault()
    try{
      const r = await api.post('/api/auth/register', { name, email, password })
      alert('Registrado com sucesso')
      navigate('/login')
    }catch(err){
      alert('Erro ao registrar')
    }
  }

  return (
    <div className="card">
      <h2>Registrar</h2>
      <form onSubmit={submit}>
        <div style={{marginBottom:10}}>
          <input className="input" placeholder="Nome" value={name} onChange={e=>setName(e.target.value)} />
        </div>
        <div style={{marginBottom:10}}>
          <input className="input" placeholder="Email" value={email} onChange={e=>setEmail(e.target.value)} />
        </div>
        <div style={{marginBottom:10}}>
          <input type="password" className="input" placeholder="Senha" value={password} onChange={e=>setPassword(e.target.value)} />
        </div>
        <button className="button" type="submit">Criar conta</button>
      </form>
    </div>
  )
}
