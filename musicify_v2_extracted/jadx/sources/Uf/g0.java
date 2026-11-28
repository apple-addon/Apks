package Uf;

import com.google.android.exoplayer2.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g0 {

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<E> implements f0.a<E> {
        public final boolean equals(Object obj) {
            if (!(obj instanceof f0.a)) {
                return false;
            }
            f0.a aVar = (f0.a) obj;
            i0.a aVar2 = (i0.a) this;
            if (aVar2.getCount() == aVar.getCount()) {
                return C5335f0.r(aVar2.f22801a, aVar.a());
            }
            return false;
        }

        public final int hashCode() {
            i0.a aVar = (i0.a) this;
            K k10 = aVar.f22801a;
            return aVar.getCount() ^ (k10 == 0 ? 0 : k10.hashCode());
        }

        public final String toString() {
            i0.a aVar = (i0.a) this;
            String strValueOf = String.valueOf(aVar.f22801a);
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

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<E> extends v0.c<E> {
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            ((AbstractC2482h) AbstractC2485k.this).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return AbstractC2485k.this.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean containsAll(Collection<?> collection) {
            return AbstractC2485k.this.containsAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean isEmpty() {
            return AbstractC2485k.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            return ((AbstractC2482h) AbstractC2485k.this).f(Log.LOG_LEVEL_OFF, obj) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return ((AbstractC2485k.b) AbstractC2485k.this.entrySet()).size();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<E> extends v0.c<f0.a<E>> {
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            ((AbstractC2482h) AbstractC2485k.this).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            if (!(obj instanceof f0.a)) {
                return false;
            }
            f0.a aVar = (f0.a) obj;
            if (aVar.getCount() <= 0) {
                return false;
            }
            return ((AbstractC2482h) AbstractC2485k.this).f22786c.b(aVar.a()) == aVar.getCount();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            if (obj instanceof f0.a) {
                f0.a aVar = (f0.a) obj;
                Object objA = aVar.a();
                int count = aVar.getCount();
                if (count != 0) {
                    AbstractC2482h abstractC2482h = (AbstractC2482h) AbstractC2485k.this;
                    abstractC2482h.getClass();
                    Fi.i.d(count, "oldCount");
                    Fi.i.d(0, "newCount");
                    int iD = abstractC2482h.f22786c.d(objA);
                    if (iD == -1) {
                        if (count == 0) {
                            return true;
                        }
                    } else if (abstractC2482h.f22786c.c(iD) == count) {
                        abstractC2482h.f22786c.g(iD);
                        abstractC2482h.f22787d -= (long) count;
                        return true;
                    }
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<E> implements Iterator<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC2482h f22780a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Iterator<f0.a<E>> f22781b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public f0.a<E> f22782c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f22783d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f22784e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f22785f;

        public d(AbstractC2482h abstractC2482h, Iterator it) {
            this.f22780a = abstractC2482h;
            this.f22781b = it;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f22783d > 0 || this.f22781b.hasNext();
        }

        @Override // java.util.Iterator
        public final E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            if (this.f22783d == 0) {
                f0.a<E> next = this.f22781b.next();
                this.f22782c = next;
                int count = next.getCount();
                this.f22783d = count;
                this.f22784e = count;
            }
            this.f22783d--;
            this.f22785f = true;
            f0.a<E> aVar = this.f22782c;
            Objects.requireNonNull(aVar);
            return aVar.a();
        }

        @Override // java.util.Iterator
        public final void remove() {
            F3.m.x("no calls to next() since the last call to remove()", this.f22785f);
            if (this.f22784e == 1) {
                this.f22781b.remove();
            } else {
                f0.a<E> aVar = this.f22782c;
                Objects.requireNonNull(aVar);
                this.f22780a.remove(aVar.a());
            }
            this.f22784e--;
            this.f22785f = false;
        }
    }

    public static boolean a(f0<?> f0Var, Object obj) {
        if (obj == f0Var) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var2 = (f0) obj;
        if (f0Var.size() != f0Var2.size() || f0Var.entrySet().size() != f0Var2.entrySet().size()) {
            return false;
        }
        for (f0.a aVar : f0Var2.entrySet()) {
            if (f0Var.v0(aVar.a()) != aVar.getCount()) {
                return false;
            }
        }
        return true;
    }
}
