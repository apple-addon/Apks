package p354r4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long[] f74817d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f74818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f74819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f74820c;

    static {
            r0 = 8
            long[] r0 = new long[r0]
            r0 = {x000a: FILL_ARRAY_DATA , data: [128, 64, 32, 16, 8, 4, 2, 1} // fill-array
            p354r4.d.f74817d = r0
            return
    }

    public d() {
            r1 = this;
            r1.<init>()
            r0 = 8
            byte[] r0 = new byte[r0]
            r1.f74818a = r0
            return
    }

    public static long a(byte[] r6, int r7, boolean r8) {
            r0 = 0
            r0 = r6[r0]
            long r0 = (long) r0
            r2 = 255(0xff, double:1.26E-321)
            long r0 = r0 & r2
            if (r8 == 0) goto L11
            long[] r8 = p354r4.d.f74817d
            int r4 = r7 + (-1)
            r4 = r8[r4]
            long r4 = ~r4
            long r0 = r0 & r4
        L11:
            r8 = 1
        L12:
            if (r8 >= r7) goto L1f
            r4 = 8
            long r0 = r0 << r4
            r4 = r6[r8]
            long r4 = (long) r4
            long r4 = r4 & r2
            long r0 = r0 | r4
            int r8 = r8 + 1
            goto L12
        L1f:
            return r0
    }

    public static int b(int r5) {
            r0 = 0
        L1:
            r1 = 8
            if (r0 >= r1) goto L17
            long[] r1 = p354r4.d.f74817d
            r1 = r1[r0]
            long r3 = (long) r5
            long r1 = r1 & r3
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L14
            int r0 = r0 + 1
            return r0
        L14:
            int r0 = r0 + 1
            goto L1
        L17:
            r5 = -1
            return r5
    }

    public final long c(Z3.C2802j r5, boolean r6, boolean r7, int r8) throws java.io.IOException {
            r4 = this;
            int r0 = r4.f74819b
            byte[] r1 = r4.f74818a
            r2 = 0
            r3 = 1
            if (r0 != 0) goto L29
            boolean r6 = r5.readFully(r1, r2, r3, r6)
            if (r6 != 0) goto L11
            r4 = -1
            return r4
        L11:
            r6 = r1[r2]
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r6 = b(r6)
            r4.f74820c = r6
            r0 = -1
            if (r6 == r0) goto L21
            r4.f74819b = r3
            goto L29
        L21:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "No valid varint length mask found"
            r4.<init>(r5)
            throw r4
        L29:
            int r6 = r4.f74820c
            if (r6 <= r8) goto L32
            r4.f74819b = r2
            r4 = -2
            return r4
        L32:
            if (r6 == r3) goto L38
            int r6 = r6 - r3
            r5.readFully(r1, r3, r6, r2)
        L38:
            r4.f74819b = r2
            int r4 = r4.f74820c
            long r4 = a(r1, r4, r7)
            return r4
    }
}
