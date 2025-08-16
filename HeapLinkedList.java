public class HeapLinkedList{ 
    
    public class No{ 
        private No pai;
        private int valor;
        private No filhoEsquerdo;
        private No filhoDireito;
        
        public No(No pai, int valor){ 
            this.pai = pai;
            this.valor = 0;
            this.filhoEsquerdo = null;
            this.filhoDireito = null;
        }
    }
        
        private No raiz;
        private int tamanho;
        
        public int min(){ 
            if(isEmpty()){ 
            throw new IllegalStateException("vazio");
        }
            return raiz.getValue();
        }
        
        public void upheap(No no){ 
            while(no.getPai() != null && no.getValue() < no.getPai().getValue()){ 
                int temp = no.getValue();
                no.setValue(no.getPai().getValue());
                no.getPai().setValue(temp);
                no = no.getPai();
        }
        
        public void downheap(No no) { 
            while (no.getFilhoEsquerdo() != null) { 
                No filhoMenor = no.getFilhoEsquerdo();
                
                if (no.getFilhoDireito() != null && 
                    no.getFilhoDireito().getValue() < filhoMenor.getValue()) { 
                    filhoMenor = no.getFilhoDireito();
                }

                // Se a propriedade do heap já está correta, parar
                if (filhoMenor.getValue() >= no.getValue()) {
                    break;
                }

                // Troca de valores
                int temp = no.getValue();
                no.setValue(filhoMenor.getValue());
                filhoMenor.setValue(temp);

                no = filhoMenor; // Continua descendo
            }
}


        public void insert(int valor){ 

            No novoNo = new No(null, valor);
            tamanho++;

            //Caso 1: Heap vazio
            if(raiz == null){ 
                raiz = novoNo;
                return;
            }

            //Encontra o pai do novo nó
            No pai = encontrarPai(tamanho);

            //Conecta o novo nó
            if(pai.getFilhoEsquerdo() == null){ 
                pai.setFilhoEsquerdo(novoNo);
            } else { 
                pai.setFilhoDireito(novoNo);
            }

            novoNo.setPai(pai);
            //Reajusta a heap
            upheap(novoNo);
        }

        private No encontrarPai(int posicao) {
    // Converte a posição do novo nó para binário
    String caminho = Integer.toBinaryString(posicao);
    
    // Remove o bit mais significativo (raiz)
    caminho = caminho.substring(1);
    
    No atual = raiz;
    // Percorre o caminho baseado nos bits
    for (char direcao : caminho.toCharArray()) {
        if (direcao == '0') {
            if (atual.getFilhoEsquerdo() == null) break;
            atual = atual.getFilhoEsquerdo();
        } else { // direcao == '1'
            if (atual.getFilhoDireito() == null) break;
            atual = atual.getFilhoDireito();
        }
    }
    return atual;     
}

public int removeMin() {
    if (raiz == null) {
        // Se o heap está vazio, lança exceção
        throw new IllegalStateException("Heap vazio");
    }

    // Guarda o valor mínimo (que está na raiz) para retornar depois
    int minValor = raiz.getValor();

    if (tamanho == 1) {
        // Se só tem um nó, remove a raiz e decrementa o tamanho
        raiz = null;
        tamanho--;
        return minValor;
    }

    // Encontra o último nó inserido (posição 'tamanho')
    No ultimoNo = encontrarNo(tamanho);

    // Copia o valor do último nó para a raiz (substitui o mínimo)
    raiz.setValor(ultimoNo.getValor());

    // Remove a referência do último nó do seu pai
    No paiUltimo = ultimoNo.getPai();
    if (paiUltimo.getFilhoEsquerdo() == ultimoNo) {
        paiUltimo.setFilhoEsquerdo(null);
    } else {
        paiUltimo.setFilhoDireito(null);
    }

    // Decrementa o tamanho do heap (removemos um nó)
    tamanho--;

    // Reajusta a heap para manter a propriedade do heap mínimo
    downheap(raiz);

    // Retorna o valor mínimo removido
    return minValor;
}
