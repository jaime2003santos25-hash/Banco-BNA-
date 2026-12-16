import { apiRequest } from './api'
import type { Conta, ContaRequest } from '../types/conta'

export const contasService = {
  listar: () => apiRequest<Conta[]>('/contas'),

  buscarPorId: (id: number) =>
    apiRequest<Conta>(`/contas/${id}`),

  cadastrar: (dados: ContaRequest) =>
    apiRequest<Conta>('/contas', {
      method: 'POST',
      body: JSON.stringify(dados),
    }),

  atualizar: (id: number, dados: ContaRequest) =>
    apiRequest<Conta>(`/contas/${id}`, {
      method: 'PUT',
      body: JSON.stringify(dados),
    }),

  excluir: (id: number) =>
    apiRequest<void>(`/contas/${id}`, {
      method: 'DELETE',
    }),
}
