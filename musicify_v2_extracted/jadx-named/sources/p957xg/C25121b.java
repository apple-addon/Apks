package p957xg;

import p118F9.C1365k;

/* JADX INFO: renamed from: xg.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25121b extends AbstractC25131l {

    /* JADX INFO: renamed from: b */
    public final String f85710b;

    /* JADX INFO: renamed from: c */
    public final String f85711c;

    /* JADX INFO: renamed from: d */
    public final String f85712d;

    /* JADX INFO: renamed from: e */
    public final String f85713e;

    /* JADX INFO: renamed from: f */
    public final long f85714f;

    public C25121b(long j10, String str, String str2, String str3, String str4) {
        if (str == null) {
            throw new NullPointerException("Null rolloutId");
        }
        this.f85710b = str;
        if (str2 == null) {
            throw new NullPointerException("Null parameterKey");
        }
        this.f85711c = str2;
        if (str3 == null) {
            throw new NullPointerException("Null parameterValue");
        }
        this.f85712d = str3;
        if (str4 == null) {
            throw new NullPointerException("Null variantId");
        }
        this.f85713e = str4;
        this.f85714f = j10;
    }

    @Override // p957xg.AbstractC25131l
    /* JADX INFO: renamed from: b */
    public final String mo31245b() {
        return this.f85711c;
    }

    @Override // p957xg.AbstractC25131l
    /* JADX INFO: renamed from: c */
    public final String mo31246c() {
        return this.f85712d;
    }

    @Override // p957xg.AbstractC25131l
    /* JADX INFO: renamed from: d */
    public final String mo31247d() {
        return this.f85710b;
    }

    @Override // p957xg.AbstractC25131l
    /* JADX INFO: renamed from: e */
    public final long mo31248e() {
        return this.f85714f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC25131l)) {
            return false;
        }
        AbstractC25131l abstractC25131l = (AbstractC25131l) obj;
        return this.f85710b.equals(abstractC25131l.mo31247d()) && this.f85711c.equals(abstractC25131l.mo31245b()) && this.f85712d.equals(abstractC25131l.mo31246c()) && this.f85713e.equals(abstractC25131l.mo31249f()) && this.f85714f == abstractC25131l.mo31248e();
    }

    @Override // p957xg.AbstractC25131l
    /* JADX INFO: renamed from: f */
    public final String mo31249f() {
        return this.f85713e;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.f85710b.hashCode() ^ 1000003) * 1000003) ^ this.f85711c.hashCode()) * 1000003) ^ this.f85712d.hashCode()) * 1000003) ^ this.f85713e.hashCode()) * 1000003;
        long j10 = this.f85714f;
        return ((int) ((j10 >>> 32) ^ j10)) ^ iHashCode;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RolloutAssignment{rolloutId=");
        sb2.append(this.f85710b);
        sb2.append(", parameterKey=");
        sb2.append(this.f85711c);
        sb2.append(", parameterValue=");
        sb2.append(this.f85712d);
        sb2.append(", variantId=");
        sb2.append(this.f85713e);
        sb2.append(", templateVersion=");
        return C1365k.m2298b(this.f85714f, "}", sb2);
    }
}
