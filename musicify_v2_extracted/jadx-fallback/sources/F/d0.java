package F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.Object f3610a = null;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            F.d0.f3610a = r0
            return
    }

    public static final void a(F.c0 r8) {
            int r0 = r8.f3598d
            int[] r1 = r8.f3596b
            java.lang.Object[] r2 = r8.f3597c
            r3 = 0
            r4 = r3
            r5 = r4
        L9:
            if (r4 >= r0) goto L21
            r6 = r2[r4]
            java.lang.Object r7 = F.d0.f3610a
            if (r6 == r7) goto L1e
            if (r4 == r5) goto L1c
            r7 = r1[r4]
            r1[r5] = r7
            r2[r5] = r6
            r6 = 0
            r2[r4] = r6
        L1c:
            int r5 = r5 + 1
        L1e:
            int r4 = r4 + 1
            goto L9
        L21:
            r8.f3595a = r3
            r8.f3598d = r5
            return
    }
}
