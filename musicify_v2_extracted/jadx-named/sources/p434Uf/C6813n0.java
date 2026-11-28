package p434Uf;

import java.io.Serializable;
import p112F3.C1255m;
import p512Yf.C7992b;

/* JADX INFO: renamed from: Uf.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6813n0<E> extends AbstractC6770J<E> {

    /* JADX INFO: renamed from: h */
    public static final C6813n0<Object> f23131h;

    /* JADX INFO: renamed from: e */
    public final transient C6803i0<E> f23132e;

    /* JADX INFO: renamed from: f */
    public final transient int f23133f;

    /* JADX INFO: renamed from: g */
    public transient a f23134g;

    /* JADX INFO: renamed from: Uf.n0$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends AbstractC6773M<E> {
        public a() {
        }

        @Override // p434Uf.AbstractC6763C, java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            return C6813n0.this.contains(obj);
        }

        @Override // p434Uf.AbstractC6773M
        public final E get(int i10) {
            C6803i0<E> c6803i0 = C6813n0.this.f23132e;
            C1255m.m2205s(i10, c6803i0.f23087c);
            return (E) c6803i0.f23085a[i10];
        }

        @Override // p434Uf.AbstractC6763C
        /* JADX INFO: renamed from: q */
        public final boolean mo9109q() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return C6813n0.this.f23132e.f23087c;
        }
    }

    /* JADX INFO: renamed from: Uf.n0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a */
        public final Object[] f23136a;

        /* JADX INFO: renamed from: b */
        public final int[] f23137b;

        public b(C6813n0 c6813n0) {
            int size = c6813n0.entrySet().size();
            this.f23136a = new Object[size];
            this.f23137b = new int[size];
            int i10 = 0;
            for (InterfaceC6797f0.a<E> aVar : c6813n0.entrySet()) {
                this.f23136a[i10] = aVar.mo9183a();
                this.f23137b[i10] = aVar.getCount();
                i10++;
            }
        }

        public Object readResolve() {
            Object[] objArr = this.f23136a;
            int length = objArr.length;
            C6803i0 c6803i0 = new C6803i0();
            c6803i0.m9193e(length);
            for (int i10 = 0; i10 < objArr.length; i10++) {
                Object obj = objArr[i10];
                int i11 = this.f23137b[i10];
                if (i11 != 0) {
                    obj.getClass();
                    c6803i0.m9194f(c6803i0.m9190b(obj) + i11, obj);
                }
            }
            if (c6803i0.f23087c != 0) {
                return new C6813n0(c6803i0);
            }
            int i12 = AbstractC6770J.f22987d;
            return C6813n0.f23131h;
        }
    }

    static {
        C6803i0 c6803i0 = new C6803i0();
        c6803i0.m9193e(3);
        f23131h = new C6813n0<>(c6803i0);
    }

    public C6813n0(C6803i0<E> c6803i0) {
        this.f23132e = c6803i0;
        long jM9191c = 0;
        for (int i10 = 0; i10 < c6803i0.f23087c; i10++) {
            jM9191c += (long) c6803i0.m9191c(i10);
        }
        this.f23133f = C7992b.m10453m1(jM9191c);
    }

    @Override // p434Uf.AbstractC6763C
    /* JADX INFO: renamed from: q */
    public final boolean mo9109q() {
        return false;
    }

    @Override // p434Uf.AbstractC6770J, p434Uf.InterfaceC6797f0
    /* JADX INFO: renamed from: s */
    public final AbstractC6772L<E> mo9145e0() {
        a aVar = this.f23134g;
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a();
        this.f23134g = aVar2;
        return aVar2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f23133f;
    }

    @Override // p434Uf.InterfaceC6797f0
    /* JADX INFO: renamed from: v0 */
    public final int mo9182v0(Object obj) {
        return this.f23132e.m9190b(obj);
    }

    @Override // p434Uf.AbstractC6770J, p434Uf.AbstractC6763C
    public Object writeReplace() {
        return new b(this);
    }

    @Override // p434Uf.AbstractC6770J
    /* JADX INFO: renamed from: y */
    public final C6803i0.a mo9148y(int i10) {
        C6803i0<E> c6803i0 = this.f23132e;
        C1255m.m2205s(i10, c6803i0.f23087c);
        return new C6803i0.a(i10);
    }
}
