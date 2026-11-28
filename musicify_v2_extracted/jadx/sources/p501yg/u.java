package p501yg;

import A3.f;
import F9.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends F.e.d.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Double f85600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f85601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f85602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f85603d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f85604e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f85605f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends F.e.d.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Double f85606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f85607b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f85608c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f85609d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f85610e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f85611f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public byte f85612g;

        public final u a() {
            if (this.f85612g == 31) {
                return new u(this.f85606a, this.f85607b, this.f85608c, this.f85609d, this.f85610e, this.f85611f);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f85612g & 1) == 0) {
                sb2.append(" batteryVelocity");
            }
            if ((this.f85612g & 2) == 0) {
                sb2.append(" proximityOn");
            }
            if ((this.f85612g & 4) == 0) {
                sb2.append(" orientation");
            }
            if ((this.f85612g & 8) == 0) {
                sb2.append(" ramUsed");
            }
            if ((this.f85612g & 16) == 0) {
                sb2.append(" diskUsed");
            }
            throw new IllegalStateException(f.d("Missing required properties:", sb2));
        }
    }

    public u(Double d10, int i10, boolean z10, int i11, long j10, long j11) {
        this.f85600a = d10;
        this.f85601b = i10;
        this.f85602c = z10;
        this.f85603d = i11;
        this.f85604e = j10;
        this.f85605f = j11;
    }

    @Override // yg.F.e.d.c
    public final Double a() {
        return this.f85600a;
    }

    @Override // yg.F.e.d.c
    public final int b() {
        return this.f85601b;
    }

    @Override // yg.F.e.d.c
    public final long c() {
        return this.f85605f;
    }

    @Override // yg.F.e.d.c
    public final int d() {
        return this.f85603d;
    }

    @Override // yg.F.e.d.c
    public final long e() {
        return this.f85604e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof F.e.d.c)) {
            return false;
        }
        F.e.d.c cVar = (F.e.d.c) obj;
        Double d10 = this.f85600a;
        if (d10 == null) {
            if (cVar.a() != null) {
                return false;
            }
        } else if (!d10.equals(cVar.a())) {
            return false;
        }
        return this.f85601b == cVar.b() && this.f85602c == cVar.f() && this.f85603d == cVar.d() && this.f85604e == cVar.e() && this.f85605f == cVar.c();
    }

    @Override // yg.F.e.d.c
    public final boolean f() {
        return this.f85602c;
    }

    public final int hashCode() {
        Double d10 = this.f85600a;
        int iHashCode = ((((((((d10 == null ? 0 : d10.hashCode()) ^ 1000003) * 1000003) ^ this.f85601b) * 1000003) ^ (this.f85602c ? 1231 : 1237)) * 1000003) ^ this.f85603d) * 1000003;
        long j10 = this.f85604e;
        long j11 = this.f85605f;
        return ((int) (j11 ^ (j11 >>> 32))) ^ ((iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Device{batteryLevel=");
        sb2.append(this.f85600a);
        sb2.append(", batteryVelocity=");
        sb2.append(this.f85601b);
        sb2.append(", proximityOn=");
        sb2.append(this.f85602c);
        sb2.append(", orientation=");
        sb2.append(this.f85603d);
        sb2.append(", ramUsed=");
        sb2.append(this.f85604e);
        sb2.append(", diskUsed=");
        return k.b(this.f85605f, "}", sb2);
    }
}
