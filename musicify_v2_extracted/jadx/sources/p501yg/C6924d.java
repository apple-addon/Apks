package p501yg;

import J3.B;

/* JADX INFO: renamed from: yg.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6924d extends F.a.AbstractC0896a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f85476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f85477c;

    public C6924d(String str, String str2, String str3) {
        this.f85475a = str;
        this.f85476b = str2;
        this.f85477c = str3;
    }

    @Override // yg.F.a.AbstractC0896a
    public final String a() {
        return this.f85475a;
    }

    @Override // yg.F.a.AbstractC0896a
    public final String b() {
        return this.f85477c;
    }

    @Override // yg.F.a.AbstractC0896a
    public final String c() {
        return this.f85476b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof F.a.AbstractC0896a)) {
            return false;
        }
        F.a.AbstractC0896a abstractC0896a = (F.a.AbstractC0896a) obj;
        return this.f85475a.equals(abstractC0896a.a()) && this.f85476b.equals(abstractC0896a.c()) && this.f85477c.equals(abstractC0896a.b());
    }

    public final int hashCode() {
        return this.f85477c.hashCode() ^ ((((this.f85475a.hashCode() ^ 1000003) * 1000003) ^ this.f85476b.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BuildIdMappingForArch{arch=");
        sb2.append(this.f85475a);
        sb2.append(", libraryName=");
        sb2.append(this.f85476b);
        sb2.append(", buildId=");
        return B.a(sb2, this.f85477c, "}");
    }
}
