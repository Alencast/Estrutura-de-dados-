import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;

public class ArvoreBinariaTeste{ 

    public class No{ 
        private No pai;
        private Object value;
        private No filhoEsquerdo;
        private No filhoDireito;

        public No(No pai, Object value){ 
            this.pai = pai;
            this.value = value;
            this.filhoEsquerdo = null;
            this.filhoDireito = null;
        }

        public No getPai(){ 
            return pai;
        } 
        public No getFilhoEsquerdo(){ 
            return filhoEsquerdo;
        }
        public No getFilhoDireito(){ 
            return filhoDireito;
        }
        public Object getValue(){ 
            return value;
        } 
        
        public void setPai(No pai){ 
            this.pai = pai;
        }
        public void setFilhoEsquerdo(No filhoEsquerdo){
            this.filhoEsquerdo = filhoEsquerdo;
            
        }
        public void setFilhoDireito(No filhoDireito){ 
            this.filhoDireito = filhoDireito;
        }
        public void setValue(Object value){ 
            this.value = value;
        }
    }

    private No raiz;
    private int tamanho;

    public ArvoreBinariaTeste(Object o){ 
        this.raiz = new No(null, o);
        this.tamanho = 1;
    }

    public int size(){ 
        return tamanho;
    }

    public boolean isEmpty(){ 
        return tamanho == 0;
    }

    public int height(No v){ 

        if(v == null){ 
            throw new IllegalArgumentException("null");
        }

        int alturaEsquerda = height(v.getFilhoEsquerdo());
        int alturaDireita = height(v.getFilhoDireito());

        return 1 + Math.max(alturaEsquerda, alturaDireita);
    }

    public boolean isInternal(No v){ 
        return v.getFilhoEsquerdo() != null || v.getFilhoDireito() != null;        
    }

    public boolean isExternal(No v){ 
        return v.getFilhoEsquerdo() == null && v.getFilhoDireito() == null;
    }

    public int depth(No v){ //Iterativo

        if(v == null){ 
            throw new IllegalArgumentException("null");
        }

        int depth = 0;

        while(v != raiz){ 
            v = v.getPai();
            depth++;
        }

        return depth;        
    }

    public int depthRec(No v){ //Recursivo
       
        if(v == null){ 
            throw new IllegalArgumentException("null");
        }

        if(v == raiz){ 
            return 0;
        }

        return 1 + depthRec(v.getPai());
    }

    public No root(){ 
        return raiz;
    }

    public No parent(No v){ 
        return v.getPai();
    }

    public boolean hasLeft(No v){ 
        return v.getFilhoEsquerdo() != null;
    }

    public boolean hasRight(No v){ 
        return v.getFilhoDireito() != null;
    }

    public Object replace(No v, Object o){ 

        Object replaced = v.getValue();
        v.setValue(o);
        return replaced;
    }

    public No addRoot(Object o){ 
        raiz = new No(o);
        tamanho = 1;

        return raiz;
    }

    public No insertLeft(No v, Object o){ 

        if(v == null){ 
            throw new IllegalArgumentException("vazio");
        }

        if(v.getFilhoEsquerdo() != null){ 
            throw new IllegalStateException("Já existe filho esquerdo");
        }

        No no_atual = new No(v, o);
        v.setFilhoEsquerdo(no_atual);
        tamanho++;

        return no_atual;
    }

    public No insertRight(No v, Object o){ 

        if(v == null){ 
            throw new IllegalArgumentException("vazio");
        }

        if(v.getFilhoDireito() != null){ 
             throw new IllegalStateException("Já existe filho esquerdo");
        }

        No no_atual = new No(v, o);
        v.setFilhoDireito(no_atual);
        tamanho++;

        return no_atual;
    }

   public Object remove(No v) {
    if (v == null) {
        throw new IllegalArgumentException("vazio");
    }

    Object removed = v.getValue();

    // Caso 1: Não tem filhos (folha)
    if (isExternal(v)) {
        if (v == raiz) {
            raiz = null;
            tamanho = 0;
        } else {
            No pai = v.getPai();
            if (pai.getFilhoEsquerdo() == v) {
                pai.setFilhoEsquerdo(null);
            } else {
                pai.setFilhoDireito(null);
            }
            tamanho--;
        }
        return removed; 
    }

    // Caso 2: Tem apenas um filho
    else if (v.getFilhoEsquerdo() == null ^ v.getFilhoDireito() == null) {
        No filho = (v.getFilhoEsquerdo() != null) ? v.getFilhoEsquerdo() : v.getFilhoDireito();

        if (v == raiz) {
            raiz = filho;
            filho.setPai(null);
        } else {
            No pai = v.getPai();
            if (pai.getFilhoEsquerdo() == v) {
                pai.setFilhoEsquerdo(filho);
            } else {
                pai.setFilhoDireito(filho);
            }
            filho.setPai(pai);
        }
        tamanho--;
        return removed;
    }

    // Caso 3: Tem dois filhos
    else {
        No sucessor = v.getFilhoDireito();
        while (sucessor.getFilhoEsquerdo() != null) {
            sucessor = sucessor.getFilhoEsquerdo();
        }

        v.setValue(sucessor.getValue());
        
        if (sucessor.getFilhoEsquerdo() == null && sucessor.getFilhoDireito() == null) {
         
            No paiSucessor = sucessor.getPai();
            if (paiSucessor.getFilhoEsquerdo() == sucessor) {
                paiSucessor.setFilhoEsquerdo(null);
            } else {
                paiSucessor.setFilhoDireito(null);
            }
        } else {
            // Sucessor tem apenas filho direito
            No filhoSucessor = sucessor.getFilhoDireito();
            No paiSucessor = sucessor.getPai();
            
            if (paiSucessor.getFilhoEsquerdo() == sucessor) {
                paiSucessor.setFilhoEsquerdo(filhoSucessor);
            } else {
                paiSucessor.setFilhoDireito(filhoSucessor);
            }
            filhoSucessor.setPai(paiSucessor);
        }
        tamanho--;
        return removed; 
    }
    

}

