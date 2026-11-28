package Sg;

import J3.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f20626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.a f20627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f20628d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f20629e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f20630f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f20631g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f20632h;

    /* JADX INFO: renamed from: Sg.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0206a extends d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f20633a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c.a f20634b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f20635c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f20636d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Long f20637e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Long f20638f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f20639g;

        public final a a() {
            String strConcat = this.f20634b == null ? " registrationStatus" : "";
            if (this.f20637e == null) {
                strConcat = strConcat.concat(" expiresInSecs");
            }
            if (strConcat.isEmpty()) {
                return new a(this.f20633a, this.f20634b, this.f20635c, this.f20636d, this.f20637e.longValue(), this.f20638f.longValue(), this.f20639g);
            }
            throw new IllegalStateException("Missing required properties:".concat(strConcat));
        }

        public final C0206a b(c.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null registrationStatus");
            }
            this.f20634b = aVar;
            return this;
        }
    }

    public a(String str, c.a aVar, String str2, String str3, long j10, long j11, String str4) {
        this.f20626b = str;
        this.f20627c = aVar;
        this.f20628d = str2;
        this.f20629e = str3;
        this.f20630f = j10;
        this.f20631g = j11;
        this.f20632h = str4;
    }

    @Override // Sg.d
    public final String a() {
        return this.f20628d;
    }

    @Override // Sg.d
    public final long b() {
        return this.f20630f;
    }

    @Override // Sg.d
    public final String c() {
        return this.f20626b;
    }

    @Override // Sg.d
    public final String d() {
        return this.f20632h;
    }

    @Override // Sg.d
    public final String e() {
        return this.f20629e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        String str = this.f20626b;
        if (str == null) {
            if (dVar.c() != null) {
                return false;
            }
        } else if (!str.equals(dVar.c())) {
            return false;
        }
        if (!this.f20627c.equals(dVar.f())) {
            return false;
        }
        String str2 = this.f20628d;
        if (str2 == null) {
            if (dVar.a() != null) {
                return false;
            }
        } else if (!str2.equals(dVar.a())) {
            return false;
        }
        String str3 = this.f20629e;
        if (str3 == null) {
            if (dVar.e() != null) {
                return false;
            }
        } else if (!str3.equals(dVar.e())) {
            return false;
        }
        if (this.f20630f != dVar.b() || this.f20631g != dVar.g()) {
            return false;
        }
        String str4 = this.f20632h;
        if (str4 == null) {
            return dVar.d() == null;
        }
        return str4.equals(dVar.d());
    }

    @Override // Sg.d
    public final c.a f() {
        return this.f20627c;
    }

    @Override // Sg.d
    public final long g() {
        return this.f20631g;
    }

    public final C0206a h() {
        C0206a c0206a = new C0206a();
        c0206a.f20633a = this.f20626b;
        c0206a.f20634b = this.f20627c;
        c0206a.f20635c = this.f20628d;
        c0206a.f20636d = this.f20629e;
        c0206a.f20637e = Long.valueOf(this.f20630f);
        c0206a.f20638f = Long.valueOf(this.f20631g);
        c0206a.f20639g = this.f20632h;
        return c0206a;
    }

    public final int hashCode() {
        String str = this.f20626b;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f20627c.hashCode()) * 1000003;
        String str2 = this.f20628d;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f20629e;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j10 = this.f20630f;
        int i10 = (iHashCode3 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f20631g;
        int i11 = (i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        String str4 = this.f20632h;
        return i11 ^ (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PersistedInstallationEntry{firebaseInstallationId=");
        sb2.append(this.f20626b);
        sb2.append(", registrationStatus=");
        sb2.append(this.f20627c);
        sb2.append(", authToken=");
        sb2.append(this.f20628d);
        sb2.append(", refreshToken=");
        sb2.append(this.f20629e);
        sb2.append(", expiresInSecs=");
        sb2.append(this.f20630f);
        sb2.append(", tokenCreationEpochInSecs=");
        sb2.append(this.f20631g);
        sb2.append(", fisError=");
        return B.a(sb2, this.f20632h, "}");
    }
}
