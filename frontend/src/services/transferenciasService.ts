import { apiRequest } from './api'
import type {
  TransferenciaRequest,
  TransferenciaResponse,
} from '../types/conta'

export const transferenciasService = {
  transferir: (dados: TransferenciaRequest) =>
    apiRequest<TransferenciaResponse>('/transferencias', {
      method: 'POST',
      body: JSON.stringify({
        ...dados,
        simularFalha: false,
      }),
    }),
}
