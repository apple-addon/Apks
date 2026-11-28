package p419U0;

import p134G4.C1516L;

/* JADX INFO: renamed from: U0.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6542b {

    /* JADX INFO: renamed from: a */
    public float f22015a = 0.0f;

    /* JADX INFO: renamed from: b */
    public float f22016b = 0.0f;

    /* JADX INFO: renamed from: c */
    public float f22017c = 0.0f;

    /* JADX INFO: renamed from: d */
    public float f22018d = 0.0f;

    /* JADX INFO: renamed from: a */
    public final void m8808a(float f10, float f11, float f12, float f13) {
        this.f22015a = Math.max(f10, this.f22015a);
        this.f22016b = Math.max(f11, this.f22016b);
        this.f22017c = Math.min(f12, this.f22017c);
        this.f22018d = Math.min(f13, this.f22018d);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m8809b() {
        return (this.f22015a >= this.f22017c) | (this.f22016b >= this.f22018d);
    }

    /* JADX INFO: renamed from: c */
    public final void m8810c(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        this.f22015a += fIntBitsToFloat;
        this.f22016b += fIntBitsToFloat2;
        this.f22017c += fIntBitsToFloat;
        this.f22018d += fIntBitsToFloat2;
    }

    public final String toString() {
        return "MutableRect(" + C1516L.m2617f(this.f22015a) + ", " + C1516L.m2617f(this.f22016b) + ", " + C1516L.m2617f(this.f22017c) + ", " + C1516L.m2617f(this.f22018d) + ')';
    }
}
