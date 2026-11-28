package p518zd;

/* JADX INFO: renamed from: zd.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7061b<T> extends p478xd.g<T> implements p478xd.h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p303od.g f87393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p303od.c f87394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f87395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.Boolean f87396f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p440vd.d f87397g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p303od.l<java.lang.Object> f87398h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p498yd.l f87399j;

    public AbstractC7061b(java.lang.Class<?> r2, p303od.g r3, boolean r4, p440vd.d r5, p303od.l<java.lang.Object> r6) {
            r1 = this;
            r0 = 0
            r1.<init>(r0, r2)
            r1.f87393c = r3
            if (r4 != 0) goto L16
            if (r3 == 0) goto L17
            java.lang.Class<?> r2 = r3.f67370b
            int r2 = r2.getModifiers()
            boolean r2 = java.lang.reflect.Modifier.isFinal(r2)
            if (r2 == 0) goto L17
        L16:
            r0 = 1
        L17:
            r1.f87395e = r0
            r1.f87397g = r5
            r2 = 0
            r1.f87394d = r2
            r1.f87398h = r6
            yd.l$b r3 = yd.l.b.f85235a
            r1.f87399j = r3
            r1.f87396f = r2
            return
    }

    public AbstractC7061b(p518zd.AbstractC7061b<?> r3, p303od.c r4, p440vd.d r5, p303od.l<?> r6, java.lang.Boolean r7) {
            r2 = this;
            java.lang.Class<T> r0 = r3.f87388a
            r1 = 0
            r2.<init>(r1, r0)
            od.g r0 = r3.f87393c
            r2.f87393c = r0
            boolean r3 = r3.f87395e
            r2.f87395e = r3
            r2.f87397g = r5
            r2.f87394d = r4
            r2.f87398h = r6
            yd.l$b r3 = yd.l.b.f85235a
            r2.f87399j = r3
            r2.f87396f = r7
            return
    }

    @Override // p478xd.h
    public final p303od.l<?> a(p303od.w r8, p303od.c r9) throws p303od.i {
            r7 = this;
            vd.d r0 = r7.f87397g
            if (r0 == 0) goto L9
            vd.d r1 = r0.a(r9)
            goto La
        L9:
            r1 = r0
        La:
            r2 = 0
            if (r9 == 0) goto L24
            od.u r3 = r8.f67407a
            od.a r3 = r3.c()
            ud.g r4 = r9.a()
            if (r4 == 0) goto L24
            java.lang.Object r3 = r3.c(r4)
            if (r3 == 0) goto L24
            od.l r3 = r8.x(r4, r3)
            goto L25
        L24:
            r3 = r2
        L25:
            java.lang.Class<T> r4 = r7.f87388a
            hd.i$d r4 = p518zd.U.k(r8, r9, r4)
            if (r4 == 0) goto L33
            hd.i$a r2 = p164hd.InterfaceC5015i.a.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED
            java.lang.Boolean r2 = r4.b(r2)
        L33:
            od.l<java.lang.Object> r4 = r7.f87398h
            if (r3 != 0) goto L38
            r3 = r4
        L38:
            od.l r3 = p518zd.U.j(r8, r9, r3)
            if (r3 != 0) goto L50
            od.g r5 = r7.f87393c
            if (r5 == 0) goto L50
            boolean r6 = r7.f87395e
            if (r6 == 0) goto L50
            boolean r6 = r5.y1()
            if (r6 != 0) goto L50
            od.l r3 = r8.n(r5, r9)
        L50:
            if (r3 != r4) goto L5e
            od.c r8 = r7.f87394d
            if (r9 != r8) goto L5e
            if (r0 != r1) goto L5e
            java.lang.Boolean r8 = r7.f87396f
            if (r8 == r2) goto L5d
            goto L5e
        L5d:
            return r7
        L5e:
            zd.b r7 = r7.r(r9, r1, r3, r2)
            return r7
    }

    @Override // p303od.l
    public final void g(T r2, com.fasterxml.jackson.core.f r3, p303od.w r4, p440vd.d r5) throws java.io.IOException {
            r1 = this;
            r3.h(r2)
            com.fasterxml.jackson.core.k r0 = com.fasterxml.jackson.core.k.START_ARRAY
            md.a r0 = r5.d(r2, r0)
            md.a r0 = r5.e(r3, r0)
            r1.q(r2, r3, r4)
            r5.f(r3, r0)
            return
    }

    public final p303od.l<java.lang.Object> p(p498yd.l r2, p303od.g r3, p303od.w r4) throws p303od.i {
            r1 = this;
            od.c r0 = r1.f87394d
            yd.l$d r3 = r2.a(r3, r4, r0)
            yd.l r4 = r3.f85238b
            if (r2 == r4) goto Lc
            r1.f87399j = r4
        Lc:
            od.l<java.lang.Object> r1 = r3.f85237a
            return r1
    }

    public abstract void q(T r1, com.fasterxml.jackson.core.f r2, p303od.w r3) throws java.io.IOException;

    public abstract p518zd.AbstractC7061b<T> r(p303od.c r1, p440vd.d r2, p303od.l<?> r3, java.lang.Boolean r4);
}
