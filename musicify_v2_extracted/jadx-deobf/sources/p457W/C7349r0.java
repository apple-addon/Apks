package p457W;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0095a;
import p116F7.C1335r;
import p116F7.C1339v;
import p292Nj.InterfaceC4052G;
import p293O.EnumC4150D0;
import p294O0.InterfaceC4280i;
import p298O4.C4344A;
import p298O4.C4345B;
import p786o1.InterfaceC20961G0;
import p803oi.InterfaceC21237p;
import p921w1.C24245D;
import p921w1.C24248G;
import p921w1.C24249H;
import p921w1.C24252K;
import p921w1.C24260a;
import p921w1.C24263d;
import p921w1.C24273n;
import p921w1.C24275p;
import p921w1.InterfaceC24253L;
import vi.InterfaceC23823l;
import vi.InterfaceC23824m;

/* JADX INFO: renamed from: W.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7349r0 extends InterfaceC4280i.c implements InterfaceC20961G0 {

    /* JADX INFO: renamed from: L */
    public InterfaceC23824m f24889L;

    /* JADX INFO: renamed from: M */
    public InterfaceC7343o0 f24890M;

    /* JADX INFO: renamed from: Q */
    public EnumC4150D0 f24891Q;

    /* JADX INFO: renamed from: T */
    public boolean f24892T;

    /* JADX INFO: renamed from: U */
    public C24273n f24893U;

    /* JADX INFO: renamed from: V */
    public final C1335r f24894V = new C1335r(this, 3);

    /* JADX INFO: renamed from: W */
    public C0095a f24895W;

    /* JADX INFO: renamed from: W.r0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode$updateCachedSemanticsValues$3$2", m24904f = "LazyLayoutSemantics.kt", m24905l = {C13449BR.isDarkBackground}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f24896a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f24898c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f24898c = i10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C7349r0.this.new a(this.f24898c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f24896a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC7343o0 interfaceC7343o0 = C7349r0.this.f24890M;
                this.f24896a = 1;
                if (interfaceC7343o0.mo8777d(this.f24898c, this) == enumC18475a) {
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

    public C7349r0(InterfaceC23824m interfaceC23824m, InterfaceC7343o0 interfaceC7343o0, EnumC4150D0 enumC4150D0, boolean z10) {
        this.f24889L = interfaceC23824m;
        this.f24890M = interfaceC7343o0;
        this.f24891Q = enumC4150D0;
        this.f24892T = z10;
        m9797r2();
    }

    @Override // p786o1.InterfaceC20961G0
    /* JADX INFO: renamed from: I0 */
    public final void mo4787I0(InterfaceC24253L interfaceC24253L) {
        C24249H.m30478r(interfaceC24253L);
        interfaceC24253L.mo11527d(C24245D.f81885M, this.f24894V);
        if (this.f24891Q == EnumC4150D0.Vertical) {
            C24273n c24273n = this.f24893U;
            if (c24273n == null) {
                C19981l.m26531m("scrollAxisRange");
                throw null;
            }
            C24252K<C24273n> c24252k = C24245D.f81910v;
            InterfaceC23823l<Object> interfaceC23823l = C24249H.f81936a[13];
            interfaceC24253L.mo11527d(c24252k, c24273n);
        } else {
            C24273n c24273n2 = this.f24893U;
            if (c24273n2 == null) {
                C19981l.m26531m("scrollAxisRange");
                throw null;
            }
            C24252K<C24273n> c24252k2 = C24245D.f81909u;
            InterfaceC23823l<Object> interfaceC23823l2 = C24249H.f81936a[12];
            interfaceC24253L.mo11527d(c24252k2, c24273n2);
        }
        C0095a c0095a = this.f24895W;
        if (c0095a != null) {
            interfaceC24253L.mo11527d(C24275p.f81983f, new C24260a(null, c0095a));
        }
        interfaceC24253L.mo11527d(C24275p.f81977C, new C24260a(null, new C24248G(new C1339v(this, 2))));
        C24263d c24263dMo8776c = this.f24890M.mo8776c();
        C24252K<C24263d> c24252k3 = C24245D.f81894f;
        InterfaceC23823l<Object> interfaceC23823l3 = C24249H.f81936a[23];
        interfaceC24253L.mo11527d(c24252k3, c24263dMo8776c);
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: g2 */
    public final boolean mo4788g2() {
        return false;
    }

    /* JADX INFO: renamed from: r2 */
    public final void m9797r2() {
        this.f24893U = new C24273n(new C4344A(this, 2), new C4345B(this, 3));
        this.f24895W = this.f24892T ? new C0095a(this, 4) : null;
    }
}
