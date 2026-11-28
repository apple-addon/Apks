package p501yg;

import p385sg.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C extends G.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f85270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f85271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f85272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f85273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f85274f;

    public C(String str, String str2, String str3, String str4, int i10, d dVar) {
        if (str == null) {
            throw new NullPointerException("Null appIdentifier");
        }
        this.f85269a = str;
        if (str2 == null) {
            throw new NullPointerException("Null versionCode");
        }
        this.f85270b = str2;
        if (str3 == null) {
            throw new NullPointerException("Null versionName");
        }
        this.f85271c = str3;
        if (str4 == null) {
            throw new NullPointerException("Null installUuid");
        }
        this.f85272d = str4;
        this.f85273e = i10;
        this.f85274f = dVar;
    }

    @Override // yg.G.a
    public final String a() {
        return this.f85269a;
    }

    @Override // yg.G.a
    public final int b() {
        return this.f85273e;
    }

    @Override // yg.G.a
    public final d c() {
        return this.f85274f;
    }

    @Override // yg.G.a
    public final String d() {
        return this.f85272d;
    }

    @Override // yg.G.a
    public final String e() {
        return this.f85270b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof G.a)) {
            return false;
        }
        G.a aVar = (G.a) obj;
        return this.f85269a.equals(aVar.a()) && this.f85270b.equals(aVar.e()) && this.f85271c.equals(aVar.f()) && this.f85272d.equals(aVar.d()) && this.f85273e == aVar.b() && this.f85274f.equals(aVar.c());
    }

    @Override // yg.G.a
    public final String f() {
        return this.f85271c;
    }

    public final int hashCode() {
        return this.f85274f.hashCode() ^ ((((((((((this.f85269a.hashCode() ^ 1000003) * 1000003) ^ this.f85270b.hashCode()) * 1000003) ^ this.f85271c.hashCode()) * 1000003) ^ this.f85272d.hashCode()) * 1000003) ^ this.f85273e) * 1000003);
    }

    public final String toString() {
        return "AppData{appIdentifier=" + this.f85269a + ", versionCode=" + this.f85270b + ", versionName=" + this.f85271c + ", installUuid=" + this.f85272d + ", deliveryMechanism=" + this.f85273e + ", developmentPlatformProvider=" + this.f85274f + "}";
    }
}
