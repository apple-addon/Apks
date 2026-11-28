package p978yg;

import java.util.List;
import p138G8.C1592m;

/* JADX INFO: renamed from: yg.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25417m extends AbstractC25403F.e.d.a {

    /* JADX INFO: renamed from: a */
    public final AbstractC25403F.e.d.a.b f87446a;

    /* JADX INFO: renamed from: b */
    public final List<AbstractC25403F.c> f87447b;

    /* JADX INFO: renamed from: c */
    public final List<AbstractC25403F.c> f87448c;

    /* JADX INFO: renamed from: d */
    public final Boolean f87449d;

    /* JADX INFO: renamed from: e */
    public final AbstractC25403F.e.d.a.c f87450e;

    /* JADX INFO: renamed from: f */
    public final List<AbstractC25403F.e.d.a.c> f87451f;

    /* JADX INFO: renamed from: g */
    public final int f87452g;

    /* JADX INFO: renamed from: yg.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC25403F.e.d.a.AbstractC26294a {

        /* JADX INFO: renamed from: a */
        public AbstractC25403F.e.d.a.b f87453a;

        /* JADX INFO: renamed from: b */
        public List<AbstractC25403F.c> f87454b;

        /* JADX INFO: renamed from: c */
        public List<AbstractC25403F.c> f87455c;

        /* JADX INFO: renamed from: d */
        public Boolean f87456d;

        /* JADX INFO: renamed from: e */
        public AbstractC25403F.e.d.a.c f87457e;

        /* JADX INFO: renamed from: f */
        public List<AbstractC25403F.e.d.a.c> f87458f;

        /* JADX INFO: renamed from: g */
        public int f87459g;

        /* JADX INFO: renamed from: h */
        public byte f87460h;
    }

    public C25417m() {
        throw null;
    }

    public C25417m(AbstractC25403F.e.d.a.b bVar, List list, List list2, Boolean bool, AbstractC25403F.e.d.a.c cVar, List list3, int i10) {
        this.f87446a = bVar;
        this.f87447b = list;
        this.f87448c = list2;
        this.f87449d = bool;
        this.f87450e = cVar;
        this.f87451f = list3;
        this.f87452g = i10;
    }

    @Override // p978yg.AbstractC25403F.e.d.a
    /* JADX INFO: renamed from: a */
    public final List<AbstractC25403F.e.d.a.c> mo31504a() {
        return this.f87451f;
    }

    @Override // p978yg.AbstractC25403F.e.d.a
    /* JADX INFO: renamed from: b */
    public final Boolean mo31505b() {
        return this.f87449d;
    }

    @Override // p978yg.AbstractC25403F.e.d.a
    /* JADX INFO: renamed from: c */
    public final AbstractC25403F.e.d.a.c mo31506c() {
        return this.f87450e;
    }

    @Override // p978yg.AbstractC25403F.e.d.a
    /* JADX INFO: renamed from: d */
    public final List<AbstractC25403F.c> mo31507d() {
        return this.f87447b;
    }

    @Override // p978yg.AbstractC25403F.e.d.a
    /* JADX INFO: renamed from: e */
    public final AbstractC25403F.e.d.a.b mo31508e() {
        return this.f87446a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC25403F.e.d.a)) {
            return false;
        }
        AbstractC25403F.e.d.a aVar = (AbstractC25403F.e.d.a) obj;
        if (!this.f87446a.equals(aVar.mo31508e())) {
            return false;
        }
        List<AbstractC25403F.c> list = this.f87447b;
        if (list == null) {
            if (aVar.mo31507d() != null) {
                return false;
            }
        } else if (!list.equals(aVar.mo31507d())) {
            return false;
        }
        List<AbstractC25403F.c> list2 = this.f87448c;
        if (list2 == null) {
            if (aVar.mo31509f() != null) {
                return false;
            }
        } else if (!list2.equals(aVar.mo31509f())) {
            return false;
        }
        Boolean bool = this.f87449d;
        if (bool == null) {
            if (aVar.mo31505b() != null) {
                return false;
            }
        } else if (!bool.equals(aVar.mo31505b())) {
            return false;
        }
        AbstractC25403F.e.d.a.c cVar = this.f87450e;
        if (cVar == null) {
            if (aVar.mo31506c() != null) {
                return false;
            }
        } else if (!cVar.equals(aVar.mo31506c())) {
            return false;
        }
        List<AbstractC25403F.e.d.a.c> list3 = this.f87451f;
        if (list3 == null) {
            if (aVar.mo31504a() != null) {
                return false;
            }
        } else if (!list3.equals(aVar.mo31504a())) {
            return false;
        }
        return this.f87452g == aVar.mo31510g();
    }

    @Override // p978yg.AbstractC25403F.e.d.a
    /* JADX INFO: renamed from: f */
    public final List<AbstractC25403F.c> mo31509f() {
        return this.f87448c;
    }

    @Override // p978yg.AbstractC25403F.e.d.a
    /* JADX INFO: renamed from: g */
    public final int mo31510g() {
        return this.f87452g;
    }

    @Override // p978yg.AbstractC25403F.e.d.a
    /* JADX INFO: renamed from: h */
    public final a mo31511h() {
        a aVar = new a();
        aVar.f87453a = this.f87446a;
        aVar.f87454b = this.f87447b;
        aVar.f87455c = this.f87448c;
        aVar.f87456d = this.f87449d;
        aVar.f87457e = this.f87450e;
        aVar.f87458f = this.f87451f;
        aVar.f87459g = this.f87452g;
        aVar.f87460h = (byte) 1;
        return aVar;
    }

    public final int hashCode() {
        int iHashCode = (this.f87446a.hashCode() ^ 1000003) * 1000003;
        List<AbstractC25403F.c> list = this.f87447b;
        int iHashCode2 = (iHashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List<AbstractC25403F.c> list2 = this.f87448c;
        int iHashCode3 = (iHashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        Boolean bool = this.f87449d;
        int iHashCode4 = (iHashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        AbstractC25403F.e.d.a.c cVar = this.f87450e;
        int iHashCode5 = (iHashCode4 ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        List<AbstractC25403F.e.d.a.c> list3 = this.f87451f;
        return this.f87452g ^ ((iHashCode5 ^ (list3 != null ? list3.hashCode() : 0)) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Application{execution=");
        sb2.append(this.f87446a);
        sb2.append(", customAttributes=");
        sb2.append(this.f87447b);
        sb2.append(", internalKeys=");
        sb2.append(this.f87448c);
        sb2.append(", background=");
        sb2.append(this.f87449d);
        sb2.append(", currentProcessDetails=");
        sb2.append(this.f87450e);
        sb2.append(", appProcessDetails=");
        sb2.append(this.f87451f);
        sb2.append(", uiOrientation=");
        return C1592m.m2677b(this.f87452g, "}", sb2);
    }
}
