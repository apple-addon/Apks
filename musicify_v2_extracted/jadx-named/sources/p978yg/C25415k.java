package p978yg;

import p003A3.C0051f;
import p195J3.C2446B;

/* JADX INFO: renamed from: yg.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25415k extends AbstractC25403F.e.c {

    /* JADX INFO: renamed from: a */
    public final int f87414a;

    /* JADX INFO: renamed from: b */
    public final String f87415b;

    /* JADX INFO: renamed from: c */
    public final int f87416c;

    /* JADX INFO: renamed from: d */
    public final long f87417d;

    /* JADX INFO: renamed from: e */
    public final long f87418e;

    /* JADX INFO: renamed from: f */
    public final boolean f87419f;

    /* JADX INFO: renamed from: g */
    public final int f87420g;

    /* JADX INFO: renamed from: h */
    public final String f87421h;

    /* JADX INFO: renamed from: i */
    public final String f87422i;

    /* JADX INFO: renamed from: yg.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC25403F.e.c.a {

        /* JADX INFO: renamed from: a */
        public int f87423a;

        /* JADX INFO: renamed from: b */
        public String f87424b;

        /* JADX INFO: renamed from: c */
        public int f87425c;

        /* JADX INFO: renamed from: d */
        public long f87426d;

        /* JADX INFO: renamed from: e */
        public long f87427e;

        /* JADX INFO: renamed from: f */
        public boolean f87428f;

        /* JADX INFO: renamed from: g */
        public int f87429g;

        /* JADX INFO: renamed from: h */
        public String f87430h;

        /* JADX INFO: renamed from: i */
        public String f87431i;

        /* JADX INFO: renamed from: j */
        public byte f87432j;

        /* JADX INFO: renamed from: a */
        public final C25415k m31562a() {
            String str;
            String str2;
            String str3;
            if (this.f87432j == 63 && (str = this.f87424b) != null && (str2 = this.f87430h) != null && (str3 = this.f87431i) != null) {
                return new C25415k(this.f87423a, str, this.f87425c, this.f87426d, this.f87427e, this.f87428f, this.f87429g, str2, str3);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f87432j & 1) == 0) {
                sb2.append(" arch");
            }
            if (this.f87424b == null) {
                sb2.append(" model");
            }
            if ((this.f87432j & 2) == 0) {
                sb2.append(" cores");
            }
            if ((this.f87432j & 4) == 0) {
                sb2.append(" ram");
            }
            if ((this.f87432j & 8) == 0) {
                sb2.append(" diskSpace");
            }
            if ((this.f87432j & 16) == 0) {
                sb2.append(" simulator");
            }
            if ((this.f87432j & 32) == 0) {
                sb2.append(" state");
            }
            if (this.f87430h == null) {
                sb2.append(" manufacturer");
            }
            if (this.f87431i == null) {
                sb2.append(" modelClass");
            }
            throw new IllegalStateException(C0051f.m133d("Missing required properties:", sb2));
        }
    }

    public C25415k(int i10, String str, int i11, long j10, long j11, boolean z10, int i12, String str2, String str3) {
        this.f87414a = i10;
        this.f87415b = str;
        this.f87416c = i11;
        this.f87417d = j10;
        this.f87418e = j11;
        this.f87419f = z10;
        this.f87420g = i12;
        this.f87421h = str2;
        this.f87422i = str3;
    }

    @Override // p978yg.AbstractC25403F.e.c
    /* JADX INFO: renamed from: a */
    public final int mo31489a() {
        return this.f87414a;
    }

    @Override // p978yg.AbstractC25403F.e.c
    /* JADX INFO: renamed from: b */
    public final int mo31490b() {
        return this.f87416c;
    }

    @Override // p978yg.AbstractC25403F.e.c
    /* JADX INFO: renamed from: c */
    public final long mo31491c() {
        return this.f87418e;
    }

    @Override // p978yg.AbstractC25403F.e.c
    /* JADX INFO: renamed from: d */
    public final String mo31492d() {
        return this.f87421h;
    }

    @Override // p978yg.AbstractC25403F.e.c
    /* JADX INFO: renamed from: e */
    public final String mo31493e() {
        return this.f87415b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC25403F.e.c)) {
            return false;
        }
        AbstractC25403F.e.c cVar = (AbstractC25403F.e.c) obj;
        return this.f87414a == cVar.mo31489a() && this.f87415b.equals(cVar.mo31493e()) && this.f87416c == cVar.mo31490b() && this.f87417d == cVar.mo31495g() && this.f87418e == cVar.mo31491c() && this.f87419f == cVar.mo31497i() && this.f87420g == cVar.mo31496h() && this.f87421h.equals(cVar.mo31492d()) && this.f87422i.equals(cVar.mo31494f());
    }

    @Override // p978yg.AbstractC25403F.e.c
    /* JADX INFO: renamed from: f */
    public final String mo31494f() {
        return this.f87422i;
    }

    @Override // p978yg.AbstractC25403F.e.c
    /* JADX INFO: renamed from: g */
    public final long mo31495g() {
        return this.f87417d;
    }

    @Override // p978yg.AbstractC25403F.e.c
    /* JADX INFO: renamed from: h */
    public final int mo31496h() {
        return this.f87420g;
    }

    public final int hashCode() {
        int iHashCode = (((((this.f87414a ^ 1000003) * 1000003) ^ this.f87415b.hashCode()) * 1000003) ^ this.f87416c) * 1000003;
        long j10 = this.f87417d;
        int i10 = (iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f87418e;
        return this.f87422i.hashCode() ^ ((((((((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ (this.f87419f ? 1231 : 1237)) * 1000003) ^ this.f87420g) * 1000003) ^ this.f87421h.hashCode()) * 1000003);
    }

    @Override // p978yg.AbstractC25403F.e.c
    /* JADX INFO: renamed from: i */
    public final boolean mo31497i() {
        return this.f87419f;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Device{arch=");
        sb2.append(this.f87414a);
        sb2.append(", model=");
        sb2.append(this.f87415b);
        sb2.append(", cores=");
        sb2.append(this.f87416c);
        sb2.append(", ram=");
        sb2.append(this.f87417d);
        sb2.append(", diskSpace=");
        sb2.append(this.f87418e);
        sb2.append(", simulator=");
        sb2.append(this.f87419f);
        sb2.append(", state=");
        sb2.append(this.f87420g);
        sb2.append(", manufacturer=");
        sb2.append(this.f87421h);
        sb2.append(", modelClass=");
        return C2446B.m3847a(sb2, this.f87422i, "}");
    }
}
