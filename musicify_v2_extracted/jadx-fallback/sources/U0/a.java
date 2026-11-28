package U0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class a {
    public static final boolean a(long r0, long r2) {
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public static java.lang.String b(long r4) {
            r0 = 32
            long r0 = r4 >> r0
            int r0 = (int) r0
            float r1 = java.lang.Float.intBitsToFloat(r0)
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            int r4 = (int) r4
            float r5 = java.lang.Float.intBitsToFloat(r4)
            int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            r1 = 41
            if (r5 != 0) goto L34
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "CornerRadius.circular("
            r4.<init>(r5)
            float r5 = java.lang.Float.intBitsToFloat(r0)
            java.lang.String r5 = G4.L.f(r5)
            r4.append(r5)
            r4.append(r1)
            java.lang.String r4 = r4.toString()
            return r4
        L34:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r2 = "CornerRadius.elliptical("
            r5.<init>(r2)
            float r0 = java.lang.Float.intBitsToFloat(r0)
            java.lang.String r0 = G4.L.f(r0)
            r5.append(r0)
            java.lang.String r0 = ", "
            r5.append(r0)
            float r4 = java.lang.Float.intBitsToFloat(r4)
            java.lang.String r4 = G4.L.f(r4)
            r5.append(r4)
            r5.append(r1)
            java.lang.String r4 = r5.toString()
            return r4
    }
}
