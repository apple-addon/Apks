package F;

/* JADX INFO: renamed from: F.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1095c<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public E[] f3591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3594d;

    public final void a(p116f5.e r7) {
            r6 = this;
            E[] r0 = r6.f3591a
            int r1 = r6.f3593c
            r0[r1] = r7
            int r1 = r1 + 1
            int r7 = r6.f3594d
            r7 = r7 & r1
            r6.f3593c = r7
            int r1 = r6.f3592b
            if (r7 != r1) goto L38
            int r7 = r0.length
            int r2 = r7 - r1
            int r3 = r7 << 1
            if (r3 < 0) goto L30
            java.lang.Object[] r4 = new java.lang.Object[r3]
            r5 = 0
            p242la.C5335f0.g(r5, r1, r7, r0, r4)
            E[] r0 = r6.f3591a
            int r1 = r6.f3592b
            p242la.C5335f0.g(r2, r5, r1, r0, r4)
            r6.f3591a = r4
            r6.f3592b = r5
            r6.f3593c = r7
            int r3 = r3 + (-1)
            r6.f3594d = r3
            return
        L30:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            java.lang.String r7 = "Max array capacity exceeded"
            r6.<init>(r7)
            throw r6
        L38:
            return
    }
}