    public Iterator<Object> elementsPreOrder(){ 
        List<Object> elementos = new ArrayList<>();
        preOrderRec(raiz, elementos);
        return elementos.iterator();
    }

    public void preOrderRec(No no, List<Object> resultado){ 

        if(no != null){ 
            resultado.add(no.getValue());
            preOrderRec(no.getFilhoEsquerdo(), resultado);
            preOrderRec(no.getFilhoDireito(), resultado);
        }
    }

    public Iterator<Object> elementsInOrder(){ 
        List<Object> elementos = new ArrayList<>();
        inOrderRec(raiz, elementos);
        return elementos.iterator();
    }

    public void inOrderRec(No no, List<Object> resultado){ 

        if(no != null){             
            inOrderRec(no.getFilhoEsquerdo(), resultado);
            resultado.add(no.getValue());
            inOrderRec(no.getFilhoDireito(), resultado);
        }
    }

    public Iterator<Object> elementsPosOrder(){ 
        List<Object> elementos = new ArrayList<>();
        posOrderRec(raiz, elementos);
        return elementos.iterator();
    }

    public void posOrderRec(No no, List<Object> resultado){ 

        if(no != null){             
            posOrderRec(no.getFilhoEsquerdo(), resultado);            
            posOrderRec(no.getFilhoDireito(), resultado);
            resultado.add(no.getValue());
        }
    }

    public Iterator<No> nos(){ 
        List<No> elementos = new ArrayList<>();
        nosPreOrder(raiz, elementos);
        return elementos.iterator();
    }

    public void nosPreOrder(No no, List<No> resultado){ 

        if(no != null){    
            resultado.add(no);         
            nosPreOrder(no.getFilhoEsquerdo(), resultado);            
            nosPreOrder(no.getFilhoDireito(), resultado);
            
        }
    }

   public void printTree(No no, int nivel) {

    printTree(no.getFilhoDireito(), nivel + 1);

    for (int i = 0; i < nivel; i++) {
        System.out.print("    ");
    }
    System.out.println(no.getValue());

    printTree(no.getFilhoEsquerdo(), nivel + 1);
}

public void printTree(No no, int nivel){ 

    printTree(no.getFilhoDireito(), nivel + 1);

    for(int i = 0; i < nivel; i++){ 
        System.out.print("   ");
    }

    System.out.println(no.getValue());

    printTree(no.getFilhoEsquerdo(), nivel + 1);
}

public void insertBST(int value){ 

    if(raiz == null){ 
        raiz = new No(null, value);
        tamanho++;
        return;
    }

    No no_atual = raiz;
    No pai = null;

    while(no_atual != null){ 
        pai = no_atual;

        if(value < no_atual.getValue()){ 
            no_atual = no_atual.getFilhoEsquerdo();
        }
        else{ 
            no_atual = no_atual.getFilhoDireito();
        }

        No novoNo = new No(pai, value);

        if(value < pai.getValue()){
            pai.setFilhoEsquerdo(novoNo);
        }
        else{ 
            pai.setFilhoDireito(novoNo);
        }
        tamanho++;
    }
}

public void insertBST(int value){ 

    if(raiz == null){ 
        raiz = new No(null, value);
        tamanho++;
        return;
    }

    No no_atual = raiz;
    No pai = null;

    while(no_atual != null){ 
        pai = no_atual;

        if(value < no_atual.getValue()){  
            no_atual  = no_atual.getFilhoEsquerdo();
        }
        else{ 
            no_atual = no_atual.getFilhoDireito();
        }        
    }

    No novoNo = new No(pai, value);

        if(value < pai.getValue()){ 
            pai.setFilhoEsquerdo(novoNo);
        }
        else{ 
            pai.setFilhoDireito(novoNo);
        }
        tamanho ++;
    }
}

    public void printTree(No no, int nivel){ 

        printTree(no.getFilhoDireito(), nivel + 1);

        for(int i = 0; i < nivel; i++){ 
            System.out.print("   ");
        }

        System.out.println(no.getValue());

        printTree(no.getFilhoEsquerdo(), nivel + 1);
    }


public List<Integer> valoresNaFaixa(No no, int a, int b) {
    List<Integer> resultado = new ArrayList<>();
    valoresNaFaixaRec(no, a, b, resultado);
    return resultado;
}

private void valoresNaFaixaRec(No no, int a, int b, List<Integer> res) {
    if (no == null) return;

    int valor = (int) no.getValue();

    if (valor > a) {
        valoresNaFaixaRec(no.getFilhoEsquerdo(), a, b, res);
    }

    if (valor >= a && valor <= b) {
        res.add(valor);
    }

    if (valor < b) {
        valoresNaFaixaRec(no.getFilhoDireito(), a, b, res);
    }
}







    


}







