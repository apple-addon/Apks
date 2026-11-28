package Z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f28006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28009d;

    public O(byte[] r1) {
            r0 = this;
            r0.<init>()
            r0.f28006a = r1
            int r1 = r1.length
            r0.f28007b = r1
            return
    }

    public final boolean a() {
            r2 = this;
            byte[] r0 = r2.f28006a
            int r1 = r2.f28008c
            r0 = r0[r1]
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r1 = r2.f28009d
            int r0 = r0 >> r1
            r1 = 1
            r0 = r0 & r1
            if (r0 != r1) goto L11
            r0 = r1
            goto L12
        L11:
            r0 = 0
        L12:
            r2.c(r1)
            return r0
    }

    public final int b(int r7) {
            r6 = this;
            int r0 = r6.f28008c
            int r1 = r6.f28009d
            int r1 = 8 - r1
            int r1 = java.lang.Math.min(r7, r1)
            int r2 = r0 + 1
            byte[] r3 = r6.f28006a
            r0 = r3[r0]
            r4 = 255(0xff, float:3.57E-43)
            r0 = r0 & r4
            int r5 = r6.f28009d
            int r0 = r0 >> r5
            int r5 = 8 - r1
            int r5 = r4 >> r5
            r0 = r0 & r5
        L1b:
            if (r1 >= r7) goto L28
            int r5 = r2 + 1
            r2 = r3[r2]
            r2 = r2 & r4
            int r2 = r2 << r1
            r0 = r0 | r2
            int r1 = r1 + 8
            r2 = r5
            goto L1b
        L28:
            int r1 = 32 - r7
            r2 = -1
            int r1 = r2 >>> r1
            r0 = r0 & r1
            r6.c(r7)
            return r0
    }

    public final void c(int r4) {
            r3 = this;
            int r0 = r4 / 8
            int r1 = r3.f28008c
            int r1 = r1 + r0
            r3.f28008c = r1
            int r2 = r3.f28009d
            int r0 = r0 * 8
            int r4 = r4 - r0
            int r4 = r4 + r2
            r3.f28009d = r4
            r0 = 7
            r2 = 1
            if (r4 <= r0) goto L1a
            int r1 = r1 + r2
            r3.f28008c = r1
            int r4 = r4 + (-8)
            r3.f28009d = r4
        L1a:
            int r4 = r3.f28008c
            if (r4 < 0) goto L29
            int r0 = r3.f28007b
            if (r4 < r0) goto L2a
            if (r4 != r0) goto L29
            int r3 = r3.f28009d
            if (r3 != 0) goto L29
            goto L2a
        L29:
            r2 = 0
        L2a:
            F3.m.y(r2)
            return
    }
}
