package p978yg;

import p003A3.C0051f;

/* JADX INFO: renamed from: yg.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25416l extends AbstractC25403F.e.d {

    /* JADX INFO: renamed from: a */
    public final long f87433a;

    /* JADX INFO: renamed from: b */
    public final String f87434b;

    /* JADX INFO: renamed from: c */
    public final AbstractC25403F.e.d.a f87435c;

    /* JADX INFO: renamed from: d */
    public final AbstractC25403F.e.d.c f87436d;

    /* JADX INFO: renamed from: e */
    public final AbstractC25403F.e.d.AbstractC26301d f87437e;

    /* JADX INFO: renamed from: f */
    public final AbstractC25403F.e.d.f f87438f;

    /* JADX INFO: renamed from: yg.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC25403F.e.d.b {

        /* JADX INFO: renamed from: a */
        public long f87439a;

        /* JADX INFO: renamed from: b */
        public String f87440b;

        /* JADX INFO: renamed from: c */
        public AbstractC25403F.e.d.a f87441c;

        /* JADX INFO: renamed from: d */
        public AbstractC25403F.e.d.c f87442d;

        /* JADX INFO: renamed from: e */
        public AbstractC25403F.e.d.AbstractC26301d f87443e;

        /* JADX INFO: renamed from: f */
        public AbstractC25403F.e.d.f f87444f;

        /* JADX INFO: renamed from: g */
        public byte f87445g;

        /* JADX INFO: renamed from: a */
        public final C25416l m31564a() {
            String str;
            AbstractC25403F.e.d.a aVar;
            AbstractC25403F.e.d.c cVar;
            if (this.f87445g == 1 && (str = this.f87440b) != null && (aVar = this.f87441c) != null && (cVar = this.f87442d) != null) {
                return new C25416l(this.f87439a, str, aVar, cVar, this.f87443e, this.f87444f);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((1 & this.f87445g) == 0) {
                sb2.append(" timestamp");
            }
            if (this.f87440b == null) {
                sb2.append(" type");
            }
            if (this.f87441c == null) {
                sb2.append(" app");
            }
            if (this.f87442d == null) {
                sb2.append(" device");
            }
            throw new IllegalStateException(C0051f.m133d("Missing required properties:", sb2));
        }
    }

    public C25416l(long j10, String str, AbstractC25403F.e.d.a aVar, AbstractC25403F.e.d.c cVar, AbstractC25403F.e.d.AbstractC26301d abstractC26301d, AbstractC25403F.e.d.f fVar) {
        this.f87433a = j10;
        this.f87434b = str;
        this.f87435c = aVar;
        this.f87436d = cVar;
        this.f87437e = abstractC26301d;
        this.f87438f = fVar;
    }

    @Override // p978yg.AbstractC25403F.e.d
    /* JADX INFO: renamed from: a */
    public final AbstractC25403F.e.d.a mo31498a() {
        return this.f87435c;
    }

    @Override // p978yg.AbstractC25403F.e.d
    /* JADX INFO: renamed from: b */
    public final AbstractC25403F.e.d.c mo31499b() {
        return this.f87436d;
    }

    @Override // p978yg.AbstractC25403F.e.d
    /* JADX INFO: renamed from: c */
    public final AbstractC25403F.e.d.AbstractC26301d mo31500c() {
        return this.f87437e;
    }

    @Override // p978yg.AbstractC25403F.e.d
    /* JADX INFO: renamed from: d */
    public final AbstractC25403F.e.d.f mo31501d() {
        return this.f87438f;
    }

    @Override // p978yg.AbstractC25403F.e.d
    /* JADX INFO: renamed from: e */
    public final long mo31502e() {
        return this.f87433a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC25403F.e.d)) {
            return false;
        }
        AbstractC25403F.e.d dVar = (AbstractC25403F.e.d) obj;
        if (this.f87433a != dVar.mo31502e() || !this.f87434b.equals(dVar.mo31503f()) || !this.f87435c.equals(dVar.mo31498a()) || !this.f87436d.equals(dVar.mo31499b())) {
            return false;
        }
        AbstractC25403F.e.d.AbstractC26301d abstractC26301d = this.f87437e;
        if (abstractC26301d == null) {
            if (dVar.mo31500c() != null) {
                return false;
            }
        } else if (!abstractC26301d.equals(dVar.mo31500c())) {
            return false;
        }
        AbstractC25403F.e.d.f fVar = this.f87438f;
        if (fVar == null) {
            return dVar.mo31501d() == null;
        }
        return fVar.equals(dVar.mo31501d());
    }

    @Override // p978yg.AbstractC25403F.e.d
    /* JADX INFO: renamed from: f */
    public final String mo31503f() {
        return this.f87434b;
    }

    /* JADX INFO: renamed from: g */
    public final a m31563g() {
        a aVar = new a();
        aVar.f87439a = this.f87433a;
        aVar.f87440b = this.f87434b;
        aVar.f87441c = this.f87435c;
        aVar.f87442d = this.f87436d;
        aVar.f87443e = this.f87437e;
        aVar.f87444f = this.f87438f;
        aVar.f87445g = (byte) 1;
        return aVar;
    }

    public final int hashCode() {
        long j10 = this.f87433a;
        int iHashCode = (((((((((int) ((j10 >>> 32) ^ j10)) ^ 1000003) * 1000003) ^ this.f87434b.hashCode()) * 1000003) ^ this.f87435c.hashCode()) * 1000003) ^ this.f87436d.hashCode()) * 1000003;
        AbstractC25403F.e.d.AbstractC26301d abstractC26301d = this.f87437e;
        int iHashCode2 = (iHashCode ^ (abstractC26301d == null ? 0 : abstractC26301d.hashCode())) * 1000003;
        AbstractC25403F.e.d.f fVar = this.f87438f;
        return iHashCode2 ^ (fVar != null ? fVar.hashCode() : 0);
    }

    public final String toString() {
        return "Event{timestamp=" + this.f87433a + ", type=" + this.f87434b + ", app=" + this.f87435c + ", device=" + this.f87436d + ", log=" + this.f87437e + ", rollouts=" + this.f87438f + "}";
    }
}
