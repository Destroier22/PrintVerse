/* ==========================================================================
   PRINTVERSE - SCRIPTS DE INTERFACE: MODAIS E FILTROS DO CATÁLOGO
   ========================================================================== */

// Abre um modal pelo identificador informado, como modalCompra ou modalProjetoAdmin
function abrirModal(modalId) {
    const modal = document.getElementById(modalId);
    if (modal) {
        modal.classList.add('open');
    }
}

// Fecha um modal pelo identificador informado
function fecharModal(modalId) {
    const modal = document.getElementById(modalId);
    if (modal) {
        modal.classList.remove('open');
    }
}

// Fecha o modal quando o visitante clica fora da área branca
window.addEventListener('click', function (event) {
    if (event.target.classList.contains('modal-backdrop')) {
        event.target.classList.remove('open');
    }
});

window.addEventListener('keydown', function (event) {
    if (event.key === 'Escape') {
        document.querySelectorAll('.modal-backdrop.open').forEach(modal => modal.classList.remove('open'));
    }
});

// Aplica o filtro rápido sobre os projetos exibidos no catálogo
function filtrarCatalogo() {
    const termoBusca = (document.getElementById('campoBusca')?.value || '').toLowerCase();
    const categoriaAtiva = document.querySelector('.filter-pill.active')?.dataset.categoria || 'todas';
    const tipoSelecionado = document.getElementById('filtroTipo')?.value || 'todos';

    const cards = document.querySelectorAll('.project-card');

    cards.forEach(card => {
        const titulo = (card.dataset.titulo || '').toLowerCase();
        const categoria = card.dataset.categoria || '';
        const tipo = card.dataset.tipo || '';

        const bateBusca = titulo.includes(termoBusca);
        const bateCategoria = (categoriaAtiva === 'todas' || categoria === categoriaAtiva);
        const bateTipo = (tipoSelecionado === 'todos' || tipo === tipoSelecionado);

        card.style.display = (bateBusca && bateCategoria && bateTipo) ? 'flex' : 'none';
    });
}

