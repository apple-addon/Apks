package p501yg;

import A3.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends F.e.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f85532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f85533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F.e.d.a f85534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F.e.d.c f85535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final F.e.d.AbstractC0905d f85536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final F.e.d.f f85537f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends F.e.d.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f85538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f85539b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public F.e.d.a f85540c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public F.e.d.c f85541d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public F.e.d.AbstractC0905d f85542e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public F.e.d.f f85543f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public byte f85544g;

        public final l a() {
            String str;
            F.e.d.a aVar;
            F.e.d.c cVar;
            if (this.f85544g == 1 && (str = this.f85539b) != null && (aVar = this.f85540c) != null && (cVar = this.f85541d) != null) {
                return new l(this.f85538a, str, aVar, cVar, this.f85542e, this.f85543f);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((1 & this.f85544g) == 0) {
                sb2.append(" timestamp");
            }
            if (this.f85539b == null) {
                sb2.append(" type");
            }
            if (this.f85540c == null) {
                sb2.append(" app");
            }
            if (this.f85541d == null) {
                sb2.append(" device");
            }
            throw new IllegalStateException(f.d("Missing required properties:", sb2));
        }
    }

    public l(long j10, String str, F.e.d.a aVar, F.e.d.c cVar, F.e.d.AbstractC0905d abstractC0905d, F.e.d.f fVar) {
        this.f85532a = j10;
        this.f85533b = str;
        this.f85534c = aVar;
        this.f85535d = cVar;
        this.f85536e = abstractC0905d;
        this.f85537f = fVar;
    }

    @Override // yg.F.e.d
    public final F.e.d.a a() {
        return this.f85534c;
    }

    @Override // yg.F.e.d
    public final F.e.d.c b() {
        return this.f85535d;
    }

    @Override // yg.F.e.d
    public final F.e.d.AbstractC0905d c() {
        return this.f85536e;
    }

    @Override // yg.F.e.d
    public final F.e.d.f d() {
        return this.f85537f;
    }

    @Override // yg.F.e.d
    public final long e() {
        return this.f85532a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof F.e.d)) {
            return false;
        }
        F.e.d dVar = (F.e.d) obj;
        if (this.f85532a != dVar.e() || !this.f85533b.equals(dVar.f()) || !this.f85534c.equals(dVar.a()) || !this.f85535d.equals(dVar.b())) {
            return false;
        }
        F.e.d.AbstractC0905d abstractC0905d = this.f85536e;
        if (abstractC0905d == null) {
            if (dVar.c() != null) {
                return false;
            }
        } else if (!abstractC0905d.equals(dVar.c())) {
            return false;
        }
        F.e.d.f fVar = this.f85537f;
        if (fVar == null) {
            return dVar.d() == null;
        }
        return fVar.equals(dVar.d());
    }

    @Override // yg.F.e.d
    public final String f() {
        return this.f85533b;
    }

    public final a g() {
        a aVar = new a();
        aVar.f85538a = this.f85532a;
        aVar.f85539b = this.f85533b;
        aVar.f85540c = this.f85534c;
        aVar.f85541d = this.f85535d;
        aVar.f85542e = this.f85536e;
        aVar.f85543f = this.f85537f;
        aVar.f85544g = (byte) 1;
        return aVar;
    }

    public final int hashCode() {
        long j10 = this.f85532a;
        int iHashCode = (((((((((int) ((j10 >>> 32) ^ j10)) ^ 1000003) * 1000003) ^ this.f85533b.hashCode()) * 1000003) ^ this.f85534c.hashCode()) * 1000003) ^ this.f85535d.hashCode()) * 1000003;
        F.e.d.AbstractC0905d abstractC0905d = this.f85536e;
        int iHashCode2 = (iHashCode ^ (abstractC0905d == null ? 0 : abstractC0905d.hashCode())) * 1000003;
        F.e.d.f fVar = this.f85537f;
        return iHashCode2 ^ (fVar != null ? fVar.hashCode() : 0);
    }

    public final String toString() {
        return "Event{timestamp=" + this.f85532a + ", type=" + this.f85533b + ", app=" + this.f85534c + ", device=" + this.f85535d + ", log=" + this.f85536e + ", rollouts=" + this.f85537f + "}";
    }
}
