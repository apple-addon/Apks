package p443vg;

import J3.B;

/* JADX INFO: renamed from: vg.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6348c extends L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f77806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f77807c;

    public C6348c(String str, String str2, String str3) {
        if (str == null) {
            throw new NullPointerException("Null crashlyticsInstallId");
        }
        this.f77805a = str;
        this.f77806b = str2;
        this.f77807c = str3;
    }

    @Override // p443vg.L
    public final String a() {
        return this.f77805a;
    }

    @Override // p443vg.L
    public final String b() {
        return this.f77807c;
    }

    @Override // p443vg.L
    public final String c() {
        return this.f77806b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof L)) {
            return false;
        }
        L l = (L) obj;
        if (!this.f77805a.equals(l.a())) {
            return false;
        }
        String str = this.f77806b;
        if (str == null) {
            if (l.c() != null) {
                return false;
            }
        } else if (!str.equals(l.c())) {
            return false;
        }
        String str2 = this.f77807c;
        if (str2 == null) {
            return l.b() == null;
        }
        return str2.equals(l.b());
    }

    public final int hashCode() {
        int iHashCode = (this.f77805a.hashCode() ^ 1000003) * 1000003;
        String str = this.f77806b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f77807c;
        return iHashCode2 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InstallIds{crashlyticsInstallId=");
        sb2.append(this.f77805a);
        sb2.append(", firebaseInstallationId=");
        sb2.append(this.f77806b);
        sb2.append(", firebaseAuthenticationToken=");
        return B.a(sb2, this.f77807c, "}");
    }
}
