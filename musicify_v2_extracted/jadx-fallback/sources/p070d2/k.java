package p070d2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends p070d2.p {
    @Override // p070d2.p, p070d2.d
    public final void a(p070d2.d r7) {
            r6 = this;
            c2.e r7 = r6.f56560b
            c2.a r7 = (p048c2.a) r7
            int r0 = r7.f36373x0
            d2.f r6 = r6.f56566h
            java.util.ArrayList r1 = r6.l
            java.util.Iterator r1 = r1.iterator()
            r2 = -1
            r3 = 0
            r4 = r2
        L11:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L28
            java.lang.Object r5 = r1.next()
            d2.f r5 = (p070d2.f) r5
            int r5 = r5.f56540g
            if (r4 == r2) goto L23
            if (r5 >= r4) goto L24
        L23:
            r4 = r5
        L24:
            if (r3 >= r5) goto L11
            r3 = r5
            goto L11
        L28:
            if (r0 == 0) goto L35
            r1 = 2
            if (r0 != r1) goto L2e
            goto L35
        L2e:
            int r7 = r7.f36375z0
            int r3 = r3 + r7
            r6.d(r3)
            return
        L35:
            int r7 = r7.f36375z0
            int r4 = r4 + r7
            r6.d(r4)
            return
    }

    @Override // p070d2.p
    public final void d() {
            r7 = this;
            c2.e r0 = r7.f56560b
            boolean r1 = r0 instanceof p048c2.a
            if (r1 == 0) goto Lfb
            d2.f r1 = r7.f56566h
            r2 = 1
            r1.f56535b = r2
            c2.a r0 = (p048c2.a) r0
            int r3 = r0.f36373x0
            boolean r4 = r0.f36374y0
            r5 = 8
            r6 = 0
            if (r3 == 0) goto Lc5
            if (r3 == r2) goto L8e
            r2 = 2
            if (r3 == r2) goto L57
            r2 = 3
            if (r3 == r2) goto L20
            goto Lfb
        L20:
            d2.f$a r2 = d2.f.a.BOTTOM
            r1.f56538e = r2
        L24:
            int r2 = r0.f36544w0
            if (r6 >= r2) goto L44
            c2.e[] r2 = r0.f36543v0
            r2 = r2[r6]
            if (r4 != 0) goto L33
            int r3 = r2.f36446j0
            if (r3 != r5) goto L33
            goto L41
        L33:
            d2.n r2 = r2.f36435e
            d2.f r2 = r2.f56567i
            java.util.ArrayList r3 = r2.f56544k
            r3.add(r1)
            java.util.ArrayList r3 = r1.l
            r3.add(r2)
        L41:
            int r6 = r6 + 1
            goto L24
        L44:
            c2.e r0 = r7.f56560b
            d2.n r0 = r0.f36435e
            d2.f r0 = r0.f56566h
            r7.m(r0)
            c2.e r0 = r7.f56560b
            d2.n r0 = r0.f36435e
            d2.f r0 = r0.f56567i
            r7.m(r0)
            return
        L57:
            d2.f$a r2 = d2.f.a.TOP
            r1.f56538e = r2
        L5b:
            int r2 = r0.f36544w0
            if (r6 >= r2) goto L7b
            c2.e[] r2 = r0.f36543v0
            r2 = r2[r6]
            if (r4 != 0) goto L6a
            int r3 = r2.f36446j0
            if (r3 != r5) goto L6a
            goto L78
        L6a:
            d2.n r2 = r2.f36435e
            d2.f r2 = r2.f56566h
            java.util.ArrayList r3 = r2.f56544k
            r3.add(r1)
            java.util.ArrayList r3 = r1.l
            r3.add(r2)
        L78:
            int r6 = r6 + 1
            goto L5b
        L7b:
            c2.e r0 = r7.f56560b
            d2.n r0 = r0.f36435e
            d2.f r0 = r0.f56566h
            r7.m(r0)
            c2.e r0 = r7.f56560b
            d2.n r0 = r0.f36435e
            d2.f r0 = r0.f56567i
            r7.m(r0)
            return
        L8e:
            d2.f$a r2 = d2.f.a.RIGHT
            r1.f56538e = r2
        L92:
            int r2 = r0.f36544w0
            if (r6 >= r2) goto Lb2
            c2.e[] r2 = r0.f36543v0
            r2 = r2[r6]
            if (r4 != 0) goto La1
            int r3 = r2.f36446j0
            if (r3 != r5) goto La1
            goto Laf
        La1:
            d2.l r2 = r2.f36433d
            d2.f r2 = r2.f56567i
            java.util.ArrayList r3 = r2.f56544k
            r3.add(r1)
            java.util.ArrayList r3 = r1.l
            r3.add(r2)
        Laf:
            int r6 = r6 + 1
            goto L92
        Lb2:
            c2.e r0 = r7.f56560b
            d2.l r0 = r0.f36433d
            d2.f r0 = r0.f56566h
            r7.m(r0)
            c2.e r0 = r7.f56560b
            d2.l r0 = r0.f36433d
            d2.f r0 = r0.f56567i
            r7.m(r0)
            return
        Lc5:
            d2.f$a r2 = d2.f.a.LEFT
            r1.f56538e = r2
        Lc9:
            int r2 = r0.f36544w0
            if (r6 >= r2) goto Le9
            c2.e[] r2 = r0.f36543v0
            r2 = r2[r6]
            if (r4 != 0) goto Ld8
            int r3 = r2.f36446j0
            if (r3 != r5) goto Ld8
            goto Le6
        Ld8:
            d2.l r2 = r2.f36433d
            d2.f r2 = r2.f56566h
            java.util.ArrayList r3 = r2.f56544k
            r3.add(r1)
            java.util.ArrayList r3 = r1.l
            r3.add(r2)
        Le6:
            int r6 = r6 + 1
            goto Lc9
        Le9:
            c2.e r0 = r7.f56560b
            d2.l r0 = r0.f36433d
            d2.f r0 = r0.f56566h
            r7.m(r0)
            c2.e r0 = r7.f56560b
            d2.l r0 = r0.f36433d
            d2.f r0 = r0.f56567i
            r7.m(r0)
        Lfb:
            return
    }

    @Override // p070d2.p
    public final void e() {
            r3 = this;
            c2.e r0 = r3.f56560b
            boolean r1 = r0 instanceof p048c2.a
            if (r1 == 0) goto L1c
            r1 = r0
            c2.a r1 = (p048c2.a) r1
            int r1 = r1.f36373x0
            d2.f r3 = r3.f56566h
            if (r1 == 0) goto L18
            r2 = 1
            if (r1 != r2) goto L13
            goto L18
        L13:
            int r3 = r3.f56540g
            r0.f36432c0 = r3
            return
        L18:
            int r3 = r3.f56540g
            r0.f36430b0 = r3
        L1c:
            return
    }

    @Override // p070d2.p
    public final void f() {
            r1 = this;
            r0 = 0
            r1.f56561c = r0
            d2.f r1 = r1.f56566h
            r1.c()
            return
    }

    @Override // p070d2.p
    public final boolean k() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final void m(p070d2.f r2) {
            r1 = this;
            d2.f r1 = r1.f56566h
            java.util.ArrayList r0 = r1.f56544k
            r0.add(r2)
            java.util.ArrayList r2 = r2.l
            r2.add(r1)
            return
    }
}
