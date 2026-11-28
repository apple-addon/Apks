package p518zd;

/* JADX INFO: renamed from: zd.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7060a<T> extends p478xd.g<T> implements p478xd.h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p303od.c f87391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Boolean f87392d;

    public AbstractC7060a(java.lang.Class<T> r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 0
            r0.f87391c = r1
            r0.f87392d = r1
            return
    }

    public AbstractC7060a(p518zd.AbstractC7060a<?> r2, p303od.c r3, java.lang.Boolean r4) {
            r1 = this;
            java.lang.Class<T> r2 = r2.f87388a
            r0 = 0
            r1.<init>(r0, r2)
            r1.f87391c = r3
            r1.f87392d = r4
            return
    }

    public p303od.l<?> a(p303od.w r2, p303od.c r3) throws p303od.i {
            r1 = this;
            if (r3 == 0) goto L18
            java.lang.Class<T> r0 = r1.f87388a
            hd.i$d r2 = p518zd.U.k(r2, r3, r0)
            if (r2 == 0) goto L18
            hd.i$a r0 = p164hd.InterfaceC5015i.a.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED
            java.lang.Boolean r2 = r2.b(r0)
            java.lang.Boolean r0 = r1.f87392d
            if (r2 == r0) goto L18
            od.l r1 = r1.q(r3, r2)
        L18:
            return r1
    }

    @Override // p303od.l
    public final void g(T r2, com.fasterxml.jackson.core.f r3, p303od.w r4, p440vd.d r5) throws java.io.IOException {
            r1 = this;
            r3.h(r2)
            com.fasterxml.jackson.core.k r0 = com.fasterxml.jackson.core.k.START_ARRAY
            md.a r0 = r5.d(r2, r0)
            md.a r0 = r5.e(r3, r0)
            r1.r(r2, r3, r4)
            r5.f(r3, r0)
            return
    }

    public final boolean p(p303od.w r1) {
            r0 = this;
            java.lang.Boolean r0 = r0.f87392d
            if (r0 != 0) goto Ld
            od.v r0 = p303od.v.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED
            od.u r1 = r1.f67407a
            boolean r0 = r1.j(r0)
            return r0
        Ld:
            boolean r0 = r0.booleanValue()
            return r0
    }

    public abstract p303od.l<?> q(p303od.c r1, java.lang.Boolean r2);

    public abstract void r(T r1, com.fasterxml.jackson.core.f r2, p303od.w r3) throws java.io.IOException;
}
