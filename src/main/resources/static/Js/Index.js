async function abrirDetalhes(botao) {
        const key = botao.dataset.key;
        document.getElementById('detalheTitulo').textContent = botao.dataset.titulo || 'Sem título';
        document.getElementById('detalheAutores').textContent = botao.dataset.autores || 'Desconhecido';
        document.getElementById('detalheAno').textContent = botao.dataset.ano || 'Não informado';
        document.getElementById('detalheIsbn').textContent = botao.dataset.isbn || 'Não informado';
        document.getElementById('detalheAssuntos').textContent = botao.dataset.assuntos || '-';

        const img = document.getElementById('detalheCapa');
        if (botao.dataset.capa) {
            img.src = botao.dataset.capa;
            img.style.display = 'block';
        } else {
            img.style.display = 'none';
        }

        const btnLer = document.getElementById('btnLerLivro');
        btnLer.href = key ? 'https://openlibrary.org' + key : '#';
        btnLer.style.display = key ? 'inline-block' : 'none';

        const containerAvaliacoes = document.getElementById('listaAvaliacoes');
        containerAvaliacoes.innerHTML = '<p style="color: #8b949e;">Carregando avaliações...</p>';
        document.getElementById('modalDetalhes').showModal();

        if (key) {
            const resp = await fetch('/avaliacoes?key=' + encodeURIComponent(key));
            const avaliacoes = await resp.json();

            if (avaliacoes.length === 0) {
                containerAvaliacoes.innerHTML = '<p style="color: #8b949e;">Nenhuma avaliação ainda. Seja o primeiro!</p>';
            } else {
                containerAvaliacoes.innerHTML = avaliacoes.map(av => `
                    <div style="border-bottom: 1px solid #30363d; padding: 8px 0;">
                        <strong>${av.nomeUsuario}</strong> — <span>${'⭐'.repeat(av.nota)}</span>
                        <p style="margin: 4px 0 0 0; color: #c9d1d9;">${av.comentario}</p>
                    </div>
                `).join('');
            }
        }
    }

    function abrirModalAvaliacao(botao) {
        document.getElementById('formAvaliacao').reset();
        document.getElementById('avaliarLivroKey').value = botao.dataset.key || '';
        document.getElementById('avaliarTituloLivro').textContent = botao.dataset.titulo || '';
        document.getElementById('modalAvaliar').showModal();
    }

    async function enviarAvaliacao(event) {
        event.preventDefault();
        const payload = {
            livroKey: document.getElementById('avaliarLivroKey').value,
            tituloLivro: document.getElementById('avaliarTituloLivro').textContent,
            nomeUsuario: document.getElementById('avaliarUsuario').value,
            nota: parseInt(document.getElementById('avaliarNota').value),
            comentario: document.getElementById('avaliarComentario').value
        };

        const resp = await fetch('/avaliacoes', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(payload)
        });

        if (resp.ok) {
            document.getElementById('modalAvaliar').close();
            alert('Avaliação enviada com sucesso!');
            window.location.reload(); // Atualiza a média na tabela
        } else {
            alert('Erro ao salvar avaliação.');
        }
    }