package p419U0;

import p118F9.C1361g;
import p134G4.C1516L;

/* JADX INFO: renamed from: U0.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6544d {

    /* JADX INFO: renamed from: e */
    public static final C6544d f22020e = new C6544d(0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: a */
    public final float f22021a;

    /* JADX INFO: renamed from: b */
    public final float f22022b;

    /* JADX INFO: renamed from: c */
    public final float f22023c;

    /* JADX INFO: renamed from: d */
    public final float f22024d;

    public C6544d(float f10, float f11, float f12, float f13) {
        this.f22021a = f10;
        this.f22022b = f11;
        this.f22023c = f12;
        this.f22024d = f13;
    }

    /* JADX INFO: renamed from: b */
    public static C6544d m8819b(C6544d c6544d, float f10, float f11, int i10) {
        if ((i10 & 1) != 0) {
            f10 = c6544d.f22021a;
        }
        float f12 = (i10 & 2) != 0 ? c6544d.f22022b : Float.NEGATIVE_INFINITY;
        if ((i10 & 4) != 0) {
            f11 = c6544d.f22023c;
        }
        return new C6544d(f10, f12, f11, (i10 & 8) != 0 ? c6544d.f22024d : Float.POSITIVE_INFINITY);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m8820a(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        return (fIntBitsToFloat >= this.f22021a) & (fIntBitsToFloat < this.f22023c) & (fIntBitsToFloat2 >= this.f22022b) & (fIntBitsToFloat2 < this.f22024d);
    }

    /* JADX INFO: renamed from: c */
    public final long m8821c() {
        float f10 = this.f22023c;
        float f11 = this.f22021a;
        return (((long) Float.floatToRawIntBits(((f10 - f11) / 2.0f) + f11)) << 32) | (((long) Float.floatToRawIntBits(this.f22024d)) & 4294967295L);
    }

    /* JADX INFO: renamed from: d */
    public final long m8822d() {
        float f10 = this.f22023c;
        float f11 = this.f22021a;
        float f12 = ((f10 - f11) / 2.0f) + f11;
        float f13 = this.f22024d;
        float f14 = this.f22022b;
        return (((long) Float.floatToRawIntBits(((f13 - f14) / 2.0f) + f14)) & 4294967295L) | (Float.floatToRawIntBits(f12) << 32);
    }

    /* JADX INFO: renamed from: e */
    public final long m8823e() {
        float f10 = this.f22023c - this.f22021a;
        return (((long) Float.floatToRawIntBits(this.f22024d - this.f22022b)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6544d)) {
            return false;
        }
        C6544d c6544d = (C6544d) obj;
        return Float.compare(this.f22021a, c6544d.f22021a) == 0 && Float.compare(this.f22022b, c6544d.f22022b) == 0 && Float.compare(this.f22023c, c6544d.f22023c) == 0 && Float.compare(this.f22024d, c6544d.f22024d) == 0;
    }

    /* JADX INFO: renamed from: f */
    public final long m8824f() {
        return (((long) Float.floatToRawIntBits(this.f22021a)) << 32) | (((long) Float.floatToRawIntBits(this.f22022b)) & 4294967295L);
    }

    /* JADX INFO: renamed from: g */
    public final C6544d m8825g(C6544d c6544d) {
        return new C6544d(Math.max(this.f22021a, c6544d.f22021a), Math.max(this.f22022b, c6544d.f22022b), Math.min(this.f22023c, c6544d.f22023c), Math.min(this.f22024d, c6544d.f22024d));
    }

    /* JADX INFO: renamed from: h */
    public final boolean m8826h() {
        return (this.f22021a >= this.f22023c) | (this.f22022b >= this.f22024d);
    }

    public final int hashCode() {
        return Float.hashCode(this.f22024d) + C1361g.m2290b(this.f22023c, C1361g.m2290b(this.f22022b, Float.hashCode(this.f22021a) * 31, 31), 31);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m8827i(C6544d c6544d) {
        return (this.f22021a < c6544d.f22023c) & (c6544d.f22021a < this.f22023c) & (this.f22022b < c6544d.f22024d) & (c6544d.f22022b < this.f22024d);
    }

    /* JADX INFO: renamed from: j */
    public final C6544d m8828j(float f10, float f11) {
        return new C6544d(this.f22021a + f10, this.f22022b + f11, this.f22023c + f10, this.f22024d + f11);
    }

    /* JADX INFO: renamed from: k */
    public final C6544d m8829k(long j10) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        return new C6544d(Float.intBitsToFloat(i10) + this.f22021a, Float.intBitsToFloat(i11) + this.f22022b, Float.intBitsToFloat(i10) + this.f22023c, Float.intBitsToFloat(i11) + this.f22024d);
    }

    public final String toString() {
        return "Rect.fromLTRB(" + C1516L.m2617f(this.f22021a) + ", " + C1516L.m2617f(this.f22022b) + ", " + C1516L.m2617f(this.f22023c) + ", " + C1516L.m2617f(this.f22024d) + ')';
    }
}
