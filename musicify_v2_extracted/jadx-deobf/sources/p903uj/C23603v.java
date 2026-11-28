package p903uj;

import fj.C18499q;
import fj.C18505w;
import kotlin.jvm.internal.C19981l;
import p315P0.C4569o;
import p918vj.AbstractC23843g;

/* JADX INFO: renamed from: uj.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23603v extends AbstractC23601t implements InterfaceC23592n0 {

    /* JADX INFO: renamed from: d */
    public final AbstractC23601t f78835d;

    /* JADX INFO: renamed from: e */
    public final AbstractC23607z f78836e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23603v(AbstractC23601t origin, AbstractC23607z enhancement) {
        super(origin.f78833b, origin.f78834c);
        C19981l.m26525g(origin, "origin");
        C19981l.m26525g(enhancement, "enhancement");
        this.f78835d = origin;
        this.f78836e = enhancement;
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: J0 */
    public final AbstractC23607z mo8494M0(AbstractC23843g kotlinTypeRefiner) {
        C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new C23603v((AbstractC23601t) kotlinTypeRefiner.mo29925c(this.f78835d), kotlinTypeRefiner.mo29925c(this.f78836e));
    }

    @Override // p903uj.AbstractC23594o0
    /* JADX INFO: renamed from: L0 */
    public final AbstractC23594o0 mo8493L0(boolean z10) {
        return C4569o.m6875p(this.f78835d.mo8493L0(z10), this.f78836e.mo29958K0().mo8493L0(z10));
    }

    @Override // p903uj.AbstractC23594o0
    /* JADX INFO: renamed from: M0 */
    public final AbstractC23594o0 mo8494M0(AbstractC23843g kotlinTypeRefiner) {
        C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new C23603v((AbstractC23601t) kotlinTypeRefiner.mo29925c(this.f78835d), kotlinTypeRefiner.mo29925c(this.f78836e));
    }

    @Override // p903uj.AbstractC23594o0
    /* JADX INFO: renamed from: N0 */
    public final AbstractC23594o0 mo8495N0(C23561W newAttributes) {
        C19981l.m26525g(newAttributes, "newAttributes");
        return C4569o.m6875p(this.f78835d.mo8495N0(newAttributes), this.f78836e);
    }

    @Override // p903uj.AbstractC23601t
    /* JADX INFO: renamed from: O0 */
    public final AbstractC23547H mo8496O0() {
        return this.f78835d.mo8496O0();
    }

    @Override // p903uj.AbstractC23601t
    /* JADX INFO: renamed from: P0 */
    public final String mo8497P0(C18499q c18499q, C18499q c18499q2) {
        C18505w c18505w = c18499q2.f59745d;
        c18505w.getClass();
        return ((Boolean) c18505w.f59791m.m29329c(c18505w, C18505w.f59754Y[11])).booleanValue() ? c18499q.m24665Y(this.f78836e) : this.f78835d.mo8497P0(c18499q, c18499q2);
    }

    @Override // p903uj.InterfaceC23592n0
    public final AbstractC23594o0 getOrigin() {
        return this.f78835d;
    }

    @Override // p903uj.InterfaceC23592n0
    /* JADX INFO: renamed from: t */
    public final AbstractC23607z mo29877t() {
        return this.f78836e;
    }

    @Override // p903uj.AbstractC23601t
    public final String toString() {
        return "[@EnhancedForWarnings(" + this.f78836e + ")] " + this.f78835d;
    }
}
