package p434Uf;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p112F3.C1255m;
import p512Yf.C7992b;

/* JADX INFO: renamed from: Uf.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6800h<E> extends AbstractC6806k<E> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: c */
    public transient C6803i0<E> f23078c;

    /* JADX INFO: renamed from: d */
    public transient long f23079d;

    /* JADX INFO: renamed from: Uf.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public abstract class a<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a */
        public int f23080a;

        /* JADX INFO: renamed from: b */
        public int f23081b;

        /* JADX INFO: renamed from: c */
        public int f23082c;

        public a() {
            C6803i0<E> c6803i0 = AbstractC6800h.this.f23078c;
            this.f23080a = c6803i0.f23087c == 0 ? -1 : 0;
            this.f23081b = -1;
            this.f23082c = c6803i0.f23088d;
        }

        /* JADX INFO: renamed from: a */
        public abstract T mo9181a(int i10);

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (AbstractC6800h.this.f23078c.f23088d == this.f23082c) {
                return this.f23080a >= 0;
            }
            throw new ConcurrentModificationException();
        }

        @Override // java.util.Iterator
        public final T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T tMo9181a = mo9181a(this.f23080a);
            int i10 = this.f23080a;
            this.f23081b = i10;
            int i11 = i10 + 1;
            if (i11 >= AbstractC6800h.this.f23078c.f23087c) {
                i11 = -1;
            }
            this.f23080a = i11;
            return tMo9181a;
        }

        @Override // java.util.Iterator
        public final void remove() {
            AbstractC6800h abstractC6800h = AbstractC6800h.this;
            if (abstractC6800h.f23078c.f23088d != this.f23082c) {
                throw new ConcurrentModificationException();
            }
            C1255m.m2210x("no calls to next() since the last call to remove()", this.f23081b != -1);
            abstractC6800h.f23079d -= (long) abstractC6800h.f23078c.m9195g(this.f23081b);
            C6803i0<E> c6803i0 = abstractC6800h.f23078c;
            int i10 = this.f23080a;
            c6803i0.getClass();
            this.f23080a = i10 - 1;
            this.f23081b = -1;
            this.f23082c = abstractC6800h.f23078c.f23088d;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i10 = objectInputStream.readInt();
        this.f23078c = m9186e();
        for (int i11 = 0; i11 < i10; i11++) {
            m9185d(objectInputStream.readInt(), objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(((AbstractC6806k.b) entrySet()).size());
        for (InterfaceC6797f0.a<E> aVar : (AbstractC6806k.b) entrySet()) {
            objectOutputStream.writeObject(aVar.mo9183a());
            objectOutputStream.writeInt(aVar.getCount());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        C6803i0<E> c6803i0 = this.f23078c;
        c6803i0.f23088d++;
        Arrays.fill(c6803i0.f23085a, 0, c6803i0.f23087c, (Object) null);
        Arrays.fill(c6803i0.f23086b, 0, c6803i0.f23087c, 0);
        Arrays.fill(c6803i0.f23089e, -1);
        Arrays.fill(c6803i0.f23090f, -1L);
        c6803i0.f23087c = 0;
        this.f23079d = 0L;
    }

    /* JADX INFO: renamed from: d */
    public final int m9185d(int i10, Object obj) {
        if (i10 == 0) {
            return this.f23078c.m9190b(obj);
        }
        C1255m.m2197k(i10, "occurrences cannot be negative: %s", i10 > 0);
        int iM9192d = this.f23078c.m9192d(obj);
        if (iM9192d == -1) {
            this.f23078c.m9194f(i10, obj);
            this.f23079d += (long) i10;
            return 0;
        }
        int iM9191c = this.f23078c.m9191c(iM9192d);
        long j10 = i10;
        long j11 = ((long) iM9191c) + j10;
        C1255m.m2201o(j11 <= 2147483647L, "too many occurrences: %s", j11);
        C6803i0<E> c6803i0 = this.f23078c;
        C1255m.m2205s(iM9192d, c6803i0.f23087c);
        c6803i0.f23086b[iM9192d] = (int) j11;
        this.f23079d += j10;
        return iM9191c;
    }

    /* JADX INFO: renamed from: e */
    public abstract C6803i0 m9186e();

    /* JADX INFO: renamed from: f */
    public final int m9187f(int i10, Object obj) {
        if (i10 == 0) {
            return this.f23078c.m9190b(obj);
        }
        C1255m.m2197k(i10, "occurrences cannot be negative: %s", i10 > 0);
        int iM9192d = this.f23078c.m9192d(obj);
        if (iM9192d == -1) {
            return 0;
        }
        int iM9191c = this.f23078c.m9191c(iM9192d);
        if (iM9191c > i10) {
            C6803i0<E> c6803i0 = this.f23078c;
            C1255m.m2205s(iM9192d, c6803i0.f23087c);
            c6803i0.f23086b[iM9192d] = iM9191c - i10;
        } else {
            this.f23078c.m9195g(iM9192d);
            i10 = iM9191c;
        }
        this.f23079d -= (long) i10;
        return iM9191c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        return new C6799g0.d(this, ((AbstractC6806k.b) entrySet()).iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return C7992b.m10453m1(this.f23079d);
    }

    @Override // p434Uf.InterfaceC6797f0
    /* JADX INFO: renamed from: v0 */
    public final int mo9182v0(Object obj) {
        return this.f23078c.m9190b(obj);
    }
}
