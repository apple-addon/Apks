package Od;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f15011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f15013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f15014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f15015f;

    public a(long j10, int i10, int i11, long j11, int i12) {
        this.f15011b = j10;
        this.f15012c = i10;
        this.f15013d = i11;
        this.f15014e = j11;
        this.f15015f = i12;
    }

    @Override // Od.e
    public final int a() {
        return this.f15013d;
    }

    @Override // Od.e
    public final long b() {
        return this.f15014e;
    }

    @Override // Od.e
    public final int c() {
        return this.f15012c;
    }

    @Override // Od.e
    public final int d() {
        return this.f15015f;
    }

    @Override // Od.e
    public final long e() {
        return this.f15011b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f15011b == eVar.e() && this.f15012c == eVar.c() && this.f15013d == eVar.a() && this.f15014e == eVar.b() && this.f15015f == eVar.d();
    }

    public final int hashCode() {
        long j10 = this.f15011b;
        int i10 = (((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f15012c) * 1000003) ^ this.f15013d) * 1000003;
        long j11 = this.f15014e;
        return this.f15015f ^ ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EventStoreConfig{maxStorageSizeInBytes=");
        sb2.append(this.f15011b);
        sb2.append(", loadBatchSize=");
        sb2.append(this.f15012c);
        sb2.append(", criticalSectionEnterTimeoutMs=");
        sb2.append(this.f15013d);
        sb2.append(", eventCleanUpAge=");
        sb2.append(this.f15014e);
        sb2.append(", maxBlobByteSizePerRow=");
        return G8.m.b(this.f15015f, "}", sb2);
    }
}
