import React, {useState} from 'react'
import api from '../api/axios'

export default function Admin(){
  const [payload, setPayload] = useState('')
  const [result, setResult] = useState(null)

  async function validate(){
    try{
      const r = await api.post('/api/tickets/validate?payload=' + encodeURIComponent(payload))
      setResult(r.data)
    }catch(e){
      const msg = e.response?.data || 'INVALID'
      setResult(msg)
    }
  }

  return (
    <div>
      <div className="card">
        <h2>Validação (Admin/Terminal)</h2>
        <p className="small">Cole o payload/base64 do QR e clique em validar.</p>
        <textarea style={{width:'100%',height:120}} value={payload} onChange={e=>setPayload(e.target.value)} />
        <div style={{marginTop:8}}>
          <button className="button" onClick={validate}>Validar</button>
        </div>
        {result && <div style={{marginTop:10}} className="card"><strong>Resultado:</strong><div>{JSON.stringify(result)}</div></div>}
      </div>
    </div>
  )
}
