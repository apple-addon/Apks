package p422ud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends p422ud.q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p342qd.f f76778d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p422ud.D f76779a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.reflect.Method f76780b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p422ud.m f76781c;

        public a(p422ud.D r1, java.lang.reflect.Method r2, p422ud.m r3) {
                r0 = this;
                r0.<init>()
                r0.f76779a = r1
                r0.f76780b = r2
                r0.f76781c = r3
                return
        }
    }

    public i(p303od.a r1, p342qd.f r2) {
            r0 = this;
            r0.<init>(r1)
            if (r1 != 0) goto L6
            r2 = 0
        L6:
            r0.f76778d = r2
            return
    }

    public static boolean f(java.lang.reflect.Method r1) {
            int r0 = r1.getModifiers()
            boolean r0 = java.lang.reflect.Modifier.isStatic(r0)
            if (r0 != 0) goto L21
            boolean r0 = r1.isSynthetic()
            if (r0 != 0) goto L21
            boolean r0 = r1.isBridge()
            if (r0 == 0) goto L17
            goto L21
        L17:
            java.lang.Class[] r1 = r1.getParameterTypes()
            int r1 = r1.length
            r0 = 2
            if (r1 > r0) goto L21
            r1 = 1
            return r1
        L21:
            r1 = 0
            return r1
    }

    public final void e(p422ud.D r10, java.lang.Class r11, java.util.LinkedHashMap r12, java.lang.Class r13) {
            r9 = this;
            r0 = 0
            od.a r1 = r9.f76815a
            if (r13 == 0) goto L6b
            if (r1 != 0) goto L8
            goto L6b
        L8:
            java.lang.annotation.Annotation[] r2 = Bd.g.f1245a
            if (r13 == 0) goto L1e
            if (r13 == r11) goto L1e
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            if (r13 != r2) goto L13
            goto L1e
        L13:
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 8
            r2.<init>(r3)
            Bd.g.a(r13, r11, r2)
            goto L20
        L1e:
            java.util.List r2 = java.util.Collections.EMPTY_LIST
        L20:
            java.util.Iterator r13 = r2.iterator()
        L24:
            boolean r2 = r13.hasNext()
            if (r2 == 0) goto L6b
            java.lang.Object r2 = r13.next()
            java.lang.Class r2 = (java.lang.Class) r2
            java.lang.reflect.Method[] r2 = r2.getDeclaredMethods()
            int r3 = r2.length
            r4 = r0
        L36:
            if (r4 >= r3) goto L24
            r5 = r2[r4]
            boolean r6 = f(r5)
            if (r6 != 0) goto L41
            goto L68
        L41:
            ud.t r6 = new ud.t
            r6.<init>(r5)
            java.lang.Object r7 = r12.get(r6)
            ud.i$a r7 = (ud.i.a) r7
            java.lang.annotation.Annotation[] r5 = r5.getDeclaredAnnotations()
            if (r7 != 0) goto L60
            ud.i$a r7 = new ud.i$a
            r8 = 0
            ud.m r5 = r9.b(r5)
            r7.<init>(r10, r8, r5)
            r12.put(r6, r7)
            goto L68
        L60:
            ud.m r6 = r7.f76781c
            ud.m r5 = r9.c(r6, r5)
            r7.f76781c = r5
        L68:
            int r4 = r4 + 1
            goto L36
        L6b:
            if (r11 != 0) goto L6e
            goto Ld1
        L6e:
            java.lang.reflect.Method[] r11 = Bd.g.h(r11)
            int r13 = r11.length
        L73:
            if (r0 >= r13) goto Ld1
            r2 = r11[r0]
            boolean r3 = f(r2)
            if (r3 != 0) goto L7e
            goto Lce
        L7e:
            ud.t r3 = new ud.t
            r3.<init>(r2)
            java.lang.Object r4 = r12.get(r3)
            ud.i$a r4 = (ud.i.a) r4
            if (r4 != 0) goto La1
            if (r1 != 0) goto L90
            ud.m$a r4 = ud.m.a.f76788b
            goto L98
        L90:
            java.lang.annotation.Annotation[] r4 = r2.getDeclaredAnnotations()
            ud.m r4 = r9.b(r4)
        L98:
            ud.i$a r5 = new ud.i$a
            r5.<init>(r10, r2, r4)
            r12.put(r3, r5)
            goto Lce
        La1:
            if (r1 == 0) goto Laf
            ud.m r3 = r4.f76781c
            java.lang.annotation.Annotation[] r5 = r2.getDeclaredAnnotations()
            ud.m r3 = r9.c(r3, r5)
            r4.f76781c = r3
        Laf:
            java.lang.reflect.Method r3 = r4.f76780b
            if (r3 != 0) goto Lb6
            r4.f76780b = r2
            goto Lce
        Lb6:
            int r3 = r3.getModifiers()
            boolean r3 = java.lang.reflect.Modifier.isAbstract(r3)
            if (r3 == 0) goto Lce
            int r3 = r2.getModifiers()
            boolean r3 = java.lang.reflect.Modifier.isAbstract(r3)
            if (r3 != 0) goto Lce
            r4.f76780b = r2
            r4.f76779a = r10
        Lce:
            int r0 = r0 + 1
            goto L73
        Ld1:
            return
    }
}
