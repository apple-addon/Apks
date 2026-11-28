package S;

import J3.C1366x;

/* JADX INFO: renamed from: S.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2048b implements t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p506z0.C0 f18723c = C4.f.h(p272n2.b.f65669e);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p506z0.C0 f18724d = C4.f.h(Boolean.TRUE);

    public C2048b(int i10, String str) {
        this.f18721a = i10;
        this.f18722b = str;
    }

    @Override // S.t1
    public final int a(O1.c cVar) {
        return e().f65673d;
    }

    @Override // S.t1
    public final int b(O1.c cVar, O1.n nVar) {
        return e().f65672c;
    }

    @Override // S.t1
    public final int c(O1.c cVar, O1.n nVar) {
        return e().f65670a;
    }

    @Override // S.t1
    public final int d(O1.c cVar) {
        return e().f65671b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final p272n2.b e() {
        return (p272n2.b) this.f18723c.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2048b) {
            return this.f18721a == ((C2048b) obj).f18721a;
        }
        return false;
    }

    public final void f(boolean z10) {
        this.f18724d.setValue(Boolean.valueOf(z10));
    }

    public final void g(p468x2.V v9, int i10) {
        int i11 = this.f18721a;
        if (i10 == 0 || (i10 & i11) != 0) {
            this.f18723c.setValue(v9.f82818a.g(i11));
            f(v9.f82818a.q(i11));
        }
    }

    public final int hashCode() {
        return this.f18721a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f18722b);
        sb2.append('(');
        sb2.append(e().f65670a);
        sb2.append(", ");
        sb2.append(e().f65671b);
        sb2.append(", ");
        sb2.append(e().f65672c);
        sb2.append(", ");
        return C1366x.d(sb2, e().f65673d, ')');
    }
}
