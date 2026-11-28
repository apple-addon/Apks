package Id;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g.a f7597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7598b;

    public b(g.a aVar, long j10) {
        if (aVar == null) {
            throw new NullPointerException("Null status");
        }
        this.f7597a = aVar;
        this.f7598b = j10;
    }

    @Override // Id.g
    public final long a() {
        return this.f7598b;
    }

    @Override // Id.g
    public final g.a b() {
        return this.f7597a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f7597a.equals(gVar.b()) && this.f7598b == gVar.a();
    }

    public final int hashCode() {
        int iHashCode = (this.f7597a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f7598b;
        return ((int) ((j10 >>> 32) ^ j10)) ^ iHashCode;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BackendResponse{status=");
        sb2.append(this.f7597a);
        sb2.append(", nextRequestWaitMillis=");
        return F9.k.b(this.f7598b, "}", sb2);
    }
}
