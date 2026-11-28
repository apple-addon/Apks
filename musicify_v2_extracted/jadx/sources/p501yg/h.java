package p501yg;

import A3.f;
import G8.m;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends F.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f85485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f85486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f85487d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f85488e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f85489f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final F.e.a f85490g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final F.e.f f85491h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final F.e.AbstractC0907e f85492i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final F.e.c f85493j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List<F.e.d> f85494k;
    public final int l;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends F.e.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f85495a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f85496b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f85497c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f85498d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Long f85499e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f85500f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public F.e.a f85501g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public F.e.f f85502h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public F.e.AbstractC0907e f85503i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public F.e.c f85504j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public List<F.e.d> f85505k;
        public int l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public byte f85506m;

        public final h a() {
            String str;
            String str2;
            F.e.a aVar;
            if (this.f85506m == 7 && (str = this.f85495a) != null && (str2 = this.f85496b) != null && (aVar = this.f85501g) != null) {
                return new h(str, str2, this.f85497c, this.f85498d, this.f85499e, this.f85500f, aVar, this.f85502h, this.f85503i, this.f85504j, this.f85505k, this.l);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f85495a == null) {
                sb2.append(" generator");
            }
            if (this.f85496b == null) {
                sb2.append(" identifier");
            }
            if ((this.f85506m & 1) == 0) {
                sb2.append(" startedAt");
            }
            if ((this.f85506m & 2) == 0) {
                sb2.append(" crashed");
            }
            if (this.f85501g == null) {
                sb2.append(" app");
            }
            if ((this.f85506m & 4) == 0) {
                sb2.append(" generatorType");
            }
            throw new IllegalStateException(f.d("Missing required properties:", sb2));
        }
    }

    public h() {
        throw null;
    }

    public h(String str, String str2, String str3, long j10, Long l, boolean z10, F.e.a aVar, F.e.f fVar, F.e.AbstractC0907e abstractC0907e, F.e.c cVar, List list, int i10) {
        this.f85484a = str;
        this.f85485b = str2;
        this.f85486c = str3;
        this.f85487d = j10;
        this.f85488e = l;
        this.f85489f = z10;
        this.f85490g = aVar;
        this.f85491h = fVar;
        this.f85492i = abstractC0907e;
        this.f85493j = cVar;
        this.f85494k = list;
        this.l = i10;
    }

    @Override // yg.F.e
    public final F.e.a a() {
        return this.f85490g;
    }

    @Override // yg.F.e
    public final String b() {
        return this.f85486c;
    }

    @Override // yg.F.e
    public final F.e.c c() {
        return this.f85493j;
    }

    @Override // yg.F.e
    public final Long d() {
        return this.f85488e;
    }

    @Override // yg.F.e
    public final List<F.e.d> e() {
        return this.f85494k;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof F.e)) {
            return false;
        }
        F.e eVar = (F.e) obj;
        if (!this.f85484a.equals(eVar.f()) || !this.f85485b.equals(eVar.h())) {
            return false;
        }
        String str = this.f85486c;
        if (str == null) {
            if (eVar.b() != null) {
                return false;
            }
        } else if (!str.equals(eVar.b())) {
            return false;
        }
        if (this.f85487d != eVar.j()) {
            return false;
        }
        Long l = this.f85488e;
        if (l == null) {
            if (eVar.d() != null) {
                return false;
            }
        } else if (!l.equals(eVar.d())) {
            return false;
        }
        if (this.f85489f != eVar.l() || !this.f85490g.equals(eVar.a())) {
            return false;
        }
        F.e.f fVar = this.f85491h;
        if (fVar == null) {
            if (eVar.k() != null) {
                return false;
            }
        } else if (!fVar.equals(eVar.k())) {
            return false;
        }
        F.e.AbstractC0907e abstractC0907e = this.f85492i;
        if (abstractC0907e == null) {
            if (eVar.i() != null) {
                return false;
            }
        } else if (!abstractC0907e.equals(eVar.i())) {
            return false;
        }
        F.e.c cVar = this.f85493j;
        if (cVar == null) {
            if (eVar.c() != null) {
                return false;
            }
        } else if (!cVar.equals(eVar.c())) {
            return false;
        }
        List<F.e.d> list = this.f85494k;
        if (list == null) {
            if (eVar.e() != null) {
                return false;
            }
        } else if (!list.equals(eVar.e())) {
            return false;
        }
        return this.l == eVar.g();
    }

    @Override // yg.F.e
    public final String f() {
        return this.f85484a;
    }

    @Override // yg.F.e
    public final int g() {
        return this.l;
    }

    @Override // yg.F.e
    public final String h() {
        return this.f85485b;
    }

    public final int hashCode() {
        int iHashCode = (((this.f85484a.hashCode() ^ 1000003) * 1000003) ^ this.f85485b.hashCode()) * 1000003;
        String str = this.f85486c;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j10 = this.f85487d;
        int i10 = (((iHashCode ^ iHashCode2) * 1000003) ^ ((int) ((j10 >>> 32) ^ j10))) * 1000003;
        Long l = this.f85488e;
        int iHashCode3 = (((((i10 ^ (l == null ? 0 : l.hashCode())) * 1000003) ^ (this.f85489f ? 1231 : 1237)) * 1000003) ^ this.f85490g.hashCode()) * 1000003;
        F.e.f fVar = this.f85491h;
        int iHashCode4 = (iHashCode3 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        F.e.AbstractC0907e abstractC0907e = this.f85492i;
        int iHashCode5 = (iHashCode4 ^ (abstractC0907e == null ? 0 : abstractC0907e.hashCode())) * 1000003;
        F.e.c cVar = this.f85493j;
        int iHashCode6 = (iHashCode5 ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        List<F.e.d> list = this.f85494k;
        return this.l ^ ((iHashCode6 ^ (list != null ? list.hashCode() : 0)) * 1000003);
    }

    @Override // yg.F.e
    public final F.e.AbstractC0907e i() {
        return this.f85492i;
    }

    @Override // yg.F.e
    public final long j() {
        return this.f85487d;
    }

    @Override // yg.F.e
    public final F.e.f k() {
        return this.f85491h;
    }

    @Override // yg.F.e
    public final boolean l() {
        return this.f85489f;
    }

    @Override // yg.F.e
    public final a m() {
        a aVar = new a();
        aVar.f85495a = this.f85484a;
        aVar.f85496b = this.f85485b;
        aVar.f85497c = this.f85486c;
        aVar.f85498d = this.f85487d;
        aVar.f85499e = this.f85488e;
        aVar.f85500f = this.f85489f;
        aVar.f85501g = this.f85490g;
        aVar.f85502h = this.f85491h;
        aVar.f85503i = this.f85492i;
        aVar.f85504j = this.f85493j;
        aVar.f85505k = this.f85494k;
        aVar.l = this.l;
        aVar.f85506m = (byte) 7;
        return aVar;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Session{generator=");
        sb2.append(this.f85484a);
        sb2.append(", identifier=");
        sb2.append(this.f85485b);
        sb2.append(", appQualitySessionId=");
        sb2.append(this.f85486c);
        sb2.append(", startedAt=");
        sb2.append(this.f85487d);
        sb2.append(", endedAt=");
        sb2.append(this.f85488e);
        sb2.append(", crashed=");
        sb2.append(this.f85489f);
        sb2.append(", app=");
        sb2.append(this.f85490g);
        sb2.append(", user=");
        sb2.append(this.f85491h);
        sb2.append(", os=");
        sb2.append(this.f85492i);
        sb2.append(", device=");
        sb2.append(this.f85493j);
        sb2.append(", events=");
        sb2.append(this.f85494k);
        sb2.append(", generatorType=");
        return m.b(this.l, "}", sb2);
    }
}
