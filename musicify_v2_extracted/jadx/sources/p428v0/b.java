package p428v0;

import F9.g;
import H.C1151a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f77099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f77100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f77101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f77102d;

    public b(float f10, float f11, float f12, float f13) {
        this.f77099a = f10;
        this.f77100b = f11;
        this.f77101c = f12;
        this.f77102d = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f77099a == bVar.f77099a && this.f77100b == bVar.f77100b && this.f77101c == bVar.f77101c && this.f77102d == bVar.f77102d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f77102d) + g.b(this.f77101c, g.b(this.f77100b, Float.hashCode(this.f77099a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RippleAlpha(draggedAlpha=");
        sb2.append(this.f77099a);
        sb2.append(", focusedAlpha=");
        sb2.append(this.f77100b);
        sb2.append(", hoveredAlpha=");
        sb2.append(this.f77101c);
        sb2.append(", pressedAlpha=");
        return C1151a.e(sb2, this.f77102d, ')');
    }
}
