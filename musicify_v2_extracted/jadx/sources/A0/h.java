package A0;

import H0.o;
import java.util.Arrays;
import java.util.List;
import p042bi.v;
import p082de.AbstractC4927f;
import p242la.C5335f0;
import p506z0.C6953a;
import p506z0.InterfaceC6959c;
import p506z0.o1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d[] f106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object[] f110f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f111g;

    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f112a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f113b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f114c;

        public a() {
        }

        public final int a(int i10) {
            return h.this.f108d[this.f113b + i10];
        }

        public final <T> T b(int i10) {
            return (T) h.this.f110f[this.f114c + i10];
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p287ni.b
    public static final class b {
        public static final <T> void a(h hVar, int i10, T t9) {
            hVar.f110f[(hVar.f111g - hVar.f106b[hVar.f107c - 1].f64b) + i10] = t9;
        }

        public static final <T, U> void b(h hVar, int i10, T t9, int i11, U u9) {
            int i12 = hVar.f111g - hVar.f106b[hVar.f107c - 1].f64b;
            Object[] objArr = hVar.f110f;
            objArr[i10 + i12] = t9;
            objArr[i12 + i11] = u9;
        }

        public static final void c(h hVar, Object obj, Object obj2, Object obj3) {
            int i10 = hVar.f111g - hVar.f106b[hVar.f107c - 1].f64b;
            Object[] objArr = hVar.f110f;
            objArr[i10] = obj;
            objArr[i10 + 1] = obj2;
            objArr[i10 + 2] = obj3;
        }
    }

    public h() {
        super(1);
        this.f106b = new d[16];
        this.f108d = new int[16];
        this.f110f = new Object[16];
    }

    public final void h1() {
        this.f107c = 0;
        this.f109e = 0;
        Arrays.fill(this.f110f, 0, this.f111g, (Object) null);
        this.f111g = 0;
    }

    public final void i1(InterfaceC6959c interfaceC6959c, o1 o1Var, o oVar, e eVar) {
        if (k1()) {
            a aVar = new a();
            while (true) {
                h hVar = h.this;
                d dVar = hVar.f106b[aVar.f112a];
                final C6953a c6953aB = dVar.b(aVar);
                InterfaceC6959c interfaceC6959c2 = interfaceC6959c;
                final o1 o1Var2 = o1Var;
                o oVar2 = oVar;
                final e eVar2 = eVar;
                try {
                    dVar.a(aVar, interfaceC6959c2, o1Var2, oVar2, eVar2);
                    int i10 = aVar.f112a;
                    int i11 = hVar.f107c;
                    if (i10 < i11) {
                        d dVar2 = hVar.f106b[i10];
                        aVar.f113b += dVar2.f63a;
                        aVar.f114c += dVar2.f64b;
                        int i12 = i10 + 1;
                        aVar.f112a = i12;
                        if (i12 >= i11) {
                            break;
                        }
                        interfaceC6959c = interfaceC6959c2;
                        o1Var = o1Var2;
                        oVar = oVar2;
                        eVar = eVar2;
                    } else {
                        break;
                    }
                } catch (Throwable th2) {
                    if (eVar2 == null) {
                        throw th2;
                    }
                    G.b.o(th2, new p308oi.a() { // from class: A0.f
                        @Override // p308oi.a
                        public final Object invoke() {
                            o1 o1Var3 = o1Var2;
                            C6953a c6953a = c6953aB;
                            if (c6953a != null) {
                                o1Var3.a(o1Var3.c(c6953a) - o1Var3.f86105t);
                            }
                            List listA = N0.c.a(o1Var3, null, o1Var3.f86105t, null);
                            N0.d dVar3 = (N0.d) v.m0(listA);
                            Integer num = dVar3 != null ? dVar3.f12646b : null;
                            List<N0.d> listD = eVar2.d(num);
                            if (num != null && !listD.isEmpty()) {
                                listD = v.u0(v.V(listD, 1), Bd.c.l(new N0.d(((N0.d) v.b0(listD)).f12645a, null, num)));
                            }
                            return new N0.a(v.u0(listD, listA));
                        }
                    });
                    throw th2;
                }
            }
        }
        h1();
    }

    public final boolean j1() {
        return this.f107c == 0;
    }

    public final boolean k1() {
        return this.f107c != 0;
    }

    public final void l1(d dVar) {
        int i10 = this.f107c;
        d[] dVarArr = this.f106b;
        if (i10 == dVarArr.length) {
            d[] dVarArr2 = new d[(i10 > 1024 ? 1024 : i10) + i10];
            System.arraycopy(dVarArr, 0, dVarArr2, 0, i10);
            this.f106b = dVarArr2;
        }
        int i11 = this.f109e + dVar.f63a;
        int[] iArr = this.f108d;
        int length = iArr.length;
        if (i11 > length) {
            int i12 = (length > 1024 ? 1024 : length) + length;
            if (i12 >= i11) {
                i11 = i12;
            }
            int[] iArr2 = new int[i11];
            C5335f0.f(0, 0, length, iArr, iArr2);
            this.f108d = iArr2;
        }
        int i13 = this.f111g;
        int i14 = dVar.f64b;
        int i15 = i13 + i14;
        Object[] objArr = this.f110f;
        int length2 = objArr.length;
        if (i15 > length2) {
            int i16 = (length2 <= 1024 ? length2 : 1024) + length2;
            if (i16 >= i15) {
                i15 = i16;
            }
            Object[] objArr2 = new Object[i15];
            System.arraycopy(objArr, 0, objArr2, 0, length2);
            this.f110f = objArr2;
        }
        d[] dVarArr3 = this.f106b;
        int i17 = this.f107c;
        this.f107c = i17 + 1;
        dVarArr3[i17] = dVar;
        this.f109e += dVar.f63a;
        this.f111g += i14;
    }
}
