package wj;

import java.util.Arrays;
import java.util.List;
import p426uj.AbstractC6333z;
import p426uj.H;
import p426uj.W;
import p426uj.Y;
import p426uj.d0;
import p426uj.o0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Y f82351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f82352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f82353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<d0> f82354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f82355f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String[] f82356g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f82357h;

    public i(Y constructor, g memberScope, k kind, List arguments, boolean z10, String... formatParams) {
        kotlin.jvm.internal.l.g(constructor, "constructor");
        kotlin.jvm.internal.l.g(memberScope, "memberScope");
        kotlin.jvm.internal.l.g(kind, "kind");
        kotlin.jvm.internal.l.g(arguments, "arguments");
        kotlin.jvm.internal.l.g(formatParams, "formatParams");
        this.f82351b = constructor;
        this.f82352c = memberScope;
        this.f82353d = kind;
        this.f82354e = arguments;
        this.f82355f = z10;
        this.f82356g = formatParams;
        String strA = kind.a();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        this.f82357h = String.format(strA, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    @Override // p426uj.AbstractC6333z
    public final boolean I0() {
        return this.f82355f;
    }

    @Override // p426uj.AbstractC6333z
    /* JADX INFO: renamed from: J0 */
    public final AbstractC6333z R0(vj.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p426uj.o0
    /* JADX INFO: renamed from: M0 */
    public final o0 R0(vj.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p426uj.H, p426uj.o0
    public final o0 N0(W newAttributes) {
        kotlin.jvm.internal.l.g(newAttributes, "newAttributes");
        return this;
    }

    @Override // p426uj.H
    /* JADX INFO: renamed from: O0 */
    public final H L0(boolean z10) {
        String[] strArr = this.f82356g;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        return new i(this.f82351b, this.f82352c, this.f82353d, this.f82354e, z10, strArr2);
    }

    @Override // p426uj.H
    /* JADX INFO: renamed from: P0 */
    public final H N0(W newAttributes) {
        kotlin.jvm.internal.l.g(newAttributes, "newAttributes");
        return this;
    }

    @Override // p426uj.AbstractC6333z
    public final W U() {
        W.f77019b.getClass();
        return W.f77020c;
    }

    @Override // p426uj.AbstractC6333z
    public final p288nj.l l() {
        return this.f82352c;
    }

    @Override // p426uj.AbstractC6333z
    public final Y n0() {
        return this.f82351b;
    }

    @Override // p426uj.AbstractC6333z
    public final List<d0> y() {
        return this.f82354e;
    }
}
