package p469Wb;

import kotlin.jvm.internal.C19981l;
import p118F9.C1361g;

/* JADX INFO: renamed from: Wb.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7439b {

    /* JADX INFO: renamed from: a */
    public final EnumC7461x f25197a;

    /* JADX INFO: renamed from: b */
    public final float f25198b;

    /* JADX INFO: renamed from: c */
    public final float f25199c;

    /* JADX INFO: renamed from: d */
    public final float f25200d;

    /* JADX INFO: renamed from: e */
    public final float f25201e;

    /* JADX INFO: renamed from: f */
    public final float f25202f;

    /* JADX INFO: renamed from: g */
    public final float f25203g;

    /* JADX INFO: renamed from: h */
    public final float f25204h;

    /* JADX INFO: renamed from: i */
    public final float f25205i;

    /* JADX INFO: renamed from: j */
    public final float f25206j;

    /* JADX INFO: renamed from: k */
    public final float f25207k;

    public C7439b() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7439b)) {
            return false;
        }
        C7439b c7439b = (C7439b) obj;
        return this.f25197a == c7439b.f25197a && Float.compare(this.f25198b, c7439b.f25198b) == 0 && Float.compare(this.f25199c, c7439b.f25199c) == 0 && Float.compare(this.f25200d, c7439b.f25200d) == 0 && Float.compare(this.f25201e, c7439b.f25201e) == 0 && Float.compare(this.f25202f, c7439b.f25202f) == 0 && Float.compare(this.f25203g, c7439b.f25203g) == 0 && Float.compare(this.f25204h, c7439b.f25204h) == 0 && Float.compare(this.f25205i, c7439b.f25205i) == 0 && Float.compare(this.f25206j, c7439b.f25206j) == 0 && Float.compare(this.f25207k, c7439b.f25207k) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f25207k) + C1361g.m2290b(this.f25206j, C1361g.m2290b(this.f25205i, C1361g.m2290b(this.f25204h, C1361g.m2290b(this.f25203g, C1361g.m2290b(this.f25202f, C1361g.m2290b(this.f25201e, C1361g.m2290b(this.f25200d, C1361g.m2290b(this.f25199c, C1361g.m2290b(this.f25198b, this.f25197a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "SwipeActionsConfig(mode=" + this.f25197a + ", actionWidthFraction=" + this.f25198b + ", fullSwipeRatio=" + this.f25199c + ", fullSwipeVelocityThreshold=" + this.f25200d + ", fullSwipeMinDragFraction=" + this.f25201e + ", snapThresholdFraction=" + this.f25202f + ", angleThresholdDegrees=" + this.f25203g + ", snapVelocityThreshold=" + this.f25204h + ", revealResistance=" + this.f25205i + ", animationStiffness=" + this.f25206j + ", closeAnimationStiffness=" + this.f25207k + ")";
    }

    public C7439b(int i10) {
        EnumC7461x mode = EnumC7461x.Both;
        C19981l.m26525g(mode, "mode");
        this.f25197a = mode;
        this.f25198b = 0.25f;
        this.f25199c = 0.2f;
        this.f25200d = 6.0f;
        this.f25201e = 0.3f;
        this.f25202f = 0.3f;
        this.f25203g = 30.0f;
        this.f25204h = 1.0f;
        this.f25205i = 0.6f;
        this.f25206j = 400.0f;
        this.f25207k = 1500.0f;
    }
}
