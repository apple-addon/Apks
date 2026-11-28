package p903uj;

import ai.C8537n;
import fj.C18499q;
import kotlin.jvm.internal.C19981l;
import p067D1.C0748c;
import p106Ei.InterfaceC1143g0;
import p315P0.C4569o;
import p918vj.AbstractC23843g;

/* JADX INFO: renamed from: uj.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23602u extends AbstractC23601t implements InterfaceC23587l {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23602u(AbstractC23547H lowerBound, AbstractC23547H upperBound) {
        super(lowerBound, upperBound);
        C19981l.m26525g(lowerBound, "lowerBound");
        C19981l.m26525g(upperBound, "upperBound");
    }

    @Override // p903uj.AbstractC23594o0
    /* JADX INFO: renamed from: L0 */
    public final AbstractC23594o0 mo8493L0(boolean z10) {
        return C23542C.m29868a(this.f78833b.mo8493L0(z10), this.f78834c.mo8493L0(z10));
    }

    @Override // p903uj.AbstractC23594o0
    /* JADX INFO: renamed from: N0 */
    public final AbstractC23594o0 mo8495N0(C23561W newAttributes) {
        C19981l.m26525g(newAttributes, "newAttributes");
        return C23542C.m29868a(this.f78833b.mo8495N0(newAttributes), this.f78834c.mo8495N0(newAttributes));
    }

    @Override // p903uj.AbstractC23601t
    /* JADX INFO: renamed from: O0 */
    public final AbstractC23547H mo8496O0() {
        return this.f78833b;
    }

    @Override // p903uj.AbstractC23601t
    /* JADX INFO: renamed from: P0 */
    public final String mo8497P0(C18499q c18499q, C18499q c18499q2) {
        boolean zM24703n = c18499q2.f59745d.m24703n();
        AbstractC23547H abstractC23547H = this.f78834c;
        AbstractC23547H abstractC23547H2 = this.f78833b;
        if (!zM24703n) {
            return c18499q.m24647F(c18499q.m24665Y(abstractC23547H2), c18499q.m24665Y(abstractC23547H), C0748c.m1372m(this));
        }
        return "(" + c18499q.m24665Y(abstractC23547H2) + ".." + c18499q.m24665Y(abstractC23547H) + ')';
    }

    @Override // p903uj.AbstractC23594o0
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public final AbstractC23601t mo8494M0(AbstractC23843g kotlinTypeRefiner) {
        C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new C23602u((AbstractC23547H) kotlinTypeRefiner.mo29925c(this.f78833b), (AbstractC23547H) kotlinTypeRefiner.mo29925c(this.f78834c));
    }

    @Override // p903uj.InterfaceC23587l
    /* JADX INFO: renamed from: o */
    public final AbstractC23594o0 mo9724o(AbstractC23607z replacement) {
        AbstractC23594o0 abstractC23594o0M29868a;
        C19981l.m26525g(replacement, "replacement");
        AbstractC23594o0 abstractC23594o0Mo29958K0 = replacement.mo29958K0();
        if (abstractC23594o0Mo29958K0 instanceof AbstractC23601t) {
            abstractC23594o0M29868a = abstractC23594o0Mo29958K0;
        } else {
            if (!(abstractC23594o0Mo29958K0 instanceof AbstractC23547H)) {
                throw new C8537n();
            }
            AbstractC23547H abstractC23547H = (AbstractC23547H) abstractC23594o0Mo29958K0;
            abstractC23594o0M29868a = C23542C.m29868a(abstractC23547H, abstractC23547H.mo8493L0(true));
        }
        return C4569o.m6872m(abstractC23594o0M29868a, abstractC23594o0Mo29958K0);
    }

    @Override // p903uj.AbstractC23601t
    public final String toString() {
        return "(" + this.f78833b + ".." + this.f78834c + ')';
    }

    @Override // p903uj.InterfaceC23587l
    /* JADX INFO: renamed from: u */
    public final boolean mo9725u() {
        AbstractC23547H abstractC23547H = this.f78833b;
        return (abstractC23547H.mo25157n0().mo1235d() instanceof InterfaceC1143g0) && C19981l.m26521c(abstractC23547H.mo25157n0(), this.f78834c.mo25157n0());
    }
}
