package p518zd;

import java.util.Collection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class K<T extends java.util.Collection<?>> extends p518zd.U<T> implements p478xd.h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Boolean f87378c;

    public K(java.lang.Class<?> r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0, r2)
            r2 = 0
            r1.f87378c = r2
            return
    }

    public K(p518zd.K<?> r1, java.lang.Boolean r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f87378c = r2
            return
    }

    @Override // p478xd.h
    public final p303od.l<?> a(p303od.w r6, p303od.c r7) throws p303od.i {
            r5 = this;
            r0 = 0
            if (r7 == 0) goto L1a
            od.u r1 = r6.f67407a
            od.a r1 = r1.c()
            ud.g r2 = r7.a()
            if (r2 == 0) goto L1a
            java.lang.Object r1 = r1.c(r2)
            if (r1 == 0) goto L1a
            od.l r1 = r6.x(r2, r1)
            goto L1b
        L1a:
            r1 = r0
        L1b:
            java.lang.Class<T> r2 = r5.f87388a
            hd.i$d r2 = p518zd.U.k(r6, r7, r2)
            if (r2 == 0) goto L2a
            hd.i$a r3 = p164hd.InterfaceC5015i.a.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED
            java.lang.Boolean r2 = r2.b(r3)
            goto L2b
        L2a:
            r2 = r0
        L2b:
            od.l r1 = p518zd.U.j(r6, r7, r1)
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            if (r1 != 0) goto L37
            od.l r1 = r6.m(r3, r7)
        L37:
            boolean r4 = Bd.g.m(r1)
            if (r4 == 0) goto L47
            java.lang.Boolean r6 = r5.f87378c
            if (r2 != r6) goto L42
            return r5
        L42:
            od.l r5 = r5.o(r7, r2)
            return r5
        L47:
            zd.j r5 = new zd.j
            Ad.n r6 = r6.o()
            Ad.m r7 = Ad.n.f464d
            od.g r6 = r6.b(r0, r3, r7)
            r7 = 1
            r5.<init>(r6, r7, r0, r1)
            return r5
    }

    @Override // p303od.l
    public final boolean d(java.lang.Object r1, p303od.w r2) {
            r0 = this;
            java.util.Collection r1 = (java.util.Collection) r1
            int r0 = r1.size()
            if (r0 != 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    public abstract p303od.l<?> o(p303od.c r1, java.lang.Boolean r2);
}
