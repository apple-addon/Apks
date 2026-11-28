package p880t7;

import p118F9.C1361g;

/* JADX INFO: renamed from: t7.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23292b {

    /* JADX INFO: renamed from: e */
    public static final C23292b f77854e = new C23292b(0.0f, 1.0f, 1.0f, 0.0f);

    /* JADX INFO: renamed from: a */
    public final float f77855a;

    /* JADX INFO: renamed from: b */
    public final float f77856b;

    /* JADX INFO: renamed from: c */
    public final float f77857c;

    /* JADX INFO: renamed from: d */
    public final float f77858d;

    public C23292b(float f10, float f11, float f12, float f13) {
        this.f77855a = f10;
        this.f77856b = f11;
        this.f77857c = f12;
        this.f77858d = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23292b)) {
            return false;
        }
        C23292b c23292b = (C23292b) obj;
        return Float.compare(this.f77855a, c23292b.f77855a) == 0 && Float.compare(this.f77856b, c23292b.f77856b) == 0 && Float.compare(this.f77857c, c23292b.f77857c) == 0 && Float.compare(this.f77858d, c23292b.f77858d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f77858d) + C1361g.m2290b(this.f77857c, C1361g.m2290b(this.f77856b, Float.hashCode(this.f77855a) * 31, 31), 31);
    }

    public final String toString() {
        return "ArtworkScrollEffect(translationY=" + this.f77855a + ", scale=" + this.f77856b + ", alpha=" + this.f77857c + ", progress=" + this.f77858d + ")";
    }
}
