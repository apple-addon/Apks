package p978yg;

import java.util.List;

/* JADX INFO: renamed from: yg.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25418n extends AbstractC25403F.e.d.a.b {

    /* JADX INFO: renamed from: a */
    public final List<AbstractC25403F.e.d.a.b.AbstractC26297d> f87461a;

    /* JADX INFO: renamed from: b */
    public final C25420p f87462b;

    /* JADX INFO: renamed from: c */
    public final AbstractC25403F.a f87463c;

    /* JADX INFO: renamed from: d */
    public final C25421q f87464d;

    /* JADX INFO: renamed from: e */
    public final List<AbstractC25403F.e.d.a.b.AbstractC26295a> f87465e;

    public C25418n() {
        throw null;
    }

    public C25418n(List list, C25420p c25420p, AbstractC25403F.a aVar, C25421q c25421q, List list2) {
        this.f87461a = list;
        this.f87462b = c25420p;
        this.f87463c = aVar;
        this.f87464d = c25421q;
        this.f87465e = list2;
    }

    @Override // p978yg.AbstractC25403F.e.d.a.b
    /* JADX INFO: renamed from: a */
    public final AbstractC25403F.a mo31512a() {
        return this.f87463c;
    }

    @Override // p978yg.AbstractC25403F.e.d.a.b
    /* JADX INFO: renamed from: b */
    public final List<AbstractC25403F.e.d.a.b.AbstractC26295a> mo31513b() {
        return this.f87465e;
    }

    @Override // p978yg.AbstractC25403F.e.d.a.b
    /* JADX INFO: renamed from: c */
    public final AbstractC25403F.e.d.a.b.AbstractC26296b mo31514c() {
        return this.f87462b;
    }

    @Override // p978yg.AbstractC25403F.e.d.a.b
    /* JADX INFO: renamed from: d */
    public final AbstractC25403F.e.d.a.b.c mo31515d() {
        return this.f87464d;
    }

    @Override // p978yg.AbstractC25403F.e.d.a.b
    /* JADX INFO: renamed from: e */
    public final List<AbstractC25403F.e.d.a.b.AbstractC26297d> mo31516e() {
        return this.f87461a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC25403F.e.d.a.b)) {
            return false;
        }
        AbstractC25403F.e.d.a.b bVar = (AbstractC25403F.e.d.a.b) obj;
        List<AbstractC25403F.e.d.a.b.AbstractC26297d> list = this.f87461a;
        if (list == null) {
            if (bVar.mo31516e() != null) {
                return false;
            }
        } else if (!list.equals(bVar.mo31516e())) {
            return false;
        }
        C25420p c25420p = this.f87462b;
        if (c25420p == null) {
            if (bVar.mo31514c() != null) {
                return false;
            }
        } else if (!c25420p.equals(bVar.mo31514c())) {
            return false;
        }
        AbstractC25403F.a aVar = this.f87463c;
        if (aVar == null) {
            if (bVar.mo31512a() != null) {
                return false;
            }
        } else if (!aVar.equals(bVar.mo31512a())) {
            return false;
        }
        return this.f87464d.equals(bVar.mo31515d()) && this.f87465e.equals(bVar.mo31513b());
    }

    public final int hashCode() {
        List<AbstractC25403F.e.d.a.b.AbstractC26297d> list = this.f87461a;
        int iHashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        C25420p c25420p = this.f87462b;
        int iHashCode2 = (iHashCode ^ (c25420p == null ? 0 : c25420p.hashCode())) * 1000003;
        AbstractC25403F.a aVar = this.f87463c;
        return this.f87465e.hashCode() ^ (((((aVar != null ? aVar.hashCode() : 0) ^ iHashCode2) * 1000003) ^ this.f87464d.hashCode()) * 1000003);
    }

    public final String toString() {
        return "Execution{threads=" + this.f87461a + ", exception=" + this.f87462b + ", appExitInfo=" + this.f87463c + ", signal=" + this.f87464d + ", binaries=" + this.f87465e + "}";
    }
}
