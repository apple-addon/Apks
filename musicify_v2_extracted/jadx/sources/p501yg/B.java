package p501yg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B extends G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C f85266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E f85267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D f85268c;

    public B(C c10, E e10, D d10) {
        this.f85266a = c10;
        this.f85267b = e10;
        this.f85268c = d10;
    }

    @Override // p501yg.G
    public final G.a a() {
        return this.f85266a;
    }

    @Override // p501yg.G
    public final G.b b() {
        return this.f85268c;
    }

    @Override // p501yg.G
    public final G.c c() {
        return this.f85267b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof G)) {
            return false;
        }
        G g10 = (G) obj;
        return this.f85266a.equals(g10.a()) && this.f85267b.equals(g10.c()) && this.f85268c.equals(g10.b());
    }

    public final int hashCode() {
        return this.f85268c.hashCode() ^ ((((this.f85266a.hashCode() ^ 1000003) * 1000003) ^ this.f85267b.hashCode()) * 1000003);
    }

    public final String toString() {
        return "StaticSessionData{appData=" + this.f85266a + ", osData=" + this.f85267b + ", deviceData=" + this.f85268c + "}";
    }
}
