/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package br.com.ifba.livro.view;

import br.com.ifba.infrastructure.util.JPAUtil;
import br.com.ifba.livro.entity.Livro;
import jakarta.persistence.EntityManager;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import org.flywaydb.core.Flyway;

/**
 *
 * @author luids
 */
public class telaListagem extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(telaListagem.class.getName());

    /**
     * Creates new form TelaListagem
     */
    public telaListagem() {
        initComponents();
        carregarLivros();
        
    }
   // Guarda a lista de livros carregados
private List<Livro> livrosCarregados;

public void carregarLivros() {
    // Abre o EntityManager e busca todos os livros da entidade Livro
    EntityManager entityManager = JPAUtil.getEntityManager();
    try {
        livrosCarregados = entityManager
                .createQuery("SELECT l FROM Livro l", Livro.class)
                .getResultList();

        // Limpa as linhas atuais da tabela antes de preencher de novo
        DefaultTableModel modelo = (DefaultTableModel) tabLivros.getModel();
        modelo.setRowCount(0);

        // Adiciona cada livro como uma linha na tabela
        for (Livro livro : livrosCarregados) {
            modelo.addRow(new Object[]{
                livro.getNome(),
                livro.getEscritor(),
                livro.getIsbn(),
                livro.getValor()
            });
        }

        // Atualiza quais botões ficam ativos ou desativados
        atualizarBotoesLinha();
    } catch (Exception ex) {
        javax.swing.JOptionPane.showMessageDialog(this, "Erro ao carregar livros: " + ex.getMessage());
    } finally {
        // Fecha a conexão sempre ao final
        if (entityManager.isOpen()) {
            entityManager.close();
        }
    }
}

private void pesquisarLivros() {
    // Pega o texto digitado na busca sem espaços extras nas pontas
    String termo = txtPesquisar.getText().trim();

    // Se estiver vazio, volta a listar todos os livros
    if (termo.isEmpty()) {
        carregarLivros();
        return;
    }

    // Abre o EntityManager para buscar livros filtrados por nome, autor ou ISBN com JPQL
    EntityManager entityManager = JPAUtil.getEntityManager();
    try {
        livrosCarregados = entityManager
                .createQuery(
                        "SELECT l FROM Livro l WHERE LOWER(l.nome) LIKE LOWER(:termo) "
                        + "OR LOWER(l.escritor) LIKE LOWER(:termo) "
                        + "OR LOWER(l.isbn) LIKE LOWER(:termo)",
                        Livro.class
                )
                .setParameter("termo", "%" + termo + "%")
                .getResultList();

        // Limpa e preenche a tabela com o resultado da busca
        DefaultTableModel modelo = (DefaultTableModel) tabLivros.getModel();
        modelo.setRowCount(0);

        for (Livro livro : livrosCarregados) {
            modelo.addRow(new Object[]{
                livro.getNome(),
                livro.getEscritor(),
                livro.getIsbn(),
                livro.getValor()
            });
        }

        // Atualiza os botões de editar e remover conforme a quantidade filtrada
        atualizarBotoesLinha();
    } catch (Exception ex) {
        // Exibe mensagem de erro caso a consulta falhe
        javax.swing.JOptionPane.showMessageDialog(this, "Erro ao pesquisar livros: " + ex.getMessage());
    } finally {
        // Fecha o EntityManager sempre ao final
        if (entityManager.isOpen()) {
            entityManager.close();
        }
    }
}

// Abre a tela de edição usando a linha selecionada diretamente na tabela
public void abrirTelaEdicaoSelecionada() {
    int linha = tabLivros.getSelectedRow();
    if (linha >= 0) {
        String isbn = tabLivros.getValueAt(linha, 2).toString();
        telaDeEdicao tela = new telaDeEdicao(isbn);
        tela.setVisible(true);
    }
}

// Abre a tela de edição pegando o ISBN do livro na posição do botão clicado
private void editarLivroPorIndice(int indice) {
    if (livrosCarregados != null && indice >= 0 && indice < livrosCarregados.size()) {
        String isbn = livrosCarregados.get(indice).getIsbn();
        telaDeEdicao tela = new telaDeEdicao(isbn);
        tela.setVisible(true);
    }
}

