package O1;

import H.C1151a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o implements P1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f14407a;

    public o(float f10) {
        this.f14407a = f10;
    }

    @Override // P1.a
    public final float a(float f10) {
        return f10 / this.f14407a;
    }

    @Override // P1.a
    public final float b(float f10) {
        return f10 * this.f14407a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && Float.compare(this.f14407a, ((o) obj).f14407a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f14407a);
    }

    public final String toString() {
        return C1151a.e(new StringBuilder("LinearFontScaleConverter(fontScale="), this.f14407a, ')');
    }
}
