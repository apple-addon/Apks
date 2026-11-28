package p274n4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends p274n4.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f65685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f65686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f65687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f65688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f65689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p274n4.h[] f65690g;

    public c(java.lang.String r2, int r3, int r4, long r5, long r7, p274n4.h[] r9) {
            r1 = this;
            java.lang.String r0 = "CHAP"
            r1.<init>(r0)
            r1.f65685b = r2
            r1.f65686c = r3
            r1.f65687d = r4
            r1.f65688e = r5
            r1.f65689f = r7
            r1.f65690g = r9
            return
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L43
            java.lang.Class r2 = r7.getClass()
            java.lang.Class<n4.c> r3 = p274n4.c.class
            if (r3 == r2) goto L10
            goto L43
        L10:
            n4.c r7 = (p274n4.c) r7
            int r2 = r6.f65686c
            int r3 = r7.f65686c
            if (r2 != r3) goto L43
            int r2 = r6.f65687d
            int r3 = r7.f65687d
            if (r2 != r3) goto L43
            long r2 = r6.f65688e
            long r4 = r7.f65688e
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L43
            long r2 = r6.f65689f
            long r4 = r7.f65689f
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L43
            java.lang.String r2 = r6.f65685b
            java.lang.String r3 = r7.f65685b
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L43
            n4.h[] r6 = r6.f65690g
            n4.h[] r7 = r7.f65690g
            boolean r6 = java.util.Arrays.equals(r6, r7)
            if (r6 == 0) goto L43
            return r0
        L43:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            r0 = 527(0x20f, float:7.38E-43)
            int r1 = r3.f65686c
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r3.f65687d
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.f65688e
            int r1 = (int) r1
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.f65689f
            int r1 = (int) r1
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r3 = r3.f65685b
            if (r3 == 0) goto L21
            int r3 = r3.hashCode()
            goto L22
        L21:
            r3 = 0
        L22:
            int r0 = r0 + r3
            return r0
    }
}
