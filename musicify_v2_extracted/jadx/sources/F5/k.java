package F5;

import G8.m;
import Gj.A;
import java.math.BigInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p020ai.t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k implements Comparable<k> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k f3902f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f3907e = p020ai.l.b(new j(this, 0));

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static k a(String str) {
            String strGroup;
            if (str == null || A.Q(str)) {
                return null;
            }
            Matcher matcher = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?").matcher(str);
            if (!matcher.matches() || (strGroup = matcher.group(1)) == null) {
                return null;
            }
            int i10 = Integer.parseInt(strGroup);
            String strGroup2 = matcher.group(2);
            if (strGroup2 == null) {
                return null;
            }
            int i11 = Integer.parseInt(strGroup2);
            String strGroup3 = matcher.group(3);
            if (strGroup3 == null) {
                return null;
            }
            int i12 = Integer.parseInt(strGroup3);
            String strGroup4 = matcher.group(4) != null ? matcher.group(4) : "";
            kotlin.jvm.internal.l.d(strGroup4);
            return new k(i10, i11, strGroup4, i12);
        }
    }

    static {
        new k(0, 0, "", 0);
        f3902f = new k(0, 1, "", 0);
        new k(1, 0, "", 0);
    }

    public k(int i10, int i11, String str, int i12) {
        this.f3903a = i10;
        this.f3904b = i11;
        this.f3905c = i12;
        this.f3906d = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(k kVar) {
        k other = kVar;
        kotlin.jvm.internal.l.g(other, "other");
        Object value = this.f3907e.getValue();
        kotlin.jvm.internal.l.f(value, "getValue(...)");
        Object value2 = other.f3907e.getValue();
        kotlin.jvm.internal.l.f(value2, "getValue(...)");
        return ((BigInteger) value).compareTo((BigInteger) value2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f3903a == kVar.f3903a && this.f3904b == kVar.f3904b && this.f3905c == kVar.f3905c;
    }

    public final int hashCode() {
        return ((((527 + this.f3903a) * 31) + this.f3904b) * 31) + this.f3905c;
    }

    public final String toString() {
        String str = this.f3906d;
        String strE = !A.Q(str) ? A.b.e("-", str) : "";
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f3903a);
        sb2.append('.');
        sb2.append(this.f3904b);
        sb2.append('.');
        return m.b(this.f3905c, strE, sb2);
    }
}
