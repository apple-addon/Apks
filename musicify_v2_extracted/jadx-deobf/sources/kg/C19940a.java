package kg;

import p118F9.C1365k;

/* JADX INFO: renamed from: kg.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19940a extends AbstractC19947h {

    /* JADX INFO: renamed from: a */
    public final long f64502a;

    /* JADX INFO: renamed from: b */
    public final long f64503b;

    /* JADX INFO: renamed from: c */
    public final long f64504c;

    public C19940a(long j10, long j11, long j12) {
        this.f64502a = j10;
        this.f64503b = j11;
        this.f64504c = j12;
    }

    @Override // kg.AbstractC19947h
    /* JADX INFO: renamed from: a */
    public final long mo26406a() {
        return this.f64503b;
    }

    @Override // kg.AbstractC19947h
    /* JADX INFO: renamed from: b */
    public final long mo26407b() {
        return this.f64502a;
    }

    @Override // kg.AbstractC19947h
    /* JADX INFO: renamed from: c */
    public final long mo26408c() {
        return this.f64504c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC19947h)) {
            return false;
        }
        AbstractC19947h abstractC19947h = (AbstractC19947h) obj;
        return this.f64502a == abstractC19947h.mo26407b() && this.f64503b == abstractC19947h.mo26406a() && this.f64504c == abstractC19947h.mo26408c();
    }

    public final int hashCode() {
        long j10 = this.f64502a;
        long j11 = this.f64503b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f64504c;
        return ((int) ((j12 >>> 32) ^ j12)) ^ i10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StartupTime{epochMillis=");
        sb2.append(this.f64502a);
        sb2.append(", elapsedRealtime=");
        sb2.append(this.f64503b);
        sb2.append(", uptimeMillis=");
        return C1365k.m2298b(this.f64504c, "}", sb2);
    }
}
