package p352Qg;

import p118F9.C1365k;

/* JADX INFO: renamed from: Qg.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4790a extends AbstractC4800k {

    /* JADX INFO: renamed from: a */
    public final String f16021a;

    /* JADX INFO: renamed from: b */
    public final long f16022b;

    /* JADX INFO: renamed from: c */
    public final long f16023c;

    public C4790a(String str, long j10, long j11) {
        this.f16021a = str;
        this.f16022b = j10;
        this.f16023c = j11;
    }

    @Override // p352Qg.AbstractC4800k
    /* JADX INFO: renamed from: a */
    public final String mo7066a() {
        return this.f16021a;
    }

    @Override // p352Qg.AbstractC4800k
    /* JADX INFO: renamed from: b */
    public final long mo7067b() {
        return this.f16023c;
    }

    @Override // p352Qg.AbstractC4800k
    /* JADX INFO: renamed from: c */
    public final long mo7068c() {
        return this.f16022b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC4800k)) {
            return false;
        }
        AbstractC4800k abstractC4800k = (AbstractC4800k) obj;
        return this.f16021a.equals(abstractC4800k.mo7066a()) && this.f16022b == abstractC4800k.mo7068c() && this.f16023c == abstractC4800k.mo7067b();
    }

    public final int hashCode() {
        int iHashCode = (this.f16021a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f16022b;
        long j11 = this.f16023c;
        return ((int) (j11 ^ (j11 >>> 32))) ^ ((iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InstallationTokenResult{token=");
        sb2.append(this.f16021a);
        sb2.append(", tokenExpirationTimestamp=");
        sb2.append(this.f16022b);
        sb2.append(", tokenCreationTimestamp=");
        return C1365k.m2298b(this.f16023c, "}", sb2);
    }
}
