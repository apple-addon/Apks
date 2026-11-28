package C3;

/* JADX INFO: renamed from: C3.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1006y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f1834b;

    public C1006y(int r1) {
            r0 = this;
            r0.<init>()
            long[] r1 = new long[r1]
            r0.f1834b = r1
            return
    }

    public final void a(long r4) {
            r3 = this;
            int r0 = r3.f1833a
            long[] r1 = r3.f1834b
            int r2 = r1.length
            if (r0 != r2) goto Lf
            int r0 = r0 * 2
            long[] r0 = java.util.Arrays.copyOf(r1, r0)
            r3.f1834b = r0
        Lf:
            long[] r0 = r3.f1834b
            int r1 = r3.f1833a
            int r2 = r1 + 1
            r3.f1833a = r2
            r0[r1] = r4
            return
    }

    public final void b(long[] r6) {
            r5 = this;
            int r0 = r5.f1833a
            int r1 = r6.length
            int r0 = r0 + r1
            long[] r1 = r5.f1834b
            int r2 = r1.length
            if (r0 <= r2) goto L16
            int r2 = r1.length
            int r2 = r2 * 2
            int r2 = java.lang.Math.max(r2, r0)
            long[] r1 = java.util.Arrays.copyOf(r1, r2)
            r5.f1834b = r1
        L16:
            long[] r1 = r5.f1834b
            int r2 = r5.f1833a
            int r3 = r6.length
            r4 = 0
            java.lang.System.arraycopy(r6, r4, r1, r2, r3)
            r5.f1833a = r0
            return
    }

    public final long c(int r4) {
            r3 = this;
            if (r4 < 0) goto Lb
            int r0 = r3.f1833a
            if (r4 >= r0) goto Lb
            long[] r3 = r3.f1834b
            r3 = r3[r4]
            return r3
        Lb:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "Invalid index "
            java.lang.String r2 = ", size is "
            java.lang.StringBuilder r4 = J3.C1334e.c(r4, r1, r2)
            int r3 = r3.f1833a
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r0.<init>(r3)
            throw r0
    }
}
