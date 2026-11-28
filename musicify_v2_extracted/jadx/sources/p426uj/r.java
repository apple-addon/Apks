package p426uj;

import Bi.m;
import D1.c;
import kotlin.jvm.internal.l;
import p130fj.q;
import vj.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends AbstractC6327t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final W f77076d;

    /* JADX WARN: Illegal instructions before constructor call */
    public r(m mVar, W attributes) {
        l.g(attributes, "attributes");
        H hO = mVar.o();
        H hP = mVar.p();
        l.f(hP, "getNullableAnyType(...)");
        super(hO, hP);
        this.f77076d = attributes;
    }

    @Override // p426uj.AbstractC6327t, p426uj.AbstractC6333z
    public final boolean I0() {
        return false;
    }

    @Override // p426uj.AbstractC6333z
    /* JADX INFO: renamed from: J0 */
    public final AbstractC6333z R0(g kotlinTypeRefiner) {
        l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p426uj.o0
    /* JADX INFO: renamed from: M0 */
    public final o0 R0(g kotlinTypeRefiner) {
        l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p426uj.o0
    public final o0 N0(W newAttributes) {
        l.g(newAttributes, "newAttributes");
        return new r(c.m(this.f77078c), newAttributes);
    }

    @Override // p426uj.AbstractC6327t
    public final H O0() {
        return this.f77078c;
    }

    @Override // p426uj.AbstractC6327t
    public final String P0(q qVar, q qVar2) {
        return "dynamic";
    }

    @Override // p426uj.AbstractC6327t, p426uj.AbstractC6333z
    public final W U() {
        return this.f77076d;
    }

    @Override // p426uj.o0
    public final o0 L0(boolean z10) {
        return this;
    }
}
