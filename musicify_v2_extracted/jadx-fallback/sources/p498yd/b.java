package p498yd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends p518zd.AbstractC7063d {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final p518zd.AbstractC7063d f85207x;

    public b(p478xd.d r3) {
            r2 = this;
            java.lang.Object r0 = r3.f87404g
            r1 = 0
            r2.<init>(r3, r1, r0)
            r2.f85207x = r3
            return
    }

    public b(p498yd.b r1, java.util.Set r2) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.f85207x = r1
            return
    }

    public b(p498yd.b r1, p498yd.j r2, java.lang.Object r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            r0.f85207x = r1
            return
    }

    @Override // p303od.l
    public final void f(java.lang.Object r3, com.fasterxml.jackson.core.f r4, p303od.w r5) throws java.io.IOException {
            r2 = this;
            od.v r0 = p303od.v.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED
            od.u r1 = r5.f67407a
            boolean r0 = r1.j(r0)
            if (r0 == 0) goto L14
            xd.c[] r0 = r2.f87401d
            int r0 = r0.length
            r1 = 1
            if (r0 != r1) goto L14
            r2.y(r3, r4, r5)
            return
        L14:
            r4.e0()
            r4.h(r3)
            r2.y(r3, r4, r5)
            r4.l()
            return
    }

    @Override // p518zd.AbstractC7063d, p303od.l
    public final void g(java.lang.Object r2, com.fasterxml.jackson.core.f r3, p303od.w r4, p440vd.d r5) throws java.io.IOException {
            r1 = this;
            yd.j r0 = r1.f87406j
            if (r0 == 0) goto L8
            r1.o(r2, r3, r4, r5)
            return
        L8:
            r3.h(r2)
            com.fasterxml.jackson.core.k r0 = com.fasterxml.jackson.core.k.START_ARRAY
            md.a r0 = r1.q(r5, r2, r0)
            r5.e(r3, r0)
            r1.y(r2, r3, r4)
            r5.f(r3, r0)
            return
    }

    @Override // p303od.l
    public final p303od.l<java.lang.Object> h(Bd.n r1) {
            r0 = this;
            zd.d r0 = r0.f85207x
            od.l r0 = r0.h(r1)
            return r0
    }

    @Override // p518zd.AbstractC7063d
    public final p518zd.AbstractC7063d r() {
            r0 = this;
            return r0
    }

    public final java.lang.String toString() {
            r1 = this;
            java.lang.Class<T> r1 = r1.f87388a
            java.lang.String r1 = r1.getName()
            java.lang.String r0 = "BeanAsArraySerializer for "
            java.lang.String r1 = r0.concat(r1)
            return r1
    }

    @Override // p518zd.AbstractC7063d
    public final p518zd.AbstractC7063d v(java.lang.Object r3) {
            r2 = this;
            yd.b r0 = new yd.b
            yd.j r1 = r2.f87406j
            r0.<init>(r2, r1, r3)
            return r0
    }

    @Override // p518zd.AbstractC7063d
    public final p518zd.AbstractC7063d w(java.util.Set r2) {
            r1 = this;
            yd.b r0 = new yd.b
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p518zd.AbstractC7063d
    public final p518zd.AbstractC7063d x(p498yd.j r1) {
            r0 = this;
            zd.d r0 = r0.f85207x
            zd.d r0 = r0.x(r1)
            return r0
    }

    public final void y(java.lang.Object r5, com.fasterxml.jackson.core.f r6, p303od.w r7) throws java.io.IOException {
            r4 = this;
            java.lang.String r0 = "[anySetter]"
            xd.c[] r1 = r4.f87402e
            if (r1 == 0) goto L9
            r7.getClass()
        L9:
            xd.c[] r4 = r4.f87401d
            r1 = 0
            int r2 = r4.length     // Catch: java.lang.StackOverflowError -> L17 java.lang.Exception -> L19
        Ld:
            if (r1 >= r2) goto L21
            r3 = r4[r1]     // Catch: java.lang.StackOverflowError -> L17 java.lang.Exception -> L19
            if (r3 != 0) goto L1b
            r6.p()     // Catch: java.lang.StackOverflowError -> L17 java.lang.Exception -> L19
            goto L1e
        L17:
            r7 = move-exception
            goto L22
        L19:
            r6 = move-exception
            goto L3c
        L1b:
            r3.i(r5, r6, r7)     // Catch: java.lang.StackOverflowError -> L17 java.lang.Exception -> L19
        L1e:
            int r1 = r1 + 1
            goto Ld
        L21:
            return
        L22:
            od.i r2 = new od.i
            java.lang.String r3 = "Infinite recursion (StackOverflowError)"
            r2.<init>(r6, r3, r7)
            int r6 = r4.length
            if (r1 != r6) goto L2d
            goto L33
        L2d:
            r4 = r4[r1]
            jd.e r4 = r4.f83792c
            java.lang.String r0 = r4.f61106a
        L33:
            od.i$a r4 = new od.i$a
            r4.<init>(r5, r0)
            r2.d(r4)
            throw r2
        L3c:
            int r2 = r4.length
            if (r1 != r2) goto L40
            goto L46
        L40:
            r4 = r4[r1]
            jd.e r4 = r4.f83792c
            java.lang.String r0 = r4.f61106a
        L46:
            p518zd.U.n(r7, r6, r5, r0)
            r4 = 0
            throw r4
    }
}
