package Ta;

import V0.C2548n;

/* JADX INFO: renamed from: Ta.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2392q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p425ui.a f21369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f21371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f21372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f21373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C2548n f21374f;

    public C2392q(p425ui.a aVar, int i10, float f10, float f11, float f12, C2548n c2548n) {
        this.f21369a = aVar;
        this.f21370b = i10;
        this.f21371c = f10;
        this.f21372d = f11;
        this.f21373e = f12;
        this.f21374f = c2548n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2392q)) {
            return false;
        }
        C2392q c2392q = (C2392q) obj;
        return this.f21369a.equals(c2392q.f21369a) && this.f21370b == c2392q.f21370b && Float.compare(this.f21371c, c2392q.f21371c) == 0 && Float.compare(this.f21372d, c2392q.f21372d) == 0 && Float.compare(this.f21373e, c2392q.f21373e) == 0 && this.f21374f.equals(c2392q.f21374f);
    }

    public final int hashCode() {
        return this.f21374f.hashCode() + F9.g.b(this.f21373e, F9.g.b(this.f21372d, F9.g.b(this.f21371c, I.W.a(this.f21370b, this.f21369a.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        return "IdleBackgroundParams(amplitudeRange=" + this.f21369a + ", waveFrequency=" + this.f21370b + ", waveSizeScale=" + this.f21371c + ", yPosition=" + this.f21372d + ", gradientScale=" + this.f21373e + ", blurEffect=" + this.f21374f + ")";
    }
}
