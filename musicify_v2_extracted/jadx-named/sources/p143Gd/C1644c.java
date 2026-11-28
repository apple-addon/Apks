package p143Gd;

import p195J3.C2446B;

/* JADX INFO: renamed from: Gd.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1644c extends AbstractC1642a {

    /* JADX INFO: renamed from: a */
    public final Integer f5388a;

    /* JADX INFO: renamed from: b */
    public final String f5389b;

    /* JADX INFO: renamed from: c */
    public final String f5390c;

    /* JADX INFO: renamed from: d */
    public final String f5391d;

    /* JADX INFO: renamed from: e */
    public final String f5392e;

    /* JADX INFO: renamed from: f */
    public final String f5393f;

    /* JADX INFO: renamed from: g */
    public final String f5394g;

    /* JADX INFO: renamed from: h */
    public final String f5395h;

    /* JADX INFO: renamed from: i */
    public final String f5396i;

    /* JADX INFO: renamed from: j */
    public final String f5397j;

    /* JADX INFO: renamed from: k */
    public final String f5398k;

    /* JADX INFO: renamed from: l */
    public final String f5399l;

    public C1644c(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.f5388a = num;
        this.f5389b = str;
        this.f5390c = str2;
        this.f5391d = str3;
        this.f5392e = str4;
        this.f5393f = str5;
        this.f5394g = str6;
        this.f5395h = str7;
        this.f5396i = str8;
        this.f5397j = str9;
        this.f5398k = str10;
        this.f5399l = str11;
    }

    @Override // p143Gd.AbstractC1642a
    /* JADX INFO: renamed from: a */
    public final String mo2753a() {
        return this.f5399l;
    }

    @Override // p143Gd.AbstractC1642a
    /* JADX INFO: renamed from: b */
    public final String mo2754b() {
        return this.f5397j;
    }

    @Override // p143Gd.AbstractC1642a
    /* JADX INFO: renamed from: c */
    public final String mo2755c() {
        return this.f5391d;
    }

    @Override // p143Gd.AbstractC1642a
    /* JADX INFO: renamed from: d */
    public final String mo2756d() {
        return this.f5395h;
    }

    @Override // p143Gd.AbstractC1642a
    /* JADX INFO: renamed from: e */
    public final String mo2757e() {
        return this.f5390c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1642a)) {
            return false;
        }
        AbstractC1642a abstractC1642a = (AbstractC1642a) obj;
        Integer num = this.f5388a;
        if (num == null) {
            if (abstractC1642a.mo2764l() != null) {
                return false;
            }
        } else if (!num.equals(abstractC1642a.mo2764l())) {
            return false;
        }
        String str = this.f5389b;
        if (str == null) {
            if (abstractC1642a.mo2761i() != null) {
                return false;
            }
        } else if (!str.equals(abstractC1642a.mo2761i())) {
            return false;
        }
        String str2 = this.f5390c;
        if (str2 == null) {
            if (abstractC1642a.mo2757e() != null) {
                return false;
            }
        } else if (!str2.equals(abstractC1642a.mo2757e())) {
            return false;
        }
        String str3 = this.f5391d;
        if (str3 == null) {
            if (abstractC1642a.mo2755c() != null) {
                return false;
            }
        } else if (!str3.equals(abstractC1642a.mo2755c())) {
            return false;
        }
        String str4 = this.f5392e;
        if (str4 == null) {
            if (abstractC1642a.mo2763k() != null) {
                return false;
            }
        } else if (!str4.equals(abstractC1642a.mo2763k())) {
            return false;
        }
        String str5 = this.f5393f;
        if (str5 == null) {
            if (abstractC1642a.mo2762j() != null) {
                return false;
            }
        } else if (!str5.equals(abstractC1642a.mo2762j())) {
            return false;
        }
        String str6 = this.f5394g;
        if (str6 == null) {
            if (abstractC1642a.mo2759g() != null) {
                return false;
            }
        } else if (!str6.equals(abstractC1642a.mo2759g())) {
            return false;
        }
        String str7 = this.f5395h;
        if (str7 == null) {
            if (abstractC1642a.mo2756d() != null) {
                return false;
            }
        } else if (!str7.equals(abstractC1642a.mo2756d())) {
            return false;
        }
        String str8 = this.f5396i;
        if (str8 == null) {
            if (abstractC1642a.mo2758f() != null) {
                return false;
            }
        } else if (!str8.equals(abstractC1642a.mo2758f())) {
            return false;
        }
        String str9 = this.f5397j;
        if (str9 == null) {
            if (abstractC1642a.mo2754b() != null) {
                return false;
            }
        } else if (!str9.equals(abstractC1642a.mo2754b())) {
            return false;
        }
        String str10 = this.f5398k;
        if (str10 == null) {
            if (abstractC1642a.mo2760h() != null) {
                return false;
            }
        } else if (!str10.equals(abstractC1642a.mo2760h())) {
            return false;
        }
        String str11 = this.f5399l;
        if (str11 == null) {
            return abstractC1642a.mo2753a() == null;
        }
        return str11.equals(abstractC1642a.mo2753a());
    }

    @Override // p143Gd.AbstractC1642a
    /* JADX INFO: renamed from: f */
    public final String mo2758f() {
        return this.f5396i;
    }

    @Override // p143Gd.AbstractC1642a
    /* JADX INFO: renamed from: g */
    public final String mo2759g() {
        return this.f5394g;
    }

    @Override // p143Gd.AbstractC1642a
    /* JADX INFO: renamed from: h */
    public final String mo2760h() {
        return this.f5398k;
    }

    public final int hashCode() {
        Integer num = this.f5388a;
        int iHashCode = ((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003;
        String str = this.f5389b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f5390c;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f5391d;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f5392e;
        int iHashCode5 = (iHashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.f5393f;
        int iHashCode6 = (iHashCode5 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.f5394g;
        int iHashCode7 = (iHashCode6 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.f5395h;
        int iHashCode8 = (iHashCode7 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        String str8 = this.f5396i;
        int iHashCode9 = (iHashCode8 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.f5397j;
        int iHashCode10 = (iHashCode9 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
        String str10 = this.f5398k;
        int iHashCode11 = (iHashCode10 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
        String str11 = this.f5399l;
        return iHashCode11 ^ (str11 != null ? str11.hashCode() : 0);
    }

    @Override // p143Gd.AbstractC1642a
    /* JADX INFO: renamed from: i */
    public final String mo2761i() {
        return this.f5389b;
    }

    @Override // p143Gd.AbstractC1642a
    /* JADX INFO: renamed from: j */
    public final String mo2762j() {
        return this.f5393f;
    }

    @Override // p143Gd.AbstractC1642a
    /* JADX INFO: renamed from: k */
    public final String mo2763k() {
        return this.f5392e;
    }

    @Override // p143Gd.AbstractC1642a
    /* JADX INFO: renamed from: l */
    public final Integer mo2764l() {
        return this.f5388a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AndroidClientInfo{sdkVersion=");
        sb2.append(this.f5388a);
        sb2.append(", model=");
        sb2.append(this.f5389b);
        sb2.append(", hardware=");
        sb2.append(this.f5390c);
        sb2.append(", device=");
        sb2.append(this.f5391d);
        sb2.append(", product=");
        sb2.append(this.f5392e);
        sb2.append(", osBuild=");
        sb2.append(this.f5393f);
        sb2.append(", manufacturer=");
        sb2.append(this.f5394g);
        sb2.append(", fingerprint=");
        sb2.append(this.f5395h);
        sb2.append(", locale=");
        sb2.append(this.f5396i);
        sb2.append(", country=");
        sb2.append(this.f5397j);
        sb2.append(", mccMnc=");
        sb2.append(this.f5398k);
        sb2.append(", applicationBuild=");
        return C2446B.m3847a(sb2, this.f5399l, "}");
    }
}
