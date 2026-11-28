package p143Gd;

import java.util.Arrays;

/* JADX INFO: renamed from: Gd.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1651j extends AbstractC1661t {

    /* JADX INFO: renamed from: a */
    public final long f5409a;

    /* JADX INFO: renamed from: b */
    public final Integer f5410b;

    /* JADX INFO: renamed from: c */
    public final C1647f f5411c;

    /* JADX INFO: renamed from: d */
    public final long f5412d;

    /* JADX INFO: renamed from: e */
    public final byte[] f5413e;

    /* JADX INFO: renamed from: f */
    public final String f5414f;

    /* JADX INFO: renamed from: g */
    public final long f5415g;

    /* JADX INFO: renamed from: h */
    public final C1654m f5416h;

    /* JADX INFO: renamed from: i */
    public final C1648g f5417i;

    /* JADX INFO: renamed from: Gd.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC1661t.a {

        /* JADX INFO: renamed from: a */
        public Long f5418a;

        /* JADX INFO: renamed from: b */
        public Integer f5419b;

        /* JADX INFO: renamed from: c */
        public C1647f f5420c;

        /* JADX INFO: renamed from: d */
        public Long f5421d;

        /* JADX INFO: renamed from: e */
        public byte[] f5422e;

        /* JADX INFO: renamed from: f */
        public String f5423f;

        /* JADX INFO: renamed from: g */
        public Long f5424g;

        /* JADX INFO: renamed from: h */
        public C1654m f5425h;

        /* JADX INFO: renamed from: i */
        public C1648g f5426i;
    }

    public C1651j(long j10, Integer num, C1647f c1647f, long j11, byte[] bArr, String str, long j12, C1654m c1654m, C1648g c1648g) {
        this.f5409a = j10;
        this.f5410b = num;
        this.f5411c = c1647f;
        this.f5412d = j11;
        this.f5413e = bArr;
        this.f5414f = str;
        this.f5415g = j12;
        this.f5416h = c1654m;
        this.f5417i = c1648g;
    }

    @Override // p143Gd.AbstractC1661t
    /* JADX INFO: renamed from: a */
    public final AbstractC1657p mo2774a() {
        return this.f5411c;
    }

    @Override // p143Gd.AbstractC1661t
    /* JADX INFO: renamed from: b */
    public final Integer mo2775b() {
        return this.f5410b;
    }

    @Override // p143Gd.AbstractC1661t
    /* JADX INFO: renamed from: c */
    public final long mo2776c() {
        return this.f5409a;
    }

    @Override // p143Gd.AbstractC1661t
    /* JADX INFO: renamed from: d */
    public final long mo2777d() {
        return this.f5412d;
    }

    @Override // p143Gd.AbstractC1661t
    /* JADX INFO: renamed from: e */
    public final AbstractC1658q mo2778e() {
        return this.f5417i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1661t)) {
            return false;
        }
        AbstractC1661t abstractC1661t = (AbstractC1661t) obj;
        if (this.f5409a != abstractC1661t.mo2776c()) {
            return false;
        }
        Integer num = this.f5410b;
        if (num == null) {
            if (abstractC1661t.mo2775b() != null) {
                return false;
            }
        } else if (!num.equals(abstractC1661t.mo2775b())) {
            return false;
        }
        C1647f c1647f = this.f5411c;
        if (c1647f == null) {
            if (abstractC1661t.mo2774a() != null) {
                return false;
            }
        } else if (!c1647f.equals(abstractC1661t.mo2774a())) {
            return false;
        }
        if (this.f5412d != abstractC1661t.mo2777d()) {
            return false;
        }
        if (!Arrays.equals(this.f5413e, abstractC1661t instanceof C1651j ? ((C1651j) abstractC1661t).f5413e : abstractC1661t.mo2780g())) {
            return false;
        }
        String str = this.f5414f;
        if (str == null) {
            if (abstractC1661t.mo2781h() != null) {
                return false;
            }
        } else if (!str.equals(abstractC1661t.mo2781h())) {
            return false;
        }
        if (this.f5415g != abstractC1661t.mo2782i()) {
            return false;
        }
        C1654m c1654m = this.f5416h;
        if (c1654m == null) {
            if (abstractC1661t.mo2779f() != null) {
                return false;
            }
        } else if (!c1654m.equals(abstractC1661t.mo2779f())) {
            return false;
        }
        C1648g c1648g = this.f5417i;
        if (c1648g == null) {
            return abstractC1661t.mo2778e() == null;
        }
        return c1648g.equals(abstractC1661t.mo2778e());
    }

    @Override // p143Gd.AbstractC1661t
    /* JADX INFO: renamed from: f */
    public final AbstractC1664w mo2779f() {
        return this.f5416h;
    }

    @Override // p143Gd.AbstractC1661t
    /* JADX INFO: renamed from: g */
    public final byte[] mo2780g() {
        return this.f5413e;
    }

    @Override // p143Gd.AbstractC1661t
    /* JADX INFO: renamed from: h */
    public final String mo2781h() {
        return this.f5414f;
    }

    public final int hashCode() {
        long j10 = this.f5409a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f5410b;
        int iHashCode = (i10 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        C1647f c1647f = this.f5411c;
        int iHashCode2 = (iHashCode ^ (c1647f == null ? 0 : c1647f.hashCode())) * 1000003;
        long j11 = this.f5412d;
        int iHashCode3 = (((iHashCode2 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f5413e)) * 1000003;
        String str = this.f5414f;
        int iHashCode4 = (iHashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j12 = this.f5415g;
        int i11 = (iHashCode4 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003;
        C1654m c1654m = this.f5416h;
        int iHashCode5 = (i11 ^ (c1654m == null ? 0 : c1654m.hashCode())) * 1000003;
        C1648g c1648g = this.f5417i;
        return iHashCode5 ^ (c1648g != null ? c1648g.hashCode() : 0);
    }

    @Override // p143Gd.AbstractC1661t
    /* JADX INFO: renamed from: i */
    public final long mo2782i() {
        return this.f5415g;
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.f5409a + ", eventCode=" + this.f5410b + ", complianceData=" + this.f5411c + ", eventUptimeMs=" + this.f5412d + ", sourceExtension=" + Arrays.toString(this.f5413e) + ", sourceExtensionJsonProto3=" + this.f5414f + ", timezoneOffsetSeconds=" + this.f5415g + ", networkConnectionInfo=" + this.f5416h + ", experimentIds=" + this.f5417i + "}";
    }
}
