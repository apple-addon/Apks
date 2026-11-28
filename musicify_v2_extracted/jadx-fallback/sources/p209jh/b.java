package p209jh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[][] f61246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f61247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f61248c;

    public b(int r3, int r4) {
            r2 = this;
            r2.<init>()
            r0 = 2
            int[] r0 = new int[r0]
            r1 = 1
            r0[r1] = r3
            r1 = 0
            r0[r1] = r4
            java.lang.Class r1 = java.lang.Byte.TYPE
            java.lang.Object r0 = java.lang.reflect.Array.newInstance(r1, r0)
            byte[][] r0 = (byte[][]) r0
            r2.f61246a = r0
            r2.f61247b = r3
            r2.f61248c = r4
            return
    }

    public final byte a(int r1, int r2) {
            r0 = this;
            byte[][] r0 = r0.f61246a
            r0 = r0[r2]
            r0 = r0[r1]
            return r0
    }

    public final void b(int r1, int r2, int r3) {
            r0 = this;
            byte[][] r0 = r0.f61246a
            r0 = r0[r2]
            byte r2 = (byte) r3
            r0[r1] = r2
            return
    }

    public final java.lang.String toString() {
            r9 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r9.f61247b
            int r2 = r1 * 2
            int r3 = r9.f61248c
            int r2 = r2 * r3
            int r2 = r2 + 2
            r0.<init>(r2)
            r2 = 0
            r4 = r2
        L10:
            if (r4 >= r3) goto L3c
            byte[][] r5 = r9.f61246a
            r5 = r5[r4]
            r6 = r2
        L17:
            if (r6 >= r1) goto L34
            r7 = r5[r6]
            if (r7 == 0) goto L2c
            r8 = 1
            if (r7 == r8) goto L26
            java.lang.String r7 = "  "
            r0.append(r7)
            goto L31
        L26:
            java.lang.String r7 = " 1"
            r0.append(r7)
            goto L31
        L2c:
            java.lang.String r7 = " 0"
            r0.append(r7)
        L31:
            int r6 = r6 + 1
            goto L17
        L34:
            r5 = 10
            r0.append(r5)
            int r4 = r4 + 1
            goto L10
        L3c:
            java.lang.String r9 = r0.toString()
            return r9
    }
}
