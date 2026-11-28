package p426uj;

import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: uj.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6324p extends AbstractC6323o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H f77072b;

    public AbstractC6324p(H h3) {
        this.f77072b = h3;
    }

    @Override // p426uj.H
    /* JADX INFO: renamed from: O0 */
    public final H L0(boolean z10) {
        return z10 == I0() ? this : this.f77072b.L0(z10).N0(U());
    }

    @Override // p426uj.H
    /* JADX INFO: renamed from: P0 */
    public final H N0(W newAttributes) {
        l.g(newAttributes, "newAttributes");
        return newAttributes != U() ? new J(this, newAttributes) : this;
    }

    @Override // p426uj.AbstractC6323o
    public final H Q0() {
        return this.f77072b;
    }
}
