import { useEffect, useMemo, useState } from 'react'
import {
  Activity,
  ArrowDownLeft,
  ArrowLeftRight,
  Bell,
  ChevronRight,
  CircleDollarSign,
  CreditCard,
  LayoutDashboard,
  RefreshCw,
  Settings,
  Users,
  Wallet,
} from 'lucide-react'

import { contasService } from './services/contasService'
import type { Conta } from './types/conta'
import './App.css'

function formatarMoeda(valor: number) {
  return new Intl.NumberFormat('pt-BR', {
    style: 'currency',
    currency: 'BRL',
  }).format(valor)
}

function App() {
  const [contas, setContas] = useState<Conta[]>([])
  const [carregando, setCarregando] = useState(true)
  const [erro, setErro] = useState('')

  async function carregarContas() {
    try {
      setErro('')
      setCarregando(true)
      const dados = await contasService.listar()
      setContas(dados)
    } catch (error) {
      setErro(
        error instanceof Error
          ? error.message
          : 'Não foi possível carregar as contas.',
      )
    } finally {
      setCarregando(false)
    }
  }

  useEffect(() => {
    void carregarContas()
  }, [])

  const saldoTotal = useMemo(
    () => contas.reduce((total, conta) => total + Number(conta.saldo), 0),
    [contas],
  )

  const mediaPorConta =
    contas.length > 0 ? saldoTotal / contas.length : 0

  return (
    <div className="app-layout">
      <aside className="sidebar">
        <div className="brand">
          <div className="brand-mark">B</div>
          <div className="brand-text">
            <div className="brand-name">BNA</div>
            <span className="brand-subtitle">DIGITAL BANKING</span>
          </div>
        </div>

        <div className="sidebar-label">WORKSPACE</div>

        <nav className="sidebar-nav">
          <button className="nav-item active">
            <LayoutDashboard className="nav-icon" />
            <span className="nav-text">Visão geral</span>
          </button>

          <button className="nav-item" disabled>
            <Wallet className="nav-icon" />
            <span className="nav-text">Contas</span>
          </button>

          <button className="nav-item" disabled>
            <ArrowLeftRight className="nav-icon" />
            <span className="nav-text">Transferências</span>
          </button>

          <button className="nav-item" disabled>
            <Activity className="nav-icon" />
            <span className="nav-text">Atividades</span>
          </button>
        </nav>

        <div className="sidebar-label sidebar-preferences">
          PREFERÊNCIAS
        </div>

        <nav className="sidebar-nav">
          <button className="nav-item" disabled>
            <Settings className="nav-icon" />
            <span className="nav-text">Configurações</span>
          </button>
        </nav>

        <div className="sidebar-footer">
          <strong>BNA DIGITAL</strong>
          <span>Banking experience</span>
          <span>Versão 1.0.0</span>
        </div>
      </aside>

      <main className="main-content">
        <header className="topbar">
          <div>
            <div className="page-eyebrow">FINANCIAL OVERVIEW</div>
            <h1 className="page-title">Visão geral</h1>
          </div>

          <div className="topbar-actions">
            <span className="date-label">Seu espaço financeiro</span>
            <button className="profile-avatar" aria-label="Notificações">
              <Bell size={17} />
            </button>
            <div className="profile-avatar profile-initial">B</div>
          </div>
        </header>

        <section className="welcome-section">
          <div>
            <span className="welcome-kicker">BEM-VINDO AO BNA</span>
            <h2>Seu dinheiro. Sua visão.</h2>
            <p>Uma visão clara das contas e dos saldos cadastrados.</p>
          </div>

          <button
            className="btn btn-secondary refresh-button"
            onClick={() => void carregarContas()}
            disabled={carregando}
          >
            <RefreshCw size={15} />
            Atualizar dados
          </button>
        </section>

        <section className="overview-layout">
          <article className="balance-feature">
            <div className="balance-feature-top">
              <div>
                <span className="balance-overline">PATRIMÔNIO CADASTRADO</span>
                <span className="balance-heading">Saldo total</span>
              </div>
              <div className="balance-symbol">
                <CircleDollarSign size={23} />
              </div>
            </div>

            <div className="balance-amount">
              {carregando ? 'Carregando...' : formatarMoeda(saldoTotal)}
            </div>

            <div className="balance-feature-bottom">
              <span>Somatório dos saldos das contas</span>
              <span className="balance-status">
                <span className="status-dot" />
                Dados atualizados pela API
              </span>
            </div>

            <div className="balance-decoration balance-decoration-one" />
            <div className="balance-decoration balance-decoration-two" />
          </article>

          <article className="metric-card">
            <div className="metric-icon metric-icon-orange">
              <Users size={20} />
            </div>
            <span className="metric-label">CONTAS ATIVAS</span>
            <strong className="metric-value">
              {carregando ? '...' : contas.length.toString().padStart(2, '0')}
            </strong>
            <span className="metric-caption">Contas cadastradas no sistema</span>
          </article>

          <article className="metric-card">
            <div className="metric-icon metric-icon-dark">
              <CreditCard size={20} />
            </div>
            <span className="metric-label">SALDO MÉDIO</span>
            <strong className="metric-value metric-currency">
              {carregando ? '...' : formatarMoeda(mediaPorConta)}
            </strong>
            <span className="metric-caption">Média por conta cadastrada</span>
          </article>
        </section>

        <section className="section-heading">
          <div>
            <span className="section-overline">SEU PORTFÓLIO</span>
            <h3>Contas bancárias</h3>
            <p>Visualize os saldos individuais de cada conta.</p>
          </div>

          <span className="account-count">
            {contas.length} {contas.length === 1 ? 'CONTA' : 'CONTAS'}
          </span>
        </section>

        {carregando ? (
          <div className="state-message">Carregando suas contas...</div>
        ) : erro ? (
          <div className="state-message state-error">
            <p>{erro}</p>
            <button
              className="btn btn-primary"
              onClick={() => void carregarContas()}
            >
              Tentar novamente
            </button>
          </div>
        ) : contas.length === 0 ? (
          <div className="empty-state">
            Nenhuma conta cadastrada até o momento.
          </div>
        ) : (
          <section className="account-card-grid">
            {contas.map((conta, index) => (
              <article
                className={`account-card account-card-${index % 3}`}
                key={conta.id}
              >
                <div className="account-card-top">
                  <div className="account-card-brand">
                    <span className="account-card-mark">B</span>
                    <span>BNA <small>ACCOUNT</small></span>
                  </div>
                  <span className="account-card-type">DIGITAL</span>
                </div>

                <div className="account-chip">
                  <div />
                  <div />
                </div>

                <span className="account-card-number">
                  CONTA Nº {conta.numero}
                </span>

                <div className="account-card-bottom">
                  <div>
                    <span className="account-card-caption">TITULAR</span>
                    <strong>{conta.titular}</strong>
                  </div>
                  <div className="account-card-balance">
                    <span className="account-card-caption">SALDO ATUAL</span>
                    <strong>
                      {formatarMoeda(Number(conta.saldo))}
                    </strong>
                  </div>
                </div>
              </article>
            ))}
          </section>
        )}

        <section className="lower-grid">
          <article className="panel accounts-panel">
            <div className="panel-header">
              <div>
                <span className="section-overline">DETALHAMENTO</span>
                <h3 className="panel-title">Resumo das contas</h3>
                <p className="panel-description">
                  Informações individuais do seu cadastro.
                </p>
              </div>
              <Wallet size={21} />
            </div>

            {carregando ? (
              <div className="state-message">Carregando...</div>
            ) : erro ? (
              <div className="state-message state-error">{erro}</div>
            ) : contas.length === 0 ? (
              <div className="empty-state">Nenhuma conta disponível.</div>
            ) : (
              <div className="table-wrapper">
                <table className="accounts-table">
                  <thead>
                    <tr>
                      <th>Titular</th>
                      <th>Número</th>
                      <th>Saldo</th>
                      <th></th>
                    </tr>
                  </thead>
                  <tbody>
                    {contas.map((conta) => (
                      <tr key={conta.id}>
                        <td className="account-holder">{conta.titular}</td>
                        <td className="account-number">{conta.numero}</td>
                        <td className="balance-value">
                          {formatarMoeda(Number(conta.saldo))}
                        </td>
                        <td><ChevronRight size={16} /></td>
                      </tr>
                    ))}
                  </tbody>
                </table>
              </div>
            )}
          </article>

          <article className="panel financial-panel">
            <div className="section-overline">RESUMO FINANCEIRO</div>
            <h3 className="panel-title">Visão do patrimônio</h3>
            <p className="panel-description">
              Indicadores calculados com os dados atuais.
            </p>

            <div className="financial-summary-item">
              <div className="financial-summary-icon">
                <ArrowDownLeft size={19} />
              </div>
              <div>
                <span>Saldo total</span>
                <strong>
                  {carregando ? '...' : formatarMoeda(saldoTotal)}
                </strong>
              </div>
            </div>

            <div className="financial-summary-item">
              <div className="financial-summary-icon financial-summary-yellow">
                <Users size={19} />
              </div>
              <div>
                <span>Contas cadastradas</span>
                <strong>{carregando ? '...' : contas.length}</strong>
              </div>
            </div>

            <div className="financial-note">
              <span>NOTA DO SISTEMA</span>
              <p>
                Este painel apresenta os saldos atuais. Não representa
                histórico de movimentações ou previsão financeira.
              </p>
            </div>
          </article>
        </section>

        <footer className="app-footer">
          <span>BNA DIGITAL BANKING</span>
          <span>Uma nova experiência bancária.</span>
        </footer>
      </main>
    </div>
  )
}

export default App


