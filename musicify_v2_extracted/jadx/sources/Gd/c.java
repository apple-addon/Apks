package Gd;

import J3.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f5348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f5353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f5354g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f5355h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f5356i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f5357j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f5358k;
    public final String l;

    public c(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.f5348a = num;
        this.f5349b = str;
        this.f5350c = str2;
        this.f5351d = str3;
        this.f5352e = str4;
        this.f5353f = str5;
        this.f5354g = str6;
        this.f5355h = str7;
        this.f5356i = str8;
        this.f5357j = str9;
        this.f5358k = str10;
        this.l = str11;
    }

    @Override // Gd.a
    public final String a() {
        return this.l;
    }

    @Override // Gd.a
    public final String b() {
        return this.f5357j;
    }

    @Override // Gd.a
    public final String c() {
        return this.f5351d;
    }

    @Override // Gd.a
    public final String d() {
        return this.f5355h;
    }

    @Override // Gd.a
    public final String e() {
        return this.f5350c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        Integer num = this.f5348a;
        if (num == null) {
            if (aVar.l() != null) {
                return false;
            }
        } else if (!num.equals(aVar.l())) {
            return false;
        }
        String str = this.f5349b;
        if (str == null) {
            if (aVar.i() != null) {
                return false;
            }
        } else if (!str.equals(aVar.i())) {
            return false;
        }
        String str2 = this.f5350c;
        if (str2 == null) {
            if (aVar.e() != null) {
                return false;
            }
        } else if (!str2.equals(aVar.e())) {
            return false;
        }
        String str3 = this.f5351d;
        if (str3 == null) {
            if (aVar.c() != null) {
                return false;
            }
        } else if (!str3.equals(aVar.c())) {
            return false;
        }
        String str4 = this.f5352e;
        if (str4 == null) {
            if (aVar.k() != null) {
                return false;
            }
        } else if (!str4.equals(aVar.k())) {
            return false;
        }
        String str5 = this.f5353f;
        if (str5 == null) {
            if (aVar.j() != null) {
                return false;
            }
        } else if (!str5.equals(aVar.j())) {
            return false;
        }
        String str6 = this.f5354g;
        if (str6 == null) {
            if (aVar.g() != null) {
                return false;
            }
        } else if (!str6.equals(aVar.g())) {
            return false;
        }
        String str7 = this.f5355h;
        if (str7 == null) {
            if (aVar.d() != null) {
                return false;
            }
        } else if (!str7.equals(aVar.d())) {
            return false;
        }
        String str8 = this.f5356i;
        if (str8 == null) {
            if (aVar.f() != null) {
                return false;
            }
        } else if (!str8.equals(aVar.f())) {
            return false;
        }
        String str9 = this.f5357j;
        if (str9 == null) {
            if (aVar.b() != null) {
                return false;
            }
        } else if (!str9.equals(aVar.b())) {
            return false;
        }
        String str10 = this.f5358k;
        if (str10 == null) {
            if (aVar.h() != null) {
                return false;
            }
        } else if (!str10.equals(aVar.h())) {
            return false;
        }
        String str11 = this.l;
        if (str11 == null) {
            return aVar.a() == null;
        }
        return str11.equals(aVar.a());
    }

    @Override // Gd.a
    public final String f() {
        return this.f5356i;
    }

    @Override // Gd.a
    public final String g() {
        return this.f5354g;
    }

    @Override // Gd.a
    public final String h() {
        return this.f5358k;
    }

    public final int hashCode() {
        Integer num = this.f5348a;
        int iHashCode = ((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003;
        String str = this.f5349b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f5350c;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f5351d;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f5352e;
        int iHashCode5 = (iHashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.f5353f;
        int iHashCode6 = (iHashCode5 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.f5354g;
        int iHashCode7 = (iHashCode6 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.f5355h;
        int iHashCode8 = (iHashCode7 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        String str8 = this.f5356i;
        int iHashCode9 = (iHashCode8 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.f5357j;
        int iHashCode10 = (iHashCode9 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
        String str10 = this.f5358k;
        int iHashCode11 = (iHashCode10 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
        String str11 = this.l;
        return iHashCode11 ^ (str11 != null ? str11.hashCode() : 0);
    }

    @Override // Gd.a
    public final String i() {
        return this.f5349b;
    }

    @Override // Gd.a
    public final String j() {
        return this.f5353f;
    }

    @Override // Gd.a
    public final String k() {
        return this.f5352e;
    }

    @Override // Gd.a
    public final Integer l() {
        return this.f5348a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AndroidClientInfo{sdkVersion=");
        sb2.append(this.f5348a);
        sb2.append(", model=");
        sb2.append(this.f5349b);
        sb2.append(", hardware=");
        sb2.append(this.f5350c);
        sb2.append(", device=");
        sb2.append(this.f5351d);
        sb2.append(", product=");
        sb2.append(this.f5352e);
        sb2.append(", osBuild=");
        sb2.append(this.f5353f);
        sb2.append(", manufacturer=");
        sb2.append(this.f5354g);
        sb2.append(", fingerprint=");
        sb2.append(this.f5355h);
        sb2.append(", locale=");
        sb2.append(this.f5356i);
        sb2.append(", country=");
        sb2.append(this.f5357j);
        sb2.append(", mccMnc=");
        sb2.append(this.f5358k);
        sb2.append(", applicationBuild=");
        return B.a(sb2, this.l, "}");
    }
}
