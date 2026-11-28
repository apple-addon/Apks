package Ta;

import V0.C2548n;
import kotlin.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float f21375j = 7;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final float f21376k = 65;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f21377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f21378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Pair<Float, Float> f21379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f21380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f21381e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f21382f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f21383g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C2548n f21384h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C2548n f21385i;

    public r(float f10, float f11, Pair pair, float f12, float f13, float f14, float f15, C2548n c2548n, C2548n c2548n2) {
        this.f21377a = f10;
        this.f21378b = f11;
        this.f21379c = pair;
        this.f21380d = f12;
        this.f21381e = f13;
        this.f21382f = f14;
        this.f21383g = f15;
        this.f21384h = c2548n;
        this.f21385i = c2548n2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Float.compare(this.f21377a, rVar.f21377a) == 0 && Float.compare(this.f21378b, rVar.f21378b) == 0 && this.f21379c.equals(rVar.f21379c) && Float.compare(this.f21380d, rVar.f21380d) == 0 && Float.compare(this.f21381e, rVar.f21381e) == 0 && Float.compare(this.f21382f, rVar.f21382f) == 0 && Float.compare(this.f21383g, rVar.f21383g) == 0 && this.f21384h.equals(rVar.f21384h) && this.f21385i.equals(rVar.f21385i);
    }

    public final int hashCode() {
        return this.f21385i.hashCode() + ((this.f21384h.hashCode() + F9.g.b(this.f21383g, F9.g.b(this.f21382f, F9.g.b(this.f21381e, F9.g.b(this.f21380d, (this.f21379c.hashCode() + F9.g.b(this.f21378b, Float.hashCode(this.f21377a) * 31, 31)) * 31, 31), 31), 31), 31)) * 31);
    }

    public final String toString() {
        return "InputBubbleParams(screenWidth=" + this.f21377a + ", screenHeight=" + this.f21378b + ", bubbleSizePx=" + this.f21379c + ", yPosition=" + this.f21380d + ", targetTranslateY=" + this.f21381e + ", postProcessOpacity=" + this.f21382f + ", haloOpacity=" + this.f21383g + ", postBlurEffect=" + this.f21384h + ", colorBlobsBlurEffect=" + this.f21385i + ")";
    }
}
