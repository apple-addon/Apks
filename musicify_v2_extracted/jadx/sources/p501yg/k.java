package p501yg;

import A3.f;
import J3.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends F.e.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f85513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f85514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f85515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f85516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f85517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f85518f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f85519g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f85520h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f85521i;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends F.e.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f85522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f85523b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f85524c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f85525d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f85526e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f85527f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f85528g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f85529h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public String f85530i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public byte f85531j;

        public final k a() {
            String str;
            String str2;
            String str3;
            if (this.f85531j == 63 && (str = this.f85523b) != null && (str2 = this.f85529h) != null && (str3 = this.f85530i) != null) {
                return new k(this.f85522a, str, this.f85524c, this.f85525d, this.f85526e, this.f85527f, this.f85528g, str2, str3);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f85531j & 1) == 0) {
                sb2.append(" arch");
            }
            if (this.f85523b == null) {
                sb2.append(" model");
            }
            if ((this.f85531j & 2) == 0) {
                sb2.append(" cores");
            }
            if ((this.f85531j & 4) == 0) {
                sb2.append(" ram");
            }
            if ((this.f85531j & 8) == 0) {
                sb2.append(" diskSpace");
            }
            if ((this.f85531j & 16) == 0) {
                sb2.append(" simulator");
            }
            if ((this.f85531j & 32) == 0) {
                sb2.append(" state");
            }
            if (this.f85529h == null) {
                sb2.append(" manufacturer");
            }
            if (this.f85530i == null) {
                sb2.append(" modelClass");
            }
            throw new IllegalStateException(f.d("Missing required properties:", sb2));
        }
    }

    public k(int i10, String str, int i11, long j10, long j11, boolean z10, int i12, String str2, String str3) {
        this.f85513a = i10;
        this.f85514b = str;
        this.f85515c = i11;
        this.f85516d = j10;
        this.f85517e = j11;
        this.f85518f = z10;
        this.f85519g = i12;
        this.f85520h = str2;
        this.f85521i = str3;
    }

    @Override // yg.F.e.c
    public final int a() {
        return this.f85513a;
    }

    @Override // yg.F.e.c
    public final int b() {
        return this.f85515c;
    }

    @Override // yg.F.e.c
    public final long c() {
        return this.f85517e;
    }

    @Override // yg.F.e.c
    public final String d() {
        return this.f85520h;
    }

    @Override // yg.F.e.c
    public final String e() {
        return this.f85514b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof F.e.c)) {
            return false;
        }
        F.e.c cVar = (F.e.c) obj;
        return this.f85513a == cVar.a() && this.f85514b.equals(cVar.e()) && this.f85515c == cVar.b() && this.f85516d == cVar.g() && this.f85517e == cVar.c() && this.f85518f == cVar.i() && this.f85519g == cVar.h() && this.f85520h.equals(cVar.d()) && this.f85521i.equals(cVar.f());
    }

    @Override // yg.F.e.c
    public final String f() {
        return this.f85521i;
    }

    @Override // yg.F.e.c
    public final long g() {
        return this.f85516d;
    }

    @Override // yg.F.e.c
    public final int h() {
        return this.f85519g;
    }

    public final int hashCode() {
        int iHashCode = (((((this.f85513a ^ 1000003) * 1000003) ^ this.f85514b.hashCode()) * 1000003) ^ this.f85515c) * 1000003;
        long j10 = this.f85516d;
        int i10 = (iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f85517e;
        return this.f85521i.hashCode() ^ ((((((((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ (this.f85518f ? 1231 : 1237)) * 1000003) ^ this.f85519g) * 1000003) ^ this.f85520h.hashCode()) * 1000003);
    }

    @Override // yg.F.e.c
    public final boolean i() {
        return this.f85518f;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Device{arch=");
        sb2.append(this.f85513a);
        sb2.append(", model=");
        sb2.append(this.f85514b);
        sb2.append(", cores=");
        sb2.append(this.f85515c);
        sb2.append(", ram=");
        sb2.append(this.f85516d);
        sb2.append(", diskSpace=");
        sb2.append(this.f85517e);
        sb2.append(", simulator=");
        sb2.append(this.f85518f);
        sb2.append(", state=");
        sb2.append(this.f85519g);
        sb2.append(", manufacturer=");
        sb2.append(this.f85520h);
        sb2.append(", modelClass=");
        return B.a(sb2, this.f85521i, "}");
    }
}
