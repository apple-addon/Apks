package p422ud;

/* JADX INFO: renamed from: ud.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6304b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p303od.a f76750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p342qd.f f76751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ad.m f76752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Class<?> f76753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.Class<?> f76754e;

    public C6304b(p342qd.f r1, java.lang.Class r2, p342qd.f r3) {
            r0 = this;
            r0.<init>()
            r0.f76753d = r2
            r0.f76751b = r3
            Ad.m r2 = Ad.m.f439g
            r0.f76752c = r2
            r2 = 0
            if (r1 != 0) goto L13
            r0.f76750a = r2
            r0.f76754e = r2
            return
        L13:
            od.n r3 = p303od.n.USE_ANNOTATIONS
            boolean r3 = r1.g(r3)
            if (r3 == 0) goto L20
            od.a r3 = r1.c()
            goto L21
        L20:
            r3 = r2
        L21:
            r0.f76750a = r3
            qd.g r1 = (p342qd.g) r1
            ud.C r1 = r1.f74286d
            r1.getClass()
            r0.f76754e = r2
            return
    }

    public C6304b(p342qd.f r2, p303od.g r3, p342qd.f r4) {
            r1 = this;
            r1.<init>()
            java.lang.Class<?> r0 = r3.f67370b
            r1.f76753d = r0
            r1.f76751b = r4
            Ad.m r3 = r3.k1()
            r1.f76752c = r3
            r2.getClass()
            od.n r3 = p303od.n.USE_ANNOTATIONS
            boolean r3 = r2.g(r3)
            r4 = 0
            if (r3 == 0) goto L20
            od.a r3 = r2.c()
            goto L21
        L20:
            r3 = r4
        L21:
            r1.f76750a = r3
            qd.g r2 = (p342qd.g) r2
            ud.C r2 = r2.f74286d
            r2.getClass()
            r1.f76754e = r4
            return
    }

    public static p422ud.C6303a d(p342qd.f<?> r11, java.lang.Class<?> r12) {
            boolean r0 = r12.isArray()
            if (r0 == 0) goto L15
            if (r11 == 0) goto Lf
            qd.g r11 = (p342qd.g) r11
            ud.C r11 = r11.f74286d
            r11.getClass()
        Lf:
            ud.a r11 = new ud.a
            r11.<init>(r12)
            return r11
        L15:
            ud.b r0 = new ud.b
            r0.<init>(r11, r12, r11)
            java.util.List r4 = java.util.Collections.EMPTY_LIST
            ud.a r1 = new ud.a
            Bd.a r6 = r0.c(r4)
            qd.a r2 = r11.f74283b
            Ad.n r10 = r2.f74271c
            Ad.m r7 = r0.f76752c
            od.a r8 = r0.f76750a
            r2 = 0
            java.lang.Class<?> r5 = r0.f76754e
            r9 = r11
            r3 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r1
    }

    public final p422ud.m a(p422ud.m r5, java.lang.annotation.Annotation[] r6) {
            r4 = this;
            if (r6 == 0) goto L21
            int r0 = r6.length
            r1 = 0
        L4:
            if (r1 >= r0) goto L21
            r2 = r6[r1]
            boolean r3 = r5.d(r2)
            if (r3 != 0) goto L1e
            ud.m r5 = r5.a(r2)
            od.a r3 = r4.f76750a
            boolean r3 = r3.X(r2)
            if (r3 == 0) goto L1e
            ud.m r5 = r4.b(r5, r2)
        L1e:
            int r1 = r1 + 1
            goto L4
        L21:
            return r5
    }

    public final p422ud.m b(p422ud.m r5, java.lang.annotation.Annotation r6) {
            r4 = this;
            java.lang.Class r6 = r6.annotationType()
            java.lang.annotation.Annotation[] r6 = Bd.g.g(r6)
            int r0 = r6.length
            r1 = 0
        La:
            if (r1 >= r0) goto L30
            r2 = r6[r1]
            boolean r3 = r2 instanceof java.lang.annotation.Target
            if (r3 != 0) goto L2d
            boolean r3 = r2 instanceof java.lang.annotation.Retention
            if (r3 == 0) goto L17
            goto L2d
        L17:
            boolean r3 = r5.d(r2)
            if (r3 != 0) goto L2d
            ud.m r5 = r5.a(r2)
            od.a r3 = r4.f76750a
            boolean r3 = r3.X(r2)
            if (r3 == 0) goto L2d
            ud.m r5 = r4.b(r5, r2)
        L2d:
            int r1 = r1 + 1
            goto La
        L30:
            return r5
    }

    public final Bd.a c(java.util.List<p303od.g> r5) {
            r4 = this;
            od.a r0 = r4.f76750a
            if (r0 != 0) goto L7
            ud.m$c r4 = p422ud.m.f76787a
            return r4
        L7:
            ud.m$a r0 = ud.m.a.f76788b
            java.lang.Class<?> r1 = r4.f76753d
            java.lang.Class<?> r2 = r4.f76754e
            if (r2 == 0) goto L48
            if (r2 == 0) goto L48
            java.lang.annotation.Annotation[] r3 = Bd.g.g(r2)
            ud.m r0 = r4.a(r0, r3)
            java.util.LinkedList r3 = new java.util.LinkedList
            r3.<init>()
            if (r2 == 0) goto L2f
            if (r2 == r1) goto L2f
        L22:
            java.lang.Class r2 = r2.getSuperclass()
            if (r2 == 0) goto L2f
            if (r2 != r1) goto L2b
            goto L2f
        L2b:
            r3.add(r2)
            goto L22
        L2f:
            java.util.Iterator r2 = r3.iterator()
        L33:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L48
            java.lang.Object r3 = r2.next()
            java.lang.Class r3 = (java.lang.Class) r3
            java.lang.annotation.Annotation[] r3 = Bd.g.g(r3)
            ud.m r0 = r4.a(r0, r3)
            goto L33
        L48:
            java.lang.annotation.Annotation[] r1 = Bd.g.g(r1)
            ud.m r0 = r4.a(r0, r1)
            java.util.Iterator r5 = r5.iterator()
        L54:
            boolean r1 = r5.hasNext()
            qd.f r2 = r4.f76751b
            if (r1 == 0) goto L78
            java.lang.Object r1 = r5.next()
            od.g r1 = (p303od.g) r1
            if (r2 == 0) goto L6d
            java.lang.Class<?> r3 = r1.f67370b
            qd.g r2 = (p342qd.g) r2
            ud.C r2 = r2.f74286d
            r2.getClass()
        L6d:
            java.lang.Class<?> r1 = r1.f67370b
            java.lang.annotation.Annotation[] r1 = Bd.g.g(r1)
            ud.m r0 = r4.a(r0, r1)
            goto L54
        L78:
            if (r2 == 0) goto L81
            qd.g r2 = (p342qd.g) r2
            ud.C r4 = r2.f74286d
            r4.getClass()
        L81:
            Bd.a r4 = r0.c()
            return r4
    }
}
