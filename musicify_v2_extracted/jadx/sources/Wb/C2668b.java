package Wb;

/* JADX INFO: renamed from: Wb.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2668b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f24862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f24863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f24864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f24865d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f24866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f24867f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f24868g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f24869h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f24870i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f24871j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f24872k;

    public C2668b() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2668b)) {
            return false;
        }
        C2668b c2668b = (C2668b) obj;
        return this.f24862a == c2668b.f24862a && Float.compare(this.f24863b, c2668b.f24863b) == 0 && Float.compare(this.f24864c, c2668b.f24864c) == 0 && Float.compare(this.f24865d, c2668b.f24865d) == 0 && Float.compare(this.f24866e, c2668b.f24866e) == 0 && Float.compare(this.f24867f, c2668b.f24867f) == 0 && Float.compare(this.f24868g, c2668b.f24868g) == 0 && Float.compare(this.f24869h, c2668b.f24869h) == 0 && Float.compare(this.f24870i, c2668b.f24870i) == 0 && Float.compare(this.f24871j, c2668b.f24871j) == 0 && Float.compare(this.f24872k, c2668b.f24872k) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f24872k) + F9.g.b(this.f24871j, F9.g.b(this.f24870i, F9.g.b(this.f24869h, F9.g.b(this.f24868g, F9.g.b(this.f24867f, F9.g.b(this.f24866e, F9.g.b(this.f24865d, F9.g.b(this.f24864c, F9.g.b(this.f24863b, this.f24862a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "SwipeActionsConfig(mode=" + this.f24862a + ", actionWidthFraction=" + this.f24863b + ", fullSwipeRatio=" + this.f24864c + ", fullSwipeVelocityThreshold=" + this.f24865d + ", fullSwipeMinDragFraction=" + this.f24866e + ", snapThresholdFraction=" + this.f24867f + ", angleThresholdDegrees=" + this.f24868g + ", snapVelocityThreshold=" + this.f24869h + ", revealResistance=" + this.f24870i + ", animationStiffness=" + this.f24871j + ", closeAnimationStiffness=" + this.f24872k + ")";
    }

    public C2668b(int i10) {
        x mode = x.Both;
        kotlin.jvm.internal.l.g(mode, "mode");
        this.f24862a = mode;
        this.f24863b = 0.25f;
        this.f24864c = 0.2f;
        this.f24865d = 6.0f;
        this.f24866e = 0.3f;
        this.f24867f = 0.3f;
        this.f24868g = 30.0f;
        this.f24869h = 1.0f;
        this.f24870i = 0.6f;
        this.f24871j = 400.0f;
        this.f24872k = 1500.0f;
    }
}
