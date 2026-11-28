package Gd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o.a f5360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f5361b;

    public e(o.a aVar, c cVar) {
        this.f5360a = aVar;
        this.f5361b = cVar;
    }

    @Override // Gd.o
    public final a a() {
        return this.f5361b;
    }

    @Override // Gd.o
    public final o.a b() {
        return this.f5360a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        o.a aVar = this.f5360a;
        if (aVar == null) {
            if (oVar.b() != null) {
                return false;
            }
        } else if (!aVar.equals(oVar.b())) {
            return false;
        }
        c cVar = this.f5361b;
        if (cVar == null) {
            return oVar.a() == null;
        }
        return cVar.equals(oVar.a());
    }

    public final int hashCode() {
        o.a aVar = this.f5360a;
        int iHashCode = ((aVar == null ? 0 : aVar.hashCode()) ^ 1000003) * 1000003;
        c cVar = this.f5361b;
        return iHashCode ^ (cVar != null ? cVar.hashCode() : 0);
    }

    public final String toString() {
        return "ClientInfo{clientType=" + this.f5360a + ", androidClientInfo=" + this.f5361b + "}";
    }
}
