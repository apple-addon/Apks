package Qg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f15826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f15827c;

    public a(String str, long j10, long j11) {
        this.f15825a = str;
        this.f15826b = j10;
        this.f15827c = j11;
    }

    @Override // Qg.k
    public final String a() {
        return this.f15825a;
    }

    @Override // Qg.k
    public final long b() {
        return this.f15827c;
    }

    @Override // Qg.k
    public final long c() {
        return this.f15826b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f15825a.equals(kVar.a()) && this.f15826b == kVar.c() && this.f15827c == kVar.b();
    }

    public final int hashCode() {
        int iHashCode = (this.f15825a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f15826b;
        long j11 = this.f15827c;
        return ((int) (j11 ^ (j11 >>> 32))) ^ ((iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InstallationTokenResult{token=");
        sb2.append(this.f15825a);
        sb2.append(", tokenExpirationTimestamp=");
        sb2.append(this.f15826b);
        sb2.append(", tokenCreationTimestamp=");
        return F9.k.b(this.f15827c, "}", sb2);
    }
}
