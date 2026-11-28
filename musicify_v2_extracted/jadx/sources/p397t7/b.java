package p397t7;

import F9.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f76109e = new b(0.0f, 1.0f, 1.0f, 0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f76110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f76111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f76112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f76113d;

    public b(float f10, float f11, float f12, float f13) {
        this.f76110a = f10;
        this.f76111b = f11;
        this.f76112c = f12;
        this.f76113d = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Float.compare(this.f76110a, bVar.f76110a) == 0 && Float.compare(this.f76111b, bVar.f76111b) == 0 && Float.compare(this.f76112c, bVar.f76112c) == 0 && Float.compare(this.f76113d, bVar.f76113d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f76113d) + g.b(this.f76112c, g.b(this.f76111b, Float.hashCode(this.f76110a) * 31, 31), 31);
    }

    public final String toString() {
        return "ArtworkScrollEffect(translationY=" + this.f76110a + ", scale=" + this.f76111b + ", alpha=" + this.f76112c + ", progress=" + this.f76113d + ")";
    }
}
