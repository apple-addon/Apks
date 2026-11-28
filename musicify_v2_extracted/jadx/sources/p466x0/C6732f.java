package p466x0;

import F9.g;
import J3.C1366x;
import O0.e;
import O1.k;
import O1.n;

/* JADX INFO: renamed from: x0.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6732f implements InterfaceC6735g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e.a f82609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e.a f82610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f82611c;

    public C6732f(e.a aVar, e.a aVar2, int i10) {
        this.f82609a = aVar;
        this.f82610b = aVar2;
        this.f82611c = i10;
    }

    @Override // p466x0.InterfaceC6735g0
    public final int a(k kVar, long j10, int i10, n nVar) {
        int iA = this.f82610b.a(0, kVar.d(), nVar);
        int i11 = -this.f82609a.a(0, i10, nVar);
        n nVar2 = n.Ltr;
        int i12 = this.f82611c;
        if (nVar != nVar2) {
            i12 = -i12;
        }
        return kVar.f14402a + iA + i11 + i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6732f)) {
            return false;
        }
        C6732f c6732f = (C6732f) obj;
        return this.f82609a.equals(c6732f.f82609a) && this.f82610b.equals(c6732f.f82610b) && this.f82611c == c6732f.f82611c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f82611c) + g.b(this.f82610b.f14357a, Float.hashCode(this.f82609a.f14357a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Horizontal(menuAlignment=");
        sb2.append(this.f82609a);
        sb2.append(", anchorAlignment=");
        sb2.append(this.f82610b);
        sb2.append(", offset=");
        return C1366x.d(sb2, this.f82611c, ')');
    }
}
