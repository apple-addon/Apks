package p905v0;

import p118F9.C1361g;
import p150H.C1787a;

/* JADX INFO: renamed from: v0.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23612b {

    /* JADX INFO: renamed from: a */
    public final float f78855a;

    /* JADX INFO: renamed from: b */
    public final float f78856b;

    /* JADX INFO: renamed from: c */
    public final float f78857c;

    /* JADX INFO: renamed from: d */
    public final float f78858d;

    public C23612b(float f10, float f11, float f12, float f13) {
        this.f78855a = f10;
        this.f78856b = f11;
        this.f78857c = f12;
        this.f78858d = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23612b)) {
            return false;
        }
        C23612b c23612b = (C23612b) obj;
        return this.f78855a == c23612b.f78855a && this.f78856b == c23612b.f78856b && this.f78857c == c23612b.f78857c && this.f78858d == c23612b.f78858d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f78858d) + C1361g.m2290b(this.f78857c, C1361g.m2290b(this.f78856b, Float.hashCode(this.f78855a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RippleAlpha(draggedAlpha=");
        sb2.append(this.f78855a);
        sb2.append(", focusedAlpha=");
        sb2.append(this.f78856b);
        sb2.append(", hoveredAlpha=");
        sb2.append(this.f78857c);
        sb2.append(", pressedAlpha=");
        return C1787a.m3019e(sb2, this.f78858d, ')');
    }
}
