package p789o4;

import p987z3.C25747z;

/* JADX INFO: renamed from: o4.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21049c implements C25747z.a {

    /* JADX INFO: renamed from: a */
    public final float f68518a;

    /* JADX INFO: renamed from: b */
    public final int f68519b;

    public C21049c(float f10, int i10) {
        this.f68518a = f10;
        this.f68519b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C21049c.class == obj.getClass()) {
            C21049c c21049c = (C21049c) obj;
            if (this.f68518a == c21049c.f68518a && this.f68519b == c21049c.f68519b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.f68518a).hashCode() + 527) * 31) + this.f68519b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.f68518a + ", svcTemporalLayerCount=" + this.f68519b;
    }
}
