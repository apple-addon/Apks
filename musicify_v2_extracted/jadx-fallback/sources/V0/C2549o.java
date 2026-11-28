package V0;

/* JADX INFO: renamed from: V0.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2549o {
    public static final int[] a(java.util.List r5) {
            int r0 = r5.size()
            int[] r1 = new int[r0]
            r2 = 0
        L7:
            if (r2 >= r0) goto L1a
            java.lang.Object r3 = r5.get(r2)
            V0.y r3 = (V0.C2558y) r3
            long r3 = r3.f23313a
            int r3 = F3.m.L(r3)
            r1[r2] = r3
            int r2 = r2 + 1
            goto L7
        L1a:
            return r1
    }

    public static final float[] b(java.util.ArrayList r0, java.util.List r1) {
            if (r0 == 0) goto L7
            float[] r0 = p042bi.v.K0(r0)
            return r0
        L7:
            r0 = 0
            return r0
    }

    public static final void c(java.util.ArrayList r0, java.util.List r1) {
            if (r0 != 0) goto L12
            int r0 = r1.size()
            r1 = 2
            if (r0 < r1) goto La
            goto L1c
        La:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "colors must have length of at least 2 if colorStops is omitted."
            r0.<init>(r1)
            throw r0
        L12:
            int r1 = r1.size()
            int r0 = r0.size()
            if (r1 != r0) goto L1d
        L1c:
            return
        L1d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "colors and colorStops arguments must have equal length."
            r0.<init>(r1)
            throw r0
    }
}
