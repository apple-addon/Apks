package Hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f6268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ed.a f6270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ed.g<?, byte[]> f6271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ed.c f6272e;

    public k(l lVar, String str, Ed.a aVar, Ed.g gVar, Ed.c cVar) {
        this.f6268a = lVar;
        this.f6269b = str;
        this.f6270c = aVar;
        this.f6271d = gVar;
        this.f6272e = cVar;
    }

    @Override // Hd.t
    public final Ed.c a() {
        return this.f6272e;
    }

    @Override // Hd.t
    public final Ed.d<?> b() {
        return this.f6270c;
    }

    @Override // Hd.t
    public final Ed.g<?, byte[]> c() {
        return this.f6271d;
    }

    @Override // Hd.t
    public final u d() {
        return this.f6268a;
    }

    @Override // Hd.t
    public final String e() {
        return this.f6269b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f6268a.equals(tVar.d()) && this.f6269b.equals(tVar.e()) && this.f6270c.equals(tVar.b()) && this.f6271d.equals(tVar.c()) && this.f6272e.equals(tVar.a());
    }

    public final int hashCode() {
        return this.f6272e.hashCode() ^ ((((((((this.f6268a.hashCode() ^ 1000003) * 1000003) ^ this.f6269b.hashCode()) * 1000003) ^ this.f6270c.hashCode()) * 1000003) ^ this.f6271d.hashCode()) * 1000003);
    }

    public final String toString() {
        return "SendRequest{transportContext=" + this.f6268a + ", transportName=" + this.f6269b + ", event=" + this.f6270c + ", transformer=" + this.f6271d + ", encoding=" + this.f6272e + "}";
    }
}
