package p434Uf;

import com.google.android.exoplayer2.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import la.C20236f0;
import p112F3.C1255m;
import p127Fi.C1443i;

/* JADX INFO: renamed from: Uf.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6799g0 {

    /* JADX INFO: renamed from: Uf.g0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<E> implements InterfaceC6797f0.a<E> {
        public final boolean equals(Object obj) {
            if (!(obj instanceof InterfaceC6797f0.a)) {
                return false;
            }
            InterfaceC6797f0.a aVar = (InterfaceC6797f0.a) obj;
            C6803i0.a aVar2 = (C6803i0.a) this;
            if (aVar2.getCount() == aVar.getCount()) {
                return C20236f0.m26736r(aVar2.f23093a, aVar.mo9183a());
            }
            return false;
        }

        public final int hashCode() {
            C6803i0.a aVar = (C6803i0.a) this;
            K k10 = aVar.f23093a;
            return aVar.getCount() ^ (k10 == 0 ? 0 : k10.hashCode());
        }

        public final String toString() {
            C6803i0.a aVar = (C6803i0.a) this;
            String strValueOf = String.valueOf(aVar.f23093a);
            int count = aVar.getCount();
            if (count == 1) {
                return strValueOf;
            }
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 14);
            sb2.append(strValueOf);
            sb2.append(" x ");
            sb2.append(count);
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: Uf.g0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<E> extends C6829v0.c<E> {
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            ((AbstractC6800h) AbstractC6806k.this).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return AbstractC6806k.this.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean containsAll(Collection<?> collection) {
            return AbstractC6806k.this.containsAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean isEmpty() {
            return AbstractC6806k.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            return ((AbstractC6800h) AbstractC6806k.this).m9187f(Log.LOG_LEVEL_OFF, obj) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return ((AbstractC6806k.b) AbstractC6806k.this.entrySet()).size();
        }
    }

    /* JADX INFO: renamed from: Uf.g0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<E> extends C6829v0.c<InterfaceC6797f0.a<E>> {
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            ((AbstractC6800h) AbstractC6806k.this).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            if (!(obj instanceof InterfaceC6797f0.a)) {
                return false;
            }
            InterfaceC6797f0.a aVar = (InterfaceC6797f0.a) obj;
            if (aVar.getCount() <= 0) {
                return false;
            }
            return ((AbstractC6800h) AbstractC6806k.this).f23078c.m9190b(aVar.mo9183a()) == aVar.getCount();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            if (obj instanceof InterfaceC6797f0.a) {
                InterfaceC6797f0.a aVar = (InterfaceC6797f0.a) obj;
                Object objMo9183a = aVar.mo9183a();
                int count = aVar.getCount();
                if (count != 0) {
                    AbstractC6800h abstractC6800h = (AbstractC6800h) AbstractC6806k.this;
                    abstractC6800h.getClass();
                    C1443i.m2484d(count, "oldCount");
                    C1443i.m2484d(0, "newCount");
                    int iM9192d = abstractC6800h.f23078c.m9192d(objMo9183a);
                    if (iM9192d == -1) {
                        if (count == 0) {
                            return true;
                        }
                    } else if (abstractC6800h.f23078c.m9191c(iM9192d) == count) {
                        abstractC6800h.f23078c.m9195g(iM9192d);
                        abstractC6800h.f23079d -= (long) count;
                        return true;
                    }
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: Uf.g0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d<E> implements Iterator<E> {

        /* JADX INFO: renamed from: a */
        public final AbstractC6800h f23072a;

        /* JADX INFO: renamed from: b */
        public final Iterator<InterfaceC6797f0.a<E>> f23073b;

        /* JADX INFO: renamed from: c */
        public InterfaceC6797f0.a<E> f23074c;

        /* JADX INFO: renamed from: d */
        public int f23075d;

        /* JADX INFO: renamed from: e */
        public int f23076e;

        /* JADX INFO: renamed from: f */
        public boolean f23077f;

        public d(AbstractC6800h abstractC6800h, Iterator it) {
            this.f23072a = abstractC6800h;
            this.f23073b = it;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f23075d > 0 || this.f23073b.hasNext();
        }

        @Override // java.util.Iterator
        public final E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            if (this.f23075d == 0) {
                InterfaceC6797f0.a<E> next = this.f23073b.next();
                this.f23074c = next;
                int count = next.getCount();
                this.f23075d = count;
                this.f23076e = count;
            }
            this.f23075d--;
            this.f23077f = true;
            InterfaceC6797f0.a<E> aVar = this.f23074c;
            Objects.requireNonNull(aVar);
            return aVar.mo9183a();
        }

        @Override // java.util.Iterator
        public final void remove() {
            C1255m.m2210x("no calls to next() since the last call to remove()", this.f23077f);
            if (this.f23076e == 1) {
                this.f23073b.remove();
            } else {
                InterfaceC6797f0.a<E> aVar = this.f23074c;
                Objects.requireNonNull(aVar);
                this.f23072a.remove(aVar.mo9183a());
            }
            this.f23076e--;
            this.f23077f = false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m9184a(InterfaceC6797f0<?> interfaceC6797f0, Object obj) {
        if (obj == interfaceC6797f0) {
            return true;
        }
        if (!(obj instanceof InterfaceC6797f0)) {
            return false;
        }
        InterfaceC6797f0 interfaceC6797f1 = (InterfaceC6797f0) obj;
        if (interfaceC6797f0.size() != interfaceC6797f1.size() || interfaceC6797f0.entrySet().size() != interfaceC6797f1.entrySet().size()) {
            return false;
        }
        for (InterfaceC6797f0.a aVar : interfaceC6797f1.entrySet()) {
            if (interfaceC6797f0.mo9182v0(aVar.mo9183a()) != aVar.getCount()) {
                return false;
            }
        }
        return true;
    }
}
