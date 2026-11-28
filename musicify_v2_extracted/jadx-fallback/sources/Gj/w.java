package Gj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class w extends Gj.v {
    public static java.lang.String A(int r3, java.lang.String r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            if (r3 < 0) goto L4c
            if (r3 == 0) goto L49
            r0 = 1
            if (r3 == r0) goto L44
            int r1 = r4.length()
            if (r1 == 0) goto L49
            if (r1 == r0) goto L30
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r2 = r4.length()
            int r2 = r2 * r3
            r1.<init>(r2)
            if (r0 > r3) goto L28
        L20:
            r1.append(r4)
            if (r0 == r3) goto L28
            int r0 = r0 + 1
            goto L20
        L28:
            java.lang.String r3 = r1.toString()
            kotlin.jvm.internal.l.d(r3)
            return r3
        L30:
            r0 = 0
            char r4 = r4.charAt(r0)
            char[] r1 = new char[r3]
        L37:
            if (r0 >= r3) goto L3e
            r1[r0] = r4
            int r0 = r0 + 1
            goto L37
        L3e:
            java.lang.String r3 = new java.lang.String
            r3.<init>(r1)
            return r3
        L44:
            java.lang.String r3 = r4.toString()
            return r3
        L49:
            java.lang.String r3 = ""
            return r3
        L4c:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "Count 'n' must be non-negative, but was "
            r4.<init>(r0)
            r4.append(r3)
            r3 = 46
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    public static java.lang.String B(java.lang.String r7, java.lang.String r8, java.lang.String r9) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "oldValue"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "newValue"
            kotlin.jvm.internal.l.g(r9, r0)
            r0 = 0
            int r1 = Gj.A.L(r7, r8, r0, r0)
            if (r1 >= 0) goto L17
            return r7
        L17:
            int r2 = r8.length()
            r3 = 1
            if (r2 >= r3) goto L1f
            goto L20
        L1f:
            r3 = r2
        L20:
            int r4 = r7.length()
            int r4 = r4 - r2
            int r5 = r9.length()
            int r5 = r5 + r4
            if (r5 < 0) goto L58
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r5)
            r5 = r0
        L32:
            r4.append(r7, r5, r1)
            r4.append(r9)
            int r5 = r1 + r2
            int r6 = r7.length()
            if (r1 >= r6) goto L47
            int r1 = r1 + r3
            int r1 = Gj.A.L(r7, r8, r1, r0)
            if (r1 > 0) goto L32
        L47:
            int r8 = r7.length()
            r4.append(r7, r5, r8)
            java.lang.String r7 = r4.toString()
            java.lang.String r8 = "toString(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            return r7
        L58:
            java.lang.OutOfMemoryError r7 = new java.lang.OutOfMemoryError
            r7.<init>()
            throw r7
    }

    public static java.lang.String C(java.lang.String r1, char r2, char r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r1 = r1.replace(r2, r3)
            java.lang.String r2 = "replace(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            return r1
    }

    public static boolean D(java.lang.String r6, java.lang.String r7, int r8, boolean r9) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r6, r0)
            if (r9 != 0) goto Lc
            boolean r6 = r6.startsWith(r7, r8)
            return r6
        Lc:
            r1 = 0
            int r2 = r7.length()
            r3 = r6
            r4 = r7
            r0 = r8
            r5 = r9
            boolean r6 = z(r0, r1, r2, r3, r4, r5)
            return r6
    }

    public static boolean E(java.lang.String r6, java.lang.String r7, boolean r8) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "prefix"
            kotlin.jvm.internal.l.g(r7, r0)
            if (r8 != 0) goto L11
            boolean r6 = r6.startsWith(r7)
            return r6
        L11:
            int r2 = r7.length()
            r0 = 0
            r1 = 0
            r3 = r6
            r4 = r7
            r5 = r8
            boolean r6 = z(r0, r1, r2, r3, r4, r5)
            return r6
    }

    @p020ai.InterfaceC2824d
    public static java.lang.String s(java.lang.String r7) {
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.lang.String r1 = "getDefault(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            int r1 = r7.length()
            if (r1 <= 0) goto L51
            r1 = 0
            char r2 = r7.charAt(r1)
            boolean r3 = java.lang.Character.isLowerCase(r2)
            if (r3 == 0) goto L51
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            char r4 = java.lang.Character.toTitleCase(r2)
            char r2 = java.lang.Character.toUpperCase(r2)
            java.lang.String r5 = "substring(...)"
            r6 = 1
            if (r4 == r2) goto L30
            r3.append(r4)
            goto L43
        L30:
            java.lang.String r1 = r7.substring(r1, r6)
            kotlin.jvm.internal.l.f(r1, r5)
            java.lang.String r0 = r1.toUpperCase(r0)
            java.lang.String r1 = "toUpperCase(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r3.append(r0)
        L43:
            java.lang.String r7 = r7.substring(r6)
            kotlin.jvm.internal.l.f(r7, r5)
            r3.append(r7)
            java.lang.String r7 = r3.toString()
        L51:
            return r7
    }

    public static int t(java.lang.String r1, java.lang.String r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r2, r0)
            int r1 = r1.compareToIgnoreCase(r2)
            return r1
    }

    public static java.lang.String u(char[] r1, int r2, int r3) {
            int r0 = r1.length
            p042bi.AbstractC3139c.a.a(r2, r3, r0)
            java.lang.String r0 = new java.lang.String
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
    }

    public static boolean v(java.lang.CharSequence r5, java.lang.CharSequence r6) {
            boolean r0 = r5 instanceof java.lang.String
            if (r0 == 0) goto Ld
            if (r6 == 0) goto Ld
            java.lang.String r5 = (java.lang.String) r5
            boolean r5 = r5.contentEquals(r6)
            return r5
        Ld:
            if (r0 == 0) goto L18
            boolean r0 = r6 instanceof java.lang.String
            if (r0 == 0) goto L18
            boolean r5 = kotlin.jvm.internal.l.c(r5, r6)
            return r5
        L18:
            if (r5 != r6) goto L1b
            goto L40
        L1b:
            r0 = 0
            if (r5 == 0) goto L42
            if (r6 == 0) goto L42
            int r1 = r5.length()
            int r2 = r6.length()
            if (r1 == r2) goto L2b
            goto L42
        L2b:
            int r1 = r5.length()
            r2 = r0
        L30:
            if (r2 >= r1) goto L40
            char r3 = r5.charAt(r2)
            char r4 = r6.charAt(r2)
            if (r3 == r4) goto L3d
            goto L42
        L3d:
            int r2 = r2 + 1
            goto L30
        L40:
            r5 = 1
            return r5
        L42:
            return r0
    }

    public static java.lang.String w(byte[] r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = new java.lang.String
            java.nio.charset.Charset r1 = Gj.C1150b.f5517b
            r0.<init>(r2, r1)
            return r0
    }

    public static boolean x(java.lang.String r7, java.lang.String r8, boolean r9) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "suffix"
            kotlin.jvm.internal.l.g(r8, r0)
            if (r9 != 0) goto L11
            boolean r7 = r7.endsWith(r8)
            return r7
        L11:
            int r9 = r7.length()
            int r0 = r8.length()
            int r1 = r9 - r0
            int r3 = r8.length()
            r6 = 1
            r2 = 0
            r4 = r7
            r5 = r8
            boolean r7 = z(r1, r2, r3, r4, r5, r6)
            return r7
    }

    public static boolean y(java.lang.String r0, java.lang.String r1, boolean r2) {
            if (r0 != 0) goto L8
            if (r1 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
        L8:
            if (r2 != 0) goto Lf
            boolean r0 = r0.equals(r1)
            return r0
        Lf:
            boolean r0 = r0.equalsIgnoreCase(r1)
            return r0
    }

    public static boolean z(int r6, int r7, int r8, java.lang.String r9, java.lang.String r10, boolean r11) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r10, r0)
            if (r11 != 0) goto L11
            boolean r6 = r9.regionMatches(r6, r10, r7, r8)
            return r6
        L11:
            r2 = r6
            r4 = r7
            r5 = r8
            r0 = r9
            r3 = r10
            r1 = r11
            boolean r6 = r0.regionMatches(r1, r2, r3, r4, r5)
            return r6
    }
}
