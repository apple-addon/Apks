package Uf;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class J<E> extends K<E> implements f0<E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f22695d = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient l0 f22696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient L<f0.a<E>> f22697c;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends z0<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f22698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public E f22699b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ z0 f22700c;

        public a(z0 z0Var) {
            this.f22700c = z0Var;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f22698a > 0 || this.f22700c.hasNext();
        }

        @Override // java.util.Iterator
        public final E next() {
            if (this.f22698a <= 0) {
                f0.a aVar = (f0.a) this.f22700c.next();
                this.f22699b = (E) aVar.a();
                this.f22698a = aVar.getCount();
            }
            this.f22698a--;
            E e10 = this.f22699b;
            Objects.requireNonNull(e10);
            return e10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b<E> extends C.b<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public i0<E> f22701a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f22702b;

        @Override // Uf.C.b
        public final C.b a(Object obj) {
            c(1, obj);
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0022  */
        /* JADX WARN: Code duplicated, block: B:18:0x0039 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0036 -> B:9:0x001d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:7:0x000c
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final void c(int r7, java.lang.Object r8) {
            /*
                r6 = this;
                Uf.i0<E> r0 = r6.f22701a
                java.util.Objects.requireNonNull(r0)
                if (r7 != 0) goto L8
                return
            L8:
                boolean r0 = r6.f22702b
                if (r0 == 0) goto L3b
                Uf.i0 r0 = new Uf.i0
                Uf.i0<E> r1 = r6.f22701a
                r0.<init>()
                int r2 = r1.f22795c
                r0.e(r2)
                int r2 = r1.f22795c
                r3 = -1
                if (r2 != 0) goto L1f
            L1d:
                r2 = r3
                goto L20
            L1f:
                r2 = 0
            L20:
                if (r2 == r3) goto L39
                int r4 = r1.f22795c
                F3.m.s(r2, r4)
                java.lang.Object[] r4 = r1.f22793a
                r4 = r4[r2]
                int r5 = r1.c(r2)
                r0.f(r5, r4)
                int r2 = r2 + 1
                int r4 = r1.f22795c
                if (r2 >= r4) goto L1d
                goto L20
            L39:
                r6.f22701a = r0
            L3b:
                r0 = 0
                r6.f22702b = r0
                r8.getClass()
                Uf.i0<E> r6 = r6.f22701a
                int r0 = r6.b(r8)
                int r0 = r0 + r7
                r6.f(r0, r8)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: Uf.J.b.c(int, java.lang.Object):void");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c extends M<f0.a<E>> {
        private static final long serialVersionUID = 0;

        public c() {
        }

        @Override // Uf.C, java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            if (!(obj instanceof f0.a)) {
                return false;
            }
            f0.a aVar = (f0.a) obj;
            if (aVar.getCount() <= 0) {
                return false;
            }
            return ((n0) J.this).f22840e.b(aVar.a()) == aVar.getCount();
        }

        @Override // Uf.M
        public final Object get(int i10) {
            return J.this.y(i10);
        }

        @Override // Uf.L, java.util.Collection, java.util.Set
        public final int hashCode() {
            return J.this.hashCode();
        }

        @Override // Uf.C
        public final boolean q() {
            return J.this.q();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return J.this.e0().size();
        }

        @Override // Uf.L, Uf.C
        public Object writeReplace() {
            return new d(J.this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d<E> implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final J<E> f22704a;

        public d(J<E> j10) {
            this.f22704a = j10;
        }

        public Object readResolve() {
            return this.f22704a.entrySet();
        }
    }

    @Override // Uf.C, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return ((n0) this).f22840e.b(obj) > 0;
    }

    @Override // Uf.C
    public final E<E> d() {
        l0 l0Var = this.f22696b;
        if (l0Var != null) {
            return l0Var;
        }
        E<E> eD = super.d();
        this.f22696b = (l0) eD;
        return eD;
    }

    @Override // Uf.C
    public final int e(int i10, Object[] objArr) {
        z0<f0.a<E>> it = entrySet().iterator();
        while (it.hasNext()) {
            f0.a<E> next = it.next();
            Arrays.fill(objArr, i10, next.getCount() + i10, next.a());
            i10 += next.getCount();
        }
        return i10;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        return g0.a(this, obj);
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return v0.c(entrySet());
    }

    @Override // Uf.C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: r */
    public final z0<E> iterator() {
        return new a(entrySet().iterator());
    }

    @Override // Uf.f0
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public abstract L<E> e0();

    @Override // java.util.AbstractCollection
    public final String toString() {
        return entrySet().toString();
    }

    @Override // Uf.f0
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final L<f0.a<E>> entrySet() {
        L<f0.a<E>> cVar = this.f22697c;
        if (cVar == null) {
            cVar = isEmpty() ? o0.f22849k : new c();
            this.f22697c = cVar;
        }
        return cVar;
    }

    @Override // Uf.C
    public abstract Object writeReplace();

    public abstract i0.a y(int i10);
}
