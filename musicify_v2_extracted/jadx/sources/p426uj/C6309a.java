package p426uj;

import kotlin.jvm.internal.l;
import vj.g;

/* JADX INFO: renamed from: uj.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6309a extends AbstractC6323o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H f77033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final H f77034c;

    public C6309a(H delegate, H abbreviation) {
        l.g(delegate, "delegate");
        l.g(abbreviation, "abbreviation");
        this.f77033b = delegate;
        this.f77034c = abbreviation;
    }

    @Override // p426uj.H
    /* JADX INFO: renamed from: P0 */
    public final H N0(W newAttributes) {
        l.g(newAttributes, "newAttributes");
        return new C6309a(this.f77033b.N0(newAttributes), this.f77034c);
    }

    @Override // p426uj.AbstractC6323o
    public final H Q0() {
        return this.f77033b;
    }

    @Override // p426uj.AbstractC6323o
    public final AbstractC6323o S0(H h3) {
        return new C6309a(h3, this.f77034c);
    }

    @Override // p426uj.H
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public final C6309a L0(boolean z10) {
        return new C6309a(this.f77033b.L0(z10), this.f77034c.L0(z10));
    }

    @Override // p426uj.AbstractC6323o
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final C6309a M0(g kotlinTypeRefiner) {
        l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new C6309a((H) kotlinTypeRefiner.c(this.f77033b), (H) kotlinTypeRefiner.c(this.f77034c));
    }
}
