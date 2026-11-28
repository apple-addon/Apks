package p242la;

import F9.j;
import V0.C2558y;

/* JADX INFO: renamed from: la.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5370r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f64144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f64145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f64146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f64147d = F1.f63546e;

    public C5370r0(long j10) {
        this.f64144a = j10;
        this.f64145b = C2558y.b(j10, 0.12f);
        this.f64146c = C2558y.b(j10, 0.16f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5370r0) && C2558y.c(this.f64144a, ((C5370r0) obj).f64144a);
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        return Long.hashCode(this.f64144a);
    }

    public final String toString() {
        return j.c("ArtistHeaderBadgeStyle(tintColor=", C2558y.i(this.f64144a), ")");
    }
}
