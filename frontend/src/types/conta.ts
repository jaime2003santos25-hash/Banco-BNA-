export interface Conta {
  id: number
  titular: string
  numero: string
  saldo: number
}

export interface ContaRequest {
  titular: string
  numero: string
  saldo: number
}

export interface TransferenciaRequest {
  contaOrigem: string
  contaDestino: string
  valor: number
}

export interface TransferenciaResponse {
  mensagem: string
  contaOrigem: string
  contaDestino: string
  valor: number
}
