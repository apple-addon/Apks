package p293O;

import ai.C8541r;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Collection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p056Cc.C0620a;
import p089E1.C0953M;
import p116F7.C1329l;
import p116F7.C1330m;
import p150H.C1798d1;
import p170I.C2166z;
import p212K.EnumC2970O0;
import p212K.InterfaceC2987X0;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p295O1.C4305s;
import p295O1.InterfaceC4289c;
import p335Q.InterfaceC4709k;
import p398T0.C6228J;
import p398T0.InterfaceC6227I;
import p477X.C7553p;
import p497Y.C7875i;
import p649g1.C18621a;
import p649g1.C18623c;
import p649g1.InterfaceC18626f;
import p663h1.C18862b;
import p663h1.C18867g;
import p683i1.C19047I;
import p683i1.C19072o;
import p683i1.C19081x;
import p683i1.EnumC19073p;
import p786o1.C21008k;
import p786o1.C21010l;
import p786o1.InterfaceC20961G0;
import p803oi.InterfaceC21237p;
import p921w1.C24249H;
import p921w1.C24260a;
import p921w1.C24275p;
import p921w1.InterfaceC24253L;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: O.a1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4196a1 extends AbstractC4180T implements InterfaceC18626f, InterfaceC20961G0 {

    /* JADX INFO: renamed from: k0 */
    public InterfaceC2987X0 f14107k0;

    /* JADX INFO: renamed from: l0 */
    public InterfaceC4210f0 f14108l0;

    /* JADX INFO: renamed from: m0 */
    public final C18862b f14109m0;

    /* JADX INFO: renamed from: n0 */
    public final C4174P0 f14110n0;

    /* JADX INFO: renamed from: o0 */
    public final C4147C f14111o0;

    /* JADX INFO: renamed from: p0 */
    public final C4232m1 f14112p0;

    /* JADX INFO: renamed from: q0 */
    public final C4185V0 f14113q0;

    /* JADX INFO: renamed from: r0 */
    public final InterfaceC6227I f14114r0;

    /* JADX INFO: renamed from: s0 */
    public final C4260w f14115s0;

    /* JADX INFO: renamed from: t0 */
    public C4187W0 f14116t0;

    /* JADX INFO: renamed from: u0 */
    public C4205d1 f14117u0;

    /* JADX INFO: renamed from: v0 */
    public C4237o0 f14118v0;

    /* JADX INFO: renamed from: O.a1$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.ScrollableNode$onDragStopped$1", m24904f = "Scrollable.kt", m24905l = {C13449BR.showcaseFootnote}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f14119a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC4153F.d f14120b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C4196a1 f14121c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC4153F.d dVar, C4196a1 c4196a1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f14120b = dVar;
            this.f14121c = c4196a1;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f14120b, this.f14121c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f14119a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                AbstractC4153F.d dVar = this.f14120b;
                float f10 = dVar.f13919b ? -1.0f : 1.0f;
                C4232m1 c4232m1 = this.f14121c.f14112p0;
                long jM6530f = C4305s.m6530f(dVar.f13918a, f10);
                this.f14119a = 1;
                if (c4232m1.m6387b(jM6530f, false, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: O.a1$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.ScrollableNode$onKeyEvent$1", m24904f = "Scrollable.kt", m24905l = {532}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f14122a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f14124c;

        /* JADX INFO: renamed from: O.a1$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.ScrollableNode$onKeyEvent$1$1", m24904f = "Scrollable.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4145B0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public /* synthetic */ Object f14125a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ long f14126b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j10, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f14126b = j10;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f14126b, continuation);
                aVar.f14125a = obj;
                return aVar;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4145B0 interfaceC4145B0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4145B0, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                ((InterfaceC4145B0) this.f14125a).mo6306a(this.f14126b);
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j10, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f14124c = j10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C4196a1.this.new b(this.f14124c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f14122a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4232m1 c4232m1 = C4196a1.this.f14112p0;
                EnumC2970O0 enumC2970O0 = EnumC2970O0.UserInput;
                a aVar = new a(this.f14124c, null);
                this.f14122a = 1;
                if (c4232m1.m6391f(enumC2970O0, aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    public C4196a1(InterfaceC2987X0 interfaceC2987X0, InterfaceC4210f0 interfaceC4210f0, EnumC4150D0 enumC4150D0, InterfaceC4208e1 interfaceC4208e1, InterfaceC4709k interfaceC4709k, C7553p c7553p, boolean z10, boolean z11) {
        super(C4177R0.f14022a, z10, interfaceC4709k, enumC4150D0);
        this.f14107k0 = interfaceC2987X0;
        this.f14108l0 = interfaceC4210f0;
        C18862b c18862b = new C18862b();
        this.f14109m0 = c18862b;
        C4174P0 c4174p0 = new C4174P0(z10);
        m27774r2(c4174p0);
        this.f14110n0 = c4174p0;
        C4147C c4147c = new C4147C(new C2166z(new C1798d1(C4177R0.f14025d)));
        this.f14111o0 = c4147c;
        InterfaceC2987X0 interfaceC2987X1 = this.f14107k0;
        InterfaceC4210f0 interfaceC4210f1 = this.f14108l0;
        C4232m1 c4232m1 = new C4232m1(interfaceC4208e1, interfaceC2987X1, interfaceC4210f1 == null ? c4147c : interfaceC4210f1, enumC4150D0, z11, c18862b, this, new C1329l(this, 1));
        this.f14112p0 = c4232m1;
        C4185V0 c4185v0 = new C4185V0(c4232m1, z10);
        this.f14113q0 = c4185v0;
        C6228J c6228j = new C6228J(2, null, 10);
        m27774r2(c6228j);
        this.f14114r0 = c6228j;
        C4260w c4260w = new C4260w(enumC4150D0, c4232m1, z11, c7553p, new C1330m(this, 1));
        m27774r2(c4260w);
        this.f14115s0 = c4260w;
        m27774r2(new C18867g(c4185v0, c18862b));
        C7875i c7875i = new C7875i();
        c7875i.f26882L = c4260w;
        m27774r2(c7875i);
    }

    @Override // p293O.AbstractC4180T
    /* JADX INFO: renamed from: E2 */
    public final void mo6345E2(AbstractC4153F.d dVar) {
        C4101g.m6221c(this.f14109m0.m25101c(), null, null, new a(dVar, this, null), 3);
    }

    @Override // p786o1.InterfaceC20961G0
    /* JADX INFO: renamed from: I0 */
    public final void mo4787I0(InterfaceC24253L interfaceC24253L) {
        if (this.f14033U && (this.f14116t0 == null || this.f14117u0 == null)) {
            this.f14116t0 = new C4187W0(this);
            this.f14117u0 = new C4205d1(this, null);
        }
        C4187W0 c4187w0 = this.f14116t0;
        if (c4187w0 != null) {
            InterfaceC23823l<Object>[] interfaceC23823lArr = C24249H.f81936a;
            interfaceC24253L.mo11527d(C24275p.f81981d, new C24260a(null, c4187w0));
        }
        C4205d1 c4205d1 = this.f14117u0;
        if (c4205d1 != null) {
            InterfaceC23823l<Object>[] interfaceC23823lArr2 = C24249H.f81936a;
            interfaceC24253L.mo11527d(C24275p.f81982e, c4205d1);
        }
    }

    @Override // p293O.AbstractC4180T
    /* JADX INFO: renamed from: J2 */
    public final boolean mo6350J2() {
        C4232m1 c4232m1 = this.f14112p0;
        if (c4232m1.f14268a.mo4864b()) {
            return true;
        }
        InterfaceC2987X0 interfaceC2987X0 = c4232m1.f14269b;
        return interfaceC2987X0 != null ? interfaceC2987X0.mo4812i() : false;
    }

    /* JADX INFO: renamed from: M2 */
    public final void m6367M2(InterfaceC2987X0 interfaceC2987X0, InterfaceC4210f0 interfaceC4210f0, EnumC4150D0 enumC4150D0, InterfaceC4208e1 interfaceC4208e1, InterfaceC4709k interfaceC4709k, C7553p c7553p, boolean z10, boolean z11) {
        boolean z12;
        boolean z13 = true;
        boolean z14 = false;
        if (this.f14033U != z10) {
            this.f14113q0.f14078b = z10;
            this.f14110n0.f14009M = z10;
            z12 = true;
        } else {
            z12 = false;
        }
        InterfaceC4210f0 interfaceC4210f1 = interfaceC4210f0 == null ? this.f14111o0 : interfaceC4210f0;
        C4232m1 c4232m1 = this.f14112p0;
        if (!C19981l.m26521c(c4232m1.f14268a, interfaceC4208e1)) {
            c4232m1.f14268a = interfaceC4208e1;
            z14 = true;
        }
        c4232m1.f14269b = interfaceC2987X0;
        if (c4232m1.f14271d != enumC4150D0) {
            c4232m1.f14271d = enumC4150D0;
            z14 = true;
        }
        if (c4232m1.f14272e != z11) {
            c4232m1.f14272e = z11;
        } else {
            z13 = z14;
        }
        c4232m1.f14270c = interfaceC4210f1;
        c4232m1.f14273f = this.f14109m0;
        C4260w c4260w = this.f14115s0;
        c4260w.f14457L = enumC4150D0;
        c4260w.f14459Q = z11;
        c4260w.f14460T = c7553p;
        this.f14107k0 = interfaceC2987X0;
        this.f14108l0 = interfaceC4210f0;
        C0620a c0620a = C4177R0.f14022a;
        EnumC4150D0 enumC4150D1 = c4232m1.f14271d;
        EnumC4150D0 enumC4150D2 = EnumC4150D0.Vertical;
        if (enumC4150D1 != enumC4150D2) {
            enumC4150D2 = EnumC4150D0.Horizontal;
        }
        m6352L2(c0620a, z10, interfaceC4709k, enumC4150D2, z13);
        if (z12) {
            this.f14116t0 = null;
            this.f14117u0 = null;
            C21008k.m27770g(this).m27572Q();
        }
    }

    @Override // p649g1.InterfaceC18626f
    /* JADX INFO: renamed from: O0 */
    public final boolean mo4826O0(KeyEvent keyEvent) {
        return false;
    }

    @Override // p649g1.InterfaceC18626f
    /* JADX INFO: renamed from: g1 */
    public final boolean mo4829g1(KeyEvent keyEvent) {
        long jFloatToRawIntBits;
        long j10;
        if (!this.f14033U || ((!C18621a.m24746a(C18623c.m24754i(keyEvent), C18621a.f60009D) && !C18621a.m24746a(C0953M.m1661b(keyEvent.getKeyCode()), C18621a.f60008C)) || C18623c.m24755j(keyEvent) != 2 || keyEvent.isCtrlPressed())) {
            return false;
        }
        boolean z10 = this.f14112p0.f14271d == EnumC4150D0.Vertical;
        C4260w c4260w = this.f14115s0;
        if (z10) {
            int i10 = (int) (c4260w.f14464X & 4294967295L);
            float f10 = C18621a.m24746a(C0953M.m1661b(keyEvent.getKeyCode()), C18621a.f60008C) ? i10 : -i10;
            long jFloatToRawIntBits2 = Float.floatToRawIntBits(0.0f);
            jFloatToRawIntBits = Float.floatToRawIntBits(f10);
            j10 = jFloatToRawIntBits2 << 32;
        } else {
            int i11 = (int) (c4260w.f14464X >> 32);
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(C18621a.m24746a(C0953M.m1661b(keyEvent.getKeyCode()), C18621a.f60008C) ? i11 : -i11);
            jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
            j10 = jFloatToRawIntBits3 << 32;
        }
        C4101g.m6221c(m6437f2(), null, null, new b(j10 | (jFloatToRawIntBits & 4294967295L), null), 3);
        return true;
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: g2 */
    public final boolean mo4788g2() {
        return false;
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: j2 */
    public final void mo2987j2() {
        if (this.f14548H) {
            InterfaceC4289c interfaceC4289c = C21008k.m27770g(this).f68150b0;
            C4147C c4147c = this.f14111o0;
            c4147c.getClass();
            c4147c.f13886a = new C2166z(new C1798d1(interfaceC4289c));
        }
        C4237o0 c4237o0 = this.f14118v0;
        if (c4237o0 != null) {
            c4237o0.f14327d = C21008k.m27770g(this).f68150b0;
        }
    }

    @Override // p786o1.InterfaceC21006j, p786o1.InterfaceC20955D0
    /* JADX INFO: renamed from: p */
    public final void mo6368p() {
        mo4807m1();
        if (this.f14548H) {
            InterfaceC4289c interfaceC4289c = C21008k.m27770g(this).f68150b0;
            C4147C c4147c = this.f14111o0;
            c4147c.getClass();
            c4147c.f13886a = new C2166z(new C1798d1(interfaceC4289c));
        }
        C4237o0 c4237o0 = this.f14118v0;
        if (c4237o0 != null) {
            c4237o0.f14327d = C21008k.m27770g(this).f68150b0;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, java.util.List] */
    @Override // p293O.AbstractC4180T, p786o1.InterfaceC20955D0
    /* JADX INFO: renamed from: p0 */
    public final void mo4808p0(C19072o c19072o, EnumC19073p enumC19073p, long j10) {
        ?? r10 = c19072o.f61080a;
        int size = ((Collection) r10).size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f14032T.invoke(new C19047I(((C19081x) r10.get(i10)).f61101i)).booleanValue()) {
                super.mo4808p0(c19072o, enumC19073p, j10);
                break;
            }
        }
        if (this.f14033U) {
            if (enumC19073p == EnumC19073p.Initial && c19072o.f61085f == 6) {
                if (this.f14118v0 == null) {
                    this.f14118v0 = new C4237o0(this.f14112p0, new C4242q(ViewConfiguration.get(C21010l.m27772a(this).getContext())), new C4193Z0(2, this, C4196a1.class, "onWheelScrollStopped", "onWheelScrollStopped-TH1AsA0(J)V", 4), C21008k.m27770g(this).f68150b0);
                }
                C4237o0 c4237o0 = this.f14118v0;
                if (c4237o0 != null) {
                    InterfaceC4052G interfaceC4052GM6437f2 = m6437f2();
                    if (c4237o0.f14330g == null) {
                        c4237o0.f14330g = C4101g.m6221c(interfaceC4052GM6437f2, null, null, new C4261w0(c4237o0, null), 3);
                    }
                }
            }
            C4237o0 c4237o1 = this.f14118v0;
            if (c4237o1 == null || c19072o.f61085f != 6) {
                return;
            }
            ?? r11 = c19072o.f61080a;
            int size2 = ((Collection) r11).size();
            for (int i11 = 0; i11 < size2; i11++) {
                if (((C19081x) r11.get(i11)).m25298b()) {
                    return;
                }
            }
            if (enumC19073p == EnumC19073p.Initial && c4237o1.f14329f) {
                c4237o1.m6408d(c19072o, j10);
                int size3 = ((Collection) r11).size();
                for (int i12 = 0; i12 < size3; i12++) {
                    ((C19081x) r11.get(i12)).m25297a();
                }
            }
            if (enumC19073p == EnumC19073p.Main && !c4237o1.f14329f && c4237o1.m6408d(c19072o, j10)) {
                int size4 = ((Collection) r11).size();
                for (int i13 = 0; i13 < size4; i13++) {
                    ((C19081x) r11.get(i13)).m25297a();
                }
            }
        }
    }

    @Override // p293O.AbstractC4180T
    /* JADX INFO: renamed from: y2 */
    public final Object mo6354y2(AbstractC4180T.b.a aVar, AbstractC4180T.b bVar) {
        EnumC2970O0 enumC2970O0 = EnumC2970O0.UserInput;
        C4232m1 c4232m1 = this.f14112p0;
        Object objM6391f = c4232m1.m6391f(enumC2970O0, new C4191Y0(aVar, c4232m1, null), bVar);
        return objM6391f == EnumC18475a.COROUTINE_SUSPENDED ? objM6391f : Unit.f64582a;
    }

    @Override // p293O.AbstractC4180T
    /* JADX INFO: renamed from: D2 */
    public final void mo6344D2(long j10) {
    }
}
