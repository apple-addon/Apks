package p978yg;

import p003A3.C0051f;

/* JADX INFO: renamed from: yg.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25406b extends AbstractC25403F {

    /* JADX INFO: renamed from: b */
    public final String f87330b;

    /* JADX INFO: renamed from: c */
    public final String f87331c;

    /* JADX INFO: renamed from: d */
    public final int f87332d;

    /* JADX INFO: renamed from: e */
    public final String f87333e;

    /* JADX INFO: renamed from: f */
    public final String f87334f;

    /* JADX INFO: renamed from: g */
    public final String f87335g;

    /* JADX INFO: renamed from: h */
    public final String f87336h;

    /* JADX INFO: renamed from: i */
    public final String f87337i;

    /* JADX INFO: renamed from: j */
    public final String f87338j;

    /* JADX INFO: renamed from: k */
    public final AbstractC25403F.e f87339k;

    /* JADX INFO: renamed from: l */
    public final AbstractC25403F.d f87340l;

    /* JADX INFO: renamed from: m */
    public final AbstractC25403F.a f87341m;

    /* JADX INFO: renamed from: yg.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC25403F.b {

        /* JADX INFO: renamed from: a */
        public String f87342a;

        /* JADX INFO: renamed from: b */
        public String f87343b;

        /* JADX INFO: renamed from: c */
        public int f87344c;

        /* JADX INFO: renamed from: d */
        public String f87345d;

        /* JADX INFO: renamed from: e */
        public String f87346e;

        /* JADX INFO: renamed from: f */
        public String f87347f;

        /* JADX INFO: renamed from: g */
        public String f87348g;

        /* JADX INFO: renamed from: h */
        public String f87349h;

        /* JADX INFO: renamed from: i */
        public String f87350i;

        /* JADX INFO: renamed from: j */
        public AbstractC25403F.e f87351j;

        /* JADX INFO: renamed from: k */
        public AbstractC25403F.d f87352k;

        /* JADX INFO: renamed from: l */
        public AbstractC25403F.a f87353l;

        /* JADX INFO: renamed from: m */
        public byte f87354m;

        /* JADX INFO: renamed from: a */
        public final C25406b m31559a() {
            if (this.f87354m == 1 && this.f87342a != null && this.f87343b != null && this.f87345d != null && this.f87349h != null && this.f87350i != null) {
                return new C25406b(this.f87342a, this.f87343b, this.f87344c, this.f87345d, this.f87346e, this.f87347f, this.f87348g, this.f87349h, this.f87350i, this.f87351j, this.f87352k, this.f87353l);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f87342a == null) {
                sb2.append(" sdkVersion");
            }
            if (this.f87343b == null) {
                sb2.append(" gmpAppId");
            }
            if ((1 & this.f87354m) == 0) {
                sb2.append(" platform");
            }
            if (this.f87345d == null) {
                sb2.append(" installationUuid");
            }
            if (this.f87349h == null) {
                sb2.append(" buildVersion");
            }
            if (this.f87350i == null) {
                sb2.append(" displayVersion");
            }
            throw new IllegalStateException(C0051f.m133d("Missing required properties:", sb2));
        }
    }

    public C25406b(String str, String str2, int i10, String str3, String str4, String str5, String str6, String str7, String str8, AbstractC25403F.e eVar, AbstractC25403F.d dVar, AbstractC25403F.a aVar) {
        this.f87330b = str;
        this.f87331c = str2;
        this.f87332d = i10;
        this.f87333e = str3;
        this.f87334f = str4;
        this.f87335g = str5;
        this.f87336h = str6;
        this.f87337i = str7;
        this.f87338j = str8;
        this.f87339k = eVar;
        this.f87340l = dVar;
        this.f87341m = aVar;
    }

    @Override // p978yg.AbstractC25403F
    /* JADX INFO: renamed from: a */
    public final AbstractC25403F.a mo31436a() {
        return this.f87341m;
    }

    @Override // p978yg.AbstractC25403F
    /* JADX INFO: renamed from: b */
    public final String mo31437b() {
        return this.f87336h;
    }

    @Override // p978yg.AbstractC25403F
    /* JADX INFO: renamed from: c */
    public final String mo31438c() {
        return this.f87337i;
    }

    @Override // p978yg.AbstractC25403F
    /* JADX INFO: renamed from: d */
    public final String mo31439d() {
        return this.f87338j;
    }

    @Override // p978yg.AbstractC25403F
    /* JADX INFO: renamed from: e */
    public final String mo31440e() {
        return this.f87335g;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC25403F)) {
            return false;
        }
        AbstractC25403F abstractC25403F = (AbstractC25403F) obj;
        if (!this.f87330b.equals(abstractC25403F.mo31446k()) || !this.f87331c.equals(abstractC25403F.mo31442g()) || this.f87332d != abstractC25403F.mo31445j() || !this.f87333e.equals(abstractC25403F.mo31443h())) {
            return false;
        }
        String str = this.f87334f;
        if (str == null) {
            if (abstractC25403F.mo31441f() != null) {
                return false;
            }
        } else if (!str.equals(abstractC25403F.mo31441f())) {
            return false;
        }
        String str2 = this.f87335g;
        if (str2 == null) {
            if (abstractC25403F.mo31440e() != null) {
                return false;
            }
        } else if (!str2.equals(abstractC25403F.mo31440e())) {
            return false;
        }
        String str3 = this.f87336h;
        if (str3 == null) {
            if (abstractC25403F.mo31437b() != null) {
                return false;
            }
        } else if (!str3.equals(abstractC25403F.mo31437b())) {
            return false;
        }
        if (!this.f87337i.equals(abstractC25403F.mo31438c()) || !this.f87338j.equals(abstractC25403F.mo31439d())) {
            return false;
        }
        AbstractC25403F.e eVar = this.f87339k;
        if (eVar == null) {
            if (abstractC25403F.mo31447l() != null) {
                return false;
            }
        } else if (!eVar.equals(abstractC25403F.mo31447l())) {
            return false;
        }
        AbstractC25403F.d dVar = this.f87340l;
        if (dVar == null) {
            if (abstractC25403F.mo31444i() != null) {
                return false;
            }
        } else if (!dVar.equals(abstractC25403F.mo31444i())) {
            return false;
        }
        AbstractC25403F.a aVar = this.f87341m;
        if (aVar == null) {
            return abstractC25403F.mo31436a() == null;
        }
        return aVar.equals(abstractC25403F.mo31436a());
    }

    @Override // p978yg.AbstractC25403F
    /* JADX INFO: renamed from: f */
    public final String mo31441f() {
        return this.f87334f;
    }

    @Override // p978yg.AbstractC25403F
    /* JADX INFO: renamed from: g */
    public final String mo31442g() {
        return this.f87331c;
    }

    @Override // p978yg.AbstractC25403F
    /* JADX INFO: renamed from: h */
    public final String mo31443h() {
        return this.f87333e;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.f87330b.hashCode() ^ 1000003) * 1000003) ^ this.f87331c.hashCode()) * 1000003) ^ this.f87332d) * 1000003) ^ this.f87333e.hashCode()) * 1000003;
        String str = this.f87334f;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f87335g;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f87336h;
        int iHashCode4 = (((((iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.f87337i.hashCode()) * 1000003) ^ this.f87338j.hashCode()) * 1000003;
        AbstractC25403F.e eVar = this.f87339k;
        int iHashCode5 = (iHashCode4 ^ (eVar == null ? 0 : eVar.hashCode())) * 1000003;
        AbstractC25403F.d dVar = this.f87340l;
        int iHashCode6 = (iHashCode5 ^ (dVar == null ? 0 : dVar.hashCode())) * 1000003;
        AbstractC25403F.a aVar = this.f87341m;
        return iHashCode6 ^ (aVar != null ? aVar.hashCode() : 0);
    }

    @Override // p978yg.AbstractC25403F
    /* JADX INFO: renamed from: i */
    public final AbstractC25403F.d mo31444i() {
        return this.f87340l;
    }

    @Override // p978yg.AbstractC25403F
    /* JADX INFO: renamed from: j */
    public final int mo31445j() {
        return this.f87332d;
    }

    @Override // p978yg.AbstractC25403F
    /* JADX INFO: renamed from: k */
    public final String mo31446k() {
        return this.f87330b;
    }

    @Override // p978yg.AbstractC25403F
    /* JADX INFO: renamed from: l */
    public final AbstractC25403F.e mo31447l() {
        return this.f87339k;
    }

    @Override // p978yg.AbstractC25403F
    /* JADX INFO: renamed from: m */
    public final a mo31448m() {
        a aVar = new a();
        aVar.f87342a = this.f87330b;
        aVar.f87343b = this.f87331c;
        aVar.f87344c = this.f87332d;
        aVar.f87345d = this.f87333e;
        aVar.f87346e = this.f87334f;
        aVar.f87347f = this.f87335g;
        aVar.f87348g = this.f87336h;
        aVar.f87349h = this.f87337i;
        aVar.f87350i = this.f87338j;
        aVar.f87351j = this.f87339k;
        aVar.f87352k = this.f87340l;
        aVar.f87353l = this.f87341m;
        aVar.f87354m = (byte) 1;
        return aVar;
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.f87330b + ", gmpAppId=" + this.f87331c + ", platform=" + this.f87332d + ", installationUuid=" + this.f87333e + ", firebaseInstallationId=" + this.f87334f + ", firebaseAuthenticationToken=" + this.f87335g + ", appQualitySessionId=" + this.f87336h + ", buildVersion=" + this.f87337i + ", displayVersion=" + this.f87338j + ", session=" + this.f87339k + ", ndkPayload=" + this.f87340l + ", appExitInfo=" + this.f87341m + "}";
    }
}
