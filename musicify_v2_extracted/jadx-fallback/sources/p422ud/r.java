package p422ud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class r implements p303od.c, java.io.Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p303od.q f76816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient p164hd.InterfaceC5015i.d f76817b;

    public r(p303od.q r1) {
            r0 = this;
            r0.<init>()
            if (r1 != 0) goto L7
            od.q r1 = p303od.q.f67390k
        L7:
            r0.f76816a = r1
            return
    }

    public r(p478xd.c r2) {
            r1 = this;
            r1.<init>()
            od.q r0 = r2.f76816a
            r1.f76816a = r0
            hd.i$d r2 = r2.f76817b
            r1.f76817b = r2
            return
    }

    @Override // p303od.c
    public final p164hd.InterfaceC5015i.d b(p342qd.f<?> r2, java.lang.Class<?> r3) {
            r1 = this;
            hd.i$d r0 = r1.f76817b
            if (r0 != 0) goto L2a
            hd.i$d r3 = r2.d(r3)
            od.a r2 = r2.c()
            ud.g r0 = r1.a()
            if (r0 == 0) goto L17
            hd.i$d r2 = r2.h(r0)
            goto L18
        L17:
            r2 = 0
        L18:
            if (r3 != 0) goto L1f
            if (r2 != 0) goto L27
            hd.i$d r2 = p303od.c.f67366J
            goto L27
        L1f:
            if (r2 != 0) goto L22
            goto L26
        L22:
            hd.i$d r3 = r3.d(r2)
        L26:
            r2 = r3
        L27:
            r1.f76817b = r2
            return r2
        L2a:
            return r0
    }

    @Override // p303od.c
    public final hd.p.b c(p342qd.f<?> r4, java.lang.Class<?> r5) {
            r3 = this;
            od.a r0 = r4.c()
            ud.g r3 = r3.a()
            r1 = 0
            if (r3 != 0) goto L1c
            qd.g r4 = (p342qd.g) r4
            qd.c r3 = r4.h(r5)
            r3.getClass()
            qd.d r3 = r4.f74290h
            hd.p$b r3 = r3.f74276a
            if (r3 != 0) goto L1b
            return r1
        L1b:
            return r3
        L1c:
            java.lang.Class r2 = r3.T0()
            qd.g r4 = (p342qd.g) r4
            qd.c r2 = r4.h(r2)
            r2.getClass()
            qd.c r5 = r4.h(r5)
            r5.getClass()
            qd.d r4 = r4.f74290h
            hd.p$b r4 = r4.f74276a
            if (r4 != 0) goto L37
            r4 = r1
        L37:
            if (r4 != 0) goto L3a
            goto L3b
        L3a:
            r1 = r4
        L3b:
            hd.p$b r3 = r0.y(r3)
            if (r1 != 0) goto L42
            return r3
        L42:
            hd.p$b r3 = r1.a(r3)
            return r3
    }
}
