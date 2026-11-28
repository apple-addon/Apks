package p408Ta;

import p118F9.C1361g;
import p170I.C2084W;
import p438V0.C7006n;
import p902ui.C23530a;

/* JADX INFO: renamed from: Ta.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6427q {

    /* JADX INFO: renamed from: a */
    public final C23530a f21635a;

    /* JADX INFO: renamed from: b */
    public final int f21636b;

    /* JADX INFO: renamed from: c */
    public final float f21637c;

    /* JADX INFO: renamed from: d */
    public final float f21638d;

    /* JADX INFO: renamed from: e */
    public final float f21639e;

    /* JADX INFO: renamed from: f */
    public final C7006n f21640f;

    public C6427q(C23530a c23530a, int i10, float f10, float f11, float f12, C7006n c7006n) {
        this.f21635a = c23530a;
        this.f21636b = i10;
        this.f21637c = f10;
        this.f21638d = f11;
        this.f21639e = f12;
        this.f21640f = c7006n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6427q)) {
            return false;
        }
        C6427q c6427q = (C6427q) obj;
        return this.f21635a.equals(c6427q.f21635a) && this.f21636b == c6427q.f21636b && Float.compare(this.f21637c, c6427q.f21637c) == 0 && Float.compare(this.f21638d, c6427q.f21638d) == 0 && Float.compare(this.f21639e, c6427q.f21639e) == 0 && this.f21640f.equals(c6427q.f21640f);
    }

    public final int hashCode() {
        return this.f21640f.hashCode() + C1361g.m2290b(this.f21639e, C1361g.m2290b(this.f21638d, C1361g.m2290b(this.f21637c, C2084W.m3470a(this.f21636b, this.f21635a.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        return "IdleBackgroundParams(amplitudeRange=" + this.f21635a + ", waveFrequency=" + this.f21636b + ", waveSizeScale=" + this.f21637c + ", yPosition=" + this.f21638d + ", gradientScale=" + this.f21639e + ", blurEffect=" + this.f21640f + ")";
    }
}
