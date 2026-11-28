package Yf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final byte[] f26981a = null;

        static {
                r0 = 128(0x80, float:1.8E-43)
                byte[] r0 = new byte[r0]
                r1 = -1
                java.util.Arrays.fill(r0, r1)
                r1 = 0
                r2 = r1
            La:
                r3 = 10
                if (r2 >= r3) goto L16
                int r3 = r2 + 48
                byte r4 = (byte) r2
                r0[r3] = r4
                int r2 = r2 + 1
                goto La
            L16:
                r2 = 26
                if (r1 >= r2) goto L28
                int r2 = r1 + 65
                int r3 = r1 + 10
                byte r3 = (byte) r3
                r0[r2] = r3
                int r2 = r1 + 97
                r0[r2] = r3
                int r1 = r1 + 1
                goto L16
            L28:
                Yf.c.a.f26981a = r0
                return
        }
    }

    public static long[] a(long[]... r7) {
            int r0 = r7.length
            r1 = 0
            r2 = r1
            r3 = r2
        L4:
            if (r2 >= r0) goto Ld
            r4 = r7[r2]
            int r4 = r4.length
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto L4
        Ld:
            long[] r0 = new long[r3]
            int r2 = r7.length
            r3 = r1
            r4 = r3
        L12:
            if (r3 >= r2) goto L1f
            r5 = r7[r3]
            int r6 = r5.length
            java.lang.System.arraycopy(r5, r1, r0, r4, r6)
            int r5 = r5.length
            int r4 = r4 + r5
            int r3 = r3 + 1
            goto L12
        L1f:
            return r0
    }

    public static int b(long r2) {
            r0 = 32
            long r0 = r2 >>> r0
            long r2 = r2 ^ r0
            int r2 = (int) r2
            return r2
    }
}
