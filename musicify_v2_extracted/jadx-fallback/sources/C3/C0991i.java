package C3;

/* JADX INFO: renamed from: C3.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0991i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f1757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1760d;

    public C0991i() {
            r1 = this;
            r1.<init>()
            r0 = 7
            r1.f1760d = r0
            r0 = 8
            int[] r0 = new int[r0]
            r1.f1757a = r0
            return
    }

    public final void a(int r7) {
            r6 = this;
            int[] r0 = r6.f1757a
            int r1 = r6.f1759c
            r0[r1] = r7
            int r1 = r1 + 1
            int r7 = r6.f1760d
            r7 = r7 & r1
            r6.f1759c = r7
            int r1 = r6.f1758b
            if (r7 != r1) goto L2d
            int r7 = r0.length
            int r2 = r7 - r1
            int r3 = r7 << 1
            int[] r4 = new int[r3]
            r5 = 0
            java.lang.System.arraycopy(r0, r1, r4, r5, r2)
            int[] r0 = r6.f1757a
            int r1 = r6.f1758b
            java.lang.System.arraycopy(r0, r5, r4, r2, r1)
            r6.f1757a = r4
            r6.f1758b = r5
            r6.f1759c = r7
            int r3 = r3 + (-1)
            r6.f1760d = r3
        L2d:
            return
    }
}
