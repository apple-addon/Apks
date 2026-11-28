package p978yg;

import sg.C23200d;

/* JADX INFO: renamed from: yg.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25400C extends AbstractC25404G.a {

    /* JADX INFO: renamed from: a */
    public final String f87164a;

    /* JADX INFO: renamed from: b */
    public final String f87165b;

    /* JADX INFO: renamed from: c */
    public final String f87166c;

    /* JADX INFO: renamed from: d */
    public final String f87167d;

    /* JADX INFO: renamed from: e */
    public final int f87168e;

    /* JADX INFO: renamed from: f */
    public final C23200d f87169f;

    public C25400C(String str, String str2, String str3, String str4, int i10, C23200d c23200d) {
        if (str == null) {
            throw new NullPointerException("Null appIdentifier");
        }
        this.f87164a = str;
        if (str2 == null) {
            throw new NullPointerException("Null versionCode");
        }
        this.f87165b = str2;
        if (str3 == null) {
            throw new NullPointerException("Null versionName");
        }
        this.f87166c = str3;
        if (str4 == null) {
            throw new NullPointerException("Null installUuid");
        }
        this.f87167d = str4;
        this.f87168e = i10;
        this.f87169f = c23200d;
    }

    @Override // p978yg.AbstractC25404G.a
    /* JADX INFO: renamed from: a */
    public final String mo31418a() {
        return this.f87164a;
    }

    @Override // p978yg.AbstractC25404G.a
    /* JADX INFO: renamed from: b */
    public final int mo31419b() {
        return this.f87168e;
    }

    @Override // p978yg.AbstractC25404G.a
    /* JADX INFO: renamed from: c */
    public final C23200d mo31420c() {
        return this.f87169f;
    }

    @Override // p978yg.AbstractC25404G.a
    /* JADX INFO: renamed from: d */
    public final String mo31421d() {
        return this.f87167d;
    }

    @Override // p978yg.AbstractC25404G.a
    /* JADX INFO: renamed from: e */
    public final String mo31422e() {
        return this.f87165b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC25404G.a)) {
            return false;
        }
        AbstractC25404G.a aVar = (AbstractC25404G.a) obj;
        return this.f87164a.equals(aVar.mo31418a()) && this.f87165b.equals(aVar.mo31422e()) && this.f87166c.equals(aVar.mo31423f()) && this.f87167d.equals(aVar.mo31421d()) && this.f87168e == aVar.mo31419b() && this.f87169f.equals(aVar.mo31420c());
    }

    @Override // p978yg.AbstractC25404G.a
    /* JADX INFO: renamed from: f */
    public final String mo31423f() {
        return this.f87166c;
    }

    public final int hashCode() {
        return this.f87169f.hashCode() ^ ((((((((((this.f87164a.hashCode() ^ 1000003) * 1000003) ^ this.f87165b.hashCode()) * 1000003) ^ this.f87166c.hashCode()) * 1000003) ^ this.f87167d.hashCode()) * 1000003) ^ this.f87168e) * 1000003);
    }

    public final String toString() {
        return "AppData{appIdentifier=" + this.f87164a + ", versionCode=" + this.f87165b + ", versionName=" + this.f87166c + ", installUuid=" + this.f87167d + ", deliveryMechanism=" + this.f87168e + ", developmentPlatformProvider=" + this.f87169f + "}";
    }
}
