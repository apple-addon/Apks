package p291o1;

import B0.c;
import O0.i;
import V0.C2543i;
import V0.C2544j;
import V0.C2558y;
import V0.InterfaceC2557x;
import V0.M;
import Y0.e;
import com.google.android.exoplayer2.util.Log;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p252m1.AbstractC5433a;
import p252m1.InterfaceC5434a0;
import p252m1.y0;

/* JADX INFO: renamed from: o1.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5586v extends AbstractC5558d0 {

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public static final C2543i f66809B0;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public a f66810A0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final I0 f66811z0;

    /* JADX INFO: renamed from: o1.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends N {
        @Override // p291o1.N
        public final void W0() {
            O o10 = this.f66571M.f66708M.f66496j0.f66544q;
            l.d(o10);
            o10.u0();
        }

        @Override // p291o1.L
        public final int e0(AbstractC5433a abstractC5433a) {
            O o10 = this.f66571M.f66708M.f66496j0.f66544q;
            l.d(o10);
            boolean z10 = o10.l;
            K k10 = o10.f66582U;
            if (!z10) {
                J j10 = o10.f66593f;
                if (j10.f66532d == E.d.LookaheadMeasuring) {
                    k10.f66668f = true;
                    if (k10.f66664b) {
                        j10.f66534f = true;
                        j10.f66535g = true;
                    }
                } else {
                    k10.f66669g = true;
                }
            }
            a aVar = o10.s().f66810A0;
            if (aVar != null) {
                aVar.l = true;
            }
            o10.l();
            a aVar2 = o10.s().f66810A0;
            if (aVar2 != null) {
                aVar2.l = false;
            }
            Integer num = (Integer) k10.f66671i.get(abstractC5433a);
            int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
            this.f66576W.h(iIntValue, abstractC5433a);
            return iIntValue;
        }

        @Override // p252m1.InterfaceC5472u
        public final int f(int i10) {
            C5588x c5588xG = this.f66571M.f66708M.G();
            InterfaceC5434a0 interfaceC5434a0A = c5588xG.a();
            E e10 = c5588xG.f66816a;
            return interfaceC5434a0A.k(e10.f66494i0.f66678d, e10.y(), i10);
        }

        @Override // p252m1.InterfaceC5472u
        public final int o(int i10) {
            C5588x c5588xG = this.f66571M.f66708M.G();
            InterfaceC5434a0 interfaceC5434a0A = c5588xG.a();
            E e10 = c5588xG.f66816a;
            return interfaceC5434a0A.j(e10.f66494i0.f66678d, e10.y(), i10);
        }

        @Override // p252m1.InterfaceC5472u
        public final int v(int i10) {
            C5588x c5588xG = this.f66571M.f66708M.G();
            InterfaceC5434a0 interfaceC5434a0A = c5588xG.a();
            E e10 = c5588xG.f66816a;
            return interfaceC5434a0A.g(e10.f66494i0.f66678d, e10.y(), i10);
        }

        @Override // p252m1.InterfaceC5472u
        public final int x(int i10) {
            C5588x c5588xG = this.f66571M.f66708M.G();
            InterfaceC5434a0 interfaceC5434a0A = c5588xG.a();
            E e10 = c5588xG.f66816a;
            return interfaceC5434a0A.l(e10.f66494i0.f66678d, e10.y(), i10);
        }

        @Override // p252m1.Z
        public final y0 z(long j10) {
            Z(j10);
            AbstractC5558d0 abstractC5558d0 = this.f66571M;
            c<E> cVarK = abstractC5558d0.f66708M.K();
            E[] eArr = cVarK.f755a;
            int i10 = cVarK.f757c;
            for (int i11 = 0; i11 < i10; i11++) {
                O o10 = eArr[i11].f66496j0.f66544q;
                l.d(o10);
                o10.f66597k = E.f.NotUsed;
            }
            E e10 = abstractC5558d0.f66708M;
            N.S0(this, e10.f66477Z.h(this, e10.y(), j10));
            return this;
        }
    }

    static {
        C2543i c2543iA = C2544j.a();
        c2543iA.c(C2558y.f23308f);
        c2543iA.p(1.0f);
        c2543iA.i(1);
        f66809B0 = c2543iA;
    }

    public C5586v(E e10) {
        super(e10);
        I0 i10 = new I0();
        i10.f14370d = 0;
        this.f66811z0 = i10;
        i10.f14374h = this;
        this.f66810A0 = e10.f66495j != null ? new a(this) : null;
    }

    @Override // p291o1.AbstractC5558d0
    public final void Q1(InterfaceC2557x interfaceC2557x, e eVar) {
        E e10 = this.f66708M;
        q0 q0VarA = I.a(e10);
        c<E> cVarJ = e10.J();
        E[] eArr = cVarJ.f755a;
        int i10 = cVarJ.f757c;
        for (int i11 = 0; i11 < i10; i11++) {
            E e11 = eArr[i11];
            if (e11.h()) {
                e11.s(interfaceC2557x, eVar);
            }
        }
        if (q0VarA.getShowLayoutBounds()) {
            long j10 = this.f65021c;
            interfaceC2557x.c(0.5f, 0.5f, ((int) (j10 >> 32)) - 0.5f, ((int) (j10 & 4294967295L)) - 0.5f, f66809B0);
        }
    }

    @Override // p291o1.AbstractC5558d0, p252m1.y0
    public final void W(long j10, float f10, e eVar) {
        super.W(j10, f10, eVar);
        if (this.f66553k) {
            return;
        }
        this.f66708M.f66496j0.f66543p.u0();
    }

    @Override // p291o1.AbstractC5558d0, p252m1.y0
    public final void X(long j10, float f10, p308oi.l<? super M, Unit> lVar) {
        super.X(j10, f10, lVar);
        if (this.f66553k) {
            return;
        }
        this.f66708M.f66496j0.f66543p.u0();
    }

    @Override // p291o1.L
    public final int e0(AbstractC5433a abstractC5433a) {
        a aVar = this.f66810A0;
        if (aVar != null) {
            return aVar.e0(abstractC5433a);
        }
        T t9 = this.f66708M.f66496j0.f66543p;
        boolean z10 = t9.f66653y;
        G g10 = t9.f66632a0;
        if (!z10) {
            if (t9.f66637f.f66532d == E.d.Measuring) {
                g10.f66668f = true;
                if (g10.f66664b) {
                    t9.f66630Y = true;
                    t9.f66631Z = true;
                }
            } else {
                g10.f66669g = true;
            }
        }
        C5586v c5586vS = t9.s();
        boolean z11 = c5586vS.l;
        c5586vS.l = true;
        t9.l();
        c5586vS.l = z11;
        Integer num = (Integer) g10.f66671i.get(abstractC5433a);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // p252m1.InterfaceC5472u
    public final int f(int i10) {
        C5588x c5588xG = this.f66708M.G();
        InterfaceC5434a0 interfaceC5434a0A = c5588xG.a();
        E e10 = c5588xG.f66816a;
        return interfaceC5434a0A.k(e10.f66494i0.f66678d, e10.z(), i10);
    }

    @Override // p291o1.AbstractC5558d0
    public final void g1() {
        if (this.f66810A0 == null) {
            this.f66810A0 = new a(this);
        }
    }

    @Override // p291o1.AbstractC5558d0
    public final N l1() {
        return this.f66810A0;
    }

    @Override // p291o1.AbstractC5558d0
    public final i.c n1() {
        return this.f66811z0;
    }

    @Override // p252m1.InterfaceC5472u
    public final int o(int i10) {
        C5588x c5588xG = this.f66708M.G();
        InterfaceC5434a0 interfaceC5434a0A = c5588xG.a();
        E e10 = c5588xG.f66816a;
        return interfaceC5434a0A.j(e10.f66494i0.f66678d, e10.z(), i10);
    }

    @Override // p252m1.InterfaceC5472u
    public final int v(int i10) {
        C5588x c5588xG = this.f66708M.G();
        InterfaceC5434a0 interfaceC5434a0A = c5588xG.a();
        E e10 = c5588xG.f66816a;
        return interfaceC5434a0A.g(e10.f66494i0.f66678d, e10.z(), i10);
    }

    @Override // p252m1.InterfaceC5472u
    public final int x(int i10) {
        C5588x c5588xG = this.f66708M.G();
        InterfaceC5434a0 interfaceC5434a0A = c5588xG.a();
        E e10 = c5588xG.f66816a;
        return interfaceC5434a0A.l(e10.f66494i0.f66678d, e10.z(), i10);
    }

    @Override // p252m1.Z
    public final y0 z(long j10) {
        if (this.f66710T) {
            a aVar = this.f66810A0;
            l.d(aVar);
            j10 = aVar.f65022d;
        }
        Z(j10);
        E e10 = this.f66708M;
        c<E> cVarK = e10.K();
        E[] eArr = cVarK.f755a;
        int i10 = cVarK.f757c;
        for (int i11 = 0; i11 < i10; i11++) {
            eArr[i11].f66496j0.f66543p.f66652x = E.f.NotUsed;
        }
        X1(e10.f66477Z.h(this, e10.z(), j10));
        G1();
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0040  */
    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0058  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // p291o1.AbstractC5558d0
    public final void z1(AbstractC5558d0.e eVar, long j10, C5585u c5585u, int i10, boolean z10) {
        int i11;
        boolean z11;
        boolean z12;
        E[] eArr;
        int i12;
        E e10;
        boolean z13;
        long jD;
        long j11 = j10;
        E e11 = this.f66708M;
        AbstractC5558d0.e eVar2 = eVar;
        if (eVar2.d(e11)) {
            if (i2(j11)) {
                i11 = i10;
                z11 = z10;
                z12 = true;
            } else {
                i11 = i10;
                if (i11 == 1 && (Float.floatToRawIntBits(X0(j11, m1())) & Log.LOG_LEVEL_OFF) < 2139095040) {
                    z12 = true;
                    z11 = false;
                }
            }
            if (z12) {
                int i13 = c5585u.f66800c;
                c<E> cVarJ = e11.J();
                eArr = cVarJ.f755a;
                i12 = cVarJ.f757c - 1;
                loop0: while (i12 >= 0) {
                    e10 = eArr[i12];
                    if (e10.h()) {
                        int i14 = i11;
                        z13 = z11;
                        eVar2.c(e10, j11, c5585u, i14, z13);
                        jD = c5585u.d();
                        if (C5581p.b(jD) < 0.0f && C5581p.d(jD) && !C5581p.c(jD)) {
                            AbstractC5558d0 abstractC5558d0 = e10.f66494i0.f66678d;
                            abstractC5558d0.getClass();
                            i.c cVarP1 = abstractC5558d0.p1(C5566h0.g(16));
                            if (cVarP1 == null || !cVarP1.f14366H) {
                                break;
                            }
                            if (!cVarP1.f14367a.f14366H) {
                                p234l1.a.b("visitLocalDescendants called on an unattached node");
                            }
                            i.c cVar = cVarP1.f14367a;
                            if ((cVar.f14370d & 16) == 0) {
                                break;
                            }
                            while (true) {
                                if (cVar == null) {
                                    break loop0;
                                }
                                if ((cVar.f14369c & 16) != 0) {
                                    ?? B10 = cVar;
                                    ?? cVar2 = 0;
                                    while (B10 != 0) {
                                        if (B10 instanceof D0) {
                                            if (((D0) B10).R1()) {
                                                c5585u.f66800c = c5585u.f66798a.f3527b - 1;
                                                break;
                                            }
                                        } else if ((B10.f14369c & 16) != 0 && (B10 instanceof AbstractC5575m)) {
                                            i.c cVar3 = ((AbstractC5575m) B10).f66782M;
                                            int i15 = 0;
                                            B10 = B10;
                                            cVar2 = cVar2;
                                            while (cVar3 != null) {
                                                if ((cVar3.f14369c & 16) != 0) {
                                                    i15++;
                                                    cVar2 = cVar2;
                                                    if (i15 == 1) {
                                                        B10 = cVar3;
                                                    } else {
                                                        if (cVar2 == 0) {
                                                            cVar2 = new c(0, new i.c[16]);
                                                        }
                                                        if (B10 != 0) {
                                                            cVar2.e(B10);
                                                            B10 = 0;
                                                        }
                                                        cVar2.e(cVar3);
                                                    }
                                                }
                                                cVar3 = cVar3.f14372f;
                                                B10 = B10;
                                                cVar2 = cVar2;
                                            }
                                            if (i15 == 1) {
                                            }
                                        }
                                        B10 = C5571k.b(cVar2);
                                    }
                                }
                                cVar = cVar.f14372f;
                            }
                        }
                    } else {
                        z13 = z11;
                    }
                    i12--;
                    eVar2 = eVar;
                    j11 = j10;
                    z11 = z13;
                    i11 = i10;
                }
                c5585u.f66800c = i13;
            }
        }
        i11 = i10;
        z11 = z10;
        z12 = false;
        if (z12) {
            int i16 = c5585u.f66800c;
            c<E> cVarJ2 = e11.J();
            eArr = cVarJ2.f755a;
            i12 = cVarJ2.f757c - 1;
            loop0: while (i12 >= 0) {
                e10 = eArr[i12];
                if (e10.h()) {
                    int i17 = i11;
                    z13 = z11;
                    eVar2.c(e10, j11, c5585u, i17, z13);
                    jD = c5585u.d();
                    if (C5581p.b(jD) < 0.0f) {
                        continue;
                    }
                } else {
                    z13 = z11;
                }
                i12--;
                eVar2 = eVar;
                j11 = j10;
                z11 = z13;
                i11 = i10;
            }
            c5585u.f66800c = i16;
        }
    }
}
