package p978yg;

import p195J3.C2446B;

/* JADX INFO: renamed from: yg.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25413i extends AbstractC25403F.e.a {

    /* JADX INFO: renamed from: a */
    public final String f87408a;

    /* JADX INFO: renamed from: b */
    public final String f87409b;

    /* JADX INFO: renamed from: c */
    public final String f87410c;

    /* JADX INFO: renamed from: d */
    public final String f87411d;

    /* JADX INFO: renamed from: e */
    public final String f87412e;

    /* JADX INFO: renamed from: f */
    public final String f87413f;

    public C25413i(String str, String str2, String str3, String str4, String str5, String str6) {
        this.f87408a = str;
        this.f87409b = str2;
        this.f87410c = str3;
        this.f87411d = str4;
        this.f87412e = str5;
        this.f87413f = str6;
    }

    @Override // p978yg.AbstractC25403F.e.a
    /* JADX INFO: renamed from: a */
    public final String mo31482a() {
        return this.f87412e;
    }

    @Override // p978yg.AbstractC25403F.e.a
    /* JADX INFO: renamed from: b */
    public final String mo31483b() {
        return this.f87413f;
    }

    @Override // p978yg.AbstractC25403F.e.a
    /* JADX INFO: renamed from: c */
    public final String mo31484c() {
        return this.f87410c;
    }

    @Override // p978yg.AbstractC25403F.e.a
    /* JADX INFO: renamed from: d */
    public final String mo31485d() {
        return this.f87408a;
    }

    @Override // p978yg.AbstractC25403F.e.a
    /* JADX INFO: renamed from: e */
    public final String mo31486e() {
        return this.f87411d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC25403F.e.a)) {
            return false;
        }
        AbstractC25403F.e.a aVar = (AbstractC25403F.e.a) obj;
        if (!this.f87408a.equals(aVar.mo31485d()) || !this.f87409b.equals(aVar.mo31488g())) {
            return false;
        }
        String str = this.f87410c;
        if (str == null) {
            if (aVar.mo31484c() != null) {
                return false;
            }
        } else if (!str.equals(aVar.mo31484c())) {
            return false;
        }
        if (aVar.mo31487f() != null) {
            return false;
        }
        String str2 = this.f87411d;
        if (str2 == null) {
            if (aVar.mo31486e() != null) {
                return false;
            }
        } else if (!str2.equals(aVar.mo31486e())) {
            return false;
        }
        String str3 = this.f87412e;
        if (str3 == null) {
            if (aVar.mo31482a() != null) {
                return false;
            }
        } else if (!str3.equals(aVar.mo31482a())) {
            return false;
        }
        String str4 = this.f87413f;
        if (str4 == null) {
            return aVar.mo31483b() == null;
        }
        return str4.equals(aVar.mo31483b());
    }

    @Override // p978yg.AbstractC25403F.e.a
    /* JADX INFO: renamed from: f */
    public final AbstractC25403F.e.a.AbstractC26293a mo31487f() {
        return null;
    }

    @Override // p978yg.AbstractC25403F.e.a
    /* JADX INFO: renamed from: g */
    public final String mo31488g() {
        return this.f87409b;
    }

    public final int hashCode() {
        int iHashCode = (((this.f87408a.hashCode() ^ 1000003) * 1000003) ^ this.f87409b.hashCode()) * 1000003;
        String str = this.f87410c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * (-721379959);
        String str2 = this.f87411d;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f87412e;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f87413f;
        return iHashCode4 ^ (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Application{identifier=");
        sb2.append(this.f87408a);
        sb2.append(", version=");
        sb2.append(this.f87409b);
        sb2.append(", displayVersion=");
        sb2.append(this.f87410c);
        sb2.append(", organization=null, installationUuid=");
        sb2.append(this.f87411d);
        sb2.append(", developmentPlatform=");
        sb2.append(this.f87412e);
        sb2.append(", developmentPlatformVersion=");
        return C2446B.m3847a(sb2, this.f87413f, "}");
    }
}
