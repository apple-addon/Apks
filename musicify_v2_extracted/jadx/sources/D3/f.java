package D3;

import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements z.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2556c;

    public f(long j10, long j11, long j12) {
        this.f2554a = j10;
        this.f2555b = j11;
        this.f2556c = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f2554a == fVar.f2554a && this.f2555b == fVar.f2555b && this.f2556c == fVar.f2556c;
    }

    public final int hashCode() {
        return Yf.c.b(this.f2556c) + ((Yf.c.b(this.f2555b) + ((Yf.c.b(this.f2554a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.f2554a + ", modification time=" + this.f2555b + ", timescale=" + this.f2556c;
    }
}
