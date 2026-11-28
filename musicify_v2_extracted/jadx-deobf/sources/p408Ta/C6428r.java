package p408Ta;

import kotlin.Pair;
import p118F9.C1361g;
import p438V0.C7006n;

/* JADX INFO: renamed from: Ta.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6428r {

    /* JADX INFO: renamed from: j */
    public static final float f21641j = 7;

    /* JADX INFO: renamed from: k */
    public static final float f21642k = 65;

    /* JADX INFO: renamed from: a */
    public final float f21643a;

    /* JADX INFO: renamed from: b */
    public final float f21644b;

    /* JADX INFO: renamed from: c */
    public final Pair<Float, Float> f21645c;

    /* JADX INFO: renamed from: d */
    public final float f21646d;

    /* JADX INFO: renamed from: e */
    public final float f21647e;

    /* JADX INFO: renamed from: f */
    public final float f21648f;

    /* JADX INFO: renamed from: g */
    public final float f21649g;

    /* JADX INFO: renamed from: h */
    public final C7006n f21650h;

    /* JADX INFO: renamed from: i */
    public final C7006n f21651i;

    public C6428r(float f10, float f11, Pair pair, float f12, float f13, float f14, float f15, C7006n c7006n, C7006n c7006n2) {
        this.f21643a = f10;
        this.f21644b = f11;
        this.f21645c = pair;
        this.f21646d = f12;
        this.f21647e = f13;
        this.f21648f = f14;
        this.f21649g = f15;
        this.f21650h = c7006n;
        this.f21651i = c7006n2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6428r)) {
            return false;
        }
        C6428r c6428r = (C6428r) obj;
        return Float.compare(this.f21643a, c6428r.f21643a) == 0 && Float.compare(this.f21644b, c6428r.f21644b) == 0 && this.f21645c.equals(c6428r.f21645c) && Float.compare(this.f21646d, c6428r.f21646d) == 0 && Float.compare(this.f21647e, c6428r.f21647e) == 0 && Float.compare(this.f21648f, c6428r.f21648f) == 0 && Float.compare(this.f21649g, c6428r.f21649g) == 0 && this.f21650h.equals(c6428r.f21650h) && this.f21651i.equals(c6428r.f21651i);
    }

    public final int hashCode() {
        return this.f21651i.hashCode() + ((this.f21650h.hashCode() + C1361g.m2290b(this.f21649g, C1361g.m2290b(this.f21648f, C1361g.m2290b(this.f21647e, C1361g.m2290b(this.f21646d, (this.f21645c.hashCode() + C1361g.m2290b(this.f21644b, Float.hashCode(this.f21643a) * 31, 31)) * 31, 31), 31), 31), 31)) * 31);
    }

    public final String toString() {
        return "InputBubbleParams(screenWidth=" + this.f21643a + ", screenHeight=" + this.f21644b + ", bubbleSizePx=" + this.f21645c + ", yPosition=" + this.f21646d + ", targetTranslateY=" + this.f21647e + ", postProcessOpacity=" + this.f21648f + ", haloOpacity=" + this.f21649g + ", postBlurEffect=" + this.f21650h + ", colorBlobsBlurEffect=" + this.f21651i + ")";
    }
}
