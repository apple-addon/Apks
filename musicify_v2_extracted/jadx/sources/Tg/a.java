package Tg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f21519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d.a f21520e;

    public a(String str, String str2, String str3, b bVar, d.a aVar) {
        this.f21516a = str;
        this.f21517b = str2;
        this.f21518c = str3;
        this.f21519d = bVar;
        this.f21520e = aVar;
    }

    @Override // Tg.d
    public final f a() {
        return this.f21519d;
    }

    @Override // Tg.d
    public final String b() {
        return this.f21517b;
    }

    @Override // Tg.d
    public final String c() {
        return this.f21518c;
    }

    @Override // Tg.d
    public final d.a d() {
        return this.f21520e;
    }

    @Override // Tg.d
    public final String e() {
        return this.f21516a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        String str = this.f21516a;
        if (str == null) {
            if (dVar.e() != null) {
                return false;
            }
        } else if (!str.equals(dVar.e())) {
            return false;
        }
        String str2 = this.f21517b;
        if (str2 == null) {
            if (dVar.b() != null) {
                return false;
            }
        } else if (!str2.equals(dVar.b())) {
            return false;
        }
        String str3 = this.f21518c;
        if (str3 == null) {
            if (dVar.c() != null) {
                return false;
            }
        } else if (!str3.equals(dVar.c())) {
            return false;
        }
        b bVar = this.f21519d;
        if (bVar == null) {
            if (dVar.a() != null) {
                return false;
            }
        } else if (!bVar.equals(dVar.a())) {
            return false;
        }
        d.a aVar = this.f21520e;
        if (aVar == null) {
            return dVar.d() == null;
        }
        return aVar.equals(dVar.d());
    }

    public final int hashCode() {
        String str = this.f21516a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f21517b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f21518c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        b bVar = this.f21519d;
        int iHashCode4 = (iHashCode3 ^ (bVar == null ? 0 : bVar.hashCode())) * 1000003;
        d.a aVar = this.f21520e;
        return iHashCode4 ^ (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        return "InstallationResponse{uri=" + this.f21516a + ", fid=" + this.f21517b + ", refreshToken=" + this.f21518c + ", authToken=" + this.f21519d + ", responseCode=" + this.f21520e + "}";
    }
}
