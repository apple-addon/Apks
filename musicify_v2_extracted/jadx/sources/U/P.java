package U;

import kotlin.Metadata;
import p291o1.Y;
import p506z0.A0;
import p506z0.D1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LU/P;", "Lo1/Y;", "LU/Q;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class P extends Y<Q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f21636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D1<Integer> f21637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D1<Integer> f21638c;

    public P() {
        throw null;
    }

    public P(A0 a10, A0 a11, int i10) {
        a10 = (i10 & 2) != 0 ? null : a10;
        a11 = (i10 & 4) != 0 ? null : a11;
        this.f21636a = 1.0f;
        this.f21637b = a10;
        this.f21638c = a11;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        Q q2 = new Q();
        q2.f21639L = this.f21636a;
        q2.f21640M = this.f21637b;
        q2.f21641Q = this.f21638c;
        return q2;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        Q q2 = (Q) cVar;
        q2.f21639L = this.f21636a;
        q2.f21640M = this.f21637b;
        q2.f21641Q = this.f21638c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P)) {
            return false;
        }
        P p8 = (P) obj;
        return this.f21636a == p8.f21636a && kotlin.jvm.internal.l.c(this.f21637b, p8.f21637b) && kotlin.jvm.internal.l.c(this.f21638c, p8.f21638c);
    }

    public final int hashCode() {
        D1<Integer> d10 = this.f21637b;
        int iHashCode = (d10 != null ? d10.hashCode() : 0) * 31;
        D1<Integer> d11 = this.f21638c;
        return Float.hashCode(this.f21636a) + ((iHashCode + (d11 != null ? d11.hashCode() : 0)) * 31);
    }
}
