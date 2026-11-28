package p143Gd;

/* JADX INFO: renamed from: Gd.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1654m extends AbstractC1664w {

    /* JADX INFO: renamed from: a */
    public final AbstractC1664w.b f5435a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1664w.a f5436b;

    public C1654m(AbstractC1664w.b bVar, AbstractC1664w.a aVar) {
        this.f5435a = bVar;
        this.f5436b = aVar;
    }

    @Override // p143Gd.AbstractC1664w
    /* JADX INFO: renamed from: a */
    public final AbstractC1664w.a mo2791a() {
        return this.f5436b;
    }

    @Override // p143Gd.AbstractC1664w
    /* JADX INFO: renamed from: b */
    public final AbstractC1664w.b mo2792b() {
        return this.f5435a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1664w)) {
            return false;
        }
        AbstractC1664w abstractC1664w = (AbstractC1664w) obj;
        AbstractC1664w.b bVar = this.f5435a;
        if (bVar == null) {
            if (abstractC1664w.mo2792b() != null) {
                return false;
            }
        } else if (!bVar.equals(abstractC1664w.mo2792b())) {
            return false;
        }
        AbstractC1664w.a aVar = this.f5436b;
        if (aVar == null) {
            return abstractC1664w.mo2791a() == null;
        }
        return aVar.equals(abstractC1664w.mo2791a());
    }

    public final int hashCode() {
        AbstractC1664w.b bVar = this.f5435a;
        int iHashCode = ((bVar == null ? 0 : bVar.hashCode()) ^ 1000003) * 1000003;
        AbstractC1664w.a aVar = this.f5436b;
        return iHashCode ^ (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f5435a + ", mobileSubtype=" + this.f5436b + "}";
    }
}
