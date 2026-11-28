package Gd;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f5369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f5370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f5371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f5372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f5373f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f5374g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final m f5375h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g f5376i;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends t.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Long f5377a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f5378b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public f f5379c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Long f5380d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte[] f5381e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f5382f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Long f5383g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public m f5384h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public g f5385i;
    }

    public j(long j10, Integer num, f fVar, long j11, byte[] bArr, String str, long j12, m mVar, g gVar) {
        this.f5368a = j10;
        this.f5369b = num;
        this.f5370c = fVar;
        this.f5371d = j11;
        this.f5372e = bArr;
        this.f5373f = str;
        this.f5374g = j12;
        this.f5375h = mVar;
        this.f5376i = gVar;
    }

    @Override // Gd.t
    public final p a() {
        return this.f5370c;
    }

    @Override // Gd.t
    public final Integer b() {
        return this.f5369b;
    }

    @Override // Gd.t
    public final long c() {
        return this.f5368a;
    }

    @Override // Gd.t
    public final long d() {
        return this.f5371d;
    }

    @Override // Gd.t
    public final q e() {
        return this.f5376i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        if (this.f5368a != tVar.c()) {
            return false;
        }
        Integer num = this.f5369b;
        if (num == null) {
            if (tVar.b() != null) {
                return false;
            }
        } else if (!num.equals(tVar.b())) {
            return false;
        }
        f fVar = this.f5370c;
        if (fVar == null) {
            if (tVar.a() != null) {
                return false;
            }
        } else if (!fVar.equals(tVar.a())) {
            return false;
        }
        if (this.f5371d != tVar.d()) {
            return false;
        }
        if (!Arrays.equals(this.f5372e, tVar instanceof j ? ((j) tVar).f5372e : tVar.g())) {
            return false;
        }
        String str = this.f5373f;
        if (str == null) {
            if (tVar.h() != null) {
                return false;
            }
        } else if (!str.equals(tVar.h())) {
            return false;
        }
        if (this.f5374g != tVar.i()) {
            return false;
        }
        m mVar = this.f5375h;
        if (mVar == null) {
            if (tVar.f() != null) {
                return false;
            }
        } else if (!mVar.equals(tVar.f())) {
            return false;
        }
        g gVar = this.f5376i;
        if (gVar == null) {
            return tVar.e() == null;
        }
        return gVar.equals(tVar.e());
    }

    @Override // Gd.t
    public final w f() {
        return this.f5375h;
    }

    @Override // Gd.t
    public final byte[] g() {
        return this.f5372e;
    }

    @Override // Gd.t
    public final String h() {
        return this.f5373f;
    }

    public final int hashCode() {
        long j10 = this.f5368a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f5369b;
        int iHashCode = (i10 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        f fVar = this.f5370c;
        int iHashCode2 = (iHashCode ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        long j11 = this.f5371d;
        int iHashCode3 = (((iHashCode2 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f5372e)) * 1000003;
        String str = this.f5373f;
        int iHashCode4 = (iHashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j12 = this.f5374g;
        int i11 = (iHashCode4 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003;
        m mVar = this.f5375h;
        int iHashCode5 = (i11 ^ (mVar == null ? 0 : mVar.hashCode())) * 1000003;
        g gVar = this.f5376i;
        return iHashCode5 ^ (gVar != null ? gVar.hashCode() : 0);
    }

    @Override // Gd.t
    public final long i() {
        return this.f5374g;
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.f5368a + ", eventCode=" + this.f5369b + ", complianceData=" + this.f5370c + ", eventUptimeMs=" + this.f5371d + ", sourceExtension=" + Arrays.toString(this.f5372e) + ", sourceExtensionJsonProto3=" + this.f5373f + ", timezoneOffsetSeconds=" + this.f5374g + ", networkConnectionInfo=" + this.f5375h + ", experimentIds=" + this.f5376i + "}";
    }
}
