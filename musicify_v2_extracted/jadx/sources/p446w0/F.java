package p446w0;

import F9.g;
import O1.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f78129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f78130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f78131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f78132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f78133e;

    public F(float f10, float f11, float f12, float f13, float f14) {
        this.f78129a = f10;
        this.f78130b = f11;
        this.f78131c = f12;
        this.f78132d = f13;
        this.f78133e = f14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof F)) {
            return false;
        }
        F f10 = (F) obj;
        return f.e(this.f78129a, f10.f78129a) && f.e(this.f78130b, f10.f78130b) && f.e(this.f78131c, f10.f78131c) && f.e(this.f78132d, f10.f78132d) && f.e(this.f78133e, f10.f78133e);
    }

    public final int hashCode() {
        return Float.hashCode(this.f78133e) + g.b(this.f78132d, g.b(this.f78131c, g.b(this.f78130b, Float.hashCode(this.f78129a) * 31, 31), 31), 31);
    }
}
