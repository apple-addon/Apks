package p064Ck;

/* JADX INFO: renamed from: Ck.s0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0715s0 {

    /* JADX INFO: renamed from: a */
    public final float f2399a;

    /* JADX INFO: renamed from: b */
    public final float f2400b;

    public C0715s0(float f10, float f11) {
        this.f2399a = f10;
        this.f2400b = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0715s0)) {
            return false;
        }
        C0715s0 c0715s0 = (C0715s0) obj;
        return Float.compare(this.f2399a, c0715s0.f2399a) == 0 && Float.compare(this.f2400b, c0715s0.f2400b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2400b) + (Float.hashCode(this.f2399a) * 31);
    }

    public final String toString() {
        return "ScrollAreaOffsets(start=" + this.f2399a + ", end=" + this.f2400b + ")";
    }
}
