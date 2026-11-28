package Hd;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f6249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f6250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f6251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f6252e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f6253f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f6254g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f6255h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[] f6256i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final byte[] f6257j;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f6258a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f6259b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public o f6260c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Long f6261d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Long f6262e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public HashMap f6263f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Integer f6264g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f6265h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public byte[] f6266i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public byte[] f6267j;

        public final j b() {
            String strD = this.f6258a == null ? " transportName" : "";
            if (this.f6260c == null) {
                strD = strD.concat(" encodedPayload");
            }
            if (this.f6261d == null) {
                strD = A.c.d(strD, " eventMillis");
            }
            if (this.f6262e == null) {
                strD = A.c.d(strD, " uptimeMillis");
            }
            if (this.f6263f == null) {
                strD = A.c.d(strD, " autoMetadata");
            }
            if (strD.isEmpty()) {
                return new j(this.f6258a, this.f6259b, this.f6260c, this.f6261d.longValue(), this.f6262e.longValue(), this.f6263f, this.f6264g, this.f6265h, this.f6266i, this.f6267j);
            }
            throw new IllegalStateException("Missing required properties:".concat(strD));
        }
    }

    public j() {
        throw null;
    }

    public j(String str, Integer num, o oVar, long j10, long j11, HashMap map, Integer num2, String str2, byte[] bArr, byte[] bArr2) {
        this.f6248a = str;
        this.f6249b = num;
        this.f6250c = oVar;
        this.f6251d = j10;
        this.f6252e = j11;
        this.f6253f = map;
        this.f6254g = num2;
        this.f6255h = str2;
        this.f6256i = bArr;
        this.f6257j = bArr2;
    }

    @Override // Hd.p
    public final Map<String, String> b() {
        return this.f6253f;
    }

    @Override // Hd.p
    public final Integer c() {
        return this.f6249b;
    }

    @Override // Hd.p
    public final o d() {
        return this.f6250c;
    }

    @Override // Hd.p
    public final long e() {
        return this.f6251d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        if (!this.f6248a.equals(pVar.k())) {
            return false;
        }
        Integer num = this.f6249b;
        if (num == null) {
            if (pVar.c() != null) {
                return false;
            }
        } else if (!num.equals(pVar.c())) {
            return false;
        }
        if (!this.f6250c.equals(pVar.d()) || this.f6251d != pVar.e() || this.f6252e != pVar.l() || !this.f6253f.equals(pVar.b())) {
            return false;
        }
        Integer num2 = this.f6254g;
        if (num2 == null) {
            if (pVar.i() != null) {
                return false;
            }
        } else if (!num2.equals(pVar.i())) {
            return false;
        }
        String str = this.f6255h;
        if (str == null) {
            if (pVar.j() != null) {
                return false;
            }
        } else if (!str.equals(pVar.j())) {
            return false;
        }
        boolean z10 = pVar instanceof j;
        if (Arrays.equals(this.f6256i, z10 ? ((j) pVar).f6256i : pVar.f())) {
            return Arrays.equals(this.f6257j, z10 ? ((j) pVar).f6257j : pVar.g());
        }
        return false;
    }

    @Override // Hd.p
    public final byte[] f() {
        return this.f6256i;
    }

    @Override // Hd.p
    public final byte[] g() {
        return this.f6257j;
    }

    public final int hashCode() {
        int iHashCode = (this.f6248a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f6249b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f6250c.hashCode()) * 1000003;
        long j10 = this.f6251d;
        int i10 = (iHashCode2 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f6252e;
        int iHashCode3 = (((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ this.f6253f.hashCode()) * 1000003;
        Integer num2 = this.f6254g;
        int iHashCode4 = (iHashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str = this.f6255h;
        return Arrays.hashCode(this.f6257j) ^ ((((iHashCode4 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ Arrays.hashCode(this.f6256i)) * 1000003);
    }

    @Override // Hd.p
    public final Integer i() {
        return this.f6254g;
    }

    @Override // Hd.p
    public final String j() {
        return this.f6255h;
    }

    @Override // Hd.p
    public final String k() {
        return this.f6248a;
    }

    @Override // Hd.p
    public final long l() {
        return this.f6252e;
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.f6248a + ", code=" + this.f6249b + ", encodedPayload=" + this.f6250c + ", eventMillis=" + this.f6251d + ", uptimeMillis=" + this.f6252e + ", autoMetadata=" + this.f6253f + ", productId=" + this.f6254g + ", pseudonymousId=" + this.f6255h + ", experimentIdsClear=" + Arrays.toString(this.f6256i) + ", experimentIdsEncrypted=" + Arrays.toString(this.f6257j) + "}";
    }
}
