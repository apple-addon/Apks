package p740l0;

import p048C4.C0558f;
import p294O0.InterfaceC4280i;
import p356R.C4907d;
import p558b0.C9641U0;
import p786o1.AbstractC20995d0;
import p786o1.C21004i;
import p786o1.InterfaceC21002h;
import p786o1.InterfaceC21026t;
import p807p0.C21353p0;
import p808p1.C21471o0;
import p808p1.InterfaceC21410Q0;
import p808p1.InterfaceC21430a1;
import p984z0.C25512C0;

/* JADX INFO: renamed from: l0.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20108w0 extends InterfaceC4280i.c implements InterfaceC21410Q0, InterfaceC21002h, InterfaceC21026t {

    /* JADX INFO: renamed from: L */
    public AbstractC19997A0 f65008L;

    /* JADX INFO: renamed from: M */
    public C9641U0 f65009M;

    /* JADX INFO: renamed from: Q */
    public C21353p0 f65010Q;

    /* JADX INFO: renamed from: T */
    public final C25512C0 f65011T = C0558f.m1093h(null);

    public C20108w0(AbstractC19997A0 abstractC19997A0, C9641U0 c9641u0, C21353p0 c21353p0) {
        this.f65008L = abstractC19997A0;
        this.f65009M = c9641u0;
        this.f65010Q = c21353p0;
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: j2 */
    public final void mo2987j2() {
        AbstractC19997A0 abstractC19997A0 = this.f65008L;
        if (abstractC19997A0.f64610a != null) {
            C4907d.m7141c("Expected textInputModifierNode to be null");
        }
        abstractC19997A0.f64610a = this;
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: k2 */
    public final void mo4791k2() {
        this.f65008L.m26535j(this);
    }

    @Override // p786o1.InterfaceC21026t
    /* JADX INFO: renamed from: m */
    public final void mo4792m(AbstractC20995d0 abstractC20995d0) {
        this.f65011T.setValue(abstractC20995d0);
    }

    /* JADX INFO: renamed from: r2 */
    public final InterfaceC21430a1 m26649r2() {
        return (InterfaceC21430a1) C21004i.m27763a(this, C21471o0.f69659p);
    }
}
