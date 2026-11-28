package p414Tg;

/* JADX INFO: renamed from: Tg.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6480b extends AbstractC6484f {

    /* JADX INFO: renamed from: a */
    public final String f21787a;

    /* JADX INFO: renamed from: b */
    public final long f21788b;

    /* JADX INFO: renamed from: c */
    public final AbstractC6484f.b f21789c;

    /* JADX INFO: renamed from: Tg.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC6484f.a {

        /* JADX INFO: renamed from: a */
        public String f21790a;

        /* JADX INFO: renamed from: b */
        public Long f21791b;

        /* JADX INFO: renamed from: c */
        public AbstractC6484f.b f21792c;

        /* JADX INFO: renamed from: a */
        public final C6480b m8714a() {
            if ("".isEmpty()) {
                return new C6480b(this.f21790a, this.f21791b.longValue(), this.f21792c);
            }
            throw new IllegalStateException("Missing required properties:".concat(""));
        }
    }

    public C6480b(String str, long j10, AbstractC6484f.b bVar) {
        this.f21787a = str;
        this.f21788b = j10;
        this.f21789c = bVar;
    }

    @Override // p414Tg.AbstractC6484f
    /* JADX INFO: renamed from: b */
    public final AbstractC6484f.b mo8711b() {
        return this.f21789c;
    }

    @Override // p414Tg.AbstractC6484f
    /* JADX INFO: renamed from: c */
    public final String mo8712c() {
        return this.f21787a;
    }

    @Override // p414Tg.AbstractC6484f
    /* JADX INFO: renamed from: d */
    public final long mo8713d() {
        return this.f21788b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC6484f)) {
            return false;
        }
        AbstractC6484f abstractC6484f = (AbstractC6484f) obj;
        String str = this.f21787a;
        if (str == null) {
            if (abstractC6484f.mo8712c() != null) {
                return false;
            }
        } else if (!str.equals(abstractC6484f.mo8712c())) {
            return false;
        }
        if (this.f21788b != abstractC6484f.mo8713d()) {
            return false;
        }
        AbstractC6484f.b bVar = this.f21789c;
        if (bVar == null) {
            return abstractC6484f.mo8711b() == null;
        }
        return bVar.equals(abstractC6484f.mo8711b());
    }

    public final int hashCode() {
        String str = this.f21787a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j10 = this.f21788b;
        int i10 = (((iHashCode ^ 1000003) * 1000003) ^ ((int) ((j10 >>> 32) ^ j10))) * 1000003;
        AbstractC6484f.b bVar = this.f21789c;
        return i10 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public final String toString() {
        return "TokenResult{token=" + this.f21787a + ", tokenExpirationTimestamp=" + this.f21788b + ", responseCode=" + this.f21789c + "}";
    }
}
