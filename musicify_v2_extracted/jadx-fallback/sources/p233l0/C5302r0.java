package p233l0;

/* JADX INFO: renamed from: l0.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5302r0 {
    public static final void a(p213k0.a r4, int r5, int r6) {
            z1.W r0 = r4.f61733e
            int r1 = java.lang.Math.min(r5, r6)
            int r5 = java.lang.Math.max(r5, r6)
            java.lang.String r6 = ""
            r4.c(r1, r5, r6)
            if (r0 == 0) goto L2e
            r6 = 0
            long r2 = r0.f86329a
            long r5 = Re.M.b(r1, r5, r2, r6)
            boolean r0 = p507z1.W.d(r5)
            r1 = 0
            if (r0 == 0) goto L23
            r4.e(r1)
            return
        L23:
            int r0 = p507z1.W.g(r5)
            int r5 = p507z1.W.f(r5)
            r4.d(r1, r0, r5)
        L2e:
            return
    }

    public static final void b(p213k0.a r6, int r7, int r8, java.lang.CharSequence r9) {
            int r0 = java.lang.Math.min(r7, r8)
            int r7 = java.lang.Math.max(r7, r8)
            r8 = 0
            r1 = r0
        La:
            if (r1 >= r7) goto L23
            int r2 = r9.length()
            if (r8 >= r2) goto L23
            char r2 = r9.charAt(r8)
            l0.E0 r3 = r6.f61730b
            char r3 = r3.charAt(r1)
            if (r2 != r3) goto L23
            int r8 = r8 + 1
            int r1 = r1 + 1
            goto La
        L23:
            int r2 = r9.length()
        L27:
            if (r7 <= r1) goto L40
            if (r2 <= r8) goto L40
            int r3 = r2 + (-1)
            char r3 = r9.charAt(r3)
            l0.E0 r4 = r6.f61730b
            int r5 = r7 + (-1)
            char r4 = r4.charAt(r5)
            if (r3 != r4) goto L40
            int r2 = r2 + (-1)
            int r7 = r7 + (-1)
            goto L27
        L40:
            if (r1 != r7) goto L4c
            if (r8 == r2) goto L45
            goto L4c
        L45:
            r7 = 0
            r6.e(r7)
            r6.f61735g = r7
            goto L53
        L4c:
            java.lang.CharSequence r8 = r9.subSequence(r8, r2)
            r6.c(r1, r7, r8)
        L53:
            int r7 = r9.length()
            int r7 = r7 + r0
            long r7 = Nj.C1727u0.d(r7, r7)
            r6.f(r7)
            return
    }
}
