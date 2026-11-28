package p466x0;

import J3.C1366x;
import O0.e;
import O1.k;
import p425ui.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J0 implements InterfaceC6737h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e.b f82540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f82541b;

    public J0(e.b bVar, int i10) {
        this.f82540a = bVar;
        this.f82541b = i10;
    }

    @Override // p466x0.InterfaceC6737h0
    public final int a(k kVar, long j10, int i10) {
        int i11 = (int) (j10 & 4294967295L);
        int i12 = this.f82541b;
        if (i10 < i11 - (i12 * 2)) {
            return j.h(this.f82540a.a(i10, i11), i12, (i11 - i12) - i10);
        }
        return Math.round((1 + 0.0f) * ((i11 - i10) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J0)) {
            return false;
        }
        J0 j10 = (J0) obj;
        return this.f82540a.equals(j10.f82540a) && this.f82541b == j10.f82541b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f82541b) + (Float.hashCode(this.f82540a.f14358a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Vertical(alignment=");
        sb2.append(this.f82540a);
        sb2.append(", margin=");
        return C1366x.d(sb2, this.f82541b, ')');
    }
}
