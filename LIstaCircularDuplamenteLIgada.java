
import java.lang.reflect.*;

public class ListaCircularDuplamenteLigada <X>
{
    private class No
    {
        private X  info;
        private No prox;
        private No ant;

        public No (X i, No p, No a)
        {
            this.info = i;
            this.prox = p;
            this.ant = a;
        }

        public No (X i)
        {
            this.info = i;
            this.prox = null;
            this.ant = null;
        }

        public X getInfo ()
        {
            return this.info;
        }

        public No getProx ()
        {
            return this.prox;
        }

        public No getAnt()
        {
            return this.ant;
        }

        public void setInfo (X i)
        {
            this.info = i;
        }

        public void setProx (No p)
        {
            this.prox = p;
        }

        public void setAnt(No a)
        {
            this.ant = a;
        }
    } //fim da classe No

    private No primeiro;

    public ListaCircularDuplamenteLigada ()
    {
        this.primeiro=null;

    }

    private X meuCloneDeX (X x)
    {
        X ret=null;

        try
        {
            Class<?> classe         = x.getClass();
            Class<?>[] tipoDosParms = null;
            Method metodo           = classe.getMethod("clone",tipoDosParms);
            Object[] parms          = null;
            ret                     = (X)metodo.invoke(x,parms);
        }
        catch(NoSuchMethodException erro)
        {}
        catch(IllegalAccessException erro)
        {}
        catch(InvocationTargetException erro)
        {}

        return ret;
    }

    public void guardeUmItemNoInicio (X i) throws Exception
    {
        if (i==null)
            throw new Exception ("Informacao ausente");

        X inserir=null;
        if (i instanceof Cloneable)
            inserir = (X)meuCloneDeX(i);
        else
            inserir = i;
        
        No atual = new No (inserir);
        if(this.primeiro == null)
        {
            atual.setProx(atual);
            atual.setAnt(atual);
            this.primeiro = atual;

            return;
        }

        No anterior = this.primeiro.getAnt();
        atual.setProx(this.primeiro);
        atual.setAnt(anterior);

        anterior.setProx(atual);

        this.primeiro.setAnt(atual);
        this.primeiro = atual;
    }

    public void guardeUmItemNoFinal (X i) throws Exception
    {

        
        if (i==null)
            throw new Exception ("Informacao ausente");
        
        X inserir;

        if (i instanceof Cloneable)
            inserir = (X)meuCloneDeX(i);
        else
            inserir = i;
        
        if (this.primeiro==null){//so tem 1 elemento    
            No atual = new No (inserir);
            atual.setProx(atual);
            atual.setAnt(atual);
            this.primeiro = atual;
            return;
        } 

        No ultimo = this.primeiro.getAnt();
        ultimo.setProx(new No (inserir, this.primeiro, ultimo));
        this.primeiro.setAnt(ultimo.getProx());
    
    }
    
    public X recupereItemDoInicio () throws Exception
    {
        if (this.primeiro==null)
            throw new Exception ("Nada a obter");

        X ret = this.primeiro.getInfo();
        if (ret instanceof Cloneable)
            ret = meuCloneDeX (ret);
            
        return ret;
    }

    public X recupereItemDoFinal () throws Exception
    {
        if (this.primeiro==null)
            throw new Exception ("Nada a obter");

        X ret = this.primeiro.getAnt().getInfo();

        if (ret instanceof Cloneable)
            ret = meuCloneDeX (ret);
            
        return ret;
    }

    public void removaItemDoInicio () throws Exception
    {
        if (this.primeiro==null)
            throw new Exception ("Nada a remover");

        if (this.primeiro.getProx()==this.primeiro) //so 1 elemento
        {
            this.primeiro=null;
            return;
        }
        No ultimo = this.primeiro.getAnt();

        this.primeiro = this.primeiro.getProx();
        this.primeiro.setAnt(ultimo);
        ultimo.setProx(this.primeiro);
        // System.gc();
    }
    
    public void removaItemDoFinal () throws Exception
{
    if (this.primeiro==null)
        throw new Exception ("Nada a remover");

    if (this.primeiro.getProx()==this.primeiro)
    {
        this.primeiro=null;
        return;
    }

    No ultimo = this.primeiro.getAnt();
    No penultimo = ultimo.getAnt();

    penultimo.setProx(this.primeiro);
    this.primeiro.setAnt(penultimo);
}
    
    public int getQuantidade ()
    {
        if (this.primeiro==null)
            return 0;

        int ret=0;
        No atual=this.primeiro;

        do
        {
            ret++;
            atual=atual.getProx();
        }
        while (atual!=this.primeiro);

        return ret;
    }

