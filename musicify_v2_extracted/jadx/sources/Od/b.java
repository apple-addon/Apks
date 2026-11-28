package Od;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f15016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Hd.u f15017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Hd.p f15018c;

    public b(long j10, Hd.u uVar, Hd.p pVar) {
        this.f15016a = j10;
        if (uVar == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.f15017b = uVar;
        if (pVar == null) {
            throw new NullPointerException("Null event");
        }
        this.f15018c = pVar;
    }

    @Override // Od.f
    public final Hd.p a() {
        return this.f15018c;
    }

    @Override // Od.f
    public final long b() {
        return this.f15016a;
    }

    @Override // Od.f
    public final Hd.u c() {
        return this.f15017b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f15016a == fVar.b() && this.f15017b.equals(fVar.c()) && this.f15018c.equals(fVar.a());
    }

    public final int hashCode() {
        long j10 = this.f15016a;
        return this.f15018c.hashCode() ^ ((((((int) ((j10 >>> 32) ^ j10)) ^ 1000003) * 1000003) ^ this.f15017b.hashCode()) * 1000003);
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.f15016a + ", transportContext=" + this.f15017b + ", event=" + this.f15018c + "}";
    }
}
