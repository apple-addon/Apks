package p070d2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i {
    public static p070d2.o a(p048c2.e r7, int r8, java.util.ArrayList<p070d2.o> r9, p070d2.o r10) {
            if (r8 != 0) goto L5
            int r0 = r7.f36465t0
            goto L7
        L5:
            int r0 = r7.f36467u0
        L7:
            r1 = 0
            r2 = -1
            if (r0 == r2) goto L2f
            if (r10 == 0) goto L11
            int r3 = r10.f56555b
            if (r0 == r3) goto L2f
        L11:
            r3 = r1
        L12:
            int r4 = r9.size()
            if (r3 >= r4) goto L32
            java.lang.Object r4 = r9.get(r3)
            d2.o r4 = (p070d2.o) r4
            int r5 = r4.f56555b
            if (r5 != r0) goto L2c
            if (r10 == 0) goto L2a
            r10.c(r8, r4)
            r9.remove(r10)
        L2a:
            r10 = r4
            goto L32
        L2c:
            int r3 = r3 + 1
            goto L12
        L2f:
            if (r0 == r2) goto L32
            return r10
        L32:
            r0 = 1
            if (r10 != 0) goto L8f
            boolean r3 = r7 instanceof p048c2.j
            if (r3 == 0) goto L6f
            r3 = r7
            c2.j r3 = (p048c2.j) r3
            r4 = r1
        L3d:
            int r5 = r3.f36544w0
            if (r4 >= r5) goto L56
            c2.e[] r5 = r3.f36543v0
            r5 = r5[r4]
            if (r8 != 0) goto L4c
            int r6 = r5.f36465t0
            if (r6 == r2) goto L4c
            goto L57
        L4c:
            if (r8 != r0) goto L53
            int r6 = r5.f36467u0
            if (r6 == r2) goto L53
            goto L57
        L53:
            int r4 = r4 + 1
            goto L3d
        L56:
            r6 = r2
        L57:
            if (r6 == r2) goto L6f
            r3 = r1
        L5a:
            int r4 = r9.size()
            if (r3 >= r4) goto L6f
            java.lang.Object r4 = r9.get(r3)
            d2.o r4 = (p070d2.o) r4
            int r5 = r4.f56555b
            if (r5 != r6) goto L6c
            r10 = r4
            goto L6f
        L6c:
            int r3 = r3 + 1
            goto L5a
        L6f:
            if (r10 != 0) goto L8c
            d2.o r10 = new d2.o
            r10.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r10.f56554a = r3
            r3 = 0
            r10.f56557d = r3
            r10.f56558e = r2
            int r2 = p070d2.o.f56553f
            int r3 = r2 + 1
            p070d2.o.f56553f = r3
            r10.f56555b = r2
            r10.f56556c = r8
        L8c:
            r9.add(r10)
        L8f:
            java.util.ArrayList<c2.e> r2 = r10.f56554a
            boolean r3 = r2.contains(r7)
            if (r3 == 0) goto L98
            return r10
        L98:
            r2.add(r7)
            boolean r2 = r7 instanceof p048c2.h
            if (r2 == 0) goto Lac
            r2 = r7
            c2.h r2 = (p048c2.h) r2
            c2.d r3 = r2.f36540y0
            int r2 = r2.f36541z0
            if (r2 != 0) goto La9
            r1 = r0
        La9:
            r3.c(r1, r10, r9)
        Lac:
            int r0 = r10.f56555b
            if (r8 != 0) goto Lbd
            r7.f36465t0 = r0
            c2.d r0 = r7.f36411K
            r0.c(r8, r10, r9)
            c2.d r0 = r7.f36413M
            r0.c(r8, r10, r9)
            goto Lce
        Lbd:
            r7.f36467u0 = r0
            c2.d r0 = r7.f36412L
            r0.c(r8, r10, r9)
            c2.d r0 = r7.f36415O
            r0.c(r8, r10, r9)
            c2.d r0 = r7.f36414N
            r0.c(r8, r10, r9)
        Lce:
            c2.d r7 = r7.f36418R
            r7.c(r8, r10, r9)
            return r10
    }

    public static boolean b(c2.e.b r5, c2.e.b r6, c2.e.b r7, c2.e.b r8) {
            c2.e$b r0 = c2.e.b.FIXED
            r1 = 1
            r2 = 0
            if (r7 == r0) goto L13
            c2.e$b r3 = c2.e.b.WRAP_CONTENT
            if (r7 == r3) goto L13
            c2.e$b r4 = c2.e.b.MATCH_PARENT
            if (r7 != r4) goto L11
            if (r5 == r3) goto L11
            goto L13
        L11:
            r5 = r2
            goto L14
        L13:
            r5 = r1
        L14:
            if (r8 == r0) goto L23
            c2.e$b r7 = c2.e.b.WRAP_CONTENT
            if (r8 == r7) goto L23
            c2.e$b r0 = c2.e.b.MATCH_PARENT
            if (r8 != r0) goto L21
            if (r6 == r7) goto L21
            goto L23
        L21:
            r6 = r2
            goto L24
        L23:
            r6 = r1
        L24:
            if (r5 != 0) goto L2a
            if (r6 == 0) goto L29
            goto L2a
        L29:
            return r2
        L2a:
            return r1
    }
}
