package p163Hd;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import p000A.C0002c;

/* JADX INFO: renamed from: Hd.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1947j extends AbstractC1953p {

    /* JADX INFO: renamed from: a */
    public final String f6302a;

    /* JADX INFO: renamed from: b */
    public final Integer f6303b;

    /* JADX INFO: renamed from: c */
    public final C1952o f6304c;

    /* JADX INFO: renamed from: d */
    public final long f6305d;

    /* JADX INFO: renamed from: e */
    public final long f6306e;

    /* JADX INFO: renamed from: f */
    public final HashMap f6307f;

    /* JADX INFO: renamed from: g */
    public final Integer f6308g;

    /* JADX INFO: renamed from: h */
    public final String f6309h;

    /* JADX INFO: renamed from: i */
    public final byte[] f6310i;

    /* JADX INFO: renamed from: j */
    public final byte[] f6311j;

    /* JADX INFO: renamed from: Hd.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC1953p.a {

        /* JADX INFO: renamed from: a */
        public String f6312a;

        /* JADX INFO: renamed from: b */
        public Integer f6313b;

        /* JADX INFO: renamed from: c */
        public C1952o f6314c;

        /* JADX INFO: renamed from: d */
        public Long f6315d;

        /* JADX INFO: renamed from: e */
        public Long f6316e;

        /* JADX INFO: renamed from: f */
        public HashMap f6317f;

        /* JADX INFO: renamed from: g */
        public Integer f6318g;

        /* JADX INFO: renamed from: h */
        public String f6319h;

        /* JADX INFO: renamed from: i */
        public byte[] f6320i;

        /* JADX INFO: renamed from: j */
        public byte[] f6321j;

        /* JADX INFO: renamed from: b */
        public final C1947j m3248b() {
            String strM10d = this.f6312a == null ? " transportName" : "";
            if (this.f6314c == null) {
                strM10d = strM10d.concat(" encodedPayload");
            }
            if (this.f6315d == null) {
                strM10d = C0002c.m10d(strM10d, " eventMillis");
            }
            if (this.f6316e == null) {
                strM10d = C0002c.m10d(strM10d, " uptimeMillis");
            }
            if (this.f6317f == null) {
                strM10d = C0002c.m10d(strM10d, " autoMetadata");
            }
            if (strM10d.isEmpty()) {
                return new C1947j(this.f6312a, this.f6313b, this.f6314c, this.f6315d.longValue(), this.f6316e.longValue(), this.f6317f, this.f6318g, this.f6319h, this.f6320i, this.f6321j);
            }
            throw new IllegalStateException("Missing required properties:".concat(strM10d));
        }
    }

    public C1947j() {
        throw null;
    }

    public C1947j(String str, Integer num, C1952o c1952o, long j10, long j11, HashMap map, Integer num2, String str2, byte[] bArr, byte[] bArr2) {
        this.f6302a = str;
        this.f6303b = num;
        this.f6304c = c1952o;
        this.f6305d = j10;
        this.f6306e = j11;
        this.f6307f = map;
        this.f6308g = num2;
        this.f6309h = str2;
        this.f6310i = bArr;
        this.f6311j = bArr2;
    }

    @Override // p163Hd.AbstractC1953p
    /* JADX INFO: renamed from: b */
    public final Map<String, String> mo3238b() {
        return this.f6307f;
    }

    @Override // p163Hd.AbstractC1953p
    /* JADX INFO: renamed from: c */
    public final Integer mo3239c() {
        return this.f6303b;
    }

    @Override // p163Hd.AbstractC1953p
    /* JADX INFO: renamed from: d */
    public final C1952o mo3240d() {
        return this.f6304c;
    }

    @Override // p163Hd.AbstractC1953p
    /* JADX INFO: renamed from: e */
    public final long mo3241e() {
        return this.f6305d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1953p)) {
            return false;
        }
        AbstractC1953p abstractC1953p = (AbstractC1953p) obj;
        if (!this.f6302a.equals(abstractC1953p.mo3246k())) {
            return false;
        }
        Integer num = this.f6303b;
        if (num == null) {
            if (abstractC1953p.mo3239c() != null) {
                return false;
            }
        } else if (!num.equals(abstractC1953p.mo3239c())) {
            return false;
        }
        if (!this.f6304c.equals(abstractC1953p.mo3240d()) || this.f6305d != abstractC1953p.mo3241e() || this.f6306e != abstractC1953p.mo3247l() || !this.f6307f.equals(abstractC1953p.mo3238b())) {
            return false;
        }
        Integer num2 = this.f6308g;
        if (num2 == null) {
            if (abstractC1953p.mo3244i() != null) {
                return false;
            }
        } else if (!num2.equals(abstractC1953p.mo3244i())) {
            return false;
        }
        String str = this.f6309h;
        if (str == null) {
            if (abstractC1953p.mo3245j() != null) {
                return false;
            }
        } else if (!str.equals(abstractC1953p.mo3245j())) {
            return false;
        }
        boolean z10 = abstractC1953p instanceof C1947j;
        if (Arrays.equals(this.f6310i, z10 ? ((C1947j) abstractC1953p).f6310i : abstractC1953p.mo3242f())) {
            return Arrays.equals(this.f6311j, z10 ? ((C1947j) abstractC1953p).f6311j : abstractC1953p.mo3243g());
        }
        return false;
    }

    @Override // p163Hd.AbstractC1953p
    /* JADX INFO: renamed from: f */
    public final byte[] mo3242f() {
        return this.f6310i;
    }

    @Override // p163Hd.AbstractC1953p
    /* JADX INFO: renamed from: g */
    public final byte[] mo3243g() {
        return this.f6311j;
    }

    public final int hashCode() {
        int iHashCode = (this.f6302a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f6303b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f6304c.hashCode()) * 1000003;
        long j10 = this.f6305d;
        int i10 = (iHashCode2 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f6306e;
        int iHashCode3 = (((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ this.f6307f.hashCode()) * 1000003;
        Integer num2 = this.f6308g;
        int iHashCode4 = (iHashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str = this.f6309h;
        return Arrays.hashCode(this.f6311j) ^ ((((iHashCode4 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ Arrays.hashCode(this.f6310i)) * 1000003);
    }

    @Override // p163Hd.AbstractC1953p
    /* JADX INFO: renamed from: i */
    public final Integer mo3244i() {
        return this.f6308g;
    }

    @Override // p163Hd.AbstractC1953p
    /* JADX INFO: renamed from: j */
    public final String mo3245j() {
        return this.f6309h;
    }

    @Override // p163Hd.AbstractC1953p
    /* JADX INFO: renamed from: k */
    public final String mo3246k() {
        return this.f6302a;
    }

    @Override // p163Hd.AbstractC1953p
    /* JADX INFO: renamed from: l */
    public final long mo3247l() {
        return this.f6306e;
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.f6302a + ", code=" + this.f6303b + ", encodedPayload=" + this.f6304c + ", eventMillis=" + this.f6305d + ", uptimeMillis=" + this.f6306e + ", autoMetadata=" + this.f6307f + ", productId=" + this.f6308g + ", pseudonymousId=" + this.f6309h + ", experimentIdsClear=" + Arrays.toString(this.f6310i) + ", experimentIdsEncrypted=" + Arrays.toString(this.f6311j) + "}";
    }
}
