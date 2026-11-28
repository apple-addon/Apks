package p501yg;

import A3.f;
import G8.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s extends F.e.d.a.b.AbstractC0901d.AbstractC0902a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f85580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f85581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f85582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f85583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f85584e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends F.e.d.a.b.AbstractC0901d.AbstractC0902a.AbstractC0903a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f85585a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f85586b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f85587c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f85588d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f85589e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public byte f85590f;

        public final s a() {
            String str;
            if (this.f85590f == 7 && (str = this.f85586b) != null) {
                return new s(this.f85585a, str, this.f85587c, this.f85588d, this.f85589e);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f85590f & 1) == 0) {
                sb2.append(" pc");
            }
            if (this.f85586b == null) {
                sb2.append(" symbol");
            }
            if ((this.f85590f & 2) == 0) {
                sb2.append(" offset");
            }
            if ((this.f85590f & 4) == 0) {
                sb2.append(" importance");
            }
            throw new IllegalStateException(f.d("Missing required properties:", sb2));
        }
    }

    public s(long j10, String str, String str2, long j11, int i10) {
        this.f85580a = j10;
        this.f85581b = str;
        this.f85582c = str2;
        this.f85583d = j11;
        this.f85584e = i10;
    }

    @Override // yg.F.e.d.a.b.AbstractC0901d.AbstractC0902a
    public final String a() {
        return this.f85582c;
    }

    @Override // yg.F.e.d.a.b.AbstractC0901d.AbstractC0902a
    public final int b() {
        return this.f85584e;
    }

    @Override // yg.F.e.d.a.b.AbstractC0901d.AbstractC0902a
    public final long c() {
        return this.f85583d;
    }

    @Override // yg.F.e.d.a.b.AbstractC0901d.AbstractC0902a
    public final long d() {
        return this.f85580a;
    }

    @Override // yg.F.e.d.a.b.AbstractC0901d.AbstractC0902a
    public final String e() {
        return this.f85581b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof F.e.d.a.b.AbstractC0901d.AbstractC0902a)) {
            return false;
        }
        F.e.d.a.b.AbstractC0901d.AbstractC0902a abstractC0902a = (F.e.d.a.b.AbstractC0901d.AbstractC0902a) obj;
        if (this.f85580a != abstractC0902a.d() || !this.f85581b.equals(abstractC0902a.e())) {
            return false;
        }
        String str = this.f85582c;
        if (str == null) {
            if (abstractC0902a.a() != null) {
                return false;
            }
        } else if (!str.equals(abstractC0902a.a())) {
            return false;
        }
        return this.f85583d == abstractC0902a.c() && this.f85584e == abstractC0902a.b();
    }

    public final int hashCode() {
        long j10 = this.f85580a;
        int iHashCode = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f85581b.hashCode()) * 1000003;
        String str = this.f85582c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j11 = this.f85583d;
        return this.f85584e ^ ((iHashCode2 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Frame{pc=");
        sb2.append(this.f85580a);
        sb2.append(", symbol=");
        sb2.append(this.f85581b);
        sb2.append(", file=");
        sb2.append(this.f85582c);
        sb2.append(", offset=");
        sb2.append(this.f85583d);
        sb2.append(", importance=");
        return m.b(this.f85584e, "}", sb2);
    }
}
