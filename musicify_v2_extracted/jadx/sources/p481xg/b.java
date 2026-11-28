package p481xg;

import F9.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f83853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f83854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f83855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f83856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f83857f;

    public b(long j10, String str, String str2, String str3, String str4) {
        if (str == null) {
            throw new NullPointerException("Null rolloutId");
        }
        this.f83853b = str;
        if (str2 == null) {
            throw new NullPointerException("Null parameterKey");
        }
        this.f83854c = str2;
        if (str3 == null) {
            throw new NullPointerException("Null parameterValue");
        }
        this.f83855d = str3;
        if (str4 == null) {
            throw new NullPointerException("Null variantId");
        }
        this.f83856e = str4;
        this.f83857f = j10;
    }

    @Override // p481xg.l
    public final String b() {
        return this.f83854c;
    }

    @Override // p481xg.l
    public final String c() {
        return this.f83855d;
    }

    @Override // p481xg.l
    public final String d() {
        return this.f83853b;
    }

    @Override // p481xg.l
    public final long e() {
        return this.f83857f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f83853b.equals(lVar.d()) && this.f83854c.equals(lVar.b()) && this.f83855d.equals(lVar.c()) && this.f83856e.equals(lVar.f()) && this.f83857f == lVar.e();
    }

    @Override // p481xg.l
    public final String f() {
        return this.f83856e;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.f83853b.hashCode() ^ 1000003) * 1000003) ^ this.f83854c.hashCode()) * 1000003) ^ this.f83855d.hashCode()) * 1000003) ^ this.f83856e.hashCode()) * 1000003;
        long j10 = this.f83857f;
        return ((int) ((j10 >>> 32) ^ j10)) ^ iHashCode;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RolloutAssignment{rolloutId=");
        sb2.append(this.f83853b);
        sb2.append(", parameterKey=");
        sb2.append(this.f83854c);
        sb2.append(", parameterValue=");
        sb2.append(this.f83855d);
        sb2.append(", variantId=");
        sb2.append(this.f83856e);
        sb2.append(", templateVersion=");
        return k.b(this.f83857f, "}", sb2);
    }
}
