package p499Y1;

import java.util.Arrays;
import java.util.Objects;
import p118F9.C1365k;

/* JADX INFO: renamed from: Y1.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C7890c implements Cloneable {

    /* JADX INFO: renamed from: a */
    public final char[] f26951a;

    /* JADX INFO: renamed from: b */
    public long f26952b = -1;

    /* JADX INFO: renamed from: c */
    public long f26953c = Long.MAX_VALUE;

    /* JADX INFO: renamed from: d */
    public C7889b f26954d;

    public C7890c(char[] cArr) {
        this.f26951a = cArr;
    }

    @Override // 
    /* JADX INFO: renamed from: e */
    public C7890c mo10357e() {
        try {
            return (C7890c) super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7890c)) {
            return false;
        }
        C7890c c7890c = (C7890c) obj;
        if (this.f26952b == c7890c.f26952b && this.f26953c == c7890c.f26953c && Arrays.equals(this.f26951a, c7890c.f26951a)) {
            return Objects.equals(this.f26954d, c7890c.f26954d);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final String m10360f() {
        String str = new String(this.f26951a);
        if (str.length() < 1) {
            return "";
        }
        long j10 = this.f26953c;
        if (j10 != Long.MAX_VALUE) {
            long j11 = this.f26952b;
            if (j10 >= j11) {
                return str.substring((int) j11, ((int) j10) + 1);
            }
        }
        long j12 = this.f26952b;
        return str.substring((int) j12, ((int) j12) + 1);
    }

    /* JADX INFO: renamed from: g */
    public float mo10361g() {
        if (this instanceof C7892e) {
            return ((C7892e) this).mo10361g();
        }
        return Float.NaN;
    }

    public int hashCode() {
        int iHashCode = Arrays.hashCode(this.f26951a) * 31;
        long j10 = this.f26952b;
        int i10 = (iHashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f26953c;
        int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        C7889b c7889b = this.f26954d;
        return (i11 + (c7889b != null ? c7889b.hashCode() : 0)) * 31;
    }

    /* JADX INFO: renamed from: n */
    public int mo10362n() {
        if (this instanceof C7892e) {
            return ((C7892e) this).mo10362n();
        }
        return 0;
    }

    /* JADX INFO: renamed from: q */
    public final String m10363q() {
        String string = getClass().toString();
        return string.substring(string.lastIndexOf(46) + 1);
    }

    /* JADX INFO: renamed from: r */
    public final void m10364r(long j10) {
        if (this.f26953c != Long.MAX_VALUE) {
            return;
        }
        this.f26953c = j10;
        C7889b c7889b = this.f26954d;
        if (c7889b != null) {
            c7889b.m10358s(this);
        }
    }

    public String toString() {
        long j10 = this.f26952b;
        long j11 = this.f26953c;
        if (j10 > j11 || j11 == Long.MAX_VALUE) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getClass());
            sb2.append(" (INVALID, ");
            sb2.append(this.f26952b);
            sb2.append("-");
            return C1365k.m2298b(this.f26953c, ")", sb2);
        }
        return m10363q() + " (" + this.f26952b + " : " + this.f26953c + ") <<" + new String(this.f26951a).substring((int) this.f26952b, ((int) this.f26953c) + 1) + ">>";
    }
}
