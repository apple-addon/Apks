package p920w0;

import ai.C8541r;
import com.apple.android.music.collection.mediaapi.fragment.C11003m0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150H.C1788a0;
import p170I.C2098c;
import p170I.C2118i1;
import p170I.C2128m;
import p170I.C2134o;
import p170I.C2143r;
import p170I.InterfaceC2125l;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p295O1.C4292f;
import p335Q.InterfaceC4709k;
import p355Qj.C4881o0;
import p378S0.C5654d;
import p378S0.C5656f;
import p378S0.InterfaceC5653c;
import p438V0.C7017y;
import p438V0.InterfaceC6991f0;
import p786o1.AbstractC21012m;
import p786o1.C21004i;
import p786o1.InterfaceC21002h;
import p803oi.InterfaceC21237p;
import p807p0.C21296A0;
import p807p0.C21298B0;
import p963y0.EnumC25222A;

/* JADX INFO: renamed from: w0.T1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23998T1 extends AbstractC21012m implements InterfaceC21002h {

    /* JADX INFO: renamed from: Q */
    public boolean f80369Q;

    /* JADX INFO: renamed from: T */
    public boolean f80370T;

    /* JADX INFO: renamed from: U */
    public InterfaceC4709k f80371U;

    /* JADX INFO: renamed from: V */
    public float f80372V;

    /* JADX INFO: renamed from: W */
    public float f80373W;

    /* JADX INFO: renamed from: X */
    public boolean f80374X;

    /* JADX INFO: renamed from: Y */
    public C4059J0 f80375Y;

    /* JADX INFO: renamed from: Z */
    public C24206u5 f80376Z;

    /* JADX INFO: renamed from: a0 */
    public C2098c<C7017y, C2143r> f80377a0;

    /* JADX INFO: renamed from: b0 */
    public InterfaceC6991f0 f80378b0;

    /* JADX INFO: renamed from: c0 */
    public final C2098c<C4292f, C2134o> f80379c0;

    /* JADX INFO: renamed from: d0 */
    public final InterfaceC5653c f80380d0;

    /* JADX INFO: renamed from: w0.T1$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.material3.IndicatorLineNode$invalidateIndicator$1", m24904f = "TextField.kt", m24905l = {1599}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f80381a;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C23998T1.this.new a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f80381a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C23998T1 c23998t1 = C23998T1.this;
                C2098c<C7017y, C2143r> c2098c = c23998t1.f80377a0;
                if (c2098c != null) {
                    C24206u5 c24206u5M30266f = c23998t1.f80376Z;
                    if (c24206u5M30266f == null) {
                        C23877B5 c23877b5 = C23877B5.f79771a;
                        c24206u5M30266f = C23877B5.m30266f((C24158o0) C21004i.m27763a(c23998t1, C24173q0.f81449a), (C21296A0) C21004i.m27763a(c23998t1, C21298B0.f69175a));
                    }
                    C7017y c7017y = new C7017y(c24206u5M30266f.m30437c(c23998t1.f80369Q, c23998t1.f80370T, c23998t1.f80374X));
                    InterfaceC2125l interfaceC2125lM30345a = c23998t1.f80369Q ? C24006U2.m30345a((InterfaceC23999T2) C21004i.m27763a(c23998t1, C24040Z1.f80620a), EnumC25222A.FastEffects) : C2128m.m3507d();
                    this.f80381a = 1;
                    obj = C2098c.m3480c(c2098c, c7017y, interfaceC2125lM30345a, null, this, 12);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                }
                return Unit.f64582a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: w0.T1$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.material3.IndicatorLineNode$invalidateIndicator$2", m24904f = "TextField.kt", m24905l = {1611}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f80383a;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C23998T1.this.new b(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f80383a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C23998T1 c23998t1 = C23998T1.this;
                C2098c<C4292f, C2134o> c2098c = c23998t1.f80379c0;
                C4292f c4292f = new C4292f((c23998t1.f80374X && c23998t1.f80369Q) ? c23998t1.f80372V : c23998t1.f80373W);
                InterfaceC2125l interfaceC2125lM30345a = c23998t1.f80369Q ? C24006U2.m30345a((InterfaceC23999T2) C21004i.m27763a(c23998t1, C24040Z1.f80620a), EnumC25222A.FastSpatial) : C2128m.m3507d();
                this.f80383a = 1;
                if (C2098c.m3480c(c2098c, c4292f, interfaceC2125lM30345a, null, this, 12) == enumC18475a) {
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

    /* JADX INFO: renamed from: w0.T1$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.material3.IndicatorLineNode$onAttach$1", m24904f = "TextField.kt", m24905l = {1569}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f80385a;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C23998T1.this.new c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f80385a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f80385a = 1;
                if (C23998T1.m30328u2(C23998T1.this, this) == enumC18475a) {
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

    public C23998T1(boolean z10, boolean z11, InterfaceC4709k interfaceC4709k, C24206u5 c24206u5, InterfaceC6991f0 interfaceC6991f0, float f10, float f11) {
        this.f80369Q = z10;
        this.f80370T = z11;
        this.f80371U = interfaceC4709k;
        this.f80372V = f10;
        this.f80373W = f11;
        this.f80376Z = c24206u5;
        this.f80378b0 = interfaceC6991f0;
        this.f80379c0 = new C2098c<>(new C4292f((this.f80374X && z10) ? f10 : f11), C2118i1.f6835c, null, 12);
        C5654d c5654d = new C5654d(new C5656f(), new C11003m0(this, 9));
        m27774r2(c5654d);
        this.f80380d0 = c5654d;
    }

    /* JADX INFO: renamed from: u2 */
    public static final Object m30328u2(C23998T1 c23998t1, AbstractC18781i abstractC18781i) throws Throwable {
        c23998t1.f80374X = false;
        ArrayList arrayList = new ArrayList();
        C4881o0 c4881o0Mo6987c = c23998t1.f80371U.mo6987c();
        C24005U1 c24005u1 = new C24005U1(arrayList, c23998t1);
        c4881o0Mo6987c.getClass();
        EnumC18475a enumC18475aM7109l = C4881o0.m7109l(c4881o0Mo6987c, c24005u1, abstractC18781i);
        return enumC18475aM7109l == EnumC18475a.COROUTINE_SUSPENDED ? enumC18475aM7109l : Unit.f64582a;
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: g2 */
    public final boolean mo4788g2() {
        return false;
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: j2 */
    public final void mo2987j2() {
        this.f80375Y = C4101g.m6221c(m6437f2(), null, null, new c(null), 3);
        if (this.f80377a0 == null) {
            C24206u5 c24206u5M30266f = this.f80376Z;
            if (c24206u5M30266f == null) {
                C23877B5 c23877b5 = C23877B5.f79771a;
                c24206u5M30266f = C23877B5.m30266f((C24158o0) C21004i.m27763a(this, C24173q0.f81449a), (C21296A0) C21004i.m27763a(this, C21298B0.f69175a));
            }
            long jM30437c = c24206u5M30266f.m30437c(this.f80369Q, this.f80370T, this.f80374X);
            this.f80377a0 = new C2098c<>(new C7017y(jM30437c), C1788a0.f5779a.invoke(C7017y.m9473f(jM30437c)), null, 12);
        }
    }

    /* JADX INFO: renamed from: v2 */
    public final void m30329v2() {
        C4101g.m6221c(m6437f2(), null, null, new a(null), 3);
        C4101g.m6221c(m6437f2(), null, null, new b(null), 3);
    }
}
