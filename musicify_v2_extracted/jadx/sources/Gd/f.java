package Gd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f5362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p.a f5363b;

    public f(i iVar, p.a aVar) {
        this.f5362a = iVar;
        this.f5363b = aVar;
    }

    @Override // Gd.p
    public final s a() {
        return this.f5362a;
    }

    @Override // Gd.p
    public final p.a b() {
        return this.f5363b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        i iVar = this.f5362a;
        if (iVar == null) {
            if (pVar.a() != null) {
                return false;
            }
        } else if (!iVar.equals(pVar.a())) {
            return false;
        }
        p.a aVar = this.f5363b;
        if (aVar == null) {
            return pVar.b() == null;
        }
        return aVar.equals(pVar.b());
    }

    public final int hashCode() {
        i iVar = this.f5362a;
        int iHashCode = ((iVar == null ? 0 : iVar.hashCode()) ^ 1000003) * 1000003;
        p.a aVar = this.f5363b;
        return iHashCode ^ (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.f5362a + ", productIdOrigin=" + this.f5363b + "}";
    }
}
