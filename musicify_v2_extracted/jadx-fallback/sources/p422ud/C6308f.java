package p422ud;

/* JADX INFO: renamed from: ud.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6308f extends p422ud.q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ad.n f76765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p342qd.f f76766e;

    /* JADX INFO: renamed from: ud.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p422ud.D f76767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.reflect.Field f76768b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p422ud.m f76769c;

        public a(p422ud.D r1, java.lang.reflect.Field r2) {
                r0 = this;
                r0.<init>()
                r0.f76767a = r1
                r0.f76768b = r2
                ud.m$a r1 = ud.m.a.f76788b
                r0.f76769c = r1
                return
        }
    }

    public C6308f(p303od.a r1, Ad.n r2, p342qd.f r3) {
            r0 = this;
            r0.<init>(r1)
            r0.f76765d = r2
            if (r1 != 0) goto L8
            r3 = 0
        L8:
            r0.f76766e = r3
            return
    }

    public final java.util.Map e(p422ud.D r8, p303od.g r9) {
            r7 = this;
            od.g r0 = r9.r1()
            if (r0 != 0) goto L8
            r7 = 0
            return r7
        L8:
            ud.D$a r1 = new ud.D$a
            Ad.n r2 = r7.f76765d
            Ad.m r3 = r0.k1()
            r1.<init>(r2, r3)
            java.util.Map r0 = r7.e(r1, r0)
            java.lang.annotation.Annotation[] r1 = Bd.g.f1245a
            java.lang.Class<?> r9 = r9.f67370b
            java.lang.reflect.Field[] r9 = r9.getDeclaredFields()
            int r1 = r9.length
            r2 = 0
        L21:
            if (r2 >= r1) goto L5d
            r3 = r9[r2]
            boolean r4 = r3.isSynthetic()
            if (r4 == 0) goto L2c
            goto L5a
        L2c:
            int r4 = r3.getModifiers()
            boolean r4 = java.lang.reflect.Modifier.isStatic(r4)
            if (r4 == 0) goto L37
            goto L5a
        L37:
            if (r0 != 0) goto L3e
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
        L3e:
            ud.f$a r4 = new ud.f$a
            r4.<init>(r8, r3)
            od.a r5 = r7.f76815a
            if (r5 == 0) goto L53
            ud.m$a r5 = ud.m.a.f76788b
            java.lang.annotation.Annotation[] r6 = r3.getDeclaredAnnotations()
            ud.m r5 = r7.a(r5, r6)
            r4.f76769c = r5
        L53:
            java.lang.String r3 = r3.getName()
            r0.put(r3, r4)
        L5a:
            int r2 = r2 + 1
            goto L21
        L5d:
            qd.f r7 = r7.f76766e
            if (r7 == 0) goto L68
            qd.g r7 = (p342qd.g) r7
            ud.C r7 = r7.f74286d
            r7.getClass()
        L68:
            return r0
    }
}
