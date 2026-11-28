package Rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f18294b;

    public u(int i10, long j10) {
        this.f18293a = i10;
        this.f18294b = j10;
    }

    @Override // Rf.v
    public final int a() {
        return this.f18293a;
    }

    @Override // Rf.v
    public final long b() {
        return this.f18294b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f18293a == vVar.a() && this.f18294b == vVar.b();
    }

    public final int hashCode() {
        long j10 = this.f18294b;
        return ((this.f18293a ^ 1000003) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EventRecord{eventType=");
        sb2.append(this.f18293a);
        sb2.append(", eventTimestamp=");
        return F9.k.b(this.f18294b, "}", sb2);
    }
}
