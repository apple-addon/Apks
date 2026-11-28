package p212K;

import android.view.View;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p048C4.C0558f;
import p116F7.C1327j;
import p292Nj.C4101g;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p295O1.C4294h;
import p295O1.C4298l;
import p295O1.C4299m;
import p295O1.InterfaceC4289c;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p419U0.C6543c;
import p786o1.AbstractC20995d0;
import p786o1.C20962H;
import p786o1.C21008k;
import p786o1.C21010l;
import p786o1.C21011l0;
import p786o1.InterfaceC20961G0;
import p786o1.InterfaceC21009k0;
import p786o1.InterfaceC21022r;
import p786o1.InterfaceC21026t;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p921w1.InterfaceC24253L;
import p984z0.C25512C0;
import p984z0.C25538M;
import p984z0.C25629v0;

/* JADX INFO: renamed from: K.M0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2966M0 extends InterfaceC4280i.c implements InterfaceC21026t, InterfaceC21022r, InterfaceC20961G0, InterfaceC21009k0 {

    /* JADX INFO: renamed from: L */
    public InterfaceC21233l<? super InterfaceC4289c, C6543c> f9598L;

    /* JADX INFO: renamed from: M */
    public InterfaceC21233l<? super C4294h, Unit> f9599M;

    /* JADX INFO: renamed from: Q */
    public float f9600Q;

    /* JADX INFO: renamed from: T */
    public boolean f9601T;

    /* JADX INFO: renamed from: U */
    public long f9602U;

    /* JADX INFO: renamed from: V */
    public float f9603V;

    /* JADX INFO: renamed from: W */
    public float f9604W;

    /* JADX INFO: renamed from: X */
    public boolean f9605X;

    /* JADX INFO: renamed from: Y */
    public InterfaceC3000c1 f9606Y;

    /* JADX INFO: renamed from: Z */
    public View f9607Z;

    /* JADX INFO: renamed from: a0 */
    public InterfaceC4289c f9608a0;

    /* JADX INFO: renamed from: b0 */
    public InterfaceC2997b1 f9609b0;

    /* JADX INFO: renamed from: c0 */
    public final C25512C0 f9610c0;

    /* JADX INFO: renamed from: d0 */
    public C25538M f9611d0;

    /* JADX INFO: renamed from: e0 */
    public long f9612e0;

    /* JADX INFO: renamed from: f0 */
    public C4298l f9613f0;

    /* JADX INFO: renamed from: g0 */
    public C4677c f9614g0;

    /* JADX INFO: renamed from: K.M0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.MagnifierNode$onAttach$1", m24904f = "Magnifier.android.kt", m24905l = {382, 386}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f9615a;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2966M0.this.new a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0021  */
        /* JADX WARN: Code duplicated, block: B:13:0x0025  */
        /* JADX WARN: Code duplicated, block: B:16:0x002e  */
        /* JADX WARN: Code duplicated, block: B:18:0x0032  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0030 -> B:11:0x0021). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x003e -> B:21:0x0041). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // gi.AbstractC18773a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
                int r1 = r5.f9615a
                r2 = 2
                r3 = 1
                K.M0 r4 = p212K.C2966M0.this
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                ai.C8541r.m11034b(r6)
                goto L41
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                ai.C8541r.m11034b(r6)
                goto L2e
            L1e:
                ai.C8541r.m11034b(r6)
            L21:
                Pj.c r6 = r4.f9614g0
                if (r6 == 0) goto L2e
                r5.f9615a = r3
                java.lang.Object r6 = r6.mo6939F(r5)
                if (r6 != r0) goto L2e
                goto L40
            L2e:
                K.b1 r6 = r4.f9609b0
                if (r6 == 0) goto L21
                Cc.a r6 = new Cc.a
                r1 = 1
                r6.<init>(r1)
                r5.f9615a = r2
                java.lang.Object r6 = p984z0.C25602m0.m31794b(r6, r5)
                if (r6 != r0) goto L41
            L40:
                return r0
            L41:
                K.b1 r6 = r4.f9609b0
                if (r6 == 0) goto L21
                r6.mo4821c()
                goto L21
            */
            throw new UnsupportedOperationException("Method not decompiled: p212K.C2966M0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public C2966M0() {
        throw null;
    }

    public C2966M0(InterfaceC21233l interfaceC21233l, InterfaceC21233l interfaceC21233l2, float f10, boolean z10, long j10, float f11, float f12, boolean z11, InterfaceC3000c1 interfaceC3000c1) {
        this.f9598L = interfaceC21233l;
        this.f9599M = interfaceC21233l2;
        this.f9600Q = f10;
        this.f9601T = z10;
        this.f9602U = j10;
        this.f9603V = f11;
        this.f9604W = f12;
        this.f9605X = z11;
        this.f9606Y = interfaceC3000c1;
        this.f9610c0 = new C25512C0(null, C25629v0.f88111a);
        this.f9612e0 = 9205357640488583168L;
    }

    @Override // p786o1.InterfaceC20961G0
    /* JADX INFO: renamed from: I0 */
    public final void mo4787I0(InterfaceC24253L interfaceC24253L) {
        interfaceC24253L.mo11527d(C2968N0.f9621a, new C2964L0(this, 0));
    }

    @Override // p786o1.InterfaceC21022r
    /* JADX INFO: renamed from: i */
    public final void mo4790i(C20962H c20962h) {
        c20962h.mo10035Z1();
        C4677c c4677c = this.f9614g0;
        if (c4677c != null) {
            c4677c.mo6950e(Unit.f64582a);
        }
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: j2 */
    public final void mo2987j2() {
        mo4796u0();
        this.f9614g0 = C4685k.m6971a(0, 7, null);
        C4101g.m6221c(m6437f2(), null, EnumC4056I.UNDISPATCHED, new a(null), 1);
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: k2 */
    public final void mo4791k2() {
        InterfaceC2997b1 interfaceC2997b1 = this.f9609b0;
        if (interfaceC2997b1 != null) {
            interfaceC2997b1.dismiss();
        }
        this.f9609b0 = null;
    }

    @Override // p786o1.InterfaceC21026t
    /* JADX INFO: renamed from: m */
    public final void mo4792m(AbstractC20995d0 abstractC20995d0) {
        this.f9610c0.setValue(abstractC20995d0);
    }

    /* JADX INFO: renamed from: r2 */
    public final long m4793r2() {
        if (this.f9611d0 == null) {
            this.f9611d0 = C0558f.m1091f(new C1327j(this, 1));
        }
        C25538M c25538m = this.f9611d0;
        if (c25538m != null) {
            return ((C6543c) c25538m.getValue()).f22019a;
        }
        return 9205357640488583168L;
    }

    /* JADX INFO: renamed from: s2 */
    public final void m4794s2() {
        InterfaceC2997b1 interfaceC2997b1 = this.f9609b0;
        if (interfaceC2997b1 != null) {
            interfaceC2997b1.dismiss();
        }
        View viewM27772a = this.f9607Z;
        if (viewM27772a == null) {
            viewM27772a = C21010l.m27772a(this);
        }
        View view = viewM27772a;
        this.f9607Z = view;
        InterfaceC4289c interfaceC4289c = this.f9608a0;
        if (interfaceC4289c == null) {
            interfaceC4289c = C21008k.m27770g(this).f68150b0;
        }
        InterfaceC4289c interfaceC4289c2 = interfaceC4289c;
        this.f9608a0 = interfaceC4289c2;
        this.f9609b0 = this.f9606Y.mo4836a(view, this.f9601T, this.f9602U, this.f9603V, this.f9604W, this.f9605X, interfaceC4289c2, this.f9600Q);
        m4797u2();
    }

    /* JADX INFO: renamed from: t2 */
    public final void m4795t2() {
        InterfaceC4289c interfaceC4289c = this.f9608a0;
        if (interfaceC4289c == null) {
            interfaceC4289c = C21008k.m27770g(this).f68150b0;
            this.f9608a0 = interfaceC4289c;
        }
        long j10 = this.f9598L.invoke(interfaceC4289c).f22019a;
        if ((j10 & 9223372034707292159L) == 9205357640488583168L || (9223372034707292159L & m4793r2()) == 9205357640488583168L) {
            this.f9612e0 = 9205357640488583168L;
            InterfaceC2997b1 interfaceC2997b1 = this.f9609b0;
            if (interfaceC2997b1 != null) {
                interfaceC2997b1.dismiss();
                return;
            }
            return;
        }
        this.f9612e0 = C6543c.m8816f(m4793r2(), j10);
        if (this.f9609b0 == null) {
            m4794s2();
        }
        InterfaceC2997b1 interfaceC2997b2 = this.f9609b0;
        if (interfaceC2997b2 != null) {
            interfaceC2997b2.mo4820b(this.f9612e0, 9205357640488583168L, this.f9600Q);
        }
        m4797u2();
    }

    @Override // p786o1.InterfaceC21009k0
    /* JADX INFO: renamed from: u0 */
    public final void mo4796u0() {
        C21011l0.m27773a(this, new C2962K0(this, 0));
    }

    /* JADX INFO: renamed from: u2 */
    public final void m4797u2() {
        InterfaceC4289c interfaceC4289c;
        InterfaceC2997b1 interfaceC2997b1 = this.f9609b0;
        if (interfaceC2997b1 == null || (interfaceC4289c = this.f9608a0) == null || C4298l.m6490a(interfaceC2997b1.mo4819a(), this.f9613f0)) {
            return;
        }
        InterfaceC21233l<? super C4294h, Unit> interfaceC21233l = this.f9599M;
        if (interfaceC21233l != null) {
            interfaceC21233l.invoke(new C4294h(interfaceC4289c.mo6314C(C4299m.m6495c(interfaceC2997b1.mo4819a()))));
        }
        this.f9613f0 = new C4298l(interfaceC2997b1.mo4819a());
    }
}
