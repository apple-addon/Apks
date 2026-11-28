package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I.E<Float> f5705c;

    public V0() {
        throw null;
    }

    public V0(float f10, long j10, I.E e10) {
        this.f5703a = f10;
        this.f5704b = j10;
        this.f5705c = e10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V0)) {
            return false;
        }
        V0 v9 = (V0) obj;
        return Float.compare(this.f5703a, v9.f5703a) == 0 && V0.l0.a(this.f5704b, v9.f5704b) && kotlin.jvm.internal.l.c(this.f5705c, v9.f5705c);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.f5703a) * 31;
        int i10 = V0.l0.f23289c;
        return this.f5705c.hashCode() + F9.h.b(iHashCode, 31, this.f5704b);
    }

    public final String toString() {
        return "Scale(scale=" + this.f5703a + ", transformOrigin=" + ((Object) V0.l0.d(this.f5704b)) + ", animationSpec=" + this.f5705c + ')';
    }
}
