package p756m0;

import ai.C8541r;
import bb.C9907a;
import bb.C9908b;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p170I.C2098c;
import p170I.C2137p;
import p212K.C2966M0;
import p212K.C2968N0;
import p212K.C3006e1;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p295O1.C4298l;
import p355Qj.C4877m0;
import p355Qj.InterfaceC4866h;
import p377S.C5553Q;
import p419U0.C6543c;
import p740l0.C20082l1;
import p740l0.C20085m1;
import p786o1.AbstractC20995d0;
import p786o1.C20962H;
import p786o1.InterfaceC21002h;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p807p0.C21319X;
import p921w1.C24252K;
import p921w1.InterfaceC24253L;
import p984z0.C25512C0;

/* JADX INFO: renamed from: m0.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20440i extends AbstractC20438g implements InterfaceC21002h {

    /* JADX INFO: renamed from: Q */
    public C20085m1 f66352Q;

    /* JADX INFO: renamed from: T */
    public C20448q f66353T;

    /* JADX INFO: renamed from: U */
    public C20082l1 f66354U;

    /* JADX INFO: renamed from: V */
    public boolean f66355V;

    /* JADX INFO: renamed from: W */
    public final C25512C0 f66356W;

    /* JADX INFO: renamed from: X */
    public final C2098c<C6543c, C2137p> f66357X;

    /* JADX INFO: renamed from: Y */
    public final C2966M0 f66358Y;

    /* JADX INFO: renamed from: Z */
    public C4059J0 f66359Z;

    /* JADX INFO: renamed from: m0.i$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28$restartAnimationJob$1", m24904f = "AndroidTextFieldMagnifier.android.kt", m24905l = {144}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f66360a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f66361b;

        /* JADX INFO: renamed from: m0.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26250a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C20440i f66363a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC4052G f66364b;

            public C26250a(C20440i c20440i, InterfaceC4052G interfaceC4052G) {
                this.f66363a = c20440i;
                this.f66364b = interfaceC4052G;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                long j10 = ((C6543c) obj).f22019a;
                C20440i c20440i = this.f66363a;
                long j11 = c20440i.f66357X.m3481d().f22019a & 9223372034707292159L;
                C2098c<C6543c, C2137p> c2098c = c20440i.f66357X;
                if (j11 == 9205357640488583168L || (9223372034707292159L & j10) == 9205357640488583168L || Float.intBitsToFloat((int) (c2098c.m3481d().f22019a & 4294967295L)) == Float.intBitsToFloat((int) (j10 & 4294967295L))) {
                    Object objM3482e = c2098c.m3482e(new C6543c(j10), continuation);
                    return objM3482e == EnumC18475a.COROUTINE_SUSPENDED ? objM3482e : Unit.f64582a;
                }
                C4101g.m6221c(this.f66364b, null, null, new C20439h(c20440i, j10, null), 3);
                return Unit.f64582a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = C20440i.this.new a(continuation);
            aVar.f66361b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f66360a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f66361b;
                C20440i c20440i = C20440i.this;
                C4877m0 c4877m0M1097l = C0558f.m1097l(new C9908b(c20440i, 6));
                C26250a c26250a = new C26250a(c20440i, interfaceC4052G);
                this.f66360a = 1;
                if (c4877m0M1097l.collect(c26250a, this) == enumC18475a) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public C20440i(C20085m1 c20085m1, C20448q c20448q, C20082l1 c20082l1, boolean z10) {
        this.f66352Q = c20085m1;
        this.f66353T = c20448q;
        this.f66354U = c20082l1;
        this.f66355V = z10;
        C25512C0 c25512c0M1093h = C0558f.m1093h(new C4298l(0L));
        this.f66356W = c25512c0M1093h;
        this.f66357X = new C2098c<>(new C6543c(C20437f.m26954a(this.f66352Q, this.f66353T, this.f66354U, ((C4298l) c25512c0M1093h.getValue()).f14589a)), C21319X.f69249b, new C6543c(C21319X.f69250c), 8);
        C9907a c9907a = new C9907a(this, 4);
        C5553Q c5553q = new C5553Q(this, 5);
        C24252K<InterfaceC21222a<C6543c>> c24252k = C2968N0.f9621a;
        C2966M0 c2966m0 = new C2966M0(c9907a, c5553q, Float.NaN, true, 9205357640488583168L, Float.NaN, Float.NaN, true, C3006e1.f9769a);
        m27774r2(c2966m0);
        this.f66358Y = c2966m0;
    }

    @Override // p756m0.AbstractC20438g, p786o1.InterfaceC20961G0
    /* JADX INFO: renamed from: I0 */
    public final void mo4787I0(InterfaceC24253L interfaceC24253L) {
        this.f66358Y.mo4787I0(interfaceC24253L);
    }

    @Override // p756m0.AbstractC20438g, p786o1.InterfaceC21022r
    /* JADX INFO: renamed from: i */
    public final void mo4790i(C20962H c20962h) {
        c20962h.mo10035Z1();
        this.f66358Y.mo4790i(c20962h);
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: j2 */
    public final void mo2987j2() {
        m26957v2();
    }

    @Override // p756m0.AbstractC20438g, p757m1.InterfaceC20532m0
    /* JADX INFO: renamed from: m */
    public final void mo26955m(AbstractC20995d0 abstractC20995d0) {
        this.f66358Y.mo4792m(abstractC20995d0);
    }

    @Override // p756m0.AbstractC20438g
    /* JADX INFO: renamed from: u2 */
    public final void mo26956u2(C20085m1 c20085m1, C20448q c20448q, C20082l1 c20082l1, boolean z10) {
        C20085m1 c20085m2 = this.f66352Q;
        C20448q c20448q2 = this.f66353T;
        C20082l1 c20082l2 = this.f66354U;
        boolean z11 = this.f66355V;
        this.f66352Q = c20085m1;
        this.f66353T = c20448q;
        this.f66354U = c20082l1;
        this.f66355V = z10;
        if (C19981l.m26521c(c20085m1, c20085m2) && C19981l.m26521c(c20448q, c20448q2) && C19981l.m26521c(c20082l1, c20082l2) && z10 == z11) {
            return;
        }
        m26957v2();
    }

    /* JADX INFO: renamed from: v2 */
    public final void m26957v2() {
        C4059J0 c4059j0 = this.f66359Z;
        if (c4059j0 != null) {
            c4059j0.mo6132a(null);
        }
        this.f66359Z = null;
        C24252K<InterfaceC21222a<C6543c>> c24252k = C2968N0.f9621a;
        this.f66359Z = C4101g.m6221c(m6437f2(), null, null, new a(null), 3);
    }
}
