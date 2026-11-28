package p426uj;

import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.x;
import vj.g;
import wj.h;

/* JADX INFO: renamed from: uj.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6312d extends H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f77043b;

    public AbstractC6312d(boolean z10) {
        l.g(null, "originalTypeVariable");
        this.f77043b = z10;
        h hVar = h.CAPTURED_TYPE_SCOPE;
        throw null;
    }

    @Override // p426uj.AbstractC6333z
    public final boolean I0() {
        return this.f77043b;
    }

    @Override // p426uj.AbstractC6333z
    public final AbstractC6333z J0(g kotlinTypeRefiner) {
        l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p426uj.o0
    public final o0 M0(g kotlinTypeRefiner) {
        l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p426uj.H, p426uj.o0
    public final o0 N0(W newAttributes) {
        l.g(newAttributes, "newAttributes");
        return this;
    }

    @Override // p426uj.H
    /* JADX INFO: renamed from: O0 */
    public final H L0(boolean z10) {
        return z10 == this.f77043b ? this : Q0(z10);
    }

    @Override // p426uj.H
    /* JADX INFO: renamed from: P0 */
    public final H N0(W newAttributes) {
        l.g(newAttributes, "newAttributes");
        return this;
    }

    public abstract Q Q0(boolean z10);

    @Override // p426uj.AbstractC6333z
    public final W U() {
        W.f77019b.getClass();
        return W.f77020c;
    }

    @Override // p426uj.AbstractC6333z
    public p288nj.l l() {
        return null;
    }

    @Override // p426uj.AbstractC6333z
    public final List<d0> y() {
        return x.f36258a;
    }
}
