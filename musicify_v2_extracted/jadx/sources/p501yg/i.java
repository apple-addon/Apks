package p501yg;

import J3.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends F.e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f85508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f85509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f85510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f85511e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f85512f;

    public i(String str, String str2, String str3, String str4, String str5, String str6) {
        this.f85507a = str;
        this.f85508b = str2;
        this.f85509c = str3;
        this.f85510d = str4;
        this.f85511e = str5;
        this.f85512f = str6;
    }

    @Override // yg.F.e.a
    public final String a() {
        return this.f85511e;
    }

    @Override // yg.F.e.a
    public final String b() {
        return this.f85512f;
    }

    @Override // yg.F.e.a
    public final String c() {
        return this.f85509c;
    }

    @Override // yg.F.e.a
    public final String d() {
        return this.f85507a;
    }

    @Override // yg.F.e.a
    public final String e() {
        return this.f85510d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof F.e.a)) {
            return false;
        }
        F.e.a aVar = (F.e.a) obj;
        if (!this.f85507a.equals(aVar.d()) || !this.f85508b.equals(aVar.g())) {
            return false;
        }
        String str = this.f85509c;
        if (str == null) {
            if (aVar.c() != null) {
                return false;
            }
        } else if (!str.equals(aVar.c())) {
            return false;
        }
        if (aVar.f() != null) {
            return false;
        }
        String str2 = this.f85510d;
        if (str2 == null) {
            if (aVar.e() != null) {
                return false;
            }
        } else if (!str2.equals(aVar.e())) {
            return false;
        }
        String str3 = this.f85511e;
        if (str3 == null) {
            if (aVar.a() != null) {
                return false;
            }
        } else if (!str3.equals(aVar.a())) {
            return false;
        }
        String str4 = this.f85512f;
        if (str4 == null) {
            return aVar.b() == null;
        }
        return str4.equals(aVar.b());
    }

    @Override // yg.F.e.a
    public final F.e.a.AbstractC0897a f() {
        return null;
    }

    @Override // yg.F.e.a
    public final String g() {
        return this.f85508b;
    }

    public final int hashCode() {
        int iHashCode = (((this.f85507a.hashCode() ^ 1000003) * 1000003) ^ this.f85508b.hashCode()) * 1000003;
        String str = this.f85509c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * (-721379959);
        String str2 = this.f85510d;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f85511e;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f85512f;
        return iHashCode4 ^ (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Application{identifier=");
        sb2.append(this.f85507a);
        sb2.append(", version=");
        sb2.append(this.f85508b);
        sb2.append(", displayVersion=");
        sb2.append(this.f85509c);
        sb2.append(", organization=null, installationUuid=");
        sb2.append(this.f85510d);
        sb2.append(", developmentPlatform=");
        sb2.append(this.f85511e);
        sb2.append(", developmentPlatformVersion=");
        return B.a(sb2, this.f85512f, "}");
    }
}
