package p378S0;

import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p195J3.C2497f;
import p294O0.InterfaceC4280i;
import p295O1.C4299m;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p438V0.InterfaceC6963I;
import p753lh.C20394f;
import p786o1.C20962H;
import p786o1.C21008k;
import p786o1.C21011l0;
import p786o1.C21024s;
import p786o1.InterfaceC21009k0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: S0.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5654d extends InterfaceC4280i.c implements InterfaceC5653c, InterfaceC21009k0, InterfaceC5652b {

    /* JADX INFO: renamed from: L */
    public final C5656f f19156L;

    /* JADX INFO: renamed from: M */
    public boolean f19157M;

    /* JADX INFO: renamed from: Q */
    public C5670t f19158Q;

    /* JADX INFO: renamed from: T */
    public InterfaceC21233l<? super C5656f, C20394f> f19159T;

    /* JADX INFO: renamed from: S0.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<InterfaceC6963I> {
        public a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC6963I invoke() {
            C5654d c5654d = C5654d.this;
            C5670t c5670t = c5654d.f19158Q;
            if (c5670t == null) {
                c5670t = new C5670t();
                c5654d.f19158Q = c5670t;
            }
            if (c5670t.f19196b == null) {
                InterfaceC6963I graphicsContext = C21008k.m27771h(c5654d).getGraphicsContext();
                c5670t.m8267d();
                c5670t.f19196b = graphicsContext;
            }
            return c5670t;
        }
    }

    public C5654d(C5656f c5656f, InterfaceC21233l<? super C5656f, C20394f> interfaceC21233l) {
        this.f19156L = c5656f;
        this.f19159T = interfaceC21233l;
        c5656f.f19163a = this;
        c5656f.f19166d = new a();
    }

    @Override // p378S0.InterfaceC5653c
    /* JADX INFO: renamed from: W0 */
    public final void mo8251W0() {
        C5670t c5670t = this.f19158Q;
        if (c5670t != null) {
            c5670t.m8267d();
        }
        this.f19157M = false;
        this.f19156L.f19164b = null;
        C21024s.m27795a(this);
    }

    @Override // p786o1.InterfaceC21006j
    /* JADX INFO: renamed from: Z */
    public final void mo4873Z() {
        mo8251W0();
    }

    @Override // p378S0.InterfaceC5652b
    /* JADX INFO: renamed from: c */
    public final long mo8250c() {
        return C4299m.m6495c(C21008k.m27768e(this, 4).f66672c);
    }

    @Override // p378S0.InterfaceC5652b
    public final InterfaceC4289c getDensity() {
        return C21008k.m27770g(this).f68150b0;
    }

    @Override // p378S0.InterfaceC5652b
    public final EnumC4300n getLayoutDirection() {
        return C21008k.m27770g(this).f68152c0;
    }

    @Override // p786o1.InterfaceC21022r
    /* JADX INFO: renamed from: i */
    public final void mo4790i(C20962H c20962h) {
        boolean z10 = this.f19157M;
        C5656f c5656f = this.f19156L;
        if (!z10) {
            c5656f.f19164b = null;
            c5656f.f19165c = c20962h;
            C21011l0.m27773a(this, new C5655e(this, c5656f));
            if (c5656f.f19164b == null) {
                throw C2497f.m3983a("DrawResult not defined, did you forget to call onDraw?");
            }
            this.f19157M = true;
        }
        C20394f c20394f = c5656f.f19164b;
        C19981l.m26522d(c20394f);
        ((InterfaceC21233l) c20394f.f66154a).invoke(c20962h);
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: k2 */
    public final void mo4791k2() {
        C5670t c5670t = this.f19158Q;
        if (c5670t != null) {
            c5670t.m8267d();
        }
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: l2 */
    public final void mo3015l2() {
        mo8251W0();
    }

    @Override // p786o1.InterfaceC21022r
    /* JADX INFO: renamed from: o1 */
    public final void mo8252o1() {
        mo8251W0();
    }

    @Override // p786o1.InterfaceC21006j, p786o1.InterfaceC20955D0
    /* JADX INFO: renamed from: p */
    public final void mo6368p() {
        mo8251W0();
    }

    @Override // p786o1.InterfaceC21009k0
    /* JADX INFO: renamed from: u0 */
    public final void mo4796u0() {
        mo8251W0();
    }
}
