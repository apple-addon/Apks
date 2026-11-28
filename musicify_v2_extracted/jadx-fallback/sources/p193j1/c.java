package p193j1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f59985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f59986b;

    public final void a(long r5) {
            r4 = this;
            boolean r0 = r4.b(r5)
            if (r0 != 0) goto L2b
            int r0 = r4.f59985a
            long[] r1 = r4.f59986b
            int r2 = r1.length
            if (r0 < r2) goto L21
            int r2 = r0 + 1
            int r3 = r1.length
            int r3 = r3 * 2
            int r2 = java.lang.Math.max(r2, r3)
            long[] r1 = java.util.Arrays.copyOf(r1, r2)
            java.lang.String r2 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r4.f59986b = r1
        L21:
            r1[r0] = r5
            int r5 = r4.f59985a
            if (r0 < r5) goto L2b
            int r0 = r0 + 1
            r4.f59985a = r0
        L2b:
            return
    }

    public final boolean b(long r6) {
            r5 = this;
            int r0 = r5.f59985a
            r1 = 0
            r2 = r1
        L4:
            if (r2 >= r0) goto L13
            long[] r3 = r5.f59986b
            r3 = r3[r2]
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r3 != 0) goto L10
            r5 = 1
            return r5
        L10:
            int r2 = r2 + 1
            goto L4
        L13:
            return r1
    }

    public final void c(long r5) {
            r4 = this;
            int r0 = r4.f59985a
            r1 = 0
        L3:
            if (r1 >= r0) goto L27
            long[] r2 = r4.f59986b
            r2 = r2[r1]
            int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r2 != 0) goto L24
            int r5 = r4.f59985a
            int r5 = r5 + (-1)
        L11:
            if (r1 >= r5) goto L1d
            long[] r6 = r4.f59986b
            int r0 = r1 + 1
            r2 = r6[r0]
            r6[r1] = r2
            r1 = r0
            goto L11
        L1d:
            int r5 = r4.f59985a
            int r5 = r5 + (-1)
            r4.f59985a = r5
            return
        L24:
            int r1 = r1 + 1
            goto L3
        L27:
            return
    }
}
