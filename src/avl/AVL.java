package avl;
public class AVL {

    public class NO{
        int dado;
        NO dir;
        NO esq;
        int hEsq;
        int hDir;
    }

    public NO root = null;

    public NO inserirH(NO p, int info){
        // Verifica se a árvore está vazia
        if(p == null){
            p = new NO();
            p.dado = info;
            p.esq = null;
            p.dir = null;
            p.hDir = 0;
            p.hEsq = 0;
        } else if (info < p.dado) {// Vê se o dado é menor
            p.esq = inserirH(p.esq, info);// Recursão para NO a esquerda
            if (p.esq.hDir > p.esq.hEsq){
                p.hEsq = p.esq.hDir + 1;
            }else {
                p.hEsq = p.esq.hEsq + 1;
            }
        }else{// Se o dado for maior
            p.dir = inserirH(p.dir, info);
            if(p.dir.hDir > p.dir.hEsq){
                p.hDir = p.dir.hDir + 1;
            }else {
                p.hDir = p.dir.hEsq + 1;
            }
        }
        return p;
    }

    //Se o Fator Balnanceamento
    public NO rotacaoDireita(NO p){
        NO q, temp;
        q = p.esq;
        temp = q.dir;
        q.dir = temp;
        p.esq = temp;
        return q;
    }

    public NO rotacaoEsquerda(NO p){
        NO q, temp;
        q = p.dir;
        temp = q.esq;
        q.esq = p;
        p.dir = temp;
        return q;
    }

    public void mostraFB(NO p){
        if(p != null){
            mostraFB(p.esq);
            mostraFB(p.dir);
            System.out.println("Dado: "+p.dado+" \t FB: "+(p.hDir - p.hEsq));
        }
    }


}



