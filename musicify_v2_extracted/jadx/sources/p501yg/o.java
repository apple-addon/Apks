package p501yg;

import J3.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends F.e.d.a.b.AbstractC0899a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f85565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f85566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f85567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f85568d;

    public o(String str, long j10, long j11, String str2) {
        this.f85565a = j10;
        this.f85566b = j11;
        this.f85567c = str;
        this.f85568d = str2;
    }

    @Override // yg.F.e.d.a.b.AbstractC0899a
    public final long a() {
        return this.f85565a;
    }

    @Override // yg.F.e.d.a.b.AbstractC0899a
    public final String b() {
        return this.f85567c;
    }

    @Override // yg.F.e.d.a.b.AbstractC0899a
    public final long c() {
        return this.f85566b;
    }

    @Override // yg.F.e.d.a.b.AbstractC0899a
    public final String d() {
        return this.f85568d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof F.e.d.a.b.AbstractC0899a)) {
            return false;
        }
        F.e.d.a.b.AbstractC0899a abstractC0899a = (F.e.d.a.b.AbstractC0899a) obj;
        if (this.f85565a != abstractC0899a.a() || this.f85566b != abstractC0899a.c() || !this.f85567c.equals(abstractC0899a.b())) {
            return false;
        }
        String str = this.f85568d;
        if (str == null) {
            return abstractC0899a.d() == null;
        }
        return str.equals(abstractC0899a.d());
    }

    public final int hashCode() {
        long j10 = this.f85565a;
        long j11 = this.f85566b;
        int iHashCode = (((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f85567c.hashCode()) * 1000003;
        String str = this.f85568d;
        return (str == null ? 0 : str.hashCode()) ^ iHashCode;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BinaryImage{baseAddress=");
        sb2.append(this.f85565a);
        sb2.append(", size=");
        sb2.append(this.f85566b);
        sb2.append(", name=");
        sb2.append(this.f85567c);
        sb2.append(", uuid=");
        return B.a(sb2, this.f85568d, "}");
    }
}
