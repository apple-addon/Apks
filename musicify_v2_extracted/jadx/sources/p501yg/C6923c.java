package p501yg;

import A3.f;
import java.util.List;

/* JADX INFO: renamed from: yg.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6923c extends F.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f85456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f85457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f85458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f85459d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f85460e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f85461f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f85462g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f85463h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List<F.a.AbstractC0896a> f85464i;

    /* JADX INFO: renamed from: yg.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends F.a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f85465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f85466b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f85467c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f85468d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f85469e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f85470f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f85471g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f85472h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public List<F.a.AbstractC0896a> f85473i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public byte f85474j;

        public final C6923c a() {
            String str;
            if (this.f85474j == 63 && (str = this.f85466b) != null) {
                return new C6923c(this.f85465a, str, this.f85467c, this.f85468d, this.f85469e, this.f85470f, this.f85471g, this.f85472h, this.f85473i);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f85474j & 1) == 0) {
                sb2.append(" pid");
            }
            if (this.f85466b == null) {
                sb2.append(" processName");
            }
            if ((this.f85474j & 2) == 0) {
                sb2.append(" reasonCode");
            }
            if ((this.f85474j & 4) == 0) {
                sb2.append(" importance");
            }
            if ((this.f85474j & 8) == 0) {
                sb2.append(" pss");
            }
            if ((this.f85474j & 16) == 0) {
                sb2.append(" rss");
            }
            if ((this.f85474j & 32) == 0) {
                sb2.append(" timestamp");
            }
            throw new IllegalStateException(f.d("Missing required properties:", sb2));
        }
    }

    public C6923c() {
        throw null;
    }

    public C6923c(int i10, String str, int i11, int i12, long j10, long j11, long j12, String str2, List list) {
        this.f85456a = i10;
        this.f85457b = str;
        this.f85458c = i11;
        this.f85459d = i12;
        this.f85460e = j10;
        this.f85461f = j11;
        this.f85462g = j12;
        this.f85463h = str2;
        this.f85464i = list;
    }

    @Override // yg.F.a
    public final List<F.a.AbstractC0896a> a() {
        return this.f85464i;
    }

    @Override // yg.F.a
    public final int b() {
        return this.f85459d;
    }

    @Override // yg.F.a
    public final int c() {
        return this.f85456a;
    }

    @Override // yg.F.a
    public final String d() {
        return this.f85457b;
    }

    @Override // yg.F.a
    public final long e() {
        return this.f85460e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof F.a)) {
            return false;
        }
        F.a aVar = (F.a) obj;
        if (this.f85456a != aVar.c() || !this.f85457b.equals(aVar.d()) || this.f85458c != aVar.f() || this.f85459d != aVar.b() || this.f85460e != aVar.e() || this.f85461f != aVar.g() || this.f85462g != aVar.h()) {
            return false;
        }
        String str = this.f85463h;
        if (str == null) {
            if (aVar.i() != null) {
                return false;
            }
        } else if (!str.equals(aVar.i())) {
            return false;
        }
        List<F.a.AbstractC0896a> list = this.f85464i;
        if (list == null) {
            return aVar.a() == null;
        }
        return list.equals(aVar.a());
    }

    @Override // yg.F.a
    public final int f() {
        return this.f85458c;
    }

    @Override // yg.F.a
    public final long g() {
        return this.f85461f;
    }

    @Override // yg.F.a
    public final long h() {
        return this.f85462g;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.f85456a ^ 1000003) * 1000003) ^ this.f85457b.hashCode()) * 1000003) ^ this.f85458c) * 1000003) ^ this.f85459d) * 1000003;
        long j10 = this.f85460e;
        int i10 = (iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f85461f;
        int i11 = (i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f85462g;
        int i12 = (i11 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003;
        String str = this.f85463h;
        int iHashCode2 = (i12 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List<F.a.AbstractC0896a> list = this.f85464i;
        return iHashCode2 ^ (list != null ? list.hashCode() : 0);
    }

    @Override // yg.F.a
    public final String i() {
        return this.f85463h;
    }

    public final String toString() {
        return "ApplicationExitInfo{pid=" + this.f85456a + ", processName=" + this.f85457b + ", reasonCode=" + this.f85458c + ", importance=" + this.f85459d + ", pss=" + this.f85460e + ", rss=" + this.f85461f + ", timestamp=" + this.f85462g + ", traceFile=" + this.f85463h + ", buildIdMappingForArch=" + this.f85464i + "}";
    }
}
