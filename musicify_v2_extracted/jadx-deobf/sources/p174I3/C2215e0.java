package p174I3;

import java.util.Objects;
import p112F3.C1255m;
import p360R3.InterfaceC4999v;

/* JADX INFO: renamed from: I3.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2215e0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4999v.b f7115a;

    /* JADX INFO: renamed from: b */
    public final long f7116b;

    /* JADX INFO: renamed from: c */
    public final long f7117c;

    /* JADX INFO: renamed from: d */
    public final long f7118d;

    /* JADX INFO: renamed from: e */
    public final long f7119e;

    /* JADX INFO: renamed from: f */
    public final long f7120f;

    /* JADX INFO: renamed from: g */
    public final boolean f7121g;

    /* JADX INFO: renamed from: h */
    public final boolean f7122h;

    /* JADX INFO: renamed from: i */
    public final boolean f7123i;

    /* JADX INFO: renamed from: j */
    public final boolean f7124j;

    /* JADX INFO: renamed from: k */
    public final boolean f7125k;

    public C2215e0(InterfaceC4999v.b bVar, long j10, long j11, long j12, long j13, long j14, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        boolean z15 = true;
        C1255m.m2200n(!z14 || z12);
        C1255m.m2200n(!z13 || z12);
        if (z11 && (z12 || z13 || z14)) {
            z15 = false;
        }
        C1255m.m2200n(z15);
        this.f7115a = bVar;
        this.f7116b = j10;
        this.f7117c = j11;
        this.f7118d = j12;
        this.f7119e = j13;
        this.f7120f = j14;
        this.f7121g = z10;
        this.f7122h = z11;
        this.f7123i = z12;
        this.f7124j = z13;
        this.f7125k = z14;
    }

    /* JADX INFO: renamed from: a */
    public final C2215e0 m3592a(long j10) {
        if (j10 == this.f7118d) {
            return this;
        }
        return new C2215e0(this.f7115a, this.f7116b, this.f7117c, j10, this.f7119e, this.f7120f, this.f7121g, this.f7122h, this.f7123i, this.f7124j, this.f7125k);
    }

    /* JADX INFO: renamed from: b */
    public final C2215e0 m3593b(long j10, long j11) {
        if (j10 == this.f7116b && j11 == this.f7117c) {
            return this;
        }
        return new C2215e0(this.f7115a, j10, j11, this.f7118d, this.f7119e, this.f7120f, this.f7121g, this.f7122h, this.f7123i, this.f7124j, this.f7125k);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C2215e0.class == obj.getClass()) {
            C2215e0 c2215e0 = (C2215e0) obj;
            if (this.f7116b == c2215e0.f7116b && this.f7118d == c2215e0.f7118d && this.f7119e == c2215e0.f7119e && this.f7120f == c2215e0.f7120f && this.f7121g == c2215e0.f7121g && this.f7122h == c2215e0.f7122h && this.f7123i == c2215e0.f7123i && this.f7124j == c2215e0.f7124j && this.f7125k == c2215e0.f7125k && Objects.equals(this.f7115a, c2215e0.f7115a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((((((((this.f7115a.hashCode() + 527) * 31) + ((int) this.f7116b)) * 31) + ((int) this.f7118d)) * 31) + ((int) this.f7119e)) * 31) + ((int) this.f7120f)) * 31) + (this.f7121g ? 1 : 0)) * 31) + (this.f7122h ? 1 : 0)) * 31) + (this.f7123i ? 1 : 0)) * 31) + (this.f7124j ? 1 : 0)) * 31) + (this.f7125k ? 1 : 0);
    }
}
