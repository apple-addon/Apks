package p307Od;

import p138G8.C1592m;

/* JADX INFO: renamed from: Od.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4470a extends AbstractC4474e {

    /* JADX INFO: renamed from: b */
    public final long f15200b;

    /* JADX INFO: renamed from: c */
    public final int f15201c;

    /* JADX INFO: renamed from: d */
    public final int f15202d;

    /* JADX INFO: renamed from: e */
    public final long f15203e;

    /* JADX INFO: renamed from: f */
    public final int f15204f;

    public C4470a(long j10, int i10, int i11, long j11, int i12) {
        this.f15200b = j10;
        this.f15201c = i10;
        this.f15202d = i11;
        this.f15203e = j11;
        this.f15204f = i12;
    }

    @Override // p307Od.AbstractC4474e
    /* JADX INFO: renamed from: a */
    public final int mo6796a() {
        return this.f15202d;
    }

    @Override // p307Od.AbstractC4474e
    /* JADX INFO: renamed from: b */
    public final long mo6797b() {
        return this.f15203e;
    }

    @Override // p307Od.AbstractC4474e
    /* JADX INFO: renamed from: c */
    public final int mo6798c() {
        return this.f15201c;
    }

    @Override // p307Od.AbstractC4474e
    /* JADX INFO: renamed from: d */
    public final int mo6799d() {
        return this.f15204f;
    }

    @Override // p307Od.AbstractC4474e
    /* JADX INFO: renamed from: e */
    public final long mo6800e() {
        return this.f15200b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC4474e)) {
            return false;
        }
        AbstractC4474e abstractC4474e = (AbstractC4474e) obj;
        return this.f15200b == abstractC4474e.mo6800e() && this.f15201c == abstractC4474e.mo6798c() && this.f15202d == abstractC4474e.mo6796a() && this.f15203e == abstractC4474e.mo6797b() && this.f15204f == abstractC4474e.mo6799d();
    }

    public final int hashCode() {
        long j10 = this.f15200b;
        int i10 = (((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f15201c) * 1000003) ^ this.f15202d) * 1000003;
        long j11 = this.f15203e;
        return this.f15204f ^ ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EventStoreConfig{maxStorageSizeInBytes=");
        sb2.append(this.f15200b);
        sb2.append(", loadBatchSize=");
        sb2.append(this.f15201c);
        sb2.append(", criticalSectionEnterTimeoutMs=");
        sb2.append(this.f15202d);
        sb2.append(", eventCleanUpAge=");
        sb2.append(this.f15203e);
        sb2.append(", maxBlobByteSizePerRow=");
        return C1592m.m2677b(this.f15204f, "}", sb2);
    }
}
