package Gd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5393a;

    public l(long j10) {
        this.f5393a = j10;
    }

    @Override // Gd.v
    public final long b() {
        return this.f5393a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof v) && this.f5393a == ((v) obj).b();
    }

    public final int hashCode() {
        long j10 = this.f5393a;
        return ((int) ((j10 >>> 32) ^ j10)) ^ 1000003;
    }

    public final String toString() {
        return F9.k.b(this.f5393a, "}", new StringBuilder("LogResponse{nextRequestWaitMillis="));
    }
}
