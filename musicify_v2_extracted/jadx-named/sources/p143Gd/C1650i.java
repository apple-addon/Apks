package p143Gd;

/* JADX INFO: renamed from: Gd.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1650i extends AbstractC1660s {

    /* JADX INFO: renamed from: a */
    public final C1649h f5408a;

    public C1650i(C1649h c1649h) {
        this.f5408a = c1649h;
    }

    @Override // p143Gd.AbstractC1660s
    /* JADX INFO: renamed from: a */
    public final AbstractC1659r mo2773a() {
        return this.f5408a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1660s)) {
            return false;
        }
        AbstractC1660s abstractC1660s = (AbstractC1660s) obj;
        C1649h c1649h = this.f5408a;
        if (c1649h == null) {
            return abstractC1660s.mo2773a() == null;
        }
        return c1649h.equals(abstractC1660s.mo2773a());
    }

    public final int hashCode() {
        C1649h c1649h = this.f5408a;
        return (c1649h == null ? 0 : c1649h.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ExternalPrivacyContext{prequest=" + this.f5408a + "}";
    }
}
