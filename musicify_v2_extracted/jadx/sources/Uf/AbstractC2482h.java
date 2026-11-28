package Uf;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Uf.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2482h<E> extends AbstractC2485k<E> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient i0<E> f22786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient long f22787d;

    /* JADX INFO: renamed from: Uf.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public abstract class a<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f22788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22789b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f22790c;

        public a() {
            i0<E> i0Var = AbstractC2482h.this.f22786c;
            this.f22788a = i0Var.f22795c == 0 ? -1 : 0;
            this.f22789b = -1;
            this.f22790c = i0Var.f22796d;
        }

        public abstract T a(int i10);

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (AbstractC2482h.this.f22786c.f22796d == this.f22790c) {
                return this.f22788a >= 0;
            }
            throw new ConcurrentModificationException();
        }

        @Override // java.util.Iterator
        public final T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T tA = a(this.f22788a);
            int i10 = this.f22788a;
            this.f22789b = i10;
            int i11 = i10 + 1;
            if (i11 >= AbstractC2482h.this.f22786c.f22795c) {
                i11 = -1;
            }
            this.f22788a = i11;
            return tA;
        }

        @Override // java.util.Iterator
        public final void remove() {
            AbstractC2482h abstractC2482h = AbstractC2482h.this;
            if (abstractC2482h.f22786c.f22796d != this.f22790c) {
                throw new ConcurrentModificationException();
            }
            F3.m.x("no calls to next() since the last call to remove()", this.f22789b != -1);
            abstractC2482h.f22787d -= (long) abstractC2482h.f22786c.g(this.f22789b);
            i0<E> i0Var = abstractC2482h.f22786c;
            int i10 = this.f22788a;
            i0Var.getClass();
            this.f22788a = i10 - 1;
            this.f22789b = -1;
            this.f22790c = abstractC2482h.f22786c.f22796d;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i10 = objectInputStream.readInt();
        this.f22786c = e();
        for (int i11 = 0; i11 < i10; i11++) {
            d(objectInputStream.readInt(), objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(((AbstractC2485k.b) entrySet()).size());
        for (f0.a<E> aVar : (AbstractC2485k.b) entrySet()) {
            objectOutputStream.writeObject(aVar.a());
            objectOutputStream.writeInt(aVar.getCount());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        i0<E> i0Var = this.f22786c;
        i0Var.f22796d++;
        Arrays.fill(i0Var.f22793a, 0, i0Var.f22795c, (Object) null);
        Arrays.fill(i0Var.f22794b, 0, i0Var.f22795c, 0);
        Arrays.fill(i0Var.f22797e, -1);
        Arrays.fill(i0Var.f22798f, -1L);
        i0Var.f22795c = 0;
        this.f22787d = 0L;
    }

    public final int d(int i10, Object obj) {
        if (i10 == 0) {
            return this.f22786c.b(obj);
        }
        F3.m.k(i10, "occurrences cannot be negative: %s", i10 > 0);
        int iD = this.f22786c.d(obj);
        if (iD == -1) {
            this.f22786c.f(i10, obj);
            this.f22787d += (long) i10;
            return 0;
        }
        int iC = this.f22786c.c(iD);
        long j10 = i10;
        long j11 = ((long) iC) + j10;
        F3.m.o(j11 <= 2147483647L, "too many occurrences: %s", j11);
        i0<E> i0Var = this.f22786c;
        F3.m.s(iD, i0Var.f22795c);
        i0Var.f22794b[iD] = (int) j11;
        this.f22787d += j10;
        return iC;
    }

    public abstract i0 e();

    public final int f(int i10, Object obj) {
        if (i10 == 0) {
            return this.f22786c.b(obj);
        }
        F3.m.k(i10, "occurrences cannot be negative: %s", i10 > 0);
        int iD = this.f22786c.d(obj);
        if (iD == -1) {
            return 0;
        }
        int iC = this.f22786c.c(iD);
        if (iC > i10) {
            i0<E> i0Var = this.f22786c;
            F3.m.s(iD, i0Var.f22795c);
            i0Var.f22794b[iD] = iC - i10;
        } else {
            this.f22786c.g(iD);
            i10 = iC;
        }
        this.f22787d -= (long) i10;
        return iC;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        return new g0.d(this, ((AbstractC2485k.b) entrySet()).iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return Yf.b.m1(this.f22787d);
    }

    @Override // Uf.f0
    public final int v0(Object obj) {
        return this.f22786c.b(obj);
    }
}
