package F4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.regex.Pattern f3823c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.regex.Pattern f3824d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.K f3825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.StringBuilder f3826b;

    static {
            java.lang.String r0 = "\\[voice=\"([^\"]*)\"\\]"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            F4.b.f3823c = r0
            java.lang.String r0 = "^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            F4.b.f3824d = r0
            return
    }

    public b() {
            r1 = this;
            r1.<init>()
            C3.K r0 = new C3.K
            r0.<init>()
            r1.f3825a = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1.f3826b = r0
            return
    }

    public static java.lang.String a(C3.K r5, java.lang.StringBuilder r6) {
            r0 = 0
            r6.setLength(r0)
            int r1 = r5.f1639b
            int r2 = r5.f1640c
        L8:
            if (r1 >= r2) goto L42
            if (r0 != 0) goto L42
            byte[] r3 = r5.f1638a
            r3 = r3[r1]
            char r3 = (char) r3
            r4 = 65
            if (r3 < r4) goto L19
            r4 = 90
            if (r3 <= r4) goto L3c
        L19:
            r4 = 97
            if (r3 < r4) goto L21
            r4 = 122(0x7a, float:1.71E-43)
            if (r3 <= r4) goto L3c
        L21:
            r4 = 48
            if (r3 < r4) goto L29
            r4 = 57
            if (r3 <= r4) goto L3c
        L29:
            r4 = 35
            if (r3 == r4) goto L3c
            r4 = 45
            if (r3 == r4) goto L3c
            r4 = 46
            if (r3 == r4) goto L3c
            r4 = 95
            if (r3 != r4) goto L3a
            goto L3c
        L3a:
            r0 = 1
            goto L8
        L3c:
            int r1 = r1 + 1
            r6.append(r3)
            goto L8
        L42:
            int r0 = r5.f1639b
            int r1 = r1 - r0
            r5.O(r1)
            java.lang.String r5 = r6.toString()
            return r5
    }

    public static java.lang.String b(C3.K r1, java.lang.StringBuilder r2) {
            c(r1)
            int r0 = r1.a()
            if (r0 != 0) goto Lb
            r1 = 0
            return r1
        Lb:
            java.lang.String r2 = a(r1, r2)
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L16
            return r2
        L16:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = ""
            r2.<init>(r0)
            int r1 = r1.A()
            char r1 = (char) r1
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            return r1
    }

    public static void c(C3.K r8) {
            r0 = 1
        L1:
            r1 = r0
        L2:
            int r2 = r8.a()
            if (r2 <= 0) goto L58
            if (r1 == 0) goto L58
            int r1 = r8.f1639b
            byte[] r2 = r8.f1638a
            r3 = r2[r1]
            char r4 = (char) r3
            r5 = 9
            if (r4 == r5) goto L54
            r5 = 10
            if (r4 == r5) goto L54
            r5 = 12
            if (r4 == r5) goto L54
            r5 = 13
            if (r4 == r5) goto L54
            r5 = 32
            if (r4 == r5) goto L54
            int r4 = r8.f1640c
            int r5 = r1 + 2
            if (r5 > r4) goto L52
            int r1 = r1 + 1
            r6 = 47
            if (r3 != r6) goto L52
            r1 = r2[r1]
            r3 = 42
            if (r1 != r3) goto L52
        L37:
            int r1 = r5 + 1
            if (r1 >= r4) goto L4b
            r7 = r2[r5]
            char r7 = (char) r7
            if (r7 != r3) goto L49
            r7 = r2[r1]
            char r7 = (char) r7
            if (r7 != r6) goto L49
            int r5 = r5 + 2
            r4 = r5
            goto L37
        L49:
            r5 = r1
            goto L37
        L4b:
            int r1 = r8.f1639b
            int r4 = r4 - r1
            r8.O(r4)
            goto L1
        L52:
            r1 = 0
            goto L2
        L54:
            r8.O(r0)
            goto L1
        L58:
            return
    }
}
