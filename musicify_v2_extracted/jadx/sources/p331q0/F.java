package p331q0;

import F9.g;
import O1.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f68948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f68949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f68950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f68951d;

    public F(float f10, float f11, float f12, float f13) {
        this.f68948a = f10;
        this.f68949b = f11;
        this.f68950c = f12;
        this.f68951d = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        F f10 = (F) obj;
        if (f.e(this.f68948a, f10.f68948a) && f.e(this.f68949b, f10.f68949b) && f.e(this.f68950c, f10.f68950c)) {
            return f.e(this.f68951d, f10.f68951d);
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f68951d) + g.b(this.f68950c, g.b(this.f68949b, Float.hashCode(this.f68948a) * 31, 31), 31);
    }
}
