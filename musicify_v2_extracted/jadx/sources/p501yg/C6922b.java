package p501yg;

import A3.f;

/* JADX INFO: renamed from: yg.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6922b extends F {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f85433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f85434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f85435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f85436e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f85437f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f85438g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f85439h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f85440i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f85441j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final F.e f85442k;
    public final F.d l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final F.a f85443m;

    /* JADX INFO: renamed from: yg.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends F.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f85444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f85445b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f85446c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f85447d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f85448e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f85449f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f85450g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f85451h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public String f85452i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public F.e f85453j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public F.d f85454k;
        public F.a l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public byte f85455m;

        public final C6922b a() {
            if (this.f85455m == 1 && this.f85444a != null && this.f85445b != null && this.f85447d != null && this.f85451h != null && this.f85452i != null) {
                return new C6922b(this.f85444a, this.f85445b, this.f85446c, this.f85447d, this.f85448e, this.f85449f, this.f85450g, this.f85451h, this.f85452i, this.f85453j, this.f85454k, this.l);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f85444a == null) {
                sb2.append(" sdkVersion");
            }
            if (this.f85445b == null) {
                sb2.append(" gmpAppId");
            }
            if ((1 & this.f85455m) == 0) {
                sb2.append(" platform");
            }
            if (this.f85447d == null) {
                sb2.append(" installationUuid");
            }
            if (this.f85451h == null) {
                sb2.append(" buildVersion");
            }
            if (this.f85452i == null) {
                sb2.append(" displayVersion");
            }
            throw new IllegalStateException(f.d("Missing required properties:", sb2));
        }
    }

    public C6922b(String str, String str2, int i10, String str3, String str4, String str5, String str6, String str7, String str8, F.e eVar, F.d dVar, F.a aVar) {
        this.f85433b = str;
        this.f85434c = str2;
        this.f85435d = i10;
        this.f85436e = str3;
        this.f85437f = str4;
        this.f85438g = str5;
        this.f85439h = str6;
        this.f85440i = str7;
        this.f85441j = str8;
        this.f85442k = eVar;
        this.l = dVar;
        this.f85443m = aVar;
    }

    @Override // p501yg.F
    public final F.a a() {
        return this.f85443m;
    }

    @Override // p501yg.F
    public final String b() {
        return this.f85439h;
    }

    @Override // p501yg.F
    public final String c() {
        return this.f85440i;
    }

    @Override // p501yg.F
    public final String d() {
        return this.f85441j;
    }

    @Override // p501yg.F
    public final String e() {
        return this.f85438g;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        F f10 = (F) obj;
        if (!this.f85433b.equals(f10.k()) || !this.f85434c.equals(f10.g()) || this.f85435d != f10.j() || !this.f85436e.equals(f10.h())) {
            return false;
        }
        String str = this.f85437f;
        if (str == null) {
            if (f10.f() != null) {
                return false;
            }
        } else if (!str.equals(f10.f())) {
            return false;
        }
        String str2 = this.f85438g;
        if (str2 == null) {
            if (f10.e() != null) {
                return false;
            }
        } else if (!str2.equals(f10.e())) {
            return false;
        }
        String str3 = this.f85439h;
        if (str3 == null) {
            if (f10.b() != null) {
                return false;
            }
        } else if (!str3.equals(f10.b())) {
            return false;
        }
        if (!this.f85440i.equals(f10.c()) || !this.f85441j.equals(f10.d())) {
            return false;
        }
        F.e eVar = this.f85442k;
        if (eVar == null) {
            if (f10.l() != null) {
                return false;
            }
        } else if (!eVar.equals(f10.l())) {
            return false;
        }
        F.d dVar = this.l;
        if (dVar == null) {
            if (f10.i() != null) {
                return false;
            }
        } else if (!dVar.equals(f10.i())) {
            return false;
        }
        F.a aVar = this.f85443m;
        if (aVar == null) {
            return f10.a() == null;
        }
        return aVar.equals(f10.a());
    }

    @Override // p501yg.F
    public final String f() {
        return this.f85437f;
    }

    @Override // p501yg.F
    public final String g() {
        return this.f85434c;
    }

    @Override // p501yg.F
    public final String h() {
        return this.f85436e;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.f85433b.hashCode() ^ 1000003) * 1000003) ^ this.f85434c.hashCode()) * 1000003) ^ this.f85435d) * 1000003) ^ this.f85436e.hashCode()) * 1000003;
        String str = this.f85437f;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f85438g;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f85439h;
        int iHashCode4 = (((((iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.f85440i.hashCode()) * 1000003) ^ this.f85441j.hashCode()) * 1000003;
        F.e eVar = this.f85442k;
        int iHashCode5 = (iHashCode4 ^ (eVar == null ? 0 : eVar.hashCode())) * 1000003;
        F.d dVar = this.l;
        int iHashCode6 = (iHashCode5 ^ (dVar == null ? 0 : dVar.hashCode())) * 1000003;
        F.a aVar = this.f85443m;
        return iHashCode6 ^ (aVar != null ? aVar.hashCode() : 0);
    }

    @Override // p501yg.F
    public final F.d i() {
        return this.l;
    }

    @Override // p501yg.F
    public final int j() {
        return this.f85435d;
    }

    @Override // p501yg.F
    public final String k() {
        return this.f85433b;
    }

    @Override // p501yg.F
    public final F.e l() {
        return this.f85442k;
    }

    @Override // p501yg.F
    public final a m() {
        a aVar = new a();
        aVar.f85444a = this.f85433b;
        aVar.f85445b = this.f85434c;
        aVar.f85446c = this.f85435d;
        aVar.f85447d = this.f85436e;
        aVar.f85448e = this.f85437f;
        aVar.f85449f = this.f85438g;
        aVar.f85450g = this.f85439h;
        aVar.f85451h = this.f85440i;
        aVar.f85452i = this.f85441j;
        aVar.f85453j = this.f85442k;
        aVar.f85454k = this.l;
        aVar.l = this.f85443m;
        aVar.f85455m = (byte) 1;
        return aVar;
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.f85433b + ", gmpAppId=" + this.f85434c + ", platform=" + this.f85435d + ", installationUuid=" + this.f85436e + ", firebaseInstallationId=" + this.f85437f + ", firebaseAuthenticationToken=" + this.f85438g + ", appQualitySessionId=" + this.f85439h + ", buildVersion=" + this.f85440i + ", displayVersion=" + this.f85441j + ", session=" + this.f85442k + ", ndkPayload=" + this.l + ", appExitInfo=" + this.f85443m + "}";
    }
}
