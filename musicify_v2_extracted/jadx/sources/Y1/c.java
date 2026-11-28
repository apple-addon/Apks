package Y1;

import F9.k;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class c implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char[] f26593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f26594b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f26595c = Long.MAX_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f26596d;

    public c(char[] cArr) {
        this.f26593a = cArr;
    }

    @Override // 
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public c clone() {
        try {
            return (c) super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f26594b == cVar.f26594b && this.f26595c == cVar.f26595c && Arrays.equals(this.f26593a, cVar.f26593a)) {
            return Objects.equals(this.f26596d, cVar.f26596d);
        }
        return false;
    }

    public final String f() {
        String str = new String(this.f26593a);
        if (str.length() < 1) {
            return "";
        }
        long j10 = this.f26595c;
        if (j10 != Long.MAX_VALUE) {
            long j11 = this.f26594b;
            if (j10 >= j11) {
                return str.substring((int) j11, ((int) j10) + 1);
            }
        }
        long j12 = this.f26594b;
        return str.substring((int) j12, ((int) j12) + 1);
    }

    public float g() {
        if (this instanceof e) {
            return ((e) this).g();
        }
        return Float.NaN;
    }

    public int hashCode() {
        int iHashCode = Arrays.hashCode(this.f26593a) * 31;
        long j10 = this.f26594b;
        int i10 = (iHashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f26595c;
        int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        b bVar = this.f26596d;
        return (i11 + (bVar != null ? bVar.hashCode() : 0)) * 31;
    }

    public int n() {
        if (this instanceof e) {
            return ((e) this).n();
        }
        return 0;
    }

    public final String q() {
        String string = getClass().toString();
        return string.substring(string.lastIndexOf(46) + 1);
    }

    public final void r(long j10) {
        if (this.f26595c != Long.MAX_VALUE) {
            return;
        }
        this.f26595c = j10;
        b bVar = this.f26596d;
        if (bVar != null) {
            bVar.s(this);
        }
    }

    public String toString() {
        long j10 = this.f26594b;
        long j11 = this.f26595c;
        if (j10 > j11 || j11 == Long.MAX_VALUE) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getClass());
            sb2.append(" (INVALID, ");
            sb2.append(this.f26594b);
            sb2.append("-");
            return k.b(this.f26595c, ")", sb2);
        }
        return q() + " (" + this.f26594b + " : " + this.f26595c + ") <<" + new String(this.f26593a).substring((int) this.f26594b, ((int) this.f26595c) + 1) + ">>";
    }
}
