import React, {useEffect, useState} from 'react'
import { useParams } from 'react-router-dom'
import api from '../api/axios'

export default function TicketDetails(){
  const { id } = useParams()
  const [ticket, setTicket] = useState(null)

  useEffect(()=>{
    async function load(){
      try{
        const r = await api.get('/api/tickets/' + id)
        setTicket(r.data)
      }catch(e){ console.error(e) }
    }
    load()
  },[id])

  if(!ticket) return <div className="card">Carregando...</div>

  return (
    <div className="card">
      <h2>Ticket #{ticket.id}</h2>
      <p className="small">Status: {ticket.status}</p>
      <p className="small">Quantidade: {ticket.quantity}</p>
      <p className="small">Preço: {ticket.priceCents}</p>
      <div style={{marginTop:12}}>
        {ticket.qrPayload && <div><img alt="qr" src={`data:image/png;base64,${ticket.qrPayload}`} style={{width:220}}/></div>}
      </div>
    </div>
  )
}
