package p003a0;

import O1.c;
import R.d;
import U0.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f28634a;

    public e(float f10) {
        this.f28634a = f10;
        if (f10 < 0.0f || f10 > 100.0f) {
            d.a("The percent should be in the range of [0, 100]");
        }
    }

    @Override // p003a0.b
    public final float a(long j10, c cVar) {
        return (this.f28634a / 100.0f) * f.c(j10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Float.compare(this.f28634a, ((e) obj).f28634a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f28634a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f28634a + "%)";
    }
}
