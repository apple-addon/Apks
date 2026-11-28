package F4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.regex.Pattern f3872a = null;

    static {
            java.lang.String r0 = "^NOTE([ \t].*)?$"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            F4.h.f3872a = r0
            return
    }

    public static boolean a(C3.K r1) {
            r1.getClass()
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r1 = r1.n(r0)
            if (r1 == 0) goto L15
            java.lang.String r0 = "WEBVTT"
            boolean r1 = r1.startsWith(r0)
            if (r1 == 0) goto L15
            r1 = 1
            return r1
        L15:
            r1 = 0
            return r1
    }

    public static float b(java.lang.String r2) throws java.lang.NumberFormatException {
            java.lang.String r0 = "%"
            boolean r0 = r2.endsWith(r0)
            if (r0 == 0) goto L1b
            int r0 = r2.length()
            int r0 = r0 + (-1)
            r1 = 0
            java.lang.String r2 = r2.substring(r1, r0)
            float r2 = java.lang.Float.parseFloat(r2)
            r0 = 1120403456(0x42c80000, float:100.0)
            float r2 = r2 / r0
            return r2
        L1b:
            java.lang.NumberFormatException r2 = new java.lang.NumberFormatException
            java.lang.String r0 = "Percentages must end with %"
            r2.<init>(r0)
            throw r2
    }

    public static long c(java.lang.String r10) {
            r0 = 1
            int r1 = C3.d0.f1720a
            java.lang.String r1 = "\\."
            r2 = 2
            java.lang.String[] r10 = r10.split(r1, r2)
            r1 = 0
            r3 = r10[r1]
            r4 = -1
            java.lang.String r5 = ":"
            java.lang.String[] r3 = r3.split(r5, r4)
            int r4 = r3.length
            r5 = 0
        L17:
            if (r1 >= r4) goto L25
            r7 = r3[r1]
            r8 = 60
            long r5 = r5 * r8
            long r7 = java.lang.Long.parseLong(r7)
            long r5 = r5 + r7
            int r1 = r1 + r0
            goto L17
        L25:
            r3 = 1000(0x3e8, double:4.94E-321)
            long r5 = r5 * r3
            int r1 = r10.length
            if (r1 != r2) goto L4a
            r10 = r10[r0]
            java.lang.String r10 = r10.trim()
            int r0 = r10.length()
            r1 = 3
            if (r0 != r1) goto L3e
            long r0 = java.lang.Long.parseLong(r10)
            long r5 = r5 + r0
            goto L4a
        L3e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Expected 3 decimal places, got: "
            java.lang.String r10 = r1.concat(r10)
            r0.<init>(r10)
            throw r0
        L4a:
            long r5 = r5 * r3
            return r5
    }

    public static void d(C3.K r2) throws p509z3.B {
            int r0 = r2.f1639b
            boolean r1 = a(r2)
            if (r1 == 0) goto L9
            return
        L9:
            r2.N(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Expected WEBVTT. Got "
            r0.<init>(r1)
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r2 = r2.n(r1)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            r0 = 0
            z3.B r2 = p509z3.B.a(r0, r2)
            throw r2
    }
}
