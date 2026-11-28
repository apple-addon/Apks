package p393Sg;

import p195J3.C2446B;

/* JADX INFO: renamed from: Sg.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6201a extends AbstractC6204d {

    /* JADX INFO: renamed from: b */
    public final String f20888b;

    /* JADX INFO: renamed from: c */
    public final C6203c.a f20889c;

    /* JADX INFO: renamed from: d */
    public final String f20890d;

    /* JADX INFO: renamed from: e */
    public final String f20891e;

    /* JADX INFO: renamed from: f */
    public final long f20892f;

    /* JADX INFO: renamed from: g */
    public final long f20893g;

    /* JADX INFO: renamed from: h */
    public final String f20894h;

    /* JADX INFO: renamed from: Sg.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC6204d.a {

        /* JADX INFO: renamed from: a */
        public String f20895a;

        /* JADX INFO: renamed from: b */
        public C6203c.a f20896b;

        /* JADX INFO: renamed from: c */
        public String f20897c;

        /* JADX INFO: renamed from: d */
        public String f20898d;

        /* JADX INFO: renamed from: e */
        public Long f20899e;

        /* JADX INFO: renamed from: f */
        public Long f20900f;

        /* JADX INFO: renamed from: g */
        public String f20901g;

        /* JADX INFO: renamed from: a */
        public final C6201a m8474a() {
            String strConcat = this.f20896b == null ? " registrationStatus" : "";
            if (this.f20899e == null) {
                strConcat = strConcat.concat(" expiresInSecs");
            }
            if (strConcat.isEmpty()) {
                return new C6201a(this.f20895a, this.f20896b, this.f20897c, this.f20898d, this.f20899e.longValue(), this.f20900f.longValue(), this.f20901g);
            }
            throw new IllegalStateException("Missing required properties:".concat(strConcat));
        }

        /* JADX INFO: renamed from: b */
        public final a m8475b(C6203c.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null registrationStatus");
            }
            this.f20896b = aVar;
            return this;
        }
    }

    public C6201a(String str, C6203c.a aVar, String str2, String str3, long j10, long j11, String str4) {
        this.f20888b = str;
        this.f20889c = aVar;
        this.f20890d = str2;
        this.f20891e = str3;
        this.f20892f = j10;
        this.f20893g = j11;
        this.f20894h = str4;
    }

    @Override // p393Sg.AbstractC6204d
    /* JADX INFO: renamed from: a */
    public final String mo8466a() {
        return this.f20890d;
    }

    @Override // p393Sg.AbstractC6204d
    /* JADX INFO: renamed from: b */
    public final long mo8467b() {
        return this.f20892f;
    }

    @Override // p393Sg.AbstractC6204d
    /* JADX INFO: renamed from: c */
    public final String mo8468c() {
        return this.f20888b;
    }

    @Override // p393Sg.AbstractC6204d
    /* JADX INFO: renamed from: d */
    public final String mo8469d() {
        return this.f20894h;
    }

    @Override // p393Sg.AbstractC6204d
    /* JADX INFO: renamed from: e */
    public final String mo8470e() {
        return this.f20891e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC6204d)) {
            return false;
        }
        AbstractC6204d abstractC6204d = (AbstractC6204d) obj;
        String str = this.f20888b;
        if (str == null) {
            if (abstractC6204d.mo8468c() != null) {
                return false;
            }
        } else if (!str.equals(abstractC6204d.mo8468c())) {
            return false;
        }
        if (!this.f20889c.equals(abstractC6204d.mo8471f())) {
            return false;
        }
        String str2 = this.f20890d;
        if (str2 == null) {
            if (abstractC6204d.mo8466a() != null) {
                return false;
            }
        } else if (!str2.equals(abstractC6204d.mo8466a())) {
            return false;
        }
        String str3 = this.f20891e;
        if (str3 == null) {
            if (abstractC6204d.mo8470e() != null) {
                return false;
            }
        } else if (!str3.equals(abstractC6204d.mo8470e())) {
            return false;
        }
        if (this.f20892f != abstractC6204d.mo8467b() || this.f20893g != abstractC6204d.mo8472g()) {
            return false;
        }
        String str4 = this.f20894h;
        if (str4 == null) {
            return abstractC6204d.mo8469d() == null;
        }
        return str4.equals(abstractC6204d.mo8469d());
    }

    @Override // p393Sg.AbstractC6204d
    /* JADX INFO: renamed from: f */
    public final C6203c.a mo8471f() {
        return this.f20889c;
    }

    @Override // p393Sg.AbstractC6204d
    /* JADX INFO: renamed from: g */
    public final long mo8472g() {
        return this.f20893g;
    }

    /* JADX INFO: renamed from: h */
    public final a m8473h() {
        a aVar = new a();
        aVar.f20895a = this.f20888b;
        aVar.f20896b = this.f20889c;
        aVar.f20897c = this.f20890d;
        aVar.f20898d = this.f20891e;
        aVar.f20899e = Long.valueOf(this.f20892f);
        aVar.f20900f = Long.valueOf(this.f20893g);
        aVar.f20901g = this.f20894h;
        return aVar;
    }

    public final int hashCode() {
        String str = this.f20888b;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f20889c.hashCode()) * 1000003;
        String str2 = this.f20890d;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f20891e;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j10 = this.f20892f;
        int i10 = (iHashCode3 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f20893g;
        int i11 = (i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        String str4 = this.f20894h;
        return i11 ^ (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PersistedInstallationEntry{firebaseInstallationId=");
        sb2.append(this.f20888b);
        sb2.append(", registrationStatus=");
        sb2.append(this.f20889c);
        sb2.append(", authToken=");
        sb2.append(this.f20890d);
        sb2.append(", refreshToken=");
        sb2.append(this.f20891e);
        sb2.append(", expiresInSecs=");
        sb2.append(this.f20892f);
        sb2.append(", tokenCreationEpochInSecs=");
        sb2.append(this.f20893g);
        sb2.append(", fisError=");
        return C2446B.m3847a(sb2, this.f20894h, "}");
    }
}
