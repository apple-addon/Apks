package p414Tg;

/* JADX INFO: renamed from: Tg.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6479a extends AbstractC6482d {

    /* JADX INFO: renamed from: a */
    public final String f21782a;

    /* JADX INFO: renamed from: b */
    public final String f21783b;

    /* JADX INFO: renamed from: c */
    public final String f21784c;

    /* JADX INFO: renamed from: d */
    public final C6480b f21785d;

    /* JADX INFO: renamed from: e */
    public final AbstractC6482d.a f21786e;

    public C6479a(String str, String str2, String str3, C6480b c6480b, AbstractC6482d.a aVar) {
        this.f21782a = str;
        this.f21783b = str2;
        this.f21784c = str3;
        this.f21785d = c6480b;
        this.f21786e = aVar;
    }

    @Override // p414Tg.AbstractC6482d
    /* JADX INFO: renamed from: a */
    public final AbstractC6484f mo8706a() {
        return this.f21785d;
    }

    @Override // p414Tg.AbstractC6482d
    /* JADX INFO: renamed from: b */
    public final String mo8707b() {
        return this.f21783b;
    }

    @Override // p414Tg.AbstractC6482d
    /* JADX INFO: renamed from: c */
    public final String mo8708c() {
        return this.f21784c;
    }

    @Override // p414Tg.AbstractC6482d
    /* JADX INFO: renamed from: d */
    public final AbstractC6482d.a mo8709d() {
        return this.f21786e;
    }

    @Override // p414Tg.AbstractC6482d
    /* JADX INFO: renamed from: e */
    public final String mo8710e() {
        return this.f21782a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC6482d)) {
            return false;
        }
        AbstractC6482d abstractC6482d = (AbstractC6482d) obj;
        String str = this.f21782a;
        if (str == null) {
            if (abstractC6482d.mo8710e() != null) {
                return false;
            }
        } else if (!str.equals(abstractC6482d.mo8710e())) {
            return false;
        }
        String str2 = this.f21783b;
        if (str2 == null) {
            if (abstractC6482d.mo8707b() != null) {
                return false;
            }
        } else if (!str2.equals(abstractC6482d.mo8707b())) {
            return false;
        }
        String str3 = this.f21784c;
        if (str3 == null) {
            if (abstractC6482d.mo8708c() != null) {
                return false;
            }
        } else if (!str3.equals(abstractC6482d.mo8708c())) {
            return false;
        }
        C6480b c6480b = this.f21785d;
        if (c6480b == null) {
            if (abstractC6482d.mo8706a() != null) {
                return false;
            }
        } else if (!c6480b.equals(abstractC6482d.mo8706a())) {
            return false;
        }
        AbstractC6482d.a aVar = this.f21786e;
        if (aVar == null) {
            return abstractC6482d.mo8709d() == null;
        }
        return aVar.equals(abstractC6482d.mo8709d());
    }

    public final int hashCode() {
        String str = this.f21782a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f21783b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f21784c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        C6480b c6480b = this.f21785d;
        int iHashCode4 = (iHashCode3 ^ (c6480b == null ? 0 : c6480b.hashCode())) * 1000003;
        AbstractC6482d.a aVar = this.f21786e;
        return iHashCode4 ^ (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        return "InstallationResponse{uri=" + this.f21782a + ", fid=" + this.f21783b + ", refreshToken=" + this.f21784c + ", authToken=" + this.f21785d + ", responseCode=" + this.f21786e + "}";
    }
}
