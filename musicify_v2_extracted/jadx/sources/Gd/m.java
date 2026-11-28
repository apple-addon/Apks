package Gd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class m extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w.b f5394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w.a f5395b;

    public m(w.b bVar, w.a aVar) {
        this.f5394a = bVar;
        this.f5395b = aVar;
    }

    @Override // Gd.w
    public final w.a a() {
        return this.f5395b;
    }

    @Override // Gd.w
    public final w.b b() {
        return this.f5394a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        w.b bVar = this.f5394a;
        if (bVar == null) {
            if (wVar.b() != null) {
                return false;
            }
        } else if (!bVar.equals(wVar.b())) {
            return false;
        }
        w.a aVar = this.f5395b;
        if (aVar == null) {
            return wVar.a() == null;
        }
        return aVar.equals(wVar.a());
    }

    public final int hashCode() {
        w.b bVar = this.f5394a;
        int iHashCode = ((bVar == null ? 0 : bVar.hashCode()) ^ 1000003) * 1000003;
        w.a aVar = this.f5395b;
        return iHashCode ^ (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f5394a + ", mobileSubtype=" + this.f5395b + "}";
    }
}
