package U0;

import G4.L;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f21739a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f21740b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f21741c = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f21742d = 0.0f;

    public final void a(float f10, float f11, float f12, float f13) {
        this.f21739a = Math.max(f10, this.f21739a);
        this.f21740b = Math.max(f11, this.f21740b);
        this.f21741c = Math.min(f12, this.f21741c);
        this.f21742d = Math.min(f13, this.f21742d);
    }

    public final boolean b() {
        return (this.f21739a >= this.f21741c) | (this.f21740b >= this.f21742d);
    }

    public final void c(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        this.f21739a += fIntBitsToFloat;
        this.f21740b += fIntBitsToFloat2;
        this.f21741c += fIntBitsToFloat;
        this.f21742d += fIntBitsToFloat2;
    }

    public final String toString() {
        return "MutableRect(" + L.f(this.f21739a) + ", " + L.f(this.f21740b) + ", " + L.f(this.f21741c) + ", " + L.f(this.f21742d) + ')';
    }
}
