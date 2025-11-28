import React, {useEffect, useState} from 'react'
import api from '../api/axios'
import { getUserId } from '../auth'
import { Link } from 'react-router-dom'

export default function Home(){
  const [tickets, setTickets] = useState([])
  const [quantity, setQuantity] = useState(1)
  const [price, setPrice] = useState(1000)

  async function load(){
    try{
      const userId = getUserId()
      const r = await api.get('/api/tickets', { headers: { 'X-User-Id': userId } })
      setTickets(r.data || [])
    }catch(e){ console.error(e) }
  }

  useEffect(()=>{ load() }, [])

  async function create(){
    try{
      const userId = getUserId()
      const r = await api.post('/api/tickets', { quantity, priceCents: price }, { headers: { 'X-User-Id': userId } })
      alert('Ticket criado')
      load()
    }catch(e){ alert('Erro ao criar') }
  }

  return (
    <div>
      <div className="card" style={{marginBottom:12}}>
        <h2>Criar Ticket</h2>
        <div style={{display:'flex',gap:8}}>
          <input className="input" type="number" value={quantity} onChange={e=>setQuantity(e.target.value)} />
          <input className="input" type="number" value={price} onChange={e=>setPrice(e.target.value)} />
          <button className="button" onClick={create}>Comprar</button>
        </div>
        <p className="small">Preço em centavos (ex: 1000 = R$10,00)</p>
      </div>

      <div>
        <h3>Meus Tickets</h3>
        <div className="ticket-grid">
          {tickets.map(t=>(
            <div className="card" key={t.id}>
              <div style={{display:'flex',justifyContent:'space-between',alignItems:'center'}}>
                <div>
                  <strong>#{t.id}</strong>
                  <div className="small">Status: {t.status}</div>
                  <div className="small">Validade: {t.expiresAt ? new Date(t.expiresAt).toLocaleString() : '-'}</div>
                </div>
                <div className="qr-img">
                  {t.qrPayload ? <img alt="qr" src={`data:image/png;base64,${t.qrPayload}`} style={{width:120,height:120}} /> : <span className="small">Sem QR</span>}
                </div>
              </div>
              <div style={{marginTop:10}}>
                <Link to={`/ticket/${t.id}`}><button className="button">Ver</button></Link>
              </div>
            </div>
          ))}
        </div>
      </div>
    </div>
  )
}
