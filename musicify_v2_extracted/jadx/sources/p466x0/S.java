package p466x0;

import O0.i;
import Sa.C2150y;
import kotlin.Metadata;
import p291o1.C5571k;
import p291o1.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lx0/S;", "Lo1/Y;", "Lx0/Q;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class S extends Y<Q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2150y f82559a;

    public S(C2150y c2150y) {
        this.f82559a = c2150y;
    }

    @Override // p291o1.Y
    public final i.c a() {
        Q q2 = new Q();
        q2.f82558L = this.f82559a;
        return q2;
    }

    @Override // p291o1.Y
    public final void c(i.c cVar) {
        Q q2 = (Q) cVar;
        q2.f82558L = this.f82559a;
        C5571k.g(q2).Q();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof S) {
            return this.f82559a == ((S) obj).f82559a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f82559a.hashCode();
    }
}
