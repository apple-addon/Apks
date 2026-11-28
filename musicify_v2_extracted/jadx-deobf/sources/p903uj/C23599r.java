package p903uj;

import fj.C18499q;
import kotlin.jvm.internal.C19981l;
import p040Bi.AbstractC0422m;
import p067D1.C0748c;
import p918vj.AbstractC23843g;

/* JADX INFO: renamed from: uj.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23599r extends AbstractC23601t {

    /* JADX INFO: renamed from: d */
    public final C23561W f78832d;

    /* JADX WARN: Illegal instructions before constructor call */
    public C23599r(AbstractC0422m abstractC0422m, C23561W attributes) {
        C19981l.m26525g(attributes, "attributes");
        AbstractC23547H abstractC23547HM783o = abstractC0422m.m783o();
        AbstractC23547H abstractC23547HM784p = abstractC0422m.m784p();
        C19981l.m26524f(abstractC23547HM784p, "getNullableAnyType(...)");
        super(abstractC23547HM783o, abstractC23547HM784p);
        this.f78832d = attributes;
    }

    @Override // p903uj.AbstractC23601t, p903uj.AbstractC23607z
    /* JADX INFO: renamed from: I0 */
    public final boolean mo9719I0() {
        return false;
    }

    @Override // p903uj.AbstractC23607z
    /* JADX INFO: renamed from: J0 */
    public final AbstractC23607z mo29875R0(AbstractC23843g kotlinTypeRefiner) {
        C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p903uj.AbstractC23594o0
    /* JADX INFO: renamed from: M0 */
    public final AbstractC23594o0 mo29875R0(AbstractC23843g kotlinTypeRefiner) {
        C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p903uj.AbstractC23594o0
    /* JADX INFO: renamed from: N0 */
    public final AbstractC23594o0 mo8495N0(C23561W newAttributes) {
        C19981l.m26525g(newAttributes, "newAttributes");
        return new C23599r(C0748c.m1372m(this.f78834c), newAttributes);
    }

    @Override // p903uj.AbstractC23601t
    /* JADX INFO: renamed from: O0 */
    public final AbstractC23547H mo8496O0() {
        return this.f78834c;
    }

    @Override // p903uj.AbstractC23601t
    /* JADX INFO: renamed from: P0 */
    public final String mo8497P0(C18499q c18499q, C18499q c18499q2) {
        return "dynamic";
    }

    @Override // p903uj.AbstractC23601t, p903uj.AbstractC23607z
    /* JADX INFO: renamed from: U */
    public final C23561W mo25156U() {
        return this.f78832d;
    }

    @Override // p903uj.AbstractC23594o0
    /* JADX INFO: renamed from: L0 */
    public final AbstractC23594o0 mo8493L0(boolean z10) {
        return this;
    }
}
