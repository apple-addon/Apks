package Ta;

import I.C1270w;
import V0.C2548n;
import V0.C2558y;
import java.util.List;

/* JADX INFO: renamed from: Ta.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2389n {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f21350g = 60;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final List<O1.f> f21351h = p042bi.o.t(new O1.f((float) 2.25d), new O1.f(1), new O1.f(21), new O1.f(56));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C1270w f21352i = new C1270w(0.5f, 0.1f, 0.7f, 0.8f);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C1270w f21353j = new C1270w(0.11f, 0.0f, 0.3f, 0.65f);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final List<C2558y> f21354k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f21355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f21356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f21357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f21358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C2548n f21359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final V0.j0 f21360f;

    static {
        long j10 = C2558y.f23307e;
        f21354k = p042bi.o.t(new C2558y(j10), new C2558y(j10), new C2558y(j10));
    }

    public C2389n(float f10, float f11, float f12, float f13, C2548n c2548n, V0.j0 j0Var) {
        this.f21355a = f10;
        this.f21356b = f11;
        this.f21357c = f12;
        this.f21358d = f13;
        this.f21359e = c2548n;
        this.f21360f = j0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2389n)) {
            return false;
        }
        C2389n c2389n = (C2389n) obj;
        return Float.compare(this.f21355a, c2389n.f21355a) == 0 && Float.compare(this.f21356b, c2389n.f21356b) == 0 && Float.compare(this.f21357c, c2389n.f21357c) == 0 && Float.compare(this.f21358d, c2389n.f21358d) == 0 && this.f21359e.equals(c2389n.f21359e) && this.f21360f.equals(c2389n.f21360f);
    }

    public final int hashCode() {
        return this.f21360f.hashCode() + ((this.f21359e.hashCode() + F9.g.b(this.f21358d, F9.g.b(this.f21357c, F9.g.b(this.f21356b, Float.hashCode(this.f21355a) * 31, 31), 31), 31)) * 31);
    }

    public final String toString() {
        return "GenerationBubbleParams(screenWidth=" + this.f21355a + ", screenHeight=" + this.f21356b + ", bubbleSize=" + this.f21357c + ", yPosition=" + this.f21358d + ", overlayBlur=" + this.f21359e + ", overlayBrush=" + this.f21360f + ")";
    }
}
