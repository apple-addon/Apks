package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2401b;

    public s0(float f10, float f11) {
        this.f2400a = f10;
        this.f2401b = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return Float.compare(this.f2400a, s0Var.f2400a) == 0 && Float.compare(this.f2401b, s0Var.f2401b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2401b) + (Float.hashCode(this.f2400a) * 31);
    }

    public final String toString() {
        return "ScrollAreaOffsets(start=" + this.f2400a + ", end=" + this.f2401b + ")";
    }
}
