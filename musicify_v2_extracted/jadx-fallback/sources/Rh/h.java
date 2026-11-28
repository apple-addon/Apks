package Rh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public T[] f18306d;

    public final void a(Ah.b r9) {
            r8 = this;
            T[] r0 = r8.f18306d
            int r1 = r8.f18303a
            int r2 = r9.hashCode()
            r3 = -1640531527(0xffffffff9e3779b9, float:-9.713111E-21)
            int r2 = r2 * r3
            int r4 = r2 >>> 16
            r2 = r2 ^ r4
            r2 = r2 & r1
            r4 = r0[r2]
            if (r4 == 0) goto L2a
            boolean r4 = r4.equals(r9)
            if (r4 == 0) goto L1b
            goto L6f
        L1b:
            int r2 = r2 + 1
            r2 = r2 & r1
            r4 = r0[r2]
            if (r4 != 0) goto L23
            goto L2a
        L23:
            boolean r4 = r4.equals(r9)
            if (r4 == 0) goto L1b
            goto L6f
        L2a:
            r0[r2] = r9
            int r9 = r8.f18304b
            int r9 = r9 + 1
            r8.f18304b = r9
            int r0 = r8.f18305c
            if (r9 < r0) goto L6f
            T[] r0 = r8.f18306d
            int r1 = r0.length
            int r2 = r1 << 1
            int r4 = r2 + (-1)
            java.lang.Object[] r5 = new java.lang.Object[r2]
        L3f:
            int r6 = r9 + (-1)
            if (r9 == 0) goto L64
        L43:
            int r1 = r1 + (-1)
            r9 = r0[r1]
            if (r9 != 0) goto L4a
            goto L43
        L4a:
            int r9 = r9.hashCode()
            int r9 = r9 * r3
            int r7 = r9 >>> 16
            r9 = r9 ^ r7
            r9 = r9 & r4
            r7 = r5[r9]
            if (r7 == 0) goto L5e
        L57:
            int r9 = r9 + 1
            r9 = r9 & r4
            r7 = r5[r9]
            if (r7 != 0) goto L57
        L5e:
            r7 = r0[r1]
            r5[r9] = r7
            r9 = r6
            goto L3f
        L64:
            r8.f18303a = r4
            float r9 = (float) r2
            r0 = 1061158912(0x3f400000, float:0.75)
            float r9 = r9 * r0
            int r9 = (int) r9
            r8.f18305c = r9
            r8.f18306d = r5
        L6f:
            return
    }

    public final void b(java.lang.Object[] r4, int r5, int r6) {
            r3 = this;
            int r0 = r3.f18304b
            int r0 = r0 + (-1)
            r3.f18304b = r0
        L6:
            int r3 = r5 + 1
        L8:
            r3 = r3 & r6
            r0 = r4[r3]
            if (r0 != 0) goto L11
            r3 = 0
            r4[r5] = r3
            return
        L11:
            int r1 = r0.hashCode()
            r2 = -1640531527(0xffffffff9e3779b9, float:-9.713111E-21)
            int r1 = r1 * r2
            int r2 = r1 >>> 16
            r1 = r1 ^ r2
            r1 = r1 & r6
            if (r5 > r3) goto L24
            if (r5 >= r1) goto L28
            if (r1 <= r3) goto L2c
            goto L28
        L24:
            if (r5 < r1) goto L2c
            if (r1 <= r3) goto L2c
        L28:
            r4[r5] = r0
            r5 = r3
            goto L6
        L2c:
            int r3 = r3 + 1
            goto L8
    }
}