// Alterna o estado ativo dos botões de categoria
document.addEventListener('DOMContentLoaded', function () {
    const projetos = {
        1: {
            titulo: 'Organizador Modular de Mesa',
            imagem: 'https://images.unsplash.com/photo-1612815154858-60aa4c59eaa6?auto=format&fit=crop&w=800&q=80',
            tipo: 'GRATUITO',
            preco: '',
            descricao: 'Organizador modular para lápis, materiais de estudo e pequenos componentes eletrônicos. As peças podem ser combinadas conforme o espaço disponível.',
            categoria: 'Organização',
            finalidade: 'Organização pessoal e de materiais acadêmicos.',
            aplicacao: 'Mesas de estudo, laboratórios e ambientes de trabalho.',
            material: 'PLA ou PETG reciclado (preenchimento 20%).'
        },
        2: {
            titulo: 'Suporte Articulado para Notebook',
            imagem: 'https://images.unsplash.com/photo-1586281380349-632531db7ed4?auto=format&fit=crop&w=800&q=80',
            tipo: 'PAGO',
            preco: 'R$ 25,00',
            descricao: 'Suporte dobrável desenvolvido para elevar a tela do notebook à altura dos olhos, reduzindo a fadiga cervical durante longas jornadas de estudo e programação.',
            categoria: 'Ergonomia',
            finalidade: 'Correção postural e ventilação passiva para notebooks de 13" a 17".',
            aplicacao: 'Mesas de estudo, escritórios domésticos e laboratórios acadêmicos.',
            material: 'PLA reciclado ou PETG (preenchimento 25%).'
        },
        3: {
            titulo: 'Case para Arduino e Protoboard',
            imagem: 'https://images.unsplash.com/photo-1518770660439-4636190af475?auto=format&fit=crop&w=800&q=80',
            tipo: 'GRATUITO',
            preco: '',
            descricao: 'Case protetor com compartimentos para Arduino, protoboard e fios. Facilita transporte seguro de projetos durante aulas e demonstrações.',
            categoria: 'Estudantes',
            finalidade: 'Proteção e organização de componentes eletrônicos.',
            aplicacao: 'Aulas de robótica, oficinas e laboratórios.',
            material: 'PLA (preenchimento 20%).'
        },
        4: {
            titulo: 'Vaso Auto-Irrigável Modular',
            imagem: 'https://images.unsplash.com/photo-1485955900006-10f4d324d411?auto=format&fit=crop&w=800&q=80',
            tipo: 'GRATUITO',
            preco: '',
            descricao: 'Sistema impresso em 3D que mantém a umidade das plantas por meio de reservatório inferior e pavio. Modular e adequado a diferentes vasos.',
            categoria: 'Sustentabilidade',
            finalidade: 'Reuso de água e manutenção de plantas.',
            aplicacao: 'Residências, salas de aula e ambientes acadêmicos.',
            material: 'PETG ou PLA reciclado (preenchimento 25%).'
        },
        5: {
            titulo: 'Cortador Reciclador de Garrafa PET',
            imagem: 'https://images.unsplash.com/photo-1589254065878-42c9da997008?auto=format&fit=crop&w=800&q=80',
            tipo: 'PAGO',
            preco: 'R$ 18,00',
            descricao: 'Kit funcional para corte uniforme de garrafas PET, permitindo transformar embalagens descartadas em tiras reutilizáveis para artesanato e protótipos.',
            categoria: 'Sustentabilidade',
            finalidade: 'Reaproveitamento de embalagens PET.',
            aplicacao: 'Projetos escolares, oficinas sustentáveis e prototipagem.',
            material: 'Kit em PLA/PETG sob encomenda.'
        },
        6: {
            titulo: 'Apoio Ergonômico de Punho',
            imagem: 'https://images.unsplash.com/photo-1527864550417-7fd91fc51a46?auto=format&fit=crop&w=800&q=80',
            tipo: 'GRATUITO',
            preco: '',
            descricao: 'Apoio anatômico para teclado e mouse que ajuda a manter os punhos em posição neutra durante atividades prolongadas.',
            categoria: 'Ergonomia',
            finalidade: 'Redução do desconforto em atividades de digitação.',
            aplicacao: 'Estudos, escritórios e laboratórios.',
            material: 'PLA ou TPU macio (preenchimento 30%).'
        }
    };

    if (document.querySelector('.details-grid')) {
        const id = new URLSearchParams(window.location.search).get('id') || '1';
        const projeto = projetos[id] || projetos[1];
        const info = document.querySelector('.details-info');

        const imagem = document.querySelector('.details-image-box img');
        if (imagem) {
            imagem.src = projeto.imagem;
            imagem.alt = projeto.titulo;
        }

        const badge = info?.querySelector('.badge-status');
        if (badge) {
            badge.textContent = projeto.tipo === 'GRATUITO' ? 'Projeto Gratuito' : 'Projeto Pago';
            badge.className = `badge-status ${projeto.tipo === 'GRATUITO' ? 'badge-free' : 'badge-paid'}`;
        }

        const titulo = info?.querySelector('h1');
        if (titulo) titulo.textContent = projeto.titulo;

        const preco = info?.querySelector('.details-price');
        if (preco) {
            preco.innerHTML = projeto.tipo === 'GRATUITO'
                ? 'Download gratuito'
                : `${projeto.preco} <span style="font-size: 0.85rem; color: var(--text-muted); font-weight: 400;">(Sob encomenda / Arquivo técnico)</span>`;
        }

        const descricao = info?.querySelector(':scope > p');
        if (descricao) descricao.textContent = projeto.descricao;

        const specs = info?.querySelectorAll('.details-specs p');
        if (specs?.length === 4) {
            specs[0].innerHTML = `<strong>Categoria:</strong> ${projeto.categoria}`;
            specs[1].innerHTML = `<strong>Finalidade:</strong> ${projeto.finalidade}`;
            specs[2].innerHTML = `<strong>Aplicação Prática:</strong> ${projeto.aplicacao}`;
            specs[3].innerHTML = `<strong>Material Recomendado:</strong> ${projeto.material}`;
        }

        const botoes = info?.querySelectorAll('.details-actions button, .details-actions a');
        if (botoes) {
            botoes.forEach(botao => botao.style.display = 'none');
            if (projeto.tipo === 'GRATUITO') {
                const download = document.createElement('a');
                download.href = '#';
                download.className = 'btn btn-green btn-block';
                download.textContent = 'Baixar Arquivo 3D (STL)';
                download.addEventListener('click', function (event) {
                    event.preventDefault();
                    alert(`O download de "${projeto.titulo}" estará disponível quando o sistema Java estiver conectado ao MariaDB.`);
                });
                const acoes = info.querySelector('.details-actions');
                if (acoes) acoes.appendChild(download);
            } else {
                const compra = document.createElement('button');
                compra.type = 'button';
                compra.className = 'btn btn-orange btn-block';
                compra.textContent = 'Solicitar Compra / Demonstrar Interesse';
                compra.addEventListener('click', () => abrirModal('modalCompra'));
                const acoes = info.querySelector('.details-actions');
                if (acoes) acoes.appendChild(compra);

                const projetoSelecionado = document.querySelector('[name="id_projeto"]');
                if (projetoSelecionado) projetoSelecionado.value = id;
                const projetoTitulo = document.querySelector('[name="projeto_titulo"]');
                if (projetoTitulo) projetoTitulo.value = `${projeto.titulo} (${projeto.preco})`;
            }
        }
    }

    // Aplica o filtro recebido pelo menu de categorias ao abrir o catálogo
    const params = new URLSearchParams(window.location.search);
    const categoriaUrl = params.get('cat');
    if (categoriaUrl) {
        const pill = document.querySelector(`.filter-pill[data-categoria="${categoriaUrl}"]`);
        if (pill) {
            document.querySelectorAll('.filter-pill').forEach(p => p.classList.remove('active'));
            pill.classList.add('active');
            filtrarCatalogo();
        }
    }

    const pills = document.querySelectorAll('.filter-pill');
    pills.forEach(pill => {
        pill.addEventListener('click', function () {
            pills.forEach(p => p.classList.remove('active'));
            this.classList.add('active');
            filtrarCatalogo();
        });
    });

    // Alterna campo de preço no painel administrativo (Gratuito vs Pago)
    const selectTipoAdmin = document.getElementById('adminTipo');
    const grupoPrecoAdmin = document.getElementById('grupoPrecoAdmin');
    if (selectTipoAdmin && grupoPrecoAdmin) {
        selectTipoAdmin.addEventListener('change', function () {
            grupoPrecoAdmin.style.display = (this.value === 'PAGO') ? 'block' : 'none';
        });
    }

    const contatoForm = document.querySelector('form[action="ContatoServlet"]');
    if (contatoForm) {
        contatoForm.addEventListener('submit', function (event) {
            event.preventDefault();
            alert('Mensagem recebida! Na versão Java, ela será enviada ao servidor.');
            contatoForm.reset();
        });
    }

    const compraForm = document.querySelector('form[action="SolicitacaoServlet"]');
    if (compraForm) {
        compraForm.addEventListener('submit', function (event) {
            event.preventDefault();
            alert('Solicitação registrada no protótipo. Na versão Java, ela será enviada ao MariaDB.');
            fecharModal('modalCompra');
            compraForm.reset();
        });
    }

    const adminForm = document.querySelector('form[action="AdminProjetoServlet"][enctype]');
    if (adminForm) {
        adminForm.addEventListener('submit', function (event) {
            event.preventDefault();
            alert('Projeto salvo no protótipo. Na versão Java, o cadastro será persistido no MariaDB.');
            fecharModal('modalNovoProjeto');
        });
    }

    const loginForm = document.querySelector('form[action="LoginServlet"]');
    if (loginForm) {
        loginForm.addEventListener('submit', function (event) {
            event.preventDefault();
            window.location.href = 'admin.html';
        });
    }

    document.querySelectorAll('.admin-table tbody tr').forEach(row => {
        const editButton = row.querySelector('.btn-outline-green');
        if (!editButton) return;
        editButton.addEventListener('click', function () {
            const titulo = row.querySelector('td:nth-child(2)')?.innerText.trim();
            const categoria = row.querySelector('td:nth-child(3)')?.innerText.trim();
            const disponibilidade = row.querySelector('td:nth-child(4)')?.innerText.trim();
            if (document.getElementById('adminTitulo') && titulo) {
                document.getElementById('adminTitulo').value = titulo;
            }
            if (categoria) {
                const selectCategoria = document.getElementById('adminCategoria');
                if (selectCategoria) {
                    const option = Array.from(selectCategoria.options).find(item => item.text === categoria);
                    if (option) selectCategoria.value = option.value;
                }
            }
            if (disponibilidade) {
                const selectTipo = document.getElementById('adminTipo');
                const grupoPreco = document.getElementById('grupoPrecoAdmin');
                if (selectTipo) {
                    selectTipo.value = disponibilidade === 'Gratuito' ? 'GRATUITO' : 'PAGO';
                    selectTipo.dispatchEvent(new Event('change'));
                }
                if (grupoPreco && disponibilidade !== 'Gratuito') {
                    const preco = disponibilidade.replace('R$ ', '').replace(',', '.');
                    const campoPreco = document.getElementById('adminPreco');
                    if (campoPreco) campoPreco.value = preco;
                }
            }
        });
    });

    document.querySelectorAll('form[action="AdminProjetoServlet"]:not([enctype])').forEach(form => {
        form.addEventListener('submit', function (event) {
            if (!confirm('Deseja realmente excluir este projeto?')) event.preventDefault();
        });
    });
});