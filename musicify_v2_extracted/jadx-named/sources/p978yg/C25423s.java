package p978yg;

import p003A3.C0051f;
import p138G8.C1592m;

/* JADX INFO: renamed from: yg.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25423s extends AbstractC25403F.e.d.a.b.AbstractC26297d.AbstractC26298a {

    /* JADX INFO: renamed from: a */
    public final long f87481a;

    /* JADX INFO: renamed from: b */
    public final String f87482b;

    /* JADX INFO: renamed from: c */
    public final String f87483c;

    /* JADX INFO: renamed from: d */
    public final long f87484d;

    /* JADX INFO: renamed from: e */
    public final int f87485e;

    /* JADX INFO: renamed from: yg.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC25403F.e.d.a.b.AbstractC26297d.AbstractC26298a.AbstractC26299a {

        /* JADX INFO: renamed from: a */
        public long f87486a;

        /* JADX INFO: renamed from: b */
        public String f87487b;

        /* JADX INFO: renamed from: c */
        public String f87488c;

        /* JADX INFO: renamed from: d */
        public long f87489d;

        /* JADX INFO: renamed from: e */
        public int f87490e;

        /* JADX INFO: renamed from: f */
        public byte f87491f;

        /* JADX INFO: renamed from: a */
        public final C25423s m31565a() {
            String str;
            if (this.f87491f == 7 && (str = this.f87487b) != null) {
                return new C25423s(this.f87486a, str, this.f87488c, this.f87489d, this.f87490e);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f87491f & 1) == 0) {
                sb2.append(" pc");
            }
            if (this.f87487b == null) {
                sb2.append(" symbol");
            }
            if ((this.f87491f & 2) == 0) {
                sb2.append(" offset");
            }
            if ((this.f87491f & 4) == 0) {
                sb2.append(" importance");
            }
            throw new IllegalStateException(C0051f.m133d("Missing required properties:", sb2));
        }
    }

    public C25423s(long j10, String str, String str2, long j11, int i10) {
        this.f87481a = j10;
        this.f87482b = str;
        this.f87483c = str2;
        this.f87484d = j11;
        this.f87485e = i10;
    }

    @Override // p978yg.AbstractC25403F.e.d.a.b.AbstractC26297d.AbstractC26298a
    /* JADX INFO: renamed from: a */
    public final String mo31532a() {
        return this.f87483c;
    }

    @Override // p978yg.AbstractC25403F.e.d.a.b.AbstractC26297d.AbstractC26298a
    /* JADX INFO: renamed from: b */
    public final int mo31533b() {
        return this.f87485e;
    }

    @Override // p978yg.AbstractC25403F.e.d.a.b.AbstractC26297d.AbstractC26298a
    /* JADX INFO: renamed from: c */
    public final long mo31534c() {
        return this.f87484d;
    }

    @Override // p978yg.AbstractC25403F.e.d.a.b.AbstractC26297d.AbstractC26298a
    /* JADX INFO: renamed from: d */
    public final long mo31535d() {
        return this.f87481a;
    }

    @Override // p978yg.AbstractC25403F.e.d.a.b.AbstractC26297d.AbstractC26298a
    /* JADX INFO: renamed from: e */
    public final String mo31536e() {
        return this.f87482b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC25403F.e.d.a.b.AbstractC26297d.AbstractC26298a)) {
            return false;
        }
        AbstractC25403F.e.d.a.b.AbstractC26297d.AbstractC26298a abstractC26298a = (AbstractC25403F.e.d.a.b.AbstractC26297d.AbstractC26298a) obj;
        if (this.f87481a != abstractC26298a.mo31535d() || !this.f87482b.equals(abstractC26298a.mo31536e())) {
            return false;
        }
        String str = this.f87483c;
        if (str == null) {
            if (abstractC26298a.mo31532a() != null) {
                return false;
            }
        } else if (!str.equals(abstractC26298a.mo31532a())) {
            return false;
        }
        return this.f87484d == abstractC26298a.mo31534c() && this.f87485e == abstractC26298a.mo31533b();
    }

    public final int hashCode() {
        long j10 = this.f87481a;
        int iHashCode = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f87482b.hashCode()) * 1000003;
        String str = this.f87483c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j11 = this.f87484d;
        return this.f87485e ^ ((iHashCode2 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Frame{pc=");
        sb2.append(this.f87481a);
        sb2.append(", symbol=");
        sb2.append(this.f87482b);
        sb2.append(", file=");
        sb2.append(this.f87483c);
        sb2.append(", offset=");
        sb2.append(this.f87484d);
        sb2.append(", importance=");
        return C1592m.m2677b(this.f87485e, "}", sb2);
    }
}
