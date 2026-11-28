package p291o1;

/* JADX INFO: renamed from: o1.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class C5581p {
    public static final int a(long r5, long r7) {
            boolean r0 = d(r5)
            boolean r1 = d(r7)
            r2 = 1
            r3 = -1
            if (r0 == r1) goto L10
            if (r0 == 0) goto Lf
            return r3
        Lf:
            return r2
        L10:
            float r0 = b(r5)
            float r1 = b(r7)
            float r0 = r0 - r1
            float r0 = java.lang.Math.signum(r0)
            int r0 = (int) r0
            float r1 = b(r5)
            float r4 = b(r7)
            float r1 = java.lang.Math.min(r1, r4)
            r4 = 0
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 >= 0) goto L30
            goto L42
        L30:
            boolean r1 = c(r5)
            boolean r7 = c(r7)
            if (r1 == r7) goto L42
            boolean r5 = c(r5)
            if (r5 == 0) goto L41
            return r3
        L41:
            return r2
        L42:
            return r0
    }

    public static final float b(long r1) {
            r0 = 32
            long r1 = r1 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            return r1
    }

    public static final boolean c(long r2) {
            r0 = 2
            long r2 = r2 & r0
            r0 = 0
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 == 0) goto Lb
            r2 = 1
            return r2
        Lb:
            r2 = 0
            return r2
    }

    public static final boolean d(long r2) {
            r0 = 1
            long r2 = r2 & r0
            r0 = 0
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 == 0) goto Lb
            r2 = 1
            return r2
        Lb:
            r2 = 0
            return r2
    }
}
