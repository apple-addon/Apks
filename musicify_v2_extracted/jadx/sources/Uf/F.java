package Uf;

import J3.C1358q;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class F<K, V> extends I<K, V> {
    private static final long serialVersionUID = 0;

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i10 = objectInputStream.readInt();
        if (i10 < 0) {
            throw new InvalidObjectException(C1358q.b(29, i10, "Invalid key count "));
        }
        G.a aVarA = G.a();
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object object = objectInputStream.readObject();
            int i13 = objectInputStream.readInt();
            if (i13 <= 0) {
                throw new InvalidObjectException(C1358q.b(31, i13, "Invalid value count "));
            }
            E.b bVar = E.f22670b;
            E.a aVar = new E.a();
            for (int i14 = 0; i14 < i13; i14++) {
                aVar.c(objectInputStream.readObject());
            }
            aVarA.d(object, aVar.g());
            i11 += i13;
        }
        try {
            m0 m0VarA = aVarA.a(true);
            r0.a<I> aVar2 = I.b.f22693a;
            aVar2.getClass();
            try {
                aVar2.f22860a.set(this, m0VarA);
                r0.a<I> aVar3 = I.b.f22694b;
                aVar3.getClass();
                try {
                    aVar3.f22860a.set(this, Integer.valueOf(i11));
                } catch (IllegalAccessException e10) {
                    throw new AssertionError(e10);
                }
            } catch (IllegalAccessException e11) {
                throw new AssertionError(e11);
            }
        } catch (IllegalArgumentException e12) {
            throw ((InvalidObjectException) new InvalidObjectException(e12.getMessage()).initCause(e12));
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        r0.b(this, objectOutputStream);
    }

    @Override // Uf.I, Uf.Z
    public final Collection get(Object obj) {
        E e10 = (E) this.f22690e.get(obj);
        if (e10 != null) {
            return e10;
        }
        E.b bVar = E.f22670b;
        return l0.f22820e;
    }

    @Override // Uf.I
    /* JADX INFO: renamed from: i */
    public final C get(Object obj) {
        E e10 = (E) this.f22690e.get(obj);
        if (e10 != null) {
            return e10;
        }
        E.b bVar = E.f22670b;
        return l0.f22820e;
    }
}
