package Sb;

import V0.C2558y;

/* JADX INFO: renamed from: Sb.g4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2199g4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f20176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f20177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f20178c;

    public C2199g4(long j10, long j11, long j12) {
        this.f20176a = j10;
        this.f20177b = j11;
        this.f20178c = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2199g4)) {
            return false;
        }
        C2199g4 c2199g4 = (C2199g4) obj;
        return C2558y.c(this.f20176a, c2199g4.f20176a) && C2558y.c(this.f20177b, c2199g4.f20177b) && C2558y.c(this.f20178c, c2199g4.f20178c);
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        return Long.hashCode(this.f20178c) + F9.h.b(Long.hashCode(this.f20176a) * 31, 31, this.f20177b);
    }

    public final String toString() {
        String strI = C2558y.i(this.f20176a);
        String strI2 = C2558y.i(this.f20177b);
        return J3.B.a(A6.m.b("SubscriptionUpsellColors(tintColor=", strI, ", backgroundColor=", strI2, ", platterColor="), C2558y.i(this.f20178c), ")");
    }
}
