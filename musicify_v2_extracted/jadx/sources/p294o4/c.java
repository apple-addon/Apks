package p294o4;

import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements z.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f66844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f66845b;

    public c(float f10, int i10) {
        this.f66844a = f10;
        this.f66845b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f66844a == cVar.f66844a && this.f66845b == cVar.f66845b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.f66844a).hashCode() + 527) * 31) + this.f66845b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.f66844a + ", svcTemporalLayerCount=" + this.f66845b;
    }
}
