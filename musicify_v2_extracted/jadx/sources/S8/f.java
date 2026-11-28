package S8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f19184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19185b;

    public f(long j10, int i10) {
        this.f19184a = j10;
        this.f19185b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f19184a == fVar.f19184a && this.f19185b == fVar.f19185b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f19185b) + (Long.hashCode(this.f19184a) * 31);
    }

    public final String toString() {
        return "SubscriptionInfo(account=" + this.f19184a + ", state=" + this.f19185b + ")";
    }
}
