package vg;

import p195J3.C2446B;

/* JADX INFO: renamed from: vg.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23784c extends AbstractC23774L {

    /* JADX INFO: renamed from: a */
    public final String f79567a;

    /* JADX INFO: renamed from: b */
    public final String f79568b;

    /* JADX INFO: renamed from: c */
    public final String f79569c;

    public C23784c(String str, String str2, String str3) {
        if (str == null) {
            throw new NullPointerException("Null crashlyticsInstallId");
        }
        this.f79567a = str;
        this.f79568b = str2;
        this.f79569c = str3;
    }

    @Override // vg.AbstractC23774L
    /* JADX INFO: renamed from: a */
    public final String mo30135a() {
        return this.f79567a;
    }

    @Override // vg.AbstractC23774L
    /* JADX INFO: renamed from: b */
    public final String mo30136b() {
        return this.f79569c;
    }

    @Override // vg.AbstractC23774L
    /* JADX INFO: renamed from: c */
    public final String mo30137c() {
        return this.f79568b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC23774L)) {
            return false;
        }
        AbstractC23774L abstractC23774L = (AbstractC23774L) obj;
        if (!this.f79567a.equals(abstractC23774L.mo30135a())) {
            return false;
        }
        String str = this.f79568b;
        if (str == null) {
            if (abstractC23774L.mo30137c() != null) {
                return false;
            }
        } else if (!str.equals(abstractC23774L.mo30137c())) {
            return false;
        }
        String str2 = this.f79569c;
        if (str2 == null) {
            return abstractC23774L.mo30136b() == null;
        }
        return str2.equals(abstractC23774L.mo30136b());
    }

    public final int hashCode() {
        int iHashCode = (this.f79567a.hashCode() ^ 1000003) * 1000003;
        String str = this.f79568b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f79569c;
        return iHashCode2 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InstallIds{crashlyticsInstallId=");
        sb2.append(this.f79567a);
        sb2.append(", firebaseInstallationId=");
        sb2.append(this.f79568b);
        sb2.append(", firebaseAuthenticationToken=");
        return C2446B.m3847a(sb2, this.f79569c, "}");
    }
}
