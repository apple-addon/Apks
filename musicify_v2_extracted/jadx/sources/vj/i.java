package vj;

import java.util.List;
import p042bi.x;
import p426uj.H;
import p426uj.W;
import p426uj.Y;
import p426uj.d0;
import p426uj.o0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends H implements p484xj.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p484xj.b f77907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f77908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o0 f77909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final W f77910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f77911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f77912g;

    /* JADX WARN: Illegal instructions before constructor call */
    public i(p484xj.b bVar, m mVar, o0 o0Var, W w, boolean z10, int i10) {
        if ((i10 & 8) != 0) {
            W.f77019b.getClass();
            w = W.f77020c;
        }
        this(bVar, mVar, o0Var, w, (i10 & 16) != 0 ? false : z10, false);
    }

    @Override // p426uj.AbstractC6333z
    public final boolean I0() {
        return this.f77911f;
    }

    @Override // p426uj.H, p426uj.o0
    public final o0 L0(boolean z10) {
        return new i(this.f77907b, this.f77908c, this.f77909d, this.f77910e, z10, 32);
    }

    @Override // p426uj.H
    /* JADX INFO: renamed from: O0 */
    public final H L0(boolean z10) {
        return new i(this.f77907b, this.f77908c, this.f77909d, this.f77910e, z10, 32);
    }

    @Override // p426uj.H
    /* JADX INFO: renamed from: P0 */
    public final H N0(W newAttributes) {
        kotlin.jvm.internal.l.g(newAttributes, "newAttributes");
        return new i(this.f77907b, this.f77908c, this.f77909d, newAttributes, this.f77911f, this.f77912g);
    }

    @Override // p426uj.o0
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public final i M0(g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        m mVar = this.f77908c;
        mVar.getClass();
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        d0 d0VarA = mVar.f77917a.a(kotlinTypeRefiner);
        Xa.l lVar = mVar.f77918b != null ? new Xa.l(mVar, 1, kotlinTypeRefiner) : null;
        m mVar2 = mVar.f77919c;
        if (mVar2 == null) {
            mVar2 = mVar;
        }
        m mVar3 = new m(d0VarA, lVar, mVar2, mVar.f77920d);
        o0 o0Var = this.f77909d;
        return new i(this.f77907b, mVar3, o0Var != null ? kotlinTypeRefiner.c(o0Var).K0() : null, this.f77910e, this.f77911f, 32);
    }

    @Override // p426uj.AbstractC6333z
    public final W U() {
        return this.f77910e;
    }

    @Override // p426uj.AbstractC6333z
    public final p288nj.l l() {
        return wj.l.a(wj.h.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    @Override // p426uj.AbstractC6333z
    public final Y n0() {
        return this.f77908c;
    }

    @Override // p426uj.AbstractC6333z
    public final List<d0> y() {
        return x.f36258a;
    }

    public i(p484xj.b captureStatus, m constructor, o0 o0Var, W attributes, boolean z10, boolean z11) {
        kotlin.jvm.internal.l.g(captureStatus, "captureStatus");
        kotlin.jvm.internal.l.g(constructor, "constructor");
        kotlin.jvm.internal.l.g(attributes, "attributes");
        this.f77907b = captureStatus;
        this.f77908c = constructor;
        this.f77909d = o0Var;
        this.f77910e = attributes;
        this.f77911f = z10;
        this.f77912g = z11;
    }
}
