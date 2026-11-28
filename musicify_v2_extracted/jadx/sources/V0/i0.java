package V0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i0 extends AbstractC2555v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f23277a;

    public i0(long j10) {
        this.f23277a = j10;
    }

    @Override // V0.AbstractC2555v
    public final void a(float f10, long j10, W w) {
        w.r(1.0f);
        long jB = this.f23277a;
        if (f10 != 1.0f) {
            jB = C2558y.b(jB, C2558y.d(jB) * f10);
        }
        w.c(jB);
        if (w.g() != null) {
            w.f(null);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i0) {
            return C2558y.c(this.f23277a, ((i0) obj).f23277a);
        }
        return false;
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        return Long.hashCode(this.f23277a);
    }

    public final String toString() {
        return "SolidColor(value=" + ((Object) C2558y.i(this.f23277a)) + ')';
    }
}
