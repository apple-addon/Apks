package p170hj;

import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.x;
import p426uj.AbstractC6333z;
import p426uj.H;
import p426uj.W;
import p426uj.Y;
import p426uj.d0;
import p426uj.o0;
import p484xj.c;
import vj.g;
import wj.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends H implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f59254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f59255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f59256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final W f59257e;

    public a(d0 typeProjection, c constructor, boolean z10, W attributes) {
        l.g(typeProjection, "typeProjection");
        l.g(constructor, "constructor");
        l.g(attributes, "attributes");
        this.f59254b = typeProjection;
        this.f59255c = constructor;
        this.f59256d = z10;
        this.f59257e = attributes;
    }

    @Override // p426uj.AbstractC6333z
    public final boolean I0() {
        return this.f59256d;
    }

    @Override // p426uj.AbstractC6333z
    /* JADX INFO: renamed from: J0 */
    public final AbstractC6333z M0(g kotlinTypeRefiner) {
        l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new a(this.f59254b.a(kotlinTypeRefiner), this.f59255c, this.f59256d, this.f59257e);
    }

    @Override // p426uj.H, p426uj.o0
    public final o0 L0(boolean z10) {
        if (z10 == this.f59256d) {
            return this;
        }
        return new a(this.f59254b, this.f59255c, z10, this.f59257e);
    }

    @Override // p426uj.o0
    public final o0 M0(g kotlinTypeRefiner) {
        l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new a(this.f59254b.a(kotlinTypeRefiner), this.f59255c, this.f59256d, this.f59257e);
    }

    @Override // p426uj.H
    /* JADX INFO: renamed from: O0 */
    public final H L0(boolean z10) {
        if (z10 == this.f59256d) {
            return this;
        }
        return new a(this.f59254b, this.f59255c, z10, this.f59257e);
    }

    @Override // p426uj.H
    /* JADX INFO: renamed from: P0 */
    public final H N0(W newAttributes) {
        l.g(newAttributes, "newAttributes");
        return new a(this.f59254b, this.f59255c, this.f59256d, newAttributes);
    }

    @Override // p426uj.AbstractC6333z
    public final W U() {
        return this.f59257e;
    }

    @Override // p426uj.AbstractC6333z
    public final p288nj.l l() {
        return wj.l.a(h.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    @Override // p426uj.AbstractC6333z
    public final Y n0() {
        return this.f59255c;
    }

    @Override // p426uj.H
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Captured(");
        sb2.append(this.f59254b);
        sb2.append(')');
        sb2.append(this.f59256d ? "?" : "");
        return sb2.toString();
    }

    @Override // p426uj.AbstractC6333z
    public final List<d0> y() {
        return x.f36258a;
    }
}
