package J2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Re.Q {
    public static final long b(float r4, float r5) {
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r0 = (long) r4
            int r4 = java.lang.Float.floatToRawIntBits(r5)
            long r4 = (long) r4
            r2 = 32
            long r0 = r0 << r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            return r4
    }

    public static final long c(X.U r4) {
            int r0 = r4.l()
            long r0 = (long) r0
            int r2 = r4.q()
            long r2 = (long) r2
            long r0 = r0 * r2
            float r2 = r4.m()
            int r4 = r4.q()
            float r4 = (float) r4
            float r2 = r2 * r4
            double r2 = (double) r2
            long r2 = p347qi.a.c(r2)
            long r2 = r2 + r0
            return r2
    }

    public static final java.io.File d(android.content.Context r2, java.lang.String r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "fileName"
            kotlin.jvm.internal.l.g(r3, r0)
            java.io.File r0 = new java.io.File
            android.content.Context r2 = r2.getApplicationContext()
            java.io.File r2 = r2.getFilesDir()
            java.lang.String r1 = "datastore/"
            java.lang.String r3 = r1.concat(r3)
            r0.<init>(r2, r3)
            return r0
    }

    public static byte[] e(java.lang.String r6) {
            int r0 = r6.length()
            int r0 = r0 % 2
            if (r0 != 0) goto L40
            int r0 = r6.length()
            int r0 = r0 / 2
            byte[] r1 = new byte[r0]
            r2 = 0
        L11:
            if (r2 >= r0) goto L3f
            int r3 = r2 * 2
            char r4 = r6.charAt(r3)
            r5 = 16
            int r4 = java.lang.Character.digit(r4, r5)
            int r3 = r3 + 1
            char r3 = r6.charAt(r3)
            int r3 = java.lang.Character.digit(r3, r5)
            r5 = -1
            if (r4 == r5) goto L37
            if (r3 == r5) goto L37
            int r4 = r4 * 16
            int r4 = r4 + r3
            byte r3 = (byte) r4
            r1[r2] = r3
            int r2 = r2 + 1
            goto L11
        L37:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "input is not hexadecimal"
            r6.<init>(r0)
            throw r6
        L3f:
            return r1
        L40:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Expected a string of even length"
            r6.<init>(r0)
            throw r6
    }

    public static java.lang.String f(byte[] r6) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r6.length
            int r1 = r1 * 2
            r0.<init>(r1)
            int r1 = r6.length
            r2 = 0
        La:
            if (r2 >= r1) goto L27
            r3 = r6[r2]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r4 = r3 / 16
            java.lang.String r5 = "0123456789abcdef"
            char r4 = r5.charAt(r4)
            r0.append(r4)
            int r3 = r3 % 16
            char r3 = r5.charAt(r3)
            r0.append(r3)
            int r2 = r2 + 1
            goto La
        L27:
            java.lang.String r6 = r0.toString()
            return r6
    }

    public static final long g(long r5) {
            r0 = 32
            long r1 = r5 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r3
            int r5 = (int) r5
            float r5 = java.lang.Float.intBitsToFloat(r5)
            float r5 = r5 / r2
            int r6 = java.lang.Float.floatToRawIntBits(r1)
            long r1 = (long) r6
            int r5 = java.lang.Float.floatToRawIntBits(r5)
            long r5 = (long) r5
            long r0 = r1 << r0
            long r5 = r5 & r3
            long r5 = r5 | r0
            return r5
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.W()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
    }
}
