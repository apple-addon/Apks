package p466x0;

import O0.i;
import kotlin.Metadata;
import p291o1.C5571k;
import p291o1.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lx0/k0;", "Lo1/Y;", "Lx0/j0;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class k0 extends Y<C6741j0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C6756z f82628a;

    public k0(C6756z c6756z) {
        this.f82628a = c6756z;
    }

    @Override // p291o1.Y
    public final i.c a() {
        return new C6741j0(this.f82628a);
    }

    @Override // p291o1.Y
    public final void c(i.c cVar) {
        C6741j0 c6741j0 = (C6741j0) cVar;
        c6741j0.f82619L = this.f82628a;
        C5571k.g(c6741j0).Q();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k0) {
            return this.f82628a == ((k0) obj).f82628a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f82628a.hashCode();
    }
}
