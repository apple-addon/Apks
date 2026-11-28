package U0;

import F9.g;
import G4.L;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f21744e = new d(0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f21745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f21746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f21747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f21748d;

    public d(float f10, float f11, float f12, float f13) {
        this.f21745a = f10;
        this.f21746b = f11;
        this.f21747c = f12;
        this.f21748d = f13;
    }

    public static d b(d dVar, float f10, float f11, int i10) {
        if ((i10 & 1) != 0) {
            f10 = dVar.f21745a;
        }
        float f12 = (i10 & 2) != 0 ? dVar.f21746b : Float.NEGATIVE_INFINITY;
        if ((i10 & 4) != 0) {
            f11 = dVar.f21747c;
        }
        return new d(f10, f12, f11, (i10 & 8) != 0 ? dVar.f21748d : Float.POSITIVE_INFINITY);
    }

    public final boolean a(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        return (fIntBitsToFloat >= this.f21745a) & (fIntBitsToFloat < this.f21747c) & (fIntBitsToFloat2 >= this.f21746b) & (fIntBitsToFloat2 < this.f21748d);
    }

    public final long c() {
        float f10 = this.f21747c;
        float f11 = this.f21745a;
        return (((long) Float.floatToRawIntBits(((f10 - f11) / 2.0f) + f11)) << 32) | (((long) Float.floatToRawIntBits(this.f21748d)) & 4294967295L);
    }

    public final long d() {
        float f10 = this.f21747c;
        float f11 = this.f21745a;
        float f12 = ((f10 - f11) / 2.0f) + f11;
        float f13 = this.f21748d;
        float f14 = this.f21746b;
        return (((long) Float.floatToRawIntBits(((f13 - f14) / 2.0f) + f14)) & 4294967295L) | (Float.floatToRawIntBits(f12) << 32);
    }

    public final long e() {
        float f10 = this.f21747c - this.f21745a;
        return (((long) Float.floatToRawIntBits(this.f21748d - this.f21746b)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Float.compare(this.f21745a, dVar.f21745a) == 0 && Float.compare(this.f21746b, dVar.f21746b) == 0 && Float.compare(this.f21747c, dVar.f21747c) == 0 && Float.compare(this.f21748d, dVar.f21748d) == 0;
    }

    public final long f() {
        return (((long) Float.floatToRawIntBits(this.f21745a)) << 32) | (((long) Float.floatToRawIntBits(this.f21746b)) & 4294967295L);
    }

    public final d g(d dVar) {
        return new d(Math.max(this.f21745a, dVar.f21745a), Math.max(this.f21746b, dVar.f21746b), Math.min(this.f21747c, dVar.f21747c), Math.min(this.f21748d, dVar.f21748d));
    }

    public final boolean h() {
        return (this.f21745a >= this.f21747c) | (this.f21746b >= this.f21748d);
    }

    public final int hashCode() {
        return Float.hashCode(this.f21748d) + g.b(this.f21747c, g.b(this.f21746b, Float.hashCode(this.f21745a) * 31, 31), 31);
    }

    public final boolean i(d dVar) {
        return (this.f21745a < dVar.f21747c) & (dVar.f21745a < this.f21747c) & (this.f21746b < dVar.f21748d) & (dVar.f21746b < this.f21748d);
    }

    public final d j(float f10, float f11) {
        return new d(this.f21745a + f10, this.f21746b + f11, this.f21747c + f10, this.f21748d + f11);
    }

    public final d k(long j10) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        return new d(Float.intBitsToFloat(i10) + this.f21745a, Float.intBitsToFloat(i11) + this.f21746b, Float.intBitsToFloat(i10) + this.f21747c, Float.intBitsToFloat(i11) + this.f21748d);
    }

    public final String toString() {
        return "Rect.fromLTRB(" + L.f(this.f21745a) + ", " + L.f(this.f21746b) + ", " + L.f(this.f21747c) + ", " + L.f(this.f21748d) + ')';
    }
}
