package p978yg;

import p003A3.C0051f;
import p118F9.C1365k;

/* JADX INFO: renamed from: yg.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25425u extends AbstractC25403F.e.d.c {

    /* JADX INFO: renamed from: a */
    public final Double f87501a;

    /* JADX INFO: renamed from: b */
    public final int f87502b;

    /* JADX INFO: renamed from: c */
    public final boolean f87503c;

    /* JADX INFO: renamed from: d */
    public final int f87504d;

    /* JADX INFO: renamed from: e */
    public final long f87505e;

    /* JADX INFO: renamed from: f */
    public final long f87506f;

    /* JADX INFO: renamed from: yg.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC25403F.e.d.c.a {

        /* JADX INFO: renamed from: a */
        public Double f87507a;

        /* JADX INFO: renamed from: b */
        public int f87508b;

        /* JADX INFO: renamed from: c */
        public boolean f87509c;

        /* JADX INFO: renamed from: d */
        public int f87510d;

        /* JADX INFO: renamed from: e */
        public long f87511e;

        /* JADX INFO: renamed from: f */
        public long f87512f;

        /* JADX INFO: renamed from: g */
        public byte f87513g;

        /* JADX INFO: renamed from: a */
        public final C25425u m31567a() {
            if (this.f87513g == 31) {
                return new C25425u(this.f87507a, this.f87508b, this.f87509c, this.f87510d, this.f87511e, this.f87512f);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f87513g & 1) == 0) {
                sb2.append(" batteryVelocity");
            }
            if ((this.f87513g & 2) == 0) {
                sb2.append(" proximityOn");
            }
            if ((this.f87513g & 4) == 0) {
                sb2.append(" orientation");
            }
            if ((this.f87513g & 8) == 0) {
                sb2.append(" ramUsed");
            }
            if ((this.f87513g & 16) == 0) {
                sb2.append(" diskUsed");
            }
            throw new IllegalStateException(C0051f.m133d("Missing required properties:", sb2));
        }
    }

    public C25425u(Double d10, int i10, boolean z10, int i11, long j10, long j11) {
        this.f87501a = d10;
        this.f87502b = i10;
        this.f87503c = z10;
        this.f87504d = i11;
        this.f87505e = j10;
        this.f87506f = j11;
    }

    @Override // p978yg.AbstractC25403F.e.d.c
    /* JADX INFO: renamed from: a */
    public final Double mo31541a() {
        return this.f87501a;
    }

    @Override // p978yg.AbstractC25403F.e.d.c
    /* JADX INFO: renamed from: b */
    public final int mo31542b() {
        return this.f87502b;
    }

    @Override // p978yg.AbstractC25403F.e.d.c
    /* JADX INFO: renamed from: c */
    public final long mo31543c() {
        return this.f87506f;
    }

    @Override // p978yg.AbstractC25403F.e.d.c
    /* JADX INFO: renamed from: d */
    public final int mo31544d() {
        return this.f87504d;
    }

    @Override // p978yg.AbstractC25403F.e.d.c
    /* JADX INFO: renamed from: e */
    public final long mo31545e() {
        return this.f87505e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC25403F.e.d.c)) {
            return false;
        }
        AbstractC25403F.e.d.c cVar = (AbstractC25403F.e.d.c) obj;
        Double d10 = this.f87501a;
        if (d10 == null) {
            if (cVar.mo31541a() != null) {
                return false;
            }
        } else if (!d10.equals(cVar.mo31541a())) {
            return false;
        }
        return this.f87502b == cVar.mo31542b() && this.f87503c == cVar.mo31546f() && this.f87504d == cVar.mo31544d() && this.f87505e == cVar.mo31545e() && this.f87506f == cVar.mo31543c();
    }

    @Override // p978yg.AbstractC25403F.e.d.c
    /* JADX INFO: renamed from: f */
    public final boolean mo31546f() {
        return this.f87503c;
    }

    public final int hashCode() {
        Double d10 = this.f87501a;
        int iHashCode = ((((((((d10 == null ? 0 : d10.hashCode()) ^ 1000003) * 1000003) ^ this.f87502b) * 1000003) ^ (this.f87503c ? 1231 : 1237)) * 1000003) ^ this.f87504d) * 1000003;
        long j10 = this.f87505e;
        long j11 = this.f87506f;
        return ((int) (j11 ^ (j11 >>> 32))) ^ ((iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Device{batteryLevel=");
        sb2.append(this.f87501a);
        sb2.append(", batteryVelocity=");
        sb2.append(this.f87502b);
        sb2.append(", proximityOn=");
        sb2.append(this.f87503c);
        sb2.append(", orientation=");
        sb2.append(this.f87504d);
        sb2.append(", ramUsed=");
        sb2.append(this.f87505e);
        sb2.append(", diskUsed=");
        return C1365k.m2298b(this.f87506f, "}", sb2);
    }
}
