package p426uj;

import java.util.List;
import p288nj.l;
import vj.g;
import wj.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I extends H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Y f77002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<d0> f77003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f77004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f77005e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p308oi.l<g, H> f77006f;

    /* JADX WARN: Multi-variable type inference failed */
    public I(Y constructor, List<? extends d0> arguments, boolean z10, l memberScope, p308oi.l<? super g, ? extends H> lVar) {
        kotlin.jvm.internal.l.g(constructor, "constructor");
        kotlin.jvm.internal.l.g(arguments, "arguments");
        kotlin.jvm.internal.l.g(memberScope, "memberScope");
        this.f77002b = constructor;
        this.f77003c = arguments;
        this.f77004d = z10;
        this.f77005e = memberScope;
        this.f77006f = lVar;
        if (!(memberScope instanceof wj.g) || (memberScope instanceof m)) {
            return;
        }
        throw new IllegalStateException("SimpleTypeImpl should not be created for error type: " + memberScope + '\n' + constructor);
    }

    @Override // p426uj.AbstractC6333z
    public final boolean I0() {
        return this.f77004d;
    }

    @Override // p426uj.AbstractC6333z
    /* JADX INFO: renamed from: J0 */
    public final AbstractC6333z M0(g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        H hInvoke = this.f77006f.invoke(kotlinTypeRefiner);
        return hInvoke == null ? this : hInvoke;
    }

    @Override // p426uj.o0
    public final o0 M0(g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        H hInvoke = this.f77006f.invoke(kotlinTypeRefiner);
        return hInvoke == null ? this : hInvoke;
    }

    @Override // p426uj.H
    /* JADX INFO: renamed from: O0 */
    public final H L0(boolean z10) {
        if (z10 == this.f77004d) {
            return this;
        }
        return z10 ? new G(this) : new F(this);
    }

    @Override // p426uj.H
    /* JADX INFO: renamed from: P0 */
    public final H N0(W newAttributes) {
        kotlin.jvm.internal.l.g(newAttributes, "newAttributes");
        return newAttributes.isEmpty() ? this : new J(this, newAttributes);
    }

    @Override // p426uj.AbstractC6333z
    public final W U() {
        W.f77019b.getClass();
        return W.f77020c;
    }

    @Override // p426uj.AbstractC6333z
    public final l l() {
        return this.f77005e;
    }

    @Override // p426uj.AbstractC6333z
    public final Y n0() {
        return this.f77002b;
    }

    @Override // p426uj.AbstractC6333z
    public final List<d0> y() {
        return this.f77003c;
    }
}
