package p503yi;

/* JADX INFO: renamed from: yi.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6940m implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p503yi.AbstractC6943p f85767a;

    public C6940m(p503yi.AbstractC6943p r1) {
            r0 = this;
            r0.<init>()
            r0.f85767a = r1
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r9 = this;
            r0 = 1
            yi.p r9 = r9.f85767a
            java.util.List r1 = r9.getParameters()
            int r2 = r1.size()
            boolean r3 = r9.isSuspend()
            int r3 = r3 + r2
            java.lang.Object r2 = r9.f85780f
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            r4 = 0
            if (r2 == 0) goto L43
            r2 = r1
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
            r5 = r4
        L27:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L77
            java.lang.Object r6 = r2.next()
            vi.k r6 = (p445vi.k) r6
            vi.k$a r7 = r6.getKind()
            vi.k$a r8 = vi.k.a.VALUE
            if (r7 != r8) goto L40
            int r6 = r9.s(r6)
            goto L41
        L40:
            r6 = r4
        L41:
            int r5 = r5 + r6
            goto L27
        L43:
            r9 = r1
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            boolean r2 = r9 instanceof java.util.Collection
            if (r2 == 0) goto L55
            r2 = r9
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L55
            r5 = r4
            goto L77
        L55:
            java.util.Iterator r9 = r9.iterator()
            r5 = r4
        L5a:
            boolean r2 = r9.hasNext()
            if (r2 == 0) goto L77
            java.lang.Object r2 = r9.next()
            vi.k r2 = (p445vi.k) r2
            vi.k$a r2 = r2.getKind()
            vi.k$a r6 = vi.k.a.VALUE
            if (r2 != r6) goto L5a
            int r5 = r5 + r0
            if (r5 < 0) goto L72
            goto L5a
        L72:
            p042bi.o.y()
            r9 = 0
            throw r9
        L77:
            int r5 = r5 + 31
            int r5 = r5 / 32
            int r9 = r3 + r5
            int r9 = r9 + r0
            java.lang.Object[] r9 = new java.lang.Object[r9]
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L86:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lde
            java.lang.Object r2 = r1.next()
            vi.k r2 = (p445vi.k) r2
            boolean r6 = r2.l()
            if (r6 == 0) goto Lc9
            yi.e0 r6 = r2.getType()
            dj.c r7 = p503yi.p0.f85781a
            uj.z r6 = r6.f85726a
            if (r6 == 0) goto La9
            boolean r6 = p151gj.j.c(r6)
            if (r6 != r0) goto La9
            goto Lc9
        La9:
            int r6 = r2.getIndex()
            yi.e0 r2 = r2.getType()
            java.lang.reflect.Type r7 = r2.b()
            if (r7 != 0) goto Lc2
            java.lang.reflect.Type r7 = r2.b()
            if (r7 == 0) goto Lbe
            goto Lc2
        Lbe:
            java.lang.reflect.Type r7 = p445vi.w.b(r2, r4)
        Lc2:
            java.lang.Object r2 = p503yi.p0.e(r7)
            r9[r6] = r2
            goto L86
        Lc9:
            boolean r6 = r2.d()
            if (r6 == 0) goto L86
            int r6 = r2.getIndex()
            yi.e0 r2 = r2.getType()
            java.lang.Object r2 = p503yi.AbstractC6943p.m(r2)
            r9[r6] = r2
            goto L86
        Lde:
            r1 = r4
        Ldf:
            if (r1 >= r5) goto Leb
            int r2 = r3 + r1
            java.lang.Integer r6 = java.lang.Integer.valueOf(r4)
            r9[r2] = r6
            int r1 = r1 + r0
            goto Ldf
        Leb:
            return r9
    }
}
