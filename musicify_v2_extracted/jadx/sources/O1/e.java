package O1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f14394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f14395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final P1.a f14396c;

    public e(float f10, float f11, P1.a aVar) {
        this.f14394a = f10;
        this.f14395b = f11;
        this.f14396c = aVar;
    }

    @Override // O1.c
    public final long B(float f10) {
        return q.p(4294967296L, this.f14396c.a(f10));
    }

    @Override // O1.c
    public final float K(long j10) {
        if (r.a(p.b(j10), 4294967296L)) {
            return this.f14396c.b(p.c(j10));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Float.compare(this.f14394a, eVar.f14394a) == 0 && Float.compare(this.f14395b, eVar.f14395b) == 0 && kotlin.jvm.internal.l.c(this.f14396c, eVar.f14396c);
    }

    @Override // O1.c
    public final float getDensity() {
        return this.f14394a;
    }

    public final int hashCode() {
        return this.f14396c.hashCode() + F9.g.b(this.f14395b, Float.hashCode(this.f14394a) * 31, 31);
    }

    public final String toString() {
        return "DensityWithConverter(density=" + this.f14394a + ", fontScale=" + this.f14395b + ", converter=" + this.f14396c + ')';
    }

    @Override // O1.c
    public final float y1() {
        return this.f14395b;
    }
}
