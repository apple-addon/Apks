package O;

import I.C1276z;
import Nj.C1699g;
import X.C2689p;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.apple.android.music.playback.BR;
import java.util.Collection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p173i1.C5058o;
import p173i1.EnumC5059p;
import p291o1.C5571k;
import p291o1.C5573l;
import p447w1.C6546a;
import p447w1.C6561p;

/* JADX INFO: renamed from: O.a1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1738a1 extends T implements p133g1.f, p291o1.G0 {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public K.X0 f13931k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public InterfaceC1749f0 f13932l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final p154h1.b f13933m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final P0 f13934n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final C f13935o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final m1 f13936p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final V0 f13937q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final T0.I f13938r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final C1781w f13939s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public W0 f13940t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public d1 f13941u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public C1767o0 f13942v0;

    /* JADX INFO: renamed from: O.a1$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.gestures.ScrollableNode$onDragStopped$1", f = "Scrollable.kt", l = {BR.showcaseFootnote}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13943a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ F.d f13944b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C1738a1 f13945c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(F.d dVar, C1738a1 c1738a1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f13944b = dVar;
            this.f13945c = c1738a1;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f13944b, this.f13945c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f13943a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                F.d dVar = this.f13944b;
                float f10 = dVar.f13744b ? -1.0f : 1.0f;
                m1 m1Var = this.f13945c.f13936p0;
                long jF = O1.s.f(dVar.f13743a, f10);
                this.f13943a = 1;
                if (m1Var.b(jF, false, this) == aVar) {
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

    /* JADX INFO: renamed from: O.a1$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.gestures.ScrollableNode$onKeyEvent$1", f = "Scrollable.kt", l = {532}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13946a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f13948c;

        /* JADX INFO: renamed from: O.a1$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.gestures.ScrollableNode$onKeyEvent$1$1", f = "Scrollable.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class a extends p150gi.i implements p308oi.p<B0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f13949a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ long f13950b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j10, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f13950b = j10;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f13950b, continuation);
                aVar.f13949a = obj;
                return aVar;
            }

            @Override // p308oi.p
            public final Object invoke(B0 b10, Continuation<? super Unit> continuation) {
                return ((a) create(b10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                ((B0) this.f13949a).a(this.f13950b);
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j10, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f13948c = j10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C1738a1.this.new b(this.f13948c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f13946a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                m1 m1Var = C1738a1.this.f13936p0;
                K.O0 o10 = K.O0.UserInput;
                a aVar2 = new a(this.f13948c, null);
                this.f13946a = 1;
                if (m1Var.f(o10, aVar2, this) == aVar) {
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

    public C1738a1(K.X0 x10, InterfaceC1749f0 interfaceC1749f0, D0 d10, e1 e1Var, Q.k kVar, C2689p c2689p, boolean z10, boolean z11) {
        super(R0.f13846a, z10, kVar, d10);
        this.f13931k0 = x10;
        this.f13932l0 = interfaceC1749f0;
        p154h1.b bVar = new p154h1.b();
        this.f13933m0 = bVar;
        P0 p8 = new P0(z10);
        r2(p8);
        this.f13934n0 = p8;
        C c10 = new C(new C1276z(new H.d1(R0.f13849d)));
        this.f13935o0 = c10;
        K.X0 x11 = this.f13931k0;
        InterfaceC1749f0 interfaceC1749f1 = this.f13932l0;
        m1 m1Var = new m1(e1Var, x11, interfaceC1749f1 == null ? c10 : interfaceC1749f1, d10, z11, bVar, this, new F7.l(this, 1));
        this.f13936p0 = m1Var;
        V0 v9 = new V0(m1Var, z10);
        this.f13937q0 = v9;
        T0.J j10 = new T0.J(2, null, 10);
        r2(j10);
        this.f13938r0 = j10;
        C1781w c1781w = new C1781w(d10, m1Var, z11, c2689p, new F7.m(this, 1));
        r2(c1781w);
        this.f13939s0 = c1781w;
        r2(new p154h1.g(v9, bVar));
        Y.i iVar = new Y.i();
        iVar.f26528L = c1781w;
        r2(iVar);
    }

    @Override // O.T
    public final void E2(F.d dVar) {
        C1699g.c(this.f13933m0.c(), null, null, new a(dVar, this, null), 3);
    }

    @Override // p291o1.G0
    public final void I0(p447w1.L l) {
        if (this.f13857U && (this.f13940t0 == null || this.f13941u0 == null)) {
            this.f13940t0 = new W0(this);
            this.f13941u0 = new d1(this, null);
        }
        W0 w10 = this.f13940t0;
        if (w10 != null) {
            p445vi.l<Object>[] lVarArr = p447w1.H.f80111a;
            l.d(C6561p.f80156d, new C6546a(null, w10));
        }
        d1 d1Var = this.f13941u0;
        if (d1Var != null) {
            p445vi.l<Object>[] lVarArr2 = p447w1.H.f80111a;
            l.d(C6561p.f80157e, d1Var);
        }
    }

    @Override // O.T
    public final boolean J2() {
        m1 m1Var = this.f13936p0;
        if (m1Var.f14090a.b()) {
            return true;
        }
        K.X0 x10 = m1Var.f14091b;
        return x10 != null ? x10.i() : false;
    }

    public final void M2(K.X0 x10, InterfaceC1749f0 interfaceC1749f0, D0 d10, e1 e1Var, Q.k kVar, C2689p c2689p, boolean z10, boolean z11) {
        boolean z12;
        boolean z13 = true;
        boolean z14 = false;
        if (this.f13857U != z10) {
            this.f13937q0.f13902b = z10;
            this.f13934n0.f13833M = z10;
            z12 = true;
        } else {
            z12 = false;
        }
        InterfaceC1749f0 interfaceC1749f1 = interfaceC1749f0 == null ? this.f13935o0 : interfaceC1749f0;
        m1 m1Var = this.f13936p0;
        if (!kotlin.jvm.internal.l.c(m1Var.f14090a, e1Var)) {
            m1Var.f14090a = e1Var;
            z14 = true;
        }
        m1Var.f14091b = x10;
        if (m1Var.f14093d != d10) {
            m1Var.f14093d = d10;
            z14 = true;
        }
        if (m1Var.f14094e != z11) {
            m1Var.f14094e = z11;
        } else {
            z13 = z14;
        }
        m1Var.f14092c = interfaceC1749f1;
        m1Var.f14095f = this.f13933m0;
        C1781w c1781w = this.f13939s0;
        c1781w.f14276L = d10;
        c1781w.f14278Q = z11;
        c1781w.f14279T = c2689p;
        this.f13931k0 = x10;
        this.f13932l0 = interfaceC1749f0;
        Cc.a aVar = R0.f13846a;
        D0 d11 = m1Var.f14093d;
        D0 d12 = D0.Vertical;
        if (d11 != d12) {
            d12 = D0.Horizontal;
        }
        L2(aVar, z10, kVar, d12, z13);
        if (z12) {
            this.f13940t0 = null;
            this.f13941u0 = null;
            C5571k.g(this).Q();
        }
    }

    @Override // p133g1.f
    public final boolean O0(KeyEvent keyEvent) {
        return false;
    }

    @Override // p133g1.f
    public final boolean g1(KeyEvent keyEvent) {
        long jFloatToRawIntBits;
        long j10;
        if (!this.f13857U || ((!p133g1.a.a(p133g1.c.i(keyEvent), p133g1.a.f58458D) && !p133g1.a.a(E1.M.b(keyEvent.getKeyCode()), p133g1.a.f58457C)) || p133g1.c.j(keyEvent) != 2 || keyEvent.isCtrlPressed())) {
            return false;
        }
        boolean z10 = this.f13936p0.f14093d == D0.Vertical;
        C1781w c1781w = this.f13939s0;
        if (z10) {
            int i10 = (int) (c1781w.f14283X & 4294967295L);
            float f10 = p133g1.a.a(E1.M.b(keyEvent.getKeyCode()), p133g1.a.f58457C) ? i10 : -i10;
            long jFloatToRawIntBits2 = Float.floatToRawIntBits(0.0f);
            jFloatToRawIntBits = Float.floatToRawIntBits(f10);
            j10 = jFloatToRawIntBits2 << 32;
        } else {
            int i11 = (int) (c1781w.f14283X >> 32);
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(p133g1.a.a(E1.M.b(keyEvent.getKeyCode()), p133g1.a.f58457C) ? i11 : -i11);
            jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
            j10 = jFloatToRawIntBits3 << 32;
        }
        C1699g.c(f2(), null, null, new b(j10 | (jFloatToRawIntBits & 4294967295L), null), 3);
        return true;
    }

    @Override // O0.i.c
    public final boolean g2() {
        return false;
    }

    @Override // O0.i.c
    public final void j2() {
        if (this.f14366H) {
            O1.c cVar = C5571k.g(this).f66481b0;
            C c10 = this.f13935o0;
            c10.getClass();
            c10.f13712a = new C1276z(new H.d1(cVar));
        }
        C1767o0 c1767o0 = this.f13942v0;
        if (c1767o0 != null) {
            c1767o0.f14148d = C5571k.g(this).f66481b0;
        }
    }

    @Override // p291o1.InterfaceC5569j, p291o1.D0
    public final void p() {
        m1();
        if (this.f14366H) {
            O1.c cVar = C5571k.g(this).f66481b0;
            C c10 = this.f13935o0;
            c10.getClass();
            c10.f13712a = new C1276z(new H.d1(cVar));
        }
        C1767o0 c1767o0 = this.f13942v0;
        if (c1767o0 != null) {
            c1767o0.f14148d = C5571k.g(this).f66481b0;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, java.util.List] */
    @Override // O.T, p291o1.D0
    public final void p0(C5058o c5058o, EnumC5059p enumC5059p, long j10) {
        ?? r10 = c5058o.f59518a;
        int size = ((Collection) r10).size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f13856T.invoke(new p173i1.I(((p173i1.x) r10.get(i10)).f59539i)).booleanValue()) {
                super.p0(c5058o, enumC5059p, j10);
                break;
            }
        }
        if (this.f13857U) {
            if (enumC5059p == EnumC5059p.Initial && c5058o.f59523f == 6) {
                if (this.f13942v0 == null) {
                    this.f13942v0 = new C1767o0(this.f13936p0, new C1770q(ViewConfiguration.get(C5573l.a(this).getContext())), new Z0(2, this, C1738a1.class, "onWheelScrollStopped", "onWheelScrollStopped-TH1AsA0(J)V", 4), C5571k.g(this).f66481b0);
                }
                C1767o0 c1767o0 = this.f13942v0;
                if (c1767o0 != null) {
                    Nj.G gF2 = f2();
                    if (c1767o0.f14151g == null) {
                        c1767o0.f14151g = C1699g.c(gF2, null, null, new C1782w0(c1767o0, null), 3);
                    }
                }
            }
            C1767o0 c1767o1 = this.f13942v0;
            if (c1767o1 == null || c5058o.f59523f != 6) {
                return;
            }
            ?? r11 = c5058o.f59518a;
            int size2 = ((Collection) r11).size();
            for (int i11 = 0; i11 < size2; i11++) {
                if (((p173i1.x) r11.get(i11)).b()) {
                    return;
                }
            }
            if (enumC5059p == EnumC5059p.Initial && c1767o1.f14150f) {
                c1767o1.d(c5058o, j10);
                int size3 = ((Collection) r11).size();
                for (int i12 = 0; i12 < size3; i12++) {
                    ((p173i1.x) r11.get(i12)).a();
                }
            }
            if (enumC5059p == EnumC5059p.Main && !c1767o1.f14150f && c1767o1.d(c5058o, j10)) {
                int size4 = ((Collection) r11).size();
                for (int i13 = 0; i13 < size4; i13++) {
                    ((p173i1.x) r11.get(i13)).a();
                }
            }
        }
    }

    @Override // O.T
    public final Object y2(T.b.a aVar, T.b bVar) {
        K.O0 o10 = K.O0.UserInput;
        m1 m1Var = this.f13936p0;
        Object objF = m1Var.f(o10, new Y0(aVar, m1Var, null), bVar);
        return objF == p129fi.a.COROUTINE_SUSPENDED ? objF : Unit.f62964a;
    }

    @Override // O.T
    public final void D2(long j10) {
    }
}
