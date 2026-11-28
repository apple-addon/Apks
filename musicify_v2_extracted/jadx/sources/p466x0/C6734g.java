package p466x0;

import F9.g;
import J3.C1366x;
import O0.e;
import O1.k;

/* JADX INFO: renamed from: x0.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6734g implements InterfaceC6737h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e.b f82613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e.b f82614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f82615c;

    public C6734g(e.b bVar, e.b bVar2, int i10) {
        this.f82613a = bVar;
        this.f82614b = bVar2;
        this.f82615c = i10;
    }

    @Override // p466x0.InterfaceC6737h0
    public final int a(k kVar, long j10, int i10) {
        int iA = this.f82614b.a(0, kVar.b());
        return kVar.f14403b + iA + (-this.f82613a.a(0, i10)) + this.f82615c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6734g)) {
            return false;
        }
        C6734g c6734g = (C6734g) obj;
        return this.f82613a.equals(c6734g.f82613a) && this.f82614b.equals(c6734g.f82614b) && this.f82615c == c6734g.f82615c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f82615c) + g.b(this.f82614b.f14358a, Float.hashCode(this.f82613a.f14358a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Vertical(menuAlignment=");
        sb2.append(this.f82613a);
        sb2.append(", anchorAlignment=");
        sb2.append(this.f82614b);
        sb2.append(", offset=");
        return C1366x.d(sb2, this.f82615c, ')');
    }
}
