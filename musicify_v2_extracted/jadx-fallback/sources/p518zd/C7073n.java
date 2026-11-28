package p518zd;

/* JADX INFO: renamed from: zd.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7073n extends p518zd.AbstractC7061b<java.util.EnumSet<? extends java.lang.Enum<?>>> {
    @Override // p303od.l
    public final boolean d(java.lang.Object r1, p303od.w r2) {
            r0 = this;
            java.util.EnumSet r1 = (java.util.EnumSet) r1
            boolean r0 = r1.isEmpty()
            return r0
    }

    @Override // p303od.l
    public final void f(java.lang.Object r4, com.fasterxml.jackson.core.f r5, p303od.w r6) throws java.io.IOException {
            r3 = this;
            java.util.EnumSet r4 = (java.util.EnumSet) r4
            int r0 = r4.size()
            r1 = 1
            if (r0 != r1) goto L1f
            java.lang.Boolean r0 = r3.f87396f
            if (r0 != 0) goto L17
            od.v r1 = p303od.v.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED
            od.u r2 = r6.f67407a
            boolean r1 = r2.j(r1)
            if (r1 != 0) goto L1b
        L17:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            if (r0 != r1) goto L1f
        L1b:
            r3.s(r4, r5, r6)
            return
        L1f:
            r5.e0()
            r3.s(r4, r5, r6)
            r5.l()
            return
    }

    @Override // p478xd.g
    public final p478xd.g o(p440vd.d r1) {
            r0 = this;
            return r0
    }

    @Override // p518zd.AbstractC7061b
    public final /* bridge */ /* synthetic */ void q(java.util.EnumSet<? extends java.lang.Enum<?>> r1, com.fasterxml.jackson.core.f r2, p303od.w r3) throws java.io.IOException {
            r0 = this;
            java.util.EnumSet r1 = (java.util.EnumSet) r1
            r0.s(r1, r2, r3)
            return
    }

    @Override // p518zd.AbstractC7061b
    public final p518zd.AbstractC7061b<java.util.EnumSet<? extends java.lang.Enum<?>>> r(p303od.c r7, p440vd.d r8, p303od.l r9, java.lang.Boolean r10) {
            r6 = this;
            zd.n r0 = new zd.n
            r1 = r6
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    public final void s(java.util.EnumSet<? extends java.lang.Enum<?>> r4, com.fasterxml.jackson.core.f r5, p303od.w r6) throws java.io.IOException {
            r3 = this;
            java.util.Iterator r4 = r4.iterator()
            od.l<java.lang.Object> r0 = r3.f87398h
        L6:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L22
            java.lang.Object r1 = r4.next()
            java.lang.Enum r1 = (java.lang.Enum) r1
            if (r0 != 0) goto L1e
            java.lang.Class r0 = r1.getDeclaringClass()
            od.c r2 = r3.f87394d
            od.l r0 = r6.m(r0, r2)
        L1e:
            r0.f(r1, r5, r6)
            goto L6
        L22:
            return
    }
}
