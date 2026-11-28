package p408Ta;

import bi.C10076o;
import java.util.List;
import p118F9.C1361g;
import p170I.C2158w;
import p295O1.C4292f;
import p438V0.C6999j0;
import p438V0.C7006n;
import p438V0.C7017y;

/* JADX INFO: renamed from: Ta.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6423n {

    /* JADX INFO: renamed from: g */
    public static final float f21616g = 60;

    /* JADX INFO: renamed from: h */
    public static final List<C4292f> f21617h = C10076o.m14390t(new C4292f((float) 2.25d), new C4292f(1), new C4292f(21), new C4292f(56));

    /* JADX INFO: renamed from: i */
    public static final C2158w f21618i = new C2158w(0.5f, 0.1f, 0.7f, 0.8f);

    /* JADX INFO: renamed from: j */
    public static final C2158w f21619j = new C2158w(0.11f, 0.0f, 0.3f, 0.65f);

    /* JADX INFO: renamed from: k */
    public static final List<C7017y> f21620k;

    /* JADX INFO: renamed from: a */
    public final float f21621a;

    /* JADX INFO: renamed from: b */
    public final float f21622b;

    /* JADX INFO: renamed from: c */
    public final float f21623c;

    /* JADX INFO: renamed from: d */
    public final float f21624d;

    /* JADX INFO: renamed from: e */
    public final C7006n f21625e;

    /* JADX INFO: renamed from: f */
    public final C6999j0 f21626f;

    static {
        long j10 = C7017y.f23608e;
        f21620k = C10076o.m14390t(new C7017y(j10), new C7017y(j10), new C7017y(j10));
    }

    public C6423n(float f10, float f11, float f12, float f13, C7006n c7006n, C6999j0 c6999j0) {
        this.f21621a = f10;
        this.f21622b = f11;
        this.f21623c = f12;
        this.f21624d = f13;
        this.f21625e = c7006n;
        this.f21626f = c6999j0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6423n)) {
            return false;
        }
        C6423n c6423n = (C6423n) obj;
        return Float.compare(this.f21621a, c6423n.f21621a) == 0 && Float.compare(this.f21622b, c6423n.f21622b) == 0 && Float.compare(this.f21623c, c6423n.f21623c) == 0 && Float.compare(this.f21624d, c6423n.f21624d) == 0 && this.f21625e.equals(c6423n.f21625e) && this.f21626f.equals(c6423n.f21626f);
    }

    public final int hashCode() {
        return this.f21626f.hashCode() + ((this.f21625e.hashCode() + C1361g.m2290b(this.f21624d, C1361g.m2290b(this.f21623c, C1361g.m2290b(this.f21622b, Float.hashCode(this.f21621a) * 31, 31), 31), 31)) * 31);
    }

    public final String toString() {
        return "GenerationBubbleParams(screenWidth=" + this.f21621a + ", screenHeight=" + this.f21622b + ", bubbleSize=" + this.f21623c + ", yPosition=" + this.f21624d + ", overlayBlur=" + this.f21625e + ", overlayBrush=" + this.f21626f + ")";
    }
}
