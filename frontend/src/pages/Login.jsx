import React, {useState} from 'react'
import api from '../api/axios'
import { saveToken } from '../auth'
import { useNavigate } from 'react-router-dom'

export default function Login(){
  const [email, setEmail] = useState('')
  const [password, setPassword] = useState('')
  const navigate = useNavigate()

  async function submit(e){
    e.preventDefault()
    try{
      const r = await api.post('/api/auth/login', { email, password })
      saveToken(r.data.token)
      navigate('/')
    }catch(err){
      alert('Falha ao autenticar')
    }
  }

  return (
    <div className="card">
      <h2>Login</h2>
      <form onSubmit={submit}>
        <div style={{marginBottom:10}}>
          <input className="input" placeholder="Email" value={email} onChange={e=>setEmail(e.target.value)} />
        </div>
        <div style={{marginBottom:10}}>
          <input type="password" className="input" placeholder="Senha" value={password} onChange={e=>setPassword(e.target.value)} />
        </div>
        <button className="button" type="submit">Entrar</button>
      </form>
    </div>
  )
}
