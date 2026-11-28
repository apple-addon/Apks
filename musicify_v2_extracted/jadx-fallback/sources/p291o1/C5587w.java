package p291o1;

/* JADX INFO: renamed from: o1.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5587w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f66813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f66814b;

    public C5587w(int r1) {
            r0 = this;
            r0.<init>()
            int[] r1 = new int[r1]
            r0.f66813a = r1
            return
    }

    public final void a(int r5, int r6, int r7) {
            r4 = this;
            int r0 = r4.f66814b
            int[] r1 = r4.f66813a
            int r2 = r0 + 3
            int r3 = r1.length
            if (r2 < r3) goto L17
            int r3 = r1.length
            int r3 = r3 * 2
            int[] r1 = java.util.Arrays.copyOf(r1, r3)
            java.lang.String r3 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            r4.f66813a = r1
        L17:
            int r5 = r5 + r7
            r1[r0] = r5
            int r5 = r0 + 1
            int r6 = r6 + r7
            r1[r5] = r6
            int r0 = r0 + 2
            r1[r0] = r7
            r4.f66814b = r2
            return
    }

    public final void b(int r5, int r6, int r7, int r8) {
            r4 = this;
            int r0 = r4.f66814b
            int[] r1 = r4.f66813a
            int r2 = r0 + 4
            int r3 = r1.length
            if (r2 < r3) goto L17
            int r3 = r1.length
            int r3 = r3 * 2
            int[] r1 = java.util.Arrays.copyOf(r1, r3)
            java.lang.String r3 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            r4.f66813a = r1
        L17:
            r1[r0] = r5
            int r5 = r0 + 1
            r1[r5] = r6
            int r5 = r0 + 2
            r1[r5] = r7
            int r0 = r0 + 3
            r1[r0] = r8
            r4.f66814b = r2
            return
    }

    public final void c(int r6, int r7) {
            r5 = this;
            if (r6 >= r7) goto L30
            int r0 = r6 + (-3)
            r1 = r6
        L5:
            if (r1 >= r7) goto L23
            int[] r2 = r5.f66813a
            r3 = r2[r1]
            r4 = r2[r7]
            if (r3 < r4) goto L1b
            if (r3 != r4) goto L20
            int r3 = r1 + 1
            r3 = r2[r3]
            int r4 = r7 + 1
            r2 = r2[r4]
            if (r3 > r2) goto L20
        L1b:
            int r0 = r0 + 3
            r5.d(r0, r1)
        L20:
            int r1 = r1 + 3
            goto L5
        L23:
            int r1 = r0 + 3
            r5.d(r1, r7)
            r5.c(r6, r0)
            int r0 = r0 + 6
            r5.c(r0, r7)
        L30:
            return
    }

    public final void d(int r5, int r6) {
            r4 = this;
            int[] r4 = r4.f66813a
            r0 = r4[r5]
            r1 = r4[r6]
            r4[r5] = r1
            r4[r6] = r0
            int r0 = r5 + 1
            int r1 = r6 + 1
            r2 = r4[r0]
            r3 = r4[r1]
            r4[r0] = r3
            r4[r1] = r2
            int r5 = r5 + 2
            int r6 = r6 + 2
            r0 = r4[r5]
            r1 = r4[r6]
            r4[r5] = r1
            r4[r6] = r0
            return
    }
}
