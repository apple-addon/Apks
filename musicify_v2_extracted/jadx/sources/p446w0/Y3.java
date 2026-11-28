package p446w0;

import F9.g;
import O1.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Y3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f78800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f78801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f78802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f78803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f78804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f78805f;

    public Y3(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f78800a = f10;
        this.f78801b = f11;
        this.f78802c = f12;
        this.f78803d = f13;
        this.f78804e = f14;
        this.f78805f = f15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Y3)) {
            return false;
        }
        Y3 y10 = (Y3) obj;
        return f.e(this.f78800a, y10.f78800a) && f.e(this.f78801b, y10.f78801b) && f.e(this.f78802c, y10.f78802c) && f.e(this.f78803d, y10.f78803d) && f.e(this.f78805f, y10.f78805f);
    }

    public final int hashCode() {
        return Float.hashCode(this.f78805f) + g.b(this.f78803d, g.b(this.f78802c, g.b(this.f78801b, Float.hashCode(this.f78800a) * 31, 31), 31), 31);
    }
}
