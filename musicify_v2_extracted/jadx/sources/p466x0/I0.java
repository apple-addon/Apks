package p466x0;

import O0.d;
import O1.k;
import O1.n;
import p425ui.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I0 implements InterfaceC6735g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d.a f82537a;

    public I0(d.a aVar) {
        this.f82537a = aVar;
    }

    @Override // p466x0.InterfaceC6735g0
    public final int a(k kVar, long j10, int i10, n nVar) {
        int i11 = (int) (j10 >> 32);
        if (i10 >= i11) {
            return Math.round((1 + (nVar != n.Ltr ? 0.0f * (-1) : 0.0f)) * ((i11 - i10) / 2.0f));
        }
        return j.h(this.f82537a.a(i10, i11, nVar), 0, i11 - i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof I0) {
            return this.f82537a.equals(((I0) obj).f82537a);
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(0) + (Float.hashCode(this.f82537a.f14354a) * 31);
    }

    public final String toString() {
        return "Horizontal(alignment=" + this.f82537a + ", margin=0)";
    }
}