    public boolean tem (X i) throws Exception
    {
        if (i==null)
            throw new Exception ("Informacao ausente");
		
        if (this.primeiro==null)
            return false;

        No atual=this.primeiro;

        do
        {
            if (i.equals(atual.getInfo())) {
                return true;
            }
            atual = atual.getProx();
        }
        while (atual != this.primeiro);

        return false;
	}
	
	public void removaItemIndicado (X i) throws Exception
	{
        if (i==null)
            throw new Exception ("Informacao ausente");

        boolean removeu=false;

        for(;;) // FOR EVER (repete até break)
        {
            if (this.primeiro==null)
                break;

            if (!i.equals(this.primeiro.getInfo()))
                break;

            this.primeiro=this.primeiro.getProx();

            removeu=true;
        }

        if (this.primeiro!=null)
        {
            No atual=this.primeiro;
            No anterior=this.primeiro.getAnt();

            forever:for(;;) // repete ate break
            {
                if (atual.getProx()==this.primeiro)
                    break;

                while (i.equals(atual.getProx().getInfo()))
                {

                    atual.setProx(atual.getProx().getProx());
                    anterior.setAnt(atual.getAnt().getAnt());

                    removeu=true;

                    //if (atual.getProx()==null)
                    break forever;
                }

                atual=atual.getProx();
            }
        }

        if (!removeu)
            throw new Exception ("Informacao inexistente");
	}	
	
	public void removaItemIndicado (int posicao) throws Exception
	{
        if (posicao<0)
            throw new Exception ("Posicao invalida");
            
        if (this.primeiro==null)
            throw new Exception ("Posicao invalida");
            
        if (posicao==0)
        {
			this.primeiro=this.primeiro.getProx();
			return;
		}
		
        No atual;
        No anterior;
        int posAtual;
        for (atual=this.primeiro, anterior=null, posAtual=0;
             atual.getProx().getProx()!=null && posAtual!=posicao-1;
             atual=atual.getProx(), anterior=atual, posAtual++)
             /*comando vazio*/;
             
        if (posAtual!=posicao-1)
            throw new Exception ("Posicao invalida");
            
        atual.setProx(atual.getProx().getProx());
	}

    public boolean isVazia ()
    {
        return this.primeiro==null;
    }
    
    public String toString ()
    {
        if (this.primeiro == null)
            return "[]";

        String ret = "[";

        No atual = this.primeiro;

        do
        {
            ret += atual.getInfo();

            atual = atual.getProx();

            if (atual != this.primeiro)
                ret += ",";
        }
        while (atual != this.primeiro);

        return ret + "]";
    }

  public boolean equals (Object obj)
{
    if (this == obj)
        return true;

    if (obj == null)
        return false;

    if (this.getClass() != obj.getClass())
        return false;

    ListaCircularDuplamenteLigada<X> lista =
        (ListaCircularDuplamenteLigada<X>) obj;

    if (this.getQuantidade() != lista.getQuantidade())
        return false;

    if (this.primeiro == null)
        return true;

    No atualThis = this.primeiro;
    No atualLista = lista.primeiro;

    do
    {
        if (!atualThis.getInfo().equals(atualLista.getInfo()))
            return false;

        atualThis = atualThis.getProx();
        atualLista = atualLista.getProx();
    }
    while (atualThis != this.primeiro);

    return true;
}

    
    public int hashCode ()
{
    final int PRIMO = 13;
    int ret = 666;

    if (this.primeiro == null)
        return ret;

    No atual = this.primeiro;

    do
    {
        ret = PRIMO * ret + atual.getInfo().hashCode();
        atual = atual.getProx();
    }
    while (atual != this.primeiro);

    if (ret < 0)
        ret = -ret;

    return ret;
}
    
    // construtor de copia
    public ListaCircularDuplamenteLigada (ListaCircularDuplamenteLigada<X> modelo) throws Exception
    {
        if (modelo==null)
            throw new Exception ("Modelo ausente");

        if (modelo.primeiro==null)
            return; // sai do construtor, pq this.primeiro ja é null

        
        No atual=modelo.primeiro;

        do
        {
            this.guardeUmItemNoFinal(atual.getInfo());
            atual=atual.getProx();
        }
        while (atual != modelo.primeiro);

    }

    public Object clone ()
    {
        ListaCircularDuplamenteLigada<X> ret=null;

        try
        {
            ret = new ListaCircularDuplamenteLigada (this);
        }
        catch (Exception erro)
        {} // sei que this NUNCA é null e o contrutor de copia da erro quando seu parametro é null

        return ret;
    }
}
