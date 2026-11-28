package Tg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f21522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f.b f21523c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f21524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Long f21525b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public f.b f21526c;

        public final b a() {
            if ("".isEmpty()) {
                return new b(this.f21524a, this.f21525b.longValue(), this.f21526c);
            }
            throw new IllegalStateException("Missing required properties:".concat(""));
        }
    }

    public b(String str, long j10, f.b bVar) {
        this.f21521a = str;
        this.f21522b = j10;
        this.f21523c = bVar;
    }

    @Override // Tg.f
    public final f.b b() {
        return this.f21523c;
    }

    @Override // Tg.f
    public final String c() {
        return this.f21521a;
    }

    @Override // Tg.f
    public final long d() {
        return this.f21522b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        String str = this.f21521a;
        if (str == null) {
            if (fVar.c() != null) {
                return false;
            }
        } else if (!str.equals(fVar.c())) {
            return false;
        }
        if (this.f21522b != fVar.d()) {
            return false;
        }
        f.b bVar = this.f21523c;
        if (bVar == null) {
            return fVar.b() == null;
        }
        return bVar.equals(fVar.b());
    }

    public final int hashCode() {
        String str = this.f21521a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j10 = this.f21522b;
        int i10 = (((iHashCode ^ 1000003) * 1000003) ^ ((int) ((j10 >>> 32) ^ j10))) * 1000003;
        f.b bVar = this.f21523c;
        return i10 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public final String toString() {
        return "TokenResult{token=" + this.f21521a + ", tokenExpirationTimestamp=" + this.f21522b + ", responseCode=" + this.f21523c + "}";
    }
}
