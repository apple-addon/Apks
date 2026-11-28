package Ck;

/* JADX INFO: renamed from: Ck.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1015a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f2295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f2296d;

    public C1015a(float f10, float f11, float f12, float f13) {
        this.f2293a = f10;
        this.f2294b = f11;
        this.f2295c = f12;
        this.f2296d = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1015a)) {
            return false;
        }
        C1015a c1015a = (C1015a) obj;
        return Float.compare(this.f2293a, c1015a.f2293a) == 0 && Float.compare(this.f2294b, c1015a.f2294b) == 0 && Float.compare(this.f2295c, c1015a.f2295c) == 0 && Float.compare(this.f2296d, c1015a.f2296d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2296d) + F9.g.b(this.f2295c, F9.g.b(this.f2294b, Float.hashCode(this.f2293a) * 31, 31), 31);
    }

    public final String toString() {
        return "AbsolutePixelPadding(start=" + this.f2293a + ", end=" + this.f2294b + ", top=" + this.f2295c + ", bottom=" + this.f2296d + ")";
    }
}
