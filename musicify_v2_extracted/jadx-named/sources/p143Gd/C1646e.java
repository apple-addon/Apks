package p143Gd;

/* JADX INFO: renamed from: Gd.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1646e extends AbstractC1656o {

    /* JADX INFO: renamed from: a */
    public final AbstractC1656o.a f5401a;

    /* JADX INFO: renamed from: b */
    public final C1644c f5402b;

    public C1646e(AbstractC1656o.a aVar, C1644c c1644c) {
        this.f5401a = aVar;
        this.f5402b = c1644c;
    }

    @Override // p143Gd.AbstractC1656o
    /* JADX INFO: renamed from: a */
    public final AbstractC1642a mo2766a() {
        return this.f5402b;
    }

    @Override // p143Gd.AbstractC1656o
    /* JADX INFO: renamed from: b */
    public final AbstractC1656o.a mo2767b() {
        return this.f5401a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1656o)) {
            return false;
        }
        AbstractC1656o abstractC1656o = (AbstractC1656o) obj;
        AbstractC1656o.a aVar = this.f5401a;
        if (aVar == null) {
            if (abstractC1656o.mo2767b() != null) {
                return false;
            }
        } else if (!aVar.equals(abstractC1656o.mo2767b())) {
            return false;
        }
        C1644c c1644c = this.f5402b;
        if (c1644c == null) {
            return abstractC1656o.mo2766a() == null;
        }
        return c1644c.equals(abstractC1656o.mo2766a());
    }

    public final int hashCode() {
        AbstractC1656o.a aVar = this.f5401a;
        int iHashCode = ((aVar == null ? 0 : aVar.hashCode()) ^ 1000003) * 1000003;
        C1644c c1644c = this.f5402b;
        return iHashCode ^ (c1644c != null ? c1644c.hashCode() : 0);
    }

    public final String toString() {
        return "ClientInfo{clientType=" + this.f5401a + ", androidClientInfo=" + this.f5402b + "}";
    }
}
