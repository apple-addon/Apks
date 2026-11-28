package p446w0;

import F9.g;
import O1.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f78454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f78455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f78456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f78457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f78458e;

    public P(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f78454a = f10;
        this.f78455b = f11;
        this.f78456c = f12;
        this.f78457d = f13;
        this.f78458e = f15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof P)) {
            return false;
        }
        P p8 = (P) obj;
        return f.e(this.f78454a, p8.f78454a) && f.e(this.f78455b, p8.f78455b) && f.e(this.f78456c, p8.f78456c) && f.e(this.f78457d, p8.f78457d) && f.e(this.f78458e, p8.f78458e);
    }

    public final int hashCode() {
        return Float.hashCode(this.f78458e) + g.b(this.f78457d, g.b(this.f78456c, g.b(this.f78455b, Float.hashCode(this.f78454a) * 31, 31), 31), 31);
    }
}
