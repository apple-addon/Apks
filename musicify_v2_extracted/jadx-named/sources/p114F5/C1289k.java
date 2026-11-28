package p114F5;

import ai.C8535l;
import ai.C8543t;
import java.math.BigInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p138G8.C1592m;
import p149Gj.C1708A;

/* JADX INFO: renamed from: F5.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1289k implements Comparable<C1289k> {

    /* JADX INFO: renamed from: f */
    public static final C1289k f3915f;

    /* JADX INFO: renamed from: a */
    public final int f3916a;

    /* JADX INFO: renamed from: b */
    public final int f3917b;

    /* JADX INFO: renamed from: c */
    public final int f3918c;

    /* JADX INFO: renamed from: d */
    public final String f3919d;

    /* JADX INFO: renamed from: e */
    public final C8543t f3920e = C8535l.m11031b(new C1288j(this, 0));

    /* JADX INFO: renamed from: F5.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static C1289k m2246a(String str) {
            String strGroup;
            if (str == null || C1708A.m2860Q(str)) {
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
            C19981l.m26522d(strGroup4);
            return new C1289k(i10, i11, strGroup4, i12);
        }
    }

    static {
        new C1289k(0, 0, "", 0);
        f3915f = new C1289k(0, 1, "", 0);
        new C1289k(1, 0, "", 0);
    }

    public C1289k(int i10, int i11, String str, int i12) {
        this.f3916a = i10;
        this.f3917b = i11;
        this.f3918c = i12;
        this.f3919d = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(C1289k c1289k) {
        C1289k other = c1289k;
        C19981l.m26525g(other, "other");
        Object value = this.f3920e.getValue();
        C19981l.m26524f(value, "getValue(...)");
        Object value2 = other.f3920e.getValue();
        C19981l.m26524f(value2, "getValue(...)");
        return ((BigInteger) value).compareTo((BigInteger) value2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1289k)) {
            return false;
        }
        C1289k c1289k = (C1289k) obj;
        return this.f3916a == c1289k.f3916a && this.f3917b == c1289k.f3917b && this.f3918c == c1289k.f3918c;
    }

    public final int hashCode() {
        return ((((527 + this.f3916a) * 31) + this.f3917b) * 31) + this.f3918c;
    }

    public final String toString() {
        String str = this.f3919d;
        String strM5e = !C1708A.m2860Q(str) ? C0001b.m5e("-", str) : "";
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f3916a);
        sb2.append('.');
        sb2.append(this.f3917b);
        sb2.append('.');
        return C1592m.m2677b(this.f3918c, strM5e, sb2);
    }
}
