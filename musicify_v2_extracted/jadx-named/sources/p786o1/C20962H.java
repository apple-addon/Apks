package p786o1;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p195J3.C2497f;
import p294O0.InterfaceC4280i;
import p295O1.C4299m;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p438V0.AbstractC7014v;
import p438V0.C6997i0;
import p438V0.C6999j0;
import p438V0.C7018z;
import p438V0.InterfaceC6969O;
import p438V0.InterfaceC6977X;
import p438V0.InterfaceC7016x;
import p478X0.AbstractC7569f;
import p478X0.C7564a;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p498Y0.C7880e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: o1.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20962H implements InterfaceC7568e, InterfaceC7566c {

    /* JADX INFO: renamed from: a */
    public final C7564a f68192a = new C7564a();

    /* JADX INFO: renamed from: b */
    public InterfaceC21022r f68193b;

    /* JADX INFO: renamed from: o1.H$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<InterfaceC7568e, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21022r f68195b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21233l<InterfaceC7568e, Unit> f68196c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC21022r interfaceC21022r, InterfaceC21233l<? super InterfaceC7568e, Unit> interfaceC21233l) {
            super(1);
            this.f68195b = interfaceC21022r;
            this.f68196c = interfaceC21233l;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(InterfaceC7568e interfaceC7568e) throws Throwable {
            InterfaceC21022r interfaceC21022r;
            InterfaceC7568e interfaceC7568e2 = interfaceC7568e;
            C20962H c20962h = C20962H.this;
            InterfaceC21022r interfaceC21022r2 = c20962h.f68193b;
            C7564a c7564a = c20962h.f68192a;
            c20962h.f68193b = this.f68195b;
            try {
                InterfaceC4289c interfaceC4289cM10020b = interfaceC7568e2.mo10004E1().m10020b();
                EnumC4300n enumC4300nM10021c = interfaceC7568e2.mo10004E1().m10021c();
                InterfaceC7016x interfaceC7016xM10019a = interfaceC7568e2.mo10004E1().m10019a();
                long jM10022d = interfaceC7568e2.mo10004E1().m10022d();
                C7880e c7880e = interfaceC7568e2.mo10004E1().f25718b;
                InterfaceC21233l<InterfaceC7568e, Unit> interfaceC21233l = this.f68196c;
                InterfaceC4289c interfaceC4289cM10020b2 = c7564a.f25710b.m10020b();
                EnumC4300n enumC4300nM10021c2 = c7564a.f25710b.m10021c();
                InterfaceC7016x interfaceC7016xM10019a2 = c7564a.f25710b.m10019a();
                long jM10022d2 = c7564a.f25710b.m10022d();
                C7564a.b bVar = c7564a.f25710b;
                try {
                    C7880e c7880e2 = bVar.f25718b;
                    bVar.m10024f(interfaceC4289cM10020b);
                    bVar.m10025g(enumC4300nM10021c);
                    bVar.m10023e(interfaceC7016xM10019a);
                    bVar.m10026h(jM10022d);
                    bVar.f25718b = c7880e;
                    interfaceC7016xM10019a.save();
                    try {
                        interfaceC21233l.invoke(c20962h);
                        interfaceC7016xM10019a.mo9412g();
                        C7564a.b bVar2 = c7564a.f25710b;
                        bVar2.m10024f(interfaceC4289cM10020b2);
                        bVar2.m10025g(enumC4300nM10021c2);
                        bVar2.m10023e(interfaceC7016xM10019a2);
                        bVar2.m10026h(jM10022d2);
                        bVar2.f25718b = c7880e2;
                        c20962h.f68193b = interfaceC21022r2;
                        return Unit.f64582a;
                    } catch (Throwable th2) {
                        interfaceC21022r = interfaceC21022r2;
                        try {
                            interfaceC7016xM10019a.mo9412g();
                            C7564a.b bVar3 = c7564a.f25710b;
                            bVar3.m10024f(interfaceC4289cM10020b2);
                            bVar3.m10025g(enumC4300nM10021c2);
                            bVar3.m10023e(interfaceC7016xM10019a2);
                            bVar3.m10026h(jM10022d2);
                            bVar3.f25718b = c7880e2;
                            throw th2;
                        } catch (Throwable th3) {
                            th = th3;
                            c20962h.f68193b = interfaceC21022r;
                            throw th;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    interfaceC21022r = interfaceC21022r2;
                }
            } catch (Throwable th5) {
                th = th5;
                interfaceC21022r = interfaceC21022r2;
            }
        }
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: A1 */
    public final float mo6312A1(float f10) {
        return this.f68192a.getDensity() * f10;
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: B */
    public final long mo6313B(float f10) {
        return this.f68192a.mo6313B(f10);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: C */
    public final long mo6314C(long j10) {
        return this.f68192a.mo6314C(j10);
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: D */
    public final void mo10001D(AbstractC7014v abstractC7014v, long j10, long j11, long j12, float f10, AbstractC7569f abstractC7569f, C7018z c7018z, int i10) {
        this.f68192a.mo10001D(abstractC7014v, j10, j11, j12, f10, abstractC7569f, c7018z, i10);
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: D0 */
    public final void mo10002D0(AbstractC7014v abstractC7014v, long j10, long j11, AbstractC7569f abstractC7569f) {
        this.f68192a.mo10002D0(abstractC7014v, j10, j11, abstractC7569f);
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: E0 */
    public final void mo10003E0(C6999j0 c6999j0, long j10, long j11, AbstractC7569f abstractC7569f) {
        this.f68192a.mo10003E0(c6999j0, j10, j11, abstractC7569f);
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: E1 */
    public final C7564a.b mo10004E1() {
        return this.f68192a.f25710b;
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: H0 */
    public final float mo6315H0(long j10) {
        return this.f68192a.mo6315H0(j10);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: K */
    public final float mo6316K(long j10) {
        return this.f68192a.mo6316K(j10);
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: M */
    public final void mo10005M(long j10, long j11, long j12, float f10, int i10) {
        this.f68192a.mo10005M(j10, j11, j12, f10, i10);
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: P0 */
    public final void mo10006P0(AbstractC7014v abstractC7014v, long j10, long j11, float f10, AbstractC7569f abstractC7569f, C7018z c7018z, int i10) {
        this.f68192a.mo10006P0(abstractC7014v, j10, j11, f10, abstractC7569f, c7018z, i10);
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: R */
    public final void mo10007R(InterfaceC6977X interfaceC6977X, long j10, float f10, AbstractC7569f abstractC7569f) {
        this.f68192a.mo10007R(interfaceC6977X, j10, f10, abstractC7569f);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: U */
    public final long mo6317U(float f10) {
        return this.f68192a.mo6317U(f10);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: U1 */
    public final long mo6318U1(long j10) {
        return this.f68192a.mo6318U1(j10);
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: V1 */
    public final void mo10008V1(InterfaceC6969O interfaceC6969O, long j10, long j11, long j12, long j13, float f10, AbstractC7569f abstractC7569f, C7018z c7018z, int i10, int i11) {
        this.f68192a.mo10008V1(interfaceC6969O, j10, j11, j12, j13, f10, abstractC7569f, c7018z, i10, i11);
    }

    @Override // p478X0.InterfaceC7566c
    /* JADX INFO: renamed from: Z1 */
    public final void mo10035Z1() {
        C7564a c7564a = this.f68192a;
        InterfaceC7016x interfaceC7016xM10019a = c7564a.f25710b.m10019a();
        InterfaceC21022r interfaceC21022r = this.f68193b;
        if (interfaceC21022r == null) {
            throw C2497f.m3983a("Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer.");
        }
        InterfaceC4280i.c cVarM27765b = interfaceC21022r.mo6438g().f14554f;
        if (cVarM27765b != null && (cVarM27765b.f14552d & 4) != 0) {
            while (true) {
                if (cVarM27765b != null) {
                    int i10 = cVarM27765b.f14551c;
                    if ((i10 & 2) == 0) {
                        if ((i10 & 4) != 0) {
                            break;
                        } else {
                            cVarM27765b = cVarM27765b.f14554f;
                        }
                    }
                }
                cVarM27765b = null;
                break;
            }
        } else {
            cVarM27765b = null;
            break;
        }
        if (cVarM27765b == null) {
            AbstractC20995d0 abstractC20995d0M27768e = C21008k.m27768e(interfaceC21022r, 4);
            if (abstractC20995d0M27768e.mo27548n1() == interfaceC21022r.mo6438g()) {
                abstractC20995d0M27768e = abstractC20995d0M27768e.f68385U;
                C19981l.m26522d(abstractC20995d0M27768e);
            }
            abstractC20995d0M27768e.mo27542Q1(interfaceC7016xM10019a, c7564a.f25710b.f25718b);
            return;
        }
        C0212c c0212c = null;
        while (cVarM27765b != null) {
            if (cVarM27765b instanceof InterfaceC21022r) {
                InterfaceC21022r interfaceC21022r2 = (InterfaceC21022r) cVarM27765b;
                C7880e c7880e = c7564a.f25710b.f25718b;
                AbstractC20995d0 abstractC20995d0M27768e2 = C21008k.m27768e(interfaceC21022r2, 4);
                long jM6495c = C4299m.m6495c(abstractC20995d0M27768e2.f66672c);
                C20956E c20956e = abstractC20995d0M27768e2.f68382M;
                c20956e.getClass();
                C20964I.m27619a(c20956e).getSharedDrawScope().m27618b(interfaceC7016xM10019a, jM6495c, abstractC20995d0M27768e2, interfaceC21022r2, c7880e);
            } else if ((cVarM27765b.f14551c & 4) != 0 && (cVarM27765b instanceof AbstractC21012m)) {
                int i11 = 0;
                for (InterfaceC4280i.c cVar = ((AbstractC21012m) cVarM27765b).f68456M; cVar != null; cVar = cVar.f14554f) {
                    if ((cVar.f14551c & 4) != 0) {
                        i11++;
                        if (i11 == 1) {
                            cVarM27765b = cVar;
                        } else {
                            if (c0212c == null) {
                                c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                            }
                            if (cVarM27765b != null) {
                                c0212c.m403e(cVarM27765b);
                                cVarM27765b = null;
                            }
                            c0212c.m403e(cVar);
                        }
                    }
                }
                if (i11 == 1) {
                }
            }
            cVarM27765b = C21008k.m27765b(c0212c);
        }
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: a0 */
    public final void mo10009a0(long j10, long j11, long j12, long j13, AbstractC7569f abstractC7569f, C7018z c7018z) {
        this.f68192a.mo10009a0(j10, j11, j12, j13, abstractC7569f, c7018z);
    }

    /* JADX INFO: renamed from: b */
    public final void m27618b(InterfaceC7016x interfaceC7016x, long j10, AbstractC20995d0 abstractC20995d0, InterfaceC21022r interfaceC21022r, C7880e c7880e) {
        InterfaceC21022r interfaceC21022r2 = this.f68193b;
        this.f68193b = interfaceC21022r;
        EnumC4300n enumC4300n = abstractC20995d0.f68382M.f68152c0;
        C7564a c7564a = this.f68192a;
        InterfaceC4289c interfaceC4289cM10020b = c7564a.f25710b.m10020b();
        C7564a.b bVar = c7564a.f25710b;
        EnumC4300n enumC4300nM10021c = bVar.m10021c();
        InterfaceC7016x interfaceC7016xM10019a = bVar.m10019a();
        long jM10022d = bVar.m10022d();
        C7880e c7880e2 = bVar.f25718b;
        bVar.m10024f(abstractC20995d0);
        bVar.m10025g(enumC4300n);
        bVar.m10023e(interfaceC7016x);
        bVar.m10026h(j10);
        bVar.f25718b = c7880e;
        interfaceC7016x.save();
        try {
            interfaceC21022r.mo4790i(this);
            interfaceC7016x.mo9412g();
            bVar.m10024f(interfaceC4289cM10020b);
            bVar.m10025g(enumC4300nM10021c);
            bVar.m10023e(interfaceC7016xM10019a);
            bVar.m10026h(jM10022d);
            bVar.f25718b = c7880e2;
            this.f68193b = interfaceC21022r2;
        } catch (Throwable th2) {
            interfaceC7016x.mo9412g();
            bVar.m10024f(interfaceC4289cM10020b);
            bVar.m10025g(enumC4300nM10021c);
            bVar.m10023e(interfaceC7016xM10019a);
            bVar.m10026h(jM10022d);
            bVar.f25718b = c7880e2;
            throw th2;
        }
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: b0 */
    public final void mo10010b0(InterfaceC6969O interfaceC6969O, long j10, float f10, AbstractC7569f abstractC7569f, C7018z c7018z, int i10) {
        this.f68192a.mo10010b0(interfaceC6969O, j10, f10, abstractC7569f, c7018z, i10);
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: b2 */
    public final void mo10011b2(InterfaceC6977X interfaceC6977X, AbstractC7014v abstractC7014v, float f10, AbstractC7569f abstractC7569f, C7018z c7018z, int i10) {
        this.f68192a.mo10011b2(interfaceC6977X, abstractC7014v, f10, abstractC7569f, c7018z, i10);
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: c */
    public final long mo10050c() {
        return this.f68192a.mo10050c();
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: c2 */
    public final void mo10012c2(long j10, float f10, long j11, AbstractC7569f abstractC7569f, C7018z c7018z, int i10) {
        this.f68192a.mo10012c2(j10, f10, j11, abstractC7569f, c7018z, i10);
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: d0 */
    public final void mo10014d0(long j10, float f10, float f11, boolean z10, long j11, long j12, float f12, AbstractC7569f abstractC7569f, C7018z c7018z, int i10) {
        this.f68192a.mo10014d0(j10, f10, f11, z10, j11, j12, f12, abstractC7569f, c7018z, i10);
    }

    @Override // p295O1.InterfaceC4289c
    public final float getDensity() {
        return this.f68192a.getDensity();
    }

    @Override // p478X0.InterfaceC7568e
    public final EnumC4300n getLayoutDirection() {
        return this.f68192a.f25709a.f25714b;
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: h0 */
    public final void mo10016h0(AbstractC7014v abstractC7014v, float f10, long j10, AbstractC7569f abstractC7569f, int i10) {
        this.f68192a.mo10016h0(abstractC7014v, f10, j10, abstractC7569f, i10);
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: h1 */
    public final void mo10051h1(long j10, C7880e c7880e, InterfaceC21233l interfaceC21233l) {
        c7880e.m10326g(this, getLayoutDirection(), j10, new a(this.f68193b, interfaceC21233l));
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: i0 */
    public final void mo10017i0(long j10, long j11, long j12, float f10, AbstractC7569f abstractC7569f, int i10) {
        this.f68192a.mo10017i0(j10, j11, j12, f10, abstractC7569f, i10);
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: j0 */
    public final void mo10018j0(C6997i0 c6997i0, long j10, long j11, float f10, float f11) {
        this.f68192a.mo10018j0(c6997i0, j10, j11, f10, f11);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: q1 */
    public final float mo6322q1(int i10) {
        return this.f68192a.mo6322q1(i10);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: r1 */
    public final float mo6323r1(float f10) {
        return f10 / this.f68192a.getDensity();
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: t */
    public final long mo10052t() {
        return this.f68192a.mo10052t();
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: x0 */
    public final int mo6324x0(float f10) {
        return this.f68192a.mo6324x0(f10);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: y1 */
    public final float mo6325y1() {
        return this.f68192a.mo6325y1();
    }
}
