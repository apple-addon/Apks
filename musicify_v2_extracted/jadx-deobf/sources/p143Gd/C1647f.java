package p143Gd;

/* JADX INFO: renamed from: Gd.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1647f extends AbstractC1657p {

    /* JADX INFO: renamed from: a */
    public final C1650i f5403a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1657p.a f5404b;

    public C1647f(C1650i c1650i, AbstractC1657p.a aVar) {
        this.f5403a = c1650i;
        this.f5404b = aVar;
    }

    @Override // p143Gd.AbstractC1657p
    /* JADX INFO: renamed from: a */
    public final AbstractC1660s mo2768a() {
        return this.f5403a;
    }

    @Override // p143Gd.AbstractC1657p
    /* JADX INFO: renamed from: b */
    public final AbstractC1657p.a mo2769b() {
        return this.f5404b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1657p)) {
            return false;
        }
        AbstractC1657p abstractC1657p = (AbstractC1657p) obj;
        C1650i c1650i = this.f5403a;
        if (c1650i == null) {
            if (abstractC1657p.mo2768a() != null) {
                return false;
            }
        } else if (!c1650i.equals(abstractC1657p.mo2768a())) {
            return false;
        }
        AbstractC1657p.a aVar = this.f5404b;
        if (aVar == null) {
            return abstractC1657p.mo2769b() == null;
        }
        return aVar.equals(abstractC1657p.mo2769b());
    }

    public final int hashCode() {
        C1650i c1650i = this.f5403a;
        int iHashCode = ((c1650i == null ? 0 : c1650i.hashCode()) ^ 1000003) * 1000003;
        AbstractC1657p.a aVar = this.f5404b;
        return iHashCode ^ (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.f5403a + ", productIdOrigin=" + this.f5404b + "}";
    }
}
