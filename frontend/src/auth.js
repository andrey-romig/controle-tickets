import jwt_decode from 'jwt-decode'
const TOKEN_KEY = 'tcc_token'
export function saveToken(token){ localStorage.setItem(TOKEN_KEY, token); }
export function getToken(){ return localStorage.getItem(TOKEN_KEY); }
export function removeToken(){ localStorage.removeItem(TOKEN_KEY); }
export function getUserId(){ const t = getToken(); if(!t) return null; try{ const p = jwt_decode(t); return p.sub; } catch(e){ return null; }}