// Agrupa os botões fixos de editar e remover na ordem das 7 linhas
private void atualizarBotoesLinha() {
    javax.swing.JButton[] botoesEditar = {
        btnEditar1, btnEditar2, btnEditar3, btnEditar4, btnEditar5, btnEditar6, btnEditar7
    };
    javax.swing.JButton[] botoesDelete = {
        btnDelete1, btnDelete2, btnDelete3, btnDelete4, btnDelete5, btnDelete6, btnDelete7
    };

    int total = (livrosCarregados != null) ? livrosCarregados.size() : 0;

    for (int i = 0; i < botoesEditar.length; i++) {
        boolean temLivro = i < total;
        botoesEditar[i].setEnabled(temLivro);
        botoesDelete[i].setEnabled(temLivro);
    }
}

private void removerLivroPorIndice(int indice) {
    if (livrosCarregados == null || indice < 0 || indice >= livrosCarregados.size()) {
        return;
    }

    // Pede confirmação antes de excluir o livro selecionado
    Livro livroSelecionado = livrosCarregados.get(indice);
    int confirmacao = javax.swing.JOptionPane.showConfirmDialog(
            this,
            "Deseja realmente remover o livro \"" + livroSelecionado.getNome() + "\"?",
            "Confirmar remoção",
            javax.swing.JOptionPane.YES_NO_OPTION
    );

    if (confirmacao != javax.swing.JOptionPane.YES_OPTION) {
        return;
    }

    // Remove o livro dentro de uma transação com rollback em caso de erro
    EntityManager entityManager = JPAUtil.getEntityManager();
    try {
        entityManager.getTransaction().begin();
        Livro livroGerenciado = entityManager.find(Livro.class, livroSelecionado.getId());
        if (livroGerenciado != null) {
            entityManager.remove(livroGerenciado);
        }
        entityManager.getTransaction().commit();

        // Recarrega a tabela e os botões após a exclusão
        carregarLivros();
    } catch (Exception ex) {
        if (entityManager.getTransaction().isActive()) {
            entityManager.getTransaction().rollback();
        }
        javax.swing.JOptionPane.showMessageDialog(this, "Erro ao remover livro: " + ex.getMessage());
    } finally {
        if (entityManager.isOpen()) {
            entityManager.close();
        }
    }

}
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnDelete1 = new javax.swing.JButton();
        btnDelete2 = new javax.swing.JButton();
        btnDelete3 = new javax.swing.JButton();
        btnDelete4 = new javax.swing.JButton();
        btnDelete5 = new javax.swing.JButton();
        btnDelete6 = new javax.swing.JButton();
        btnDelete7 = new javax.swing.JButton();
        btnEditar1 = new javax.swing.JButton();
        btnEditar2 = new javax.swing.JButton();
        btnEditar3 = new javax.swing.JButton();
        btnEditar4 = new javax.swing.JButton();
        btnEditar5 = new javax.swing.JButton();
        btnEditar6 = new javax.swing.JButton();
        btnEditar7 = new javax.swing.JButton();
        jspLivros = new javax.swing.JScrollPane();
        tabLivros = new javax.swing.JTable();
        txtPesquisar = new javax.swing.JTextField();
        lblRemover = new javax.swing.JLabel();
        lblEditar = new javax.swing.JLabel();
        btnPesquisar = new javax.swing.JButton();
        btnCadastrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnDelete1.setIcon(new javax.swing.ImageIcon("C:\\Users\\luids\\OneDrive\\Documentos\\prg03LuidEmanuelSantosDosAnjos\\prg03luidEmanuelSantos\\src\\main\\java\\br\\com\\ifba\\livro\\images\\Lixeira.png")); // NOI18N
        btnDelete1.setBorder(null);
        btnDelete1.setBorderPainted(false);
        btnDelete1.setContentAreaFilled(false);
        btnDelete1.setFocusPainted(false);
        btnDelete1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnDelete1.addActionListener(this::btnDelete1ActionPerformed);
        getContentPane().add(btnDelete1, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 130, 60, 60));

        btnDelete2.setIcon(new javax.swing.ImageIcon("C:\\Users\\luids\\OneDrive\\Documentos\\prg03LuidEmanuelSantosDosAnjos\\prg03luidEmanuelSantos\\src\\main\\java\\br\\com\\ifba\\livro\\images\\Lixeira.png")); // NOI18N
        btnDelete2.setBorder(null);
        btnDelete2.setBorderPainted(false);
        btnDelete2.setContentAreaFilled(false);
        btnDelete2.setFocusPainted(false);
        btnDelete2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnDelete2.addActionListener(this::btnDelete2ActionPerformed);
        getContentPane().add(btnDelete2, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 200, 60, 60));

        btnDelete3.setIcon(new javax.swing.ImageIcon("C:\\Users\\luids\\OneDrive\\Documentos\\prg03LuidEmanuelSantosDosAnjos\\prg03luidEmanuelSantos\\src\\main\\java\\br\\com\\ifba\\livro\\images\\Lixeira.png")); // NOI18N
        btnDelete3.setBorder(null);
        btnDelete3.setBorderPainted(false);
        btnDelete3.setContentAreaFilled(false);
        btnDelete3.setFocusPainted(false);
        btnDelete3.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnDelete3.addActionListener(this::btnDelete3ActionPerformed);
        getContentPane().add(btnDelete3, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 270, 60, 60));

        btnDelete4.setIcon(new javax.swing.ImageIcon("C:\\Users\\luids\\OneDrive\\Documentos\\prg03LuidEmanuelSantosDosAnjos\\prg03luidEmanuelSantos\\src\\main\\java\\br\\com\\ifba\\livro\\images\\Lixeira.png")); // NOI18N
        btnDelete4.setBorder(null);
        btnDelete4.setBorderPainted(false);
        btnDelete4.setContentAreaFilled(false);
        btnDelete4.setFocusPainted(false);
        btnDelete4.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnDelete4.addActionListener(this::btnDelete4ActionPerformed);
        getContentPane().add(btnDelete4, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 330, 60, 60));

        btnDelete5.setIcon(new javax.swing.ImageIcon("C:\\Users\\luids\\OneDrive\\Documentos\\prg03LuidEmanuelSantosDosAnjos\\prg03luidEmanuelSantos\\src\\main\\java\\br\\com\\ifba\\livro\\images\\Lixeira.png")); // NOI18N
        btnDelete5.setBorder(null);
        btnDelete5.setBorderPainted(false);
        btnDelete5.setContentAreaFilled(false);
        btnDelete5.setFocusPainted(false);
        btnDelete5.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnDelete5.addActionListener(this::btnDelete5ActionPerformed);
        getContentPane().add(btnDelete5, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 400, 60, 60));

        btnDelete6.setIcon(new javax.swing.ImageIcon("C:\\Users\\luids\\OneDrive\\Documentos\\prg03LuidEmanuelSantosDosAnjos\\prg03luidEmanuelSantos\\src\\main\\java\\br\\com\\ifba\\livro\\images\\Lixeira.png")); // NOI18N
        btnDelete6.setBorder(null);
        btnDelete6.setBorderPainted(false);
        btnDelete6.setContentAreaFilled(false);
        btnDelete6.setFocusPainted(false);
        btnDelete6.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnDelete6.addActionListener(this::btnDelete6ActionPerformed);
        getContentPane().add(btnDelete6, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 470, 60, 60));

        btnDelete7.setIcon(new javax.swing.ImageIcon("C:\\Users\\luids\\OneDrive\\Documentos\\prg03LuidEmanuelSantosDosAnjos\\prg03luidEmanuelSantos\\src\\main\\java\\br\\com\\ifba\\livro\\images\\Lixeira.png")); // NOI18N
        btnDelete7.setBorder(null);
        btnDelete7.setBorderPainted(false);
        btnDelete7.setContentAreaFilled(false);
        btnDelete7.setFocusPainted(false);
        btnDelete7.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnDelete7.addActionListener(this::btnDelete7ActionPerformed);
        getContentPane().add(btnDelete7, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 540, 60, 60));

        btnEditar1.setIcon(new javax.swing.ImageIcon("C:\\Users\\luids\\OneDrive\\Documentos\\prg03LuidEmanuelSantosDosAnjos\\prg03luidEmanuelSantos\\src\\main\\java\\br\\com\\ifba\\livro\\images\\Lapis (1) (1).png")); // NOI18N
        btnEditar1.setBorder(null);
        btnEditar1.setBorderPainted(false);
        btnEditar1.setContentAreaFilled(false);
        btnEditar1.setFocusPainted(false);
        btnEditar1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnEditar1.addActionListener(this::btnEditar1ActionPerformed);
        getContentPane().add(btnEditar1, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 130, 60, 60));

        btnEditar2.setIcon(new javax.swing.ImageIcon("C:\\Users\\luids\\OneDrive\\Documentos\\prg03LuidEmanuelSantosDosAnjos\\prg03luidEmanuelSantos\\src\\main\\java\\br\\com\\ifba\\livro\\images\\Lapis (1) (1).png")); // NOI18N
        btnEditar2.setBorder(null);
        btnEditar2.setBorderPainted(false);
        btnEditar2.setContentAreaFilled(false);
        btnEditar2.setFocusPainted(false);
        btnEditar2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnEditar2.addActionListener((evt) -> {
            btnEditar1ActionPerformed(evt);
            btnEditar2ActionPerformed(evt);
        });
        getContentPane().add(btnEditar2, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 190, 60, 70));

        btnEditar3.setIcon(new javax.swing.ImageIcon("C:\\Users\\luids\\OneDrive\\Documentos\\prg03LuidEmanuelSantosDosAnjos\\prg03luidEmanuelSantos\\src\\main\\java\\br\\com\\ifba\\livro\\images\\Lapis (1) (1).png")); // NOI18N
        btnEditar3.setBorder(null);
        btnEditar3.setBorderPainted(false);
        btnEditar3.setContentAreaFilled(false);
        btnEditar3.setFocusPainted(false);
        btnEditar3.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnEditar3.addActionListener((evt) -> {
            btnEditar1ActionPerformed(evt);
            btnEditar3ActionPerformed(evt);
        });
        getContentPane().add(btnEditar3, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 260, 60, 70));

        btnEditar4.setIcon(new javax.swing.ImageIcon("C:\\Users\\luids\\OneDrive\\Documentos\\prg03LuidEmanuelSantosDosAnjos\\prg03luidEmanuelSantos\\src\\main\\java\\br\\com\\ifba\\livro\\images\\Lapis (1) (1).png")); // NOI18N
        btnEditar4.setBorder(null);
        btnEditar4.setBorderPainted(false);
        btnEditar4.setContentAreaFilled(false);
        btnEditar4.setFocusPainted(false);
        btnEditar4.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnEditar4.addActionListener((evt) -> {
            btnEditar1ActionPerformed(evt);
            btnEditar4ActionPerformed(evt);
        });
        getContentPane().add(btnEditar4, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 330, 60, 60));

        btnEditar5.setIcon(new javax.swing.ImageIcon("C:\\Users\\luids\\OneDrive\\Documentos\\prg03LuidEmanuelSantosDosAnjos\\prg03luidEmanuelSantos\\src\\main\\java\\br\\com\\ifba\\livro\\images\\Lapis (1) (1).png")); // NOI18N
        btnEditar5.setBorder(null);
        btnEditar5.setBorderPainted(false);
        btnEditar5.setContentAreaFilled(false);
        btnEditar5.setFocusPainted(false);
        btnEditar5.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnEditar5.addActionListener((evt) -> {
            btnEditar1ActionPerformed(evt);
            btnEditar4ActionPerformed(evt);
            btnEditar5ActionPerformed(evt);
        });
        getContentPane().add(btnEditar5, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 400, 60, 60));

        btnEditar6.setIcon(new javax.swing.ImageIcon("C:\\Users\\luids\\OneDrive\\Documentos\\prg03LuidEmanuelSantosDosAnjos\\prg03luidEmanuelSantos\\src\\main\\java\\br\\com\\ifba\\livro\\images\\Lapis (1) (1).png")); // NOI18N
        btnEditar6.setBorder(null);
        btnEditar6.setBorderPainted(false);
        btnEditar6.setContentAreaFilled(false);
        btnEditar6.setFocusPainted(false);
        btnEditar6.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnEditar6.addActionListener((evt) -> {
            btnEditar1ActionPerformed(evt);
            btnEditar6ActionPerformed(evt);
        });
        getContentPane().add(btnEditar6, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 470, 60, 70));

        btnEditar7.setIcon(new javax.swing.ImageIcon("C:\\Users\\luids\\OneDrive\\Documentos\\prg03LuidEmanuelSantosDosAnjos\\prg03luidEmanuelSantos\\src\\main\\java\\br\\com\\ifba\\livro\\images\\Lapis (1) (1).png")); // NOI18N
        btnEditar7.setBorder(null);
        btnEditar7.setBorderPainted(false);
        btnEditar7.setContentAreaFilled(false);
        btnEditar7.setFocusPainted(false);
        btnEditar7.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnEditar7.addActionListener((evt) -> {
            btnEditar1ActionPerformed(evt);
            btnEditar7ActionPerformed(evt);
        });
        getContentPane().add(btnEditar7, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 540, 60, 70));

        tabLivros.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        tabLivros.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Nome", "Autor", "isbn", "Valor"
            }
        ));
        jspLivros.setViewportView(tabLivros);

        getContentPane().add(jspLivros, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 770, 470));

        txtPesquisar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 153, 255)));
        txtPesquisar.addActionListener(this::txtPesquisarActionPerformed);
        getContentPane().add(txtPesquisar, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 10, 260, 40));

        lblRemover.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblRemover.setText("Remover");
        lblRemover.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 153, 255)));
        lblRemover.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(lblRemover, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 90, 80, 30));

        lblEditar.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblEditar.setText("Editar");
        lblEditar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 153, 255)));
        getContentPane().add(lblEditar, new org.netbeans.lib.awtextra.AbsoluteConstraints(860, 90, 90, 30));

        btnPesquisar.setIcon(new javax.swing.ImageIcon("C:\\Users\\luids\\OneDrive\\Documentos\\prg03LuidEmanuelSantosDosAnjos\\prg03luidEmanuelSantos\\src\\main\\java\\br\\com\\ifba\\livro\\images\\Lupa.png")); // NOI18N
        btnPesquisar.setBorder(null);
        btnPesquisar.setContentAreaFilled(false);
        btnPesquisar.addActionListener(this::btnPesquisarActionPerformed);
        getContentPane().add(btnPesquisar, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 3, 70, 60));

        btnCadastrar.setIcon(new javax.swing.ImageIcon("C:\\Users\\luids\\OneDrive\\Documentos\\prg03LuidEmanuelSantosDosAnjos\\prg03luidEmanuelSantos\\src\\main\\java\\br\\com\\ifba\\livro\\images\\Adicionar.png")); // NOI18N
        btnCadastrar.setBorder(null);
        btnCadastrar.setContentAreaFilled(false);
        btnCadastrar.addActionListener(this::btnCadastrarActionPerformed);
        getContentPane().add(btnCadastrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtPesquisarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPesquisarActionPerformed
        pesquisarLivros();
    }//GEN-LAST:event_txtPesquisarActionPerformed

    private void btnEditar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditar1ActionPerformed
         //Abrindo a tela de edicao   
            editarLivroPorIndice(0);
    }//GEN-LAST:event_btnEditar1ActionPerformed

    private void btnPesquisarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPesquisarActionPerformed
        pesquisarLivros();
    }//GEN-LAST:event_btnPesquisarActionPerformed

    private void btnCadastrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadastrarActionPerformed
        telaCadastro telaCadastro = new telaCadastro();   
        telaCadastro.setVisible(true);
    }//GEN-LAST:event_btnCadastrarActionPerformed

    private void btnEditar2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditar2ActionPerformed
            //Abrindo a tela de edicao   
            editarLivroPorIndice(1);
    }//GEN-LAST:event_btnEditar2ActionPerformed

    private void btnEditar3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditar3ActionPerformed
            //Abrindo a tela de edicao   
            editarLivroPorIndice(2);
    }//GEN-LAST:event_btnEditar3ActionPerformed

    private void btnEditar4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditar4ActionPerformed
        //Abrindo a tela de edicao   
            editarLivroPorIndice(3);
    }//GEN-LAST:event_btnEditar4ActionPerformed

    private void btnEditar5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditar5ActionPerformed
            //Abrindo a tela de edicao   
            editarLivroPorIndice(4);
    }//GEN-LAST:event_btnEditar5ActionPerformed

    private void btnEditar6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditar6ActionPerformed
        //Abrindo a tela de edicao   
            editarLivroPorIndice(5);
    }//GEN-LAST:event_btnEditar6ActionPerformed

    private void btnEditar7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditar7ActionPerformed
        //Abrindo a tela de edicao   
            editarLivroPorIndice(6);
    }//GEN-LAST:event_btnEditar7ActionPerformed

    private void btnDelete1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDelete1ActionPerformed
       removerLivroPorIndice(0);
    }//GEN-LAST:event_btnDelete1ActionPerformed

    private void btnDelete2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDelete2ActionPerformed
       removerLivroPorIndice(1);
    }//GEN-LAST:event_btnDelete2ActionPerformed

    private void btnDelete3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDelete3ActionPerformed
        removerLivroPorIndice(2);
    }//GEN-LAST:event_btnDelete3ActionPerformed

    private void btnDelete4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDelete4ActionPerformed
       removerLivroPorIndice(3);
    }//GEN-LAST:event_btnDelete4ActionPerformed

    private void btnDelete5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDelete5ActionPerformed
       removerLivroPorIndice(4);
    }//GEN-LAST:event_btnDelete5ActionPerformed

    private void btnDelete6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDelete6ActionPerformed
       removerLivroPorIndice(5);
    }//GEN-LAST:event_btnDelete6ActionPerformed

    private void btnDelete7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDelete7ActionPerformed
       removerLivroPorIndice(6);
    }//GEN-LAST:event_btnDelete7ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
             // Credenciais lidas do ambiente para não expor dados de conexão no repositório,
       // mantendo as migrations versionadas normalmente no código.
     String url = System.getenv("DB_URL") != null ? System.getenv("DB_URL") : "jdbc:postgresql://localhost:5432/postgres";
     String user = System.getenv("DB_USER") != null ? System.getenv("DB_USER") : "postgres";
     String password = System.getenv("DB_PASSWORD") != null ? System.getenv("DB_PASSWORD") : "7admin7";
        Flyway flyway = Flyway.configure()
                .dataSource(url, user, password)
                .locations("classpath:db/migration")
                .load();
        flyway.migrate();
        
        java.awt.EventQueue.invokeLater(() -> new telaCadastro().setVisible(true));
            try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new telaListagem().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCadastrar;
    private javax.swing.JButton btnDelete1;
    private javax.swing.JButton btnDelete2;
    private javax.swing.JButton btnDelete3;
    private javax.swing.JButton btnDelete4;
    private javax.swing.JButton btnDelete5;
    private javax.swing.JButton btnDelete6;
    private javax.swing.JButton btnDelete7;
    private javax.swing.JButton btnEditar1;
    private javax.swing.JButton btnEditar2;
    private javax.swing.JButton btnEditar3;
    private javax.swing.JButton btnEditar4;
    private javax.swing.JButton btnEditar5;
    private javax.swing.JButton btnEditar6;
    private javax.swing.JButton btnEditar7;
    private javax.swing.JButton btnPesquisar;
    private javax.swing.JScrollPane jspLivros;
    private javax.swing.JLabel lblEditar;
    private javax.swing.JLabel lblRemover;
    private javax.swing.JTable tabLivros;
    private javax.swing.JTextField txtPesquisar;
    // End of variables declaration//GEN-END:variables
}
