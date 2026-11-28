package p978yg;

/* JADX INFO: renamed from: yg.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25399B extends AbstractC25404G {

    /* JADX INFO: renamed from: a */
    public final C25400C f87161a;

    /* JADX INFO: renamed from: b */
    public final C25402E f87162b;

    /* JADX INFO: renamed from: c */
    public final C25401D f87163c;

    public C25399B(C25400C c25400c, C25402E c25402e, C25401D c25401d) {
        this.f87161a = c25400c;
        this.f87162b = c25402e;
        this.f87163c = c25401d;
    }

    @Override // p978yg.AbstractC25404G
    /* JADX INFO: renamed from: a */
    public final AbstractC25404G.a mo31415a() {
        return this.f87161a;
    }

    @Override // p978yg.AbstractC25404G
    /* JADX INFO: renamed from: b */
    public final AbstractC25404G.b mo31416b() {
        return this.f87163c;
    }

    @Override // p978yg.AbstractC25404G
    /* JADX INFO: renamed from: c */
    public final AbstractC25404G.c mo31417c() {
        return this.f87162b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC25404G)) {
            return false;
        }
        AbstractC25404G abstractC25404G = (AbstractC25404G) obj;
        return this.f87161a.equals(abstractC25404G.mo31415a()) && this.f87162b.equals(abstractC25404G.mo31417c()) && this.f87163c.equals(abstractC25404G.mo31416b());
    }

    public final int hashCode() {
        return this.f87163c.hashCode() ^ ((((this.f87161a.hashCode() ^ 1000003) * 1000003) ^ this.f87162b.hashCode()) * 1000003);
    }

    public final String toString() {
        return "StaticSessionData{appData=" + this.f87161a + ", osData=" + this.f87162b + ", deviceData=" + this.f87163c + "}";
    }
}
