package p434Uf;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import p195J3.C2519q;

/* JADX INFO: renamed from: Uf.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C6766F<K, V> extends AbstractC6769I<K, V> {
    private static final long serialVersionUID = 0;

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i10 = objectInputStream.readInt();
        if (i10 < 0) {
            throw new InvalidObjectException(C2519q.m4020b(29, i10, "Invalid key count "));
        }
        AbstractC6767G.a aVarM9131a = AbstractC6767G.m9131a();
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object object = objectInputStream.readObject();
            int i13 = objectInputStream.readInt();
            if (i13 <= 0) {
                throw new InvalidObjectException(C2519q.m4020b(31, i13, "Invalid value count "));
            }
            AbstractC6765E.b bVar = AbstractC6765E.f22962b;
            AbstractC6765E.a aVar = new AbstractC6765E.a();
            for (int i14 = 0; i14 < i13; i14++) {
                aVar.m9111c(objectInputStream.readObject());
            }
            aVarM9131a.mo9098d(object, aVar.m9128g());
            i11 += i13;
        }
        try {
            C6811m0 c6811m0M9136a = aVarM9131a.m9136a(true);
            C6821r0.a<AbstractC6769I> aVar2 = AbstractC6769I.b.f22985a;
            aVar2.getClass();
            try {
                aVar2.f23152a.set(this, c6811m0M9136a);
                C6821r0.a<AbstractC6769I> aVar3 = AbstractC6769I.b.f22986b;
                aVar3.getClass();
                try {
                    aVar3.f23152a.set(this, Integer.valueOf(i11));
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
        C6821r0.m9204b(this, objectOutputStream);
    }

    @Override // p434Uf.AbstractC6769I, p434Uf.InterfaceC6785Z
    public final Collection get(Object obj) {
        AbstractC6765E abstractC6765E = (AbstractC6765E) this.f22982e.get(obj);
        if (abstractC6765E != null) {
            return abstractC6765E;
        }
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        return C6809l0.f23112e;
    }

    @Override // p434Uf.AbstractC6769I
    /* JADX INFO: renamed from: i */
    public final AbstractC6763C get(Object obj) {
        AbstractC6765E abstractC6765E = (AbstractC6765E) this.f22982e.get(obj);
        if (abstractC6765E != null) {
            return abstractC6765E;
        }
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        return C6809l0.f23112e;
    }
}
