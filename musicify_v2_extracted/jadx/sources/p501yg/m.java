package p501yg;

import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends F.e.d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.e.d.a.b f85545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<F.c> f85546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<F.c> f85547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Boolean f85548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final F.e.d.a.c f85549e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<F.e.d.a.c> f85550f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f85551g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends F.e.d.a.AbstractC0898a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public F.e.d.a.b f85552a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<F.c> f85553b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<F.c> f85554c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Boolean f85555d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public F.e.d.a.c f85556e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public List<F.e.d.a.c> f85557f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f85558g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public byte f85559h;
    }

    public m() {
        throw null;
    }

    public m(F.e.d.a.b bVar, List list, List list2, Boolean bool, F.e.d.a.c cVar, List list3, int i10) {
        this.f85545a = bVar;
        this.f85546b = list;
        this.f85547c = list2;
        this.f85548d = bool;
        this.f85549e = cVar;
        this.f85550f = list3;
        this.f85551g = i10;
    }

    @Override // yg.F.e.d.a
    public final List<F.e.d.a.c> a() {
        return this.f85550f;
    }

    @Override // yg.F.e.d.a
    public final Boolean b() {
        return this.f85548d;
    }

    @Override // yg.F.e.d.a
    public final F.e.d.a.c c() {
        return this.f85549e;
    }

    @Override // yg.F.e.d.a
    public final List<F.c> d() {
        return this.f85546b;
    }

    @Override // yg.F.e.d.a
    public final F.e.d.a.b e() {
        return this.f85545a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof F.e.d.a)) {
            return false;
        }
        F.e.d.a aVar = (F.e.d.a) obj;
        if (!this.f85545a.equals(aVar.e())) {
            return false;
        }
        List<F.c> list = this.f85546b;
        if (list == null) {
            if (aVar.d() != null) {
                return false;
            }
        } else if (!list.equals(aVar.d())) {
            return false;
        }
        List<F.c> list2 = this.f85547c;
        if (list2 == null) {
            if (aVar.f() != null) {
                return false;
            }
        } else if (!list2.equals(aVar.f())) {
            return false;
        }
        Boolean bool = this.f85548d;
        if (bool == null) {
            if (aVar.b() != null) {
                return false;
            }
        } else if (!bool.equals(aVar.b())) {
            return false;
        }
        F.e.d.a.c cVar = this.f85549e;
        if (cVar == null) {
            if (aVar.c() != null) {
                return false;
            }
        } else if (!cVar.equals(aVar.c())) {
            return false;
        }
        List<F.e.d.a.c> list3 = this.f85550f;
        if (list3 == null) {
            if (aVar.a() != null) {
                return false;
            }
        } else if (!list3.equals(aVar.a())) {
            return false;
        }
        return this.f85551g == aVar.g();
    }

    @Override // yg.F.e.d.a
    public final List<F.c> f() {
        return this.f85547c;
    }

    @Override // yg.F.e.d.a
    public final int g() {
        return this.f85551g;
    }

    @Override // yg.F.e.d.a
    public final a h() {
        a aVar = new a();
        aVar.f85552a = this.f85545a;
        aVar.f85553b = this.f85546b;
        aVar.f85554c = this.f85547c;
        aVar.f85555d = this.f85548d;
        aVar.f85556e = this.f85549e;
        aVar.f85557f = this.f85550f;
        aVar.f85558g = this.f85551g;
        aVar.f85559h = (byte) 1;
        return aVar;
    }

    public final int hashCode() {
        int iHashCode = (this.f85545a.hashCode() ^ 1000003) * 1000003;
        List<F.c> list = this.f85546b;
        int iHashCode2 = (iHashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List<F.c> list2 = this.f85547c;
        int iHashCode3 = (iHashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        Boolean bool = this.f85548d;
        int iHashCode4 = (iHashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        F.e.d.a.c cVar = this.f85549e;
        int iHashCode5 = (iHashCode4 ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        List<F.e.d.a.c> list3 = this.f85550f;
        return this.f85551g ^ ((iHashCode5 ^ (list3 != null ? list3.hashCode() : 0)) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Application{execution=");
        sb2.append(this.f85545a);
        sb2.append(", customAttributes=");
        sb2.append(this.f85546b);
        sb2.append(", internalKeys=");
        sb2.append(this.f85547c);
        sb2.append(", background=");
        sb2.append(this.f85548d);
        sb2.append(", currentProcessDetails=");
        sb2.append(this.f85549e);
        sb2.append(", appProcessDetails=");
        sb2.append(this.f85550f);
        sb2.append(", uiOrientation=");
        return G8.m.b(this.f85551g, "}", sb2);
    }
}
