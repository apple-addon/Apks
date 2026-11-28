package p024b0;

import Ck.C1036v;
import E1.B;
import E1.C1058q;
import E1.N;
import E1.X;
import H0.h;
import K1.g;
import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.I;
import O.n1;
import O0.c;
import S.C2076l;
import U0.d;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.l;
import p150gi.e;
import p150gi.i;
import p173i1.E;
import p173i1.M;
import p252m1.A;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p311p0.P;
import p311p0.S;
import p311p0.l0;
import p311p0.p0;
import p311p0.r;
import p311p0.s0;
import p312p1.C5675o0;
import p425ui.j;
import p447w1.L;
import p447w1.v;
import p506z0.C0;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p507z1.C7015c;
import p507z1.Q;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B0 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ long f34157a;

        public a(long j10) {
            this.f34157a = j10;
        }

        @Override // p311p0.r
        public final long a() {
            return this.f34157a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC3024m1 f34158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p0 f34159b;

        /* JADX INFO: compiled from: MusicApp */
        @e(c = "androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1", f = "CoreTextField.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f34160a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ E f34161b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ InterfaceC3024m1 f34162c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ p0 f34163d;

            /* JADX INFO: renamed from: b0.B0$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @e(c = "androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$1", f = "CoreTextField.kt", l = {1114}, m = "invokeSuspend", v = 1)
            public static final class C0412a extends i implements p<G, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f34164a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ E f34165b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ InterfaceC3024m1 f34166c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0412a(E e10, InterfaceC3024m1 interfaceC3024m1, Continuation<? super C0412a> continuation) {
                    super(2, continuation);
                    this.f34165b = e10;
                    this.f34166c = interfaceC3024m1;
                }

                @Override // p150gi.a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0412a(this.f34165b, this.f34166c, continuation);
                }

                @Override // p308oi.p
                public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                    return ((C0412a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
                    int i10 = this.f34164a;
                    if (i10 == 0) {
                        p020ai.r.b(obj);
                        this.f34164a = 1;
                        Object objE = H.e(new Z0(this.f34165b, this.f34166c, null), this);
                        if (objE != obj2) {
                            objE = Unit.f62964a;
                        }
                        if (objE == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p020ai.r.b(obj);
                    }
                    return Unit.f62964a;
                }
            }

            /* JADX INFO: renamed from: b0.B0$b$a$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @e(c = "androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$2", f = "CoreTextField.kt", l = {1117}, m = "invokeSuspend", v = 1)
            public static final class C0413b extends i implements p<G, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f34167a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ E f34168b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p0 f34169c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0413b(E e10, p0 p0Var, Continuation<? super C0413b> continuation) {
                    super(2, continuation);
                    this.f34168b = e10;
                    this.f34169c = p0Var;
                }

                @Override // p150gi.a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0413b(this.f34168b, this.f34169c, continuation);
                }

                @Override // p308oi.p
                public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                    return ((C0413b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    int i10 = this.f34167a;
                    if (i10 == 0) {
                        p020ai.r.b(obj);
                        C1036v c1036v = new C1036v(this.f34169c, 1);
                        this.f34167a = 1;
                        if (n1.e(this.f34168b, null, null, c1036v, this, 7) == aVar) {
                            return aVar;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p020ai.r.b(obj);
                    }
                    return Unit.f62964a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(E e10, InterfaceC3024m1 interfaceC3024m1, p0 p0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f34161b = e10;
                this.f34162c = interfaceC3024m1;
                this.f34163d = p0Var;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f34161b, this.f34162c, this.f34163d, continuation);
                aVar.f34160a = obj;
                return aVar;
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                G g10 = (G) this.f34160a;
                I i10 = I.UNDISPATCHED;
                E e10 = this.f34161b;
                C1699g.c(g10, null, i10, new C0412a(e10, this.f34162c, null), 1);
                C1699g.c(g10, null, i10, new C0413b(e10, this.f34163d, null), 1);
                return Unit.f62964a;
            }
        }

        public b(InterfaceC3024m1 interfaceC3024m1, p0 p0Var) {
            this.f34158a = interfaceC3024m1;
            this.f34159b = p0Var;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(E e10, Continuation<? super Unit> continuation) {
            Object objE = H.e(new a(e10, this.f34158a, this.f34159b, null), continuation);
            return objE == p129fi.a.COROUTINE_SUSPENDED ? objE : Unit.f62964a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r14v5 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public static final void a(final E1.L r65, final p308oi.l r66, final O0.i r67, final p507z1.X r68, final E1.Z r69, final p308oi.l r70, final Q.k r71, final V0.i0 r72, final boolean r73, final int r74, final int r75, final E1.C1058q r76, final p024b0.S0 r77, final boolean r78, final H0.h r79, p506z0.InterfaceC6988n r80, final int r81, final int r82) {
        /*
            Method dump skipped, instruction units count: 2557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p024b0.B0.a(E1.L, oi.l, O0.i, z1.X, E1.Z, oi.l, Q.k, V0.i0, boolean, int, int, E1.q, b0.S0, boolean, H0.h, z0.n, int, int):void");
    }

    public static final void b(final O0.i iVar, final p0 p0Var, final h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(2036174316);
        int i11 = (c6994qI.O(iVar) ? 4 : 2) | i10 | (c6994qI.C(p0Var) ? 32 : 16);
        if (c6994qI.s(i11 & 1, (i11 & BR.forceLyricsButtonEnabled) != 146)) {
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, true);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            Bh.b.c(p0Var, hVar, c6994qI, (i11 >> 3) & 126);
            c6994qI.Y(true);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(p0Var, hVar, i10) { // from class: b0.j0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ p0 f34547b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ h f34548c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(385);
                    p0 p0Var2 = this.f34547b;
                    h hVar2 = this.f34548c;
                    B0.b(this.f34546a, p0Var2, hVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(p0 p0Var, boolean z10, InterfaceC6988n interfaceC6988n, int i10) {
        O1 o1D;
        C6994q c6994qI = interfaceC6988n.i(626339208);
        int i11 = (c6994qI.C(p0Var) ? 4 : 2) | i10 | (c6994qI.c(z10) ? 32 : 16);
        if (!c6994qI.s(i11 & 1, (i11 & 19) != 18)) {
            c6994qI.I();
        } else if (z10) {
            c6994qI.P(1530097388);
            U0 u9 = p0Var.f67661d;
            Q q2 = null;
            if (u9 != null && (o1D = u9.d()) != null) {
                Q q10 = o1D.f34333a;
                U0 u10 = p0Var.f67661d;
                if (!(u10 != null ? u10.f34404p : true)) {
                    q2 = q10;
                }
            }
            if (q2 == null) {
                c6994qI.P(1530097387);
            } else {
                c6994qI.P(1530097388);
                if (W.d(p0Var.n().f3072b)) {
                    c6994qI.P(2062097806);
                } else {
                    c6994qI.P(2109807302);
                    int iB = p0Var.f67659b.b((int) (p0Var.n().f3072b >> 32));
                    int iB2 = p0Var.f67659b.b((int) (p0Var.n().f3072b & 4294967295L));
                    g gVarA = q2.a(iB);
                    g gVarA2 = q2.a(Math.max(iB2 - 1, 0));
                    U0 u11 = p0Var.f67661d;
                    if (u11 == null || !((Boolean) u11.f34401m.getValue()).booleanValue()) {
                        c6994qI.P(2062097806);
                    } else {
                        c6994qI.P(2110225306);
                        s0.a(true, gVarA, p0Var, c6994qI, ((i11 << 6) & 896) | 6);
                    }
                    c6994qI.Y(false);
                    U0 u12 = p0Var.f67661d;
                    if (u12 == null || !((Boolean) u12.f34402n.getValue()).booleanValue()) {
                        c6994qI.P(2062097806);
                    } else {
                        c6994qI.P(2110574459);
                        s0.a(false, gVarA2, p0Var, c6994qI, ((i11 << 6) & 896) | 6);
                    }
                    c6994qI.Y(false);
                }
                c6994qI.Y(false);
                U0 u13 = p0Var.f67661d;
                if (u13 != null) {
                    boolean zC = l.c(p0Var.f67678v.f3071a.f86347b, p0Var.n().f3071a.f86347b);
                    C0 c10 = u13.l;
                    if (!zC) {
                        c10.setValue(Boolean.FALSE);
                    }
                    if (u13.b()) {
                        if (((Boolean) c10.getValue()).booleanValue()) {
                            p0Var.r();
                        } else {
                            p0Var.o();
                        }
                    }
                    Unit unit = Unit.f62964a;
                }
            }
            c6994qI.Y(false);
            c6994qI.Y(false);
        } else {
            c6994qI.P(1989076778);
            c6994qI.Y(false);
            p0Var.o();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C3029o0(p0Var, z10, i10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void d(p0 p0Var, InterfaceC6988n interfaceC6988n, int i10) {
        C7015c c7015cM;
        C6994q c6994qI = interfaceC6988n.i(-1436003720);
        int i11 = (c6994qI.C(p0Var) ? 4 : 2) | i10;
        if (c6994qI.s(i11 & 1, (i11 & 3) != 2)) {
            U0 u9 = p0Var.f67661d;
            if (u9 == null || !((Boolean) u9.f34403o.getValue()).booleanValue() || (c7015cM = p0Var.m()) == null || c7015cM.f86347b.length() <= 0) {
                c6994qI.P(2132946858);
            } else {
                c6994qI.P(-2112351432);
                boolean zO = c6994qI.O(p0Var);
                Object objA = c6994qI.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (zO || objA == c0912a) {
                    objA = new l0(p0Var);
                    c6994qI.t(objA);
                }
                InterfaceC3024m1 interfaceC3024m1 = (InterfaceC3024m1) objA;
                O1.c cVar = (O1.c) c6994qI.y(C5675o0.f67966h);
                B b10 = p0Var.f67659b;
                long j10 = p0Var.n().f3072b;
                int i12 = W.f86328c;
                int iB = b10.b((int) (j10 >> 32));
                U0 u10 = p0Var.f67661d;
                O1 o1D = u10 != null ? u10.d() : null;
                l.d(o1D);
                Q q2 = o1D.f34333a;
                d dVarC = q2.c(j.h(iB, 0, q2.f86313a.f86303a.f86347b.length()));
                final long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((cVar.A1(C3036q1.f34639a) / 2) + dVarC.f21745a)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(dVarC.f21748d)));
                boolean zF = c6994qI.f(jFloatToRawIntBits);
                Object objA2 = c6994qI.A();
                if (zF || objA2 == c0912a) {
                    objA2 = new a(jFloatToRawIntBits);
                    c6994qI.t(objA2);
                }
                r rVar = (r) objA2;
                O0.i.a aVar = O0.i.a.f14365a;
                boolean zC = c6994qI.C(interfaceC3024m1) | c6994qI.C(p0Var);
                Object objA3 = c6994qI.A();
                if (zC || objA3 == c0912a) {
                    objA3 = new b(interfaceC3024m1, p0Var);
                    c6994qI.t(objA3);
                }
                O0.i iVarB = M.b(aVar, interfaceC3024m1, (PointerInputEventHandler) objA3);
                boolean zF2 = c6994qI.f(jFloatToRawIntBits);
                Object objA4 = c6994qI.A();
                if (zF2 || objA4 == c0912a) {
                    objA4 = new p308oi.l() { // from class: b0.m0
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            ((L) obj).d(S.f67556c, new p311p0.Q(F0.Cursor, jFloatToRawIntBits, P.Middle, true));
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA4);
                }
                C3004g.a(rVar, v.b(iVarB, false, (p308oi.l) objA4), 0L, c6994qI, 0, 4);
            }
            c6994qI.Y(false);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C3026n0(i10, 0, p0Var);
        }
    }

    public static final void e(U0 u9) {
        X x10 = u9.f34394e;
        if (x10 != null) {
            u9.f34410v.invoke(E1.L.a(u9.f34393d.f3135a, null, 0L, 3));
            N n10 = x10.f3102a;
            AtomicReference<X> atomicReference = n10.f3076b;
            while (!atomicReference.compareAndSet(x10, null)) {
                if (atomicReference.get() != x10) {
                }
            }
            n10.f3075a.c();
        }
        u9.f34394e = null;
    }

    public static final void f(U0 u9, E1.L l, B b10) {
        M0.g gVarA = M0.g.a.a();
        p308oi.l<Object, Unit> lVarE = gVarA != null ? gVarA.e() : null;
        M0.g gVarB = M0.g.a.b(gVarA);
        try {
            O1 o1D = u9.d();
            if (o1D == null) {
                return;
            }
            X x10 = u9.f34394e;
            if (x10 == null) {
                return;
            }
            A aC = u9.c();
            if (aC == null) {
                return;
            }
            C3044t1.a(l, u9.f34390a, o1D.f34333a, aC, x10, u9.b(), b10);
            Unit unit = Unit.f62964a;
        } finally {
            M0.g.a.d(gVarA, gVarB, lVarE);
        }
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [E1.X, T, java.lang.Object] */
    public static final void g(N n10, U0 u9, E1.L l, C1058q c1058q, B b10) {
        F f10 = new F();
        C3038r1 c3038r1 = new C3038r1(u9.f34393d, u9.f34410v, f10);
        E1.E e10 = n10.f3075a;
        e10.g(l, c1058q, c3038r1, u9.w);
        ?? x10 = new X(n10, e10);
        n10.f3076b.set((X) x10);
        f10.f62969a = x10;
        u9.f34394e = x10;
        f(u9, l, b10);
    }
}
