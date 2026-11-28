package p064Ck;

import p118F9.C1361g;

/* JADX INFO: renamed from: Ck.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0678a {

    /* JADX INFO: renamed from: a */
    public final float f2292a;

    /* JADX INFO: renamed from: b */
    public final float f2293b;

    /* JADX INFO: renamed from: c */
    public final float f2294c;

    /* JADX INFO: renamed from: d */
    public final float f2295d;

    public C0678a(float f10, float f11, float f12, float f13) {
        this.f2292a = f10;
        this.f2293b = f11;
        this.f2294c = f12;
        this.f2295d = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0678a)) {
            return false;
        }
        C0678a c0678a = (C0678a) obj;
        return Float.compare(this.f2292a, c0678a.f2292a) == 0 && Float.compare(this.f2293b, c0678a.f2293b) == 0 && Float.compare(this.f2294c, c0678a.f2294c) == 0 && Float.compare(this.f2295d, c0678a.f2295d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2295d) + C1361g.m2290b(this.f2294c, C1361g.m2290b(this.f2293b, Float.hashCode(this.f2292a) * 31, 31), 31);
    }

    public final String toString() {
        return "AbsolutePixelPadding(start=" + this.f2292a + ", end=" + this.f2293b + ", top=" + this.f2294c + ", bottom=" + this.f2295d + ")";
    }
}
