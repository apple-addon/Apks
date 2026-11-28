package p786o1;

import com.google.android.exoplayer2.util.Log;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p294O0.InterfaceC4280i;
import p438V0.C6996i;
import p438V0.C6998j;
import p438V0.C7017y;
import p438V0.InterfaceC6967M;
import p438V0.InterfaceC7016x;
import p498Y0.C7880e;
import p741l1.C20115a;
import p757m1.AbstractC20507a;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20508a0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: o1.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21030v extends AbstractC20995d0 {

    /* JADX INFO: renamed from: B0 */
    public static final C6996i f68483B0;

    /* JADX INFO: renamed from: A0 */
    public a f68484A0;

    /* JADX INFO: renamed from: z0 */
    public final C20965I0 f68485z0;

    /* JADX INFO: renamed from: o1.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends AbstractC20974N {
        @Override // p786o1.AbstractC20974N
        /* JADX INFO: renamed from: W0 */
        public final void mo27651W0() {
            C20976O c20976o = this.f68243M.f68382M.f68165j0.f68215q;
            C19981l.m26522d(c20976o);
            c20976o.m27667u0();
        }

        @Override // p786o1.AbstractC20970L
        /* JADX INFO: renamed from: e0 */
        public final int mo27543e0(AbstractC20507a abstractC20507a) {
            C20976O c20976o = this.f68243M.f68382M.f68165j0.f68215q;
            C19981l.m26522d(c20976o);
            boolean z10 = c20976o.f68270l;
            C20968K c20968k = c20976o.f68254U;
            if (!z10) {
                C20966J c20966j = c20976o.f68265f;
                if (c20966j.f68202d == C20956E.d.LookaheadMeasuring) {
                    c20968k.f68342f = true;
                    if (c20968k.f68338b) {
                        c20966j.f68204f = true;
                        c20966j.f68205g = true;
                    }
                } else {
                    c20968k.f68343g = true;
                }
            }
            a aVar = c20976o.mo27666s().f68484A0;
            if (aVar != null) {
                aVar.f68225l = true;
            }
            c20976o.mo27661l();
            a aVar2 = c20976o.mo27666s().f68484A0;
            if (aVar2 != null) {
                aVar2.f68225l = false;
            }
            Integer num = (Integer) c20968k.f68345i.get(abstractC20507a);
            int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
            this.f68248W.m2023h(iIntValue, abstractC20507a);
            return iIntValue;
        }

        @Override // p757m1.InterfaceC20547u
        /* JADX INFO: renamed from: f */
        public final int mo27066f(int i10) {
            C21034x c21034xM27562G = this.f68243M.f68382M.m27562G();
            InterfaceC20508a0 interfaceC20508a0M27802a = c21034xM27562G.m27802a();
            C20956E c20956e = c21034xM27562G.f68490a;
            return interfaceC20508a0M27802a.mo2985k(c20956e.f68163i0.f68352d, c20956e.m27608y(), i10);
        }

        @Override // p757m1.InterfaceC20547u
        /* JADX INFO: renamed from: o */
        public final int mo27067o(int i10) {
            C21034x c21034xM27562G = this.f68243M.f68382M.m27562G();
            InterfaceC20508a0 interfaceC20508a0M27802a = c21034xM27562G.m27802a();
            C20956E c20956e = c21034xM27562G.f68490a;
            return interfaceC20508a0M27802a.mo2984j(c20956e.f68163i0.f68352d, c20956e.m27608y(), i10);
        }

        @Override // p757m1.InterfaceC20547u
        /* JADX INFO: renamed from: v */
        public final int mo27068v(int i10) {
            C21034x c21034xM27562G = this.f68243M.f68382M.m27562G();
            InterfaceC20508a0 interfaceC20508a0M27802a = c21034xM27562G.m27802a();
            C20956E c20956e = c21034xM27562G.f68490a;
            return interfaceC20508a0M27802a.mo2982g(c20956e.f68163i0.f68352d, c20956e.m27608y(), i10);
        }

        @Override // p757m1.InterfaceC20547u
        /* JADX INFO: renamed from: x */
        public final int mo27069x(int i10) {
            C21034x c21034xM27562G = this.f68243M.f68382M.m27562G();
            InterfaceC20508a0 interfaceC20508a0M27802a = c21034xM27562G.m27802a();
            C20956E c20956e = c21034xM27562G.f68490a;
            return interfaceC20508a0M27802a.mo2986l(c20956e.f68163i0.f68352d, c20956e.m27608y(), i10);
        }

        @Override // p757m1.InterfaceC20506Z
        /* JADX INFO: renamed from: z */
        public final AbstractC20556y0 mo27057z(long j10) {
            m27084Z(j10);
            AbstractC20995d0 abstractC20995d0 = this.f68243M;
            C0212c<C20956E> c0212cM27566K = abstractC20995d0.f68382M.m27566K();
            C20956E[] c20956eArr = c0212cM27566K.f732a;
            int i10 = c0212cM27566K.f734c;
            for (int i11 = 0; i11 < i10; i11++) {
                C20976O c20976o = c20956eArr[i11].f68165j0.f68215q;
                C19981l.m26522d(c20976o);
                c20976o.f68269k = C20956E.f.NotUsed;
            }
            C20956E c20956e = abstractC20995d0.f68382M;
            AbstractC20974N.m27649S0(this, c20956e.f68146Z.mo2983h(this, c20956e.m27608y(), j10));
            return this;
        }
    }

    static {
        C6996i c6996iM9441a = C6998j.m9441a();
        c6996iM9441a.mo9375c(C7017y.f23609f);
        c6996iM9441a.m9440p(1.0f);
        c6996iM9441a.mo9381i(1);
        f68483B0 = c6996iM9441a;
    }

    public C21030v(C20956E c20956e) {
        super(c20956e);
        C20965I0 c20965i0 = new C20965I0();
        c20965i0.f14552d = 0;
        this.f68485z0 = c20965i0;
        c20965i0.f14556h = this;
        this.f68484A0 = c20956e.f68164j != null ? new a(this) : null;
    }

    @Override // p786o1.AbstractC20995d0
    /* JADX INFO: renamed from: Q1 */
    public final void mo27542Q1(InterfaceC7016x interfaceC7016x, C7880e c7880e) {
        C20956E c20956e = this.f68382M;
        InterfaceC21021q0 interfaceC21021q0M27619a = C20964I.m27619a(c20956e);
        C0212c<C20956E> c0212cM27565J = c20956e.m27565J();
        C20956E[] c20956eArr = c0212cM27565J.f732a;
        int i10 = c0212cM27565J.f734c;
        for (int i11 = 0; i11 < i10; i11++) {
            C20956E c20956e2 = c20956eArr[i11];
            if (c20956e2.mo27015h()) {
                c20956e2.m27603s(interfaceC7016x, c7880e);
            }
        }
        if (interfaceC21021q0M27619a.getShowLayoutBounds()) {
            long j10 = this.f66672c;
            interfaceC7016x.mo9408c(0.5f, 0.5f, ((int) (j10 >> 32)) - 0.5f, ((int) (j10 & 4294967295L)) - 0.5f, f68483B0);
        }
    }

    @Override // p786o1.AbstractC20995d0, p757m1.AbstractC20556y0
    /* JADX INFO: renamed from: W */
    public final void mo27082W(long j10, float f10, C7880e c7880e) {
        super.mo27082W(j10, f10, c7880e);
        if (this.f68224k) {
            return;
        }
        this.f68382M.f68165j0.f68214p.m27694u0();
    }

    @Override // p786o1.AbstractC20995d0, p757m1.AbstractC20556y0
    /* JADX INFO: renamed from: X */
    public final void mo27070X(long j10, float f10, InterfaceC21233l<? super InterfaceC6967M, Unit> interfaceC21233l) {
        super.mo27070X(j10, f10, interfaceC21233l);
        if (this.f68224k) {
            return;
        }
        this.f68382M.f68165j0.f68214p.m27694u0();
    }

    @Override // p786o1.AbstractC20970L
    /* JADX INFO: renamed from: e0 */
    public final int mo27543e0(AbstractC20507a abstractC20507a) {
        a aVar = this.f68484A0;
        if (aVar != null) {
            return aVar.mo27543e0(abstractC20507a);
        }
        C20981T c20981t = this.f68382M.f68165j0.f68214p;
        boolean z10 = c20981t.f68327y;
        C20960G c20960g = c20981t.f68305a0;
        if (!z10) {
            if (c20981t.f68310f.f68202d == C20956E.d.Measuring) {
                c20960g.f68342f = true;
                if (c20960g.f68338b) {
                    c20981t.f68303Y = true;
                    c20981t.f68304Z = true;
                }
            } else {
                c20960g.f68343g = true;
            }
        }
        C21030v c21030vMo27666s = c20981t.mo27666s();
        boolean z11 = c21030vMo27666s.f68225l;
        c21030vMo27666s.f68225l = true;
        c20981t.mo27661l();
        c21030vMo27666s.f68225l = z11;
        Integer num = (Integer) c20960g.f68345i.get(abstractC20507a);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // p757m1.InterfaceC20547u
    /* JADX INFO: renamed from: f */
    public final int mo27066f(int i10) {
        C21034x c21034xM27562G = this.f68382M.m27562G();
        InterfaceC20508a0 interfaceC20508a0M27802a = c21034xM27562G.m27802a();
        C20956E c20956e = c21034xM27562G.f68490a;
        return interfaceC20508a0M27802a.mo2985k(c20956e.f68163i0.f68352d, c20956e.m27609z(), i10);
    }

    @Override // p786o1.AbstractC20995d0
    /* JADX INFO: renamed from: g1 */
    public final void mo27544g1() {
        if (this.f68484A0 == null) {
            this.f68484A0 = new a(this);
        }
    }

    @Override // p786o1.AbstractC20995d0
    /* JADX INFO: renamed from: l1 */
    public final AbstractC20974N mo27547l1() {
        return this.f68484A0;
    }

    @Override // p786o1.AbstractC20995d0
    /* JADX INFO: renamed from: n1 */
    public final InterfaceC4280i.c mo27548n1() {
        return this.f68485z0;
    }

    @Override // p757m1.InterfaceC20547u
    /* JADX INFO: renamed from: o */
    public final int mo27067o(int i10) {
        C21034x c21034xM27562G = this.f68382M.m27562G();
        InterfaceC20508a0 interfaceC20508a0M27802a = c21034xM27562G.m27802a();
        C20956E c20956e = c21034xM27562G.f68490a;
        return interfaceC20508a0M27802a.mo2984j(c20956e.f68163i0.f68352d, c20956e.m27609z(), i10);
    }

    @Override // p757m1.InterfaceC20547u
    /* JADX INFO: renamed from: v */
    public final int mo27068v(int i10) {
        C21034x c21034xM27562G = this.f68382M.m27562G();
        InterfaceC20508a0 interfaceC20508a0M27802a = c21034xM27562G.m27802a();
        C20956E c20956e = c21034xM27562G.f68490a;
        return interfaceC20508a0M27802a.mo2982g(c20956e.f68163i0.f68352d, c20956e.m27609z(), i10);
    }

    @Override // p757m1.InterfaceC20547u
    /* JADX INFO: renamed from: x */
    public final int mo27069x(int i10) {
        C21034x c21034xM27562G = this.f68382M.m27562G();
        InterfaceC20508a0 interfaceC20508a0M27802a = c21034xM27562G.m27802a();
        C20956E c20956e = c21034xM27562G.f68490a;
        return interfaceC20508a0M27802a.mo2986l(c20956e.f68163i0.f68352d, c20956e.m27609z(), i10);
    }

    @Override // p757m1.InterfaceC20506Z
    /* JADX INFO: renamed from: z */
    public final AbstractC20556y0 mo27057z(long j10) {
        if (this.f68384T) {
            a aVar = this.f68484A0;
            C19981l.m26522d(aVar);
            j10 = aVar.f66673d;
        }
        m27084Z(j10);
        C20956E c20956e = this.f68382M;
        C0212c<C20956E> c0212cM27566K = c20956e.m27566K();
        C20956E[] c20956eArr = c0212cM27566K.f732a;
        int i10 = c0212cM27566K.f734c;
        for (int i11 = 0; i11 < i10; i11++) {
            c20956eArr[i11].f68165j0.f68214p.f68326x = C20956E.f.NotUsed;
        }
        m27732X1(c20956e.f68146Z.mo2983h(this, c20956e.m27609z(), j10));
        m27720G1();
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
    @Override // p786o1.AbstractC20995d0
    /* JADX INFO: renamed from: z1 */
    public final void mo27749z1(AbstractC20995d0.e eVar, long j10, C21028u c21028u, int i10, boolean z10) {
        int i11;
        boolean z11;
        boolean z12;
        C20956E[] c20956eArr;
        int i12;
        C20956E c20956e;
        boolean z13;
        long jM27796d;
        long j11 = j10;
        C20956E c20956e2 = this.f68382M;
        AbstractC20995d0.e eVar2 = eVar;
        if (eVar2.mo27753d(c20956e2)) {
            if (m27741i2(j11)) {
                i11 = i10;
                z11 = z10;
                z12 = true;
            } else {
                i11 = i10;
                if (i11 == 1 && (Float.floatToRawIntBits(m27731X0(j11, m27743m1())) & Log.LOG_LEVEL_OFF) < 2139095040) {
                    z12 = true;
                    z11 = false;
                }
            }
            if (z12) {
                int i13 = c21028u.f68474c;
                C0212c<C20956E> c0212cM27565J = c20956e2.m27565J();
                c20956eArr = c0212cM27565J.f732a;
                i12 = c0212cM27565J.f734c - 1;
                loop0: while (i12 >= 0) {
                    c20956e = c20956eArr[i12];
                    if (c20956e.mo27015h()) {
                        int i14 = i11;
                        z13 = z11;
                        eVar2.mo27752c(c20956e, j11, c21028u, i14, z13);
                        jM27796d = c21028u.m27796d();
                        if (C21018p.m27781b(jM27796d) < 0.0f && C21018p.m27783d(jM27796d) && !C21018p.m27782c(jM27796d)) {
                            AbstractC20995d0 abstractC20995d0 = c20956e.f68163i0.f68352d;
                            abstractC20995d0.getClass();
                            InterfaceC4280i.c cVarM27745p1 = abstractC20995d0.m27745p1(C21003h0.m27762g(16));
                            if (cVarM27745p1 == null || !cVarM27745p1.f14548H) {
                                break;
                            }
                            if (!cVarM27745p1.f14549a.f14548H) {
                                C20115a.m26657b("visitLocalDescendants called on an unattached node");
                            }
                            InterfaceC4280i.c cVar = cVarM27745p1.f14549a;
                            if ((cVar.f14552d & 16) == 0) {
                                break;
                            }
                            while (true) {
                                if (cVar == null) {
                                    break loop0;
                                }
                                if ((cVar.f14551c & 16) != 0) {
                                    ?? M27765b = cVar;
                                    ?? c0212c = 0;
                                    while (M27765b != 0) {
                                        if (M27765b instanceof InterfaceC20955D0) {
                                            if (((InterfaceC20955D0) M27765b).mo27549R1()) {
                                                c21028u.f68474c = c21028u.f68472a.f3537b - 1;
                                                break;
                                            }
                                        } else if ((M27765b.f14551c & 16) != 0 && (M27765b instanceof AbstractC21012m)) {
                                            InterfaceC4280i.c cVar2 = ((AbstractC21012m) M27765b).f68456M;
                                            int i15 = 0;
                                            M27765b = M27765b;
                                            c0212c = c0212c;
                                            while (cVar2 != null) {
                                                if ((cVar2.f14551c & 16) != 0) {
                                                    i15++;
                                                    c0212c = c0212c;
                                                    if (i15 == 1) {
                                                        M27765b = cVar2;
                                                    } else {
                                                        if (c0212c == 0) {
                                                            c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                                        }
                                                        if (M27765b != 0) {
                                                            c0212c.m403e(M27765b);
                                                            M27765b = 0;
                                                        }
                                                        c0212c.m403e(cVar2);
                                                    }
                                                }
                                                cVar2 = cVar2.f14554f;
                                                M27765b = M27765b;
                                                c0212c = c0212c;
                                            }
                                            if (i15 == 1) {
                                            }
                                        }
                                        M27765b = C21008k.m27765b(c0212c);
                                    }
                                }
                                cVar = cVar.f14554f;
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
                c21028u.f68474c = i13;
            }
        }
        i11 = i10;
        z11 = z10;
        z12 = false;
        if (z12) {
            int i16 = c21028u.f68474c;
            C0212c<C20956E> c0212cM27565J2 = c20956e2.m27565J();
            c20956eArr = c0212cM27565J2.f732a;
            i12 = c0212cM27565J2.f734c - 1;
            loop0: while (i12 >= 0) {
                c20956e = c20956eArr[i12];
                if (c20956e.mo27015h()) {
                    int i17 = i11;
                    z13 = z11;
                    eVar2.mo27752c(c20956e, j11, c21028u, i17, z13);
                    jM27796d = c21028u.m27796d();
                    if (C21018p.m27781b(jM27796d) < 0.0f) {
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
            c21028u.f68474c = i16;
        }
    }
}
