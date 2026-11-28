package Uf;

import java.io.Serializable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n0<E> extends J<E> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final n0<Object> f22839h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient i0<E> f22840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f22841f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient a f22842g;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends M<E> {
        public a() {
        }

        @Override // Uf.C, java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            return n0.this.contains(obj);
        }

        @Override // Uf.M
        public final E get(int i10) {
            i0<E> i0Var = n0.this.f22840e;
            F3.m.s(i10, i0Var.f22795c);
            return (E) i0Var.f22793a[i10];
        }

        @Override // Uf.C
        public final boolean q() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return n0.this.f22840e.f22795c;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object[] f22844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f22845b;

        public b(n0 n0Var) {
            int size = n0Var.entrySet().size();
            this.f22844a = new Object[size];
            this.f22845b = new int[size];
            int i10 = 0;
            for (f0.a<E> aVar : n0Var.entrySet()) {
                this.f22844a[i10] = aVar.a();
                this.f22845b[i10] = aVar.getCount();
                i10++;
            }
        }

        public Object readResolve() {
            Object[] objArr = this.f22844a;
            int length = objArr.length;
            i0 i0Var = new i0();
            i0Var.e(length);
            for (int i10 = 0; i10 < objArr.length; i10++) {
                Object obj = objArr[i10];
                int i11 = this.f22845b[i10];
                if (i11 != 0) {
                    obj.getClass();
                    i0Var.f(i0Var.b(obj) + i11, obj);
                }
            }
            if (i0Var.f22795c != 0) {
                return new n0(i0Var);
            }
            int i12 = J.f22695d;
            return n0.f22839h;
        }
    }

    static {
        i0 i0Var = new i0();
        i0Var.e(3);
        f22839h = new n0<>(i0Var);
    }

    public n0(i0<E> i0Var) {
        this.f22840e = i0Var;
        long jC = 0;
        for (int i10 = 0; i10 < i0Var.f22795c; i10++) {
            jC += (long) i0Var.c(i10);
        }
        this.f22841f = Yf.b.m1(jC);
    }

    @Override // Uf.C
    public final boolean q() {
        return false;
    }

    @Override // Uf.J, Uf.f0
    /* JADX INFO: renamed from: s */
    public final L<E> e0() {
        a aVar = this.f22842g;
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a();
        this.f22842g = aVar2;
        return aVar2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f22841f;
    }

    @Override // Uf.f0
    public final int v0(Object obj) {
        return this.f22840e.b(obj);
    }

    @Override // Uf.J, Uf.C
    public Object writeReplace() {
        return new b(this);
    }

    @Override // Uf.J
    public final i0.a y(int i10) {
        i0<E> i0Var = this.f22840e;
        F3.m.s(i10, i0Var.f22795c);
        return new i0.a(i10);
    }
}
