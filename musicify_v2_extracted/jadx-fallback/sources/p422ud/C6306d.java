package p422ud;

/* JADX INFO: renamed from: ud.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6306d extends p422ud.q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p422ud.C6303a f76759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p422ud.C6305c f76760e;

    public C6306d(p303od.a r1, p422ud.C6303a r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f76759d = r2
            return
    }

    public final L4.h e(Bd.g.a r1, Bd.g.a r2) {
            r0 = this;
            java.lang.reflect.Constructor<?> r1 = r1.f1248a
            java.lang.annotation.Annotation[] r1 = r1.getDeclaredAnnotations()
            ud.m r1 = r0.b(r1)
            if (r2 == 0) goto L16
            java.lang.reflect.Constructor<?> r2 = r2.f1248a
            java.lang.annotation.Annotation[] r2 = r2.getDeclaredAnnotations()
            ud.m r1 = r0.a(r1, r2)
        L16:
            L4.h r0 = r1.b()
            return r0
    }

    public final L4.h[] f(java.lang.annotation.Annotation[][] r6, java.lang.annotation.Annotation[][] r7) {
            r5 = this;
            int r0 = r6.length
            L4.h[] r1 = new L4.h[r0]
            r2 = 0
        L4:
            if (r2 >= r0) goto L1f
            ud.m$a r3 = ud.m.a.f76788b
            r4 = r6[r2]
            ud.m r3 = r5.a(r3, r4)
            if (r7 == 0) goto L16
            r4 = r7[r2]
            ud.m r3 = r5.a(r3, r4)
        L16:
            L4.h r3 = r3.b()
            r1[r2] = r3
            int r2 = r2 + 1
            goto L4
        L1f:
            return r1
    }

    public final p422ud.C6305c g(Bd.g.a r5, Bd.g.a r6) {
            r4 = this;
            ud.a r0 = r4.f76759d
            java.lang.reflect.Constructor<?> r1 = r5.f1248a
            od.a r2 = r4.f76815a
            if (r2 != 0) goto L15
            ud.c r4 = new ud.c
            L4.h r5 = new L4.h
            r5.<init>()
            L4.h[] r6 = p422ud.q.f76813b
            r4.<init>(r0, r1, r5, r6)
            return r4
        L15:
            ud.c r2 = new ud.c
            L4.h r5 = r4.e(r5, r6)
            java.lang.annotation.Annotation[][] r3 = r1.getParameterAnnotations()
            if (r6 != 0) goto L23
            r6 = 0
            goto L29
        L23:
            java.lang.reflect.Constructor<?> r6 = r6.f1248a
            java.lang.annotation.Annotation[][] r6 = r6.getParameterAnnotations()
        L29:
            L4.h[] r4 = r4.f(r3, r6)
            r2.<init>(r0, r1, r5, r4)
            return r2
    }

    public final p422ud.h h(java.lang.reflect.Method r6, java.lang.reflect.Method r7) {
            r5 = this;
            java.lang.Class[] r0 = r6.getParameterTypes()
            int r0 = r0.length
            ud.a r1 = r5.f76759d
            L4.h[] r2 = p422ud.q.f76813b
            od.a r3 = r5.f76815a
            if (r3 != 0) goto L2a
            ud.h r5 = new ud.h
            L4.h r7 = new L4.h
            r7.<init>()
            if (r0 != 0) goto L17
            goto L26
        L17:
            L4.h[] r2 = new L4.h[r0]
            r3 = 0
        L1a:
            if (r3 >= r0) goto L26
            L4.h r4 = new L4.h
            r4.<init>()
            r2[r3] = r4
            int r3 = r3 + 1
            goto L1a
        L26:
            r5.<init>(r1, r6, r7, r2)
            return r5
        L2a:
            if (r0 != 0) goto L48
            ud.h r0 = new ud.h
            java.lang.annotation.Annotation[] r3 = r6.getDeclaredAnnotations()
            ud.m r3 = r5.b(r3)
            if (r7 == 0) goto L40
            java.lang.annotation.Annotation[] r7 = r7.getDeclaredAnnotations()
            ud.m r3 = r5.a(r3, r7)
        L40:
            L4.h r5 = r3.b()
            r0.<init>(r1, r6, r5, r2)
            return r0
        L48:
            ud.h r0 = new ud.h
            java.lang.annotation.Annotation[] r2 = r6.getDeclaredAnnotations()
            ud.m r2 = r5.b(r2)
            if (r7 == 0) goto L5c
            java.lang.annotation.Annotation[] r3 = r7.getDeclaredAnnotations()
            ud.m r2 = r5.a(r2, r3)
        L5c:
            L4.h r2 = r2.b()
            java.lang.annotation.Annotation[][] r3 = r6.getParameterAnnotations()
            if (r7 != 0) goto L68
            r7 = 0
            goto L6c
        L68:
            java.lang.annotation.Annotation[][] r7 = r7.getParameterAnnotations()
        L6c:
            L4.h[] r5 = r5.f(r3, r7)
            r0.<init>(r1, r6, r2, r5)
            return r0
    }

    public final p422ud.C6305c i(Bd.g.a r10, Bd.g.a r11) {
            r9 = this;
            int r0 = r10.f1250c
            java.lang.reflect.Constructor<?> r1 = r10.f1248a
            if (r0 >= 0) goto Ld
            java.lang.Class[] r0 = r1.getParameterTypes()
            int r0 = r0.length
            r10.f1250c = r0
        Ld:
            ud.a r2 = r9.f76759d
            r3 = 0
            L4.h[] r4 = p422ud.q.f76813b
            od.a r5 = r9.f76815a
            if (r5 != 0) goto L32
            ud.c r9 = new ud.c
            L4.h r10 = new L4.h
            r10.<init>()
            if (r0 != 0) goto L20
            goto L2e
        L20:
            L4.h[] r4 = new L4.h[r0]
        L22:
            if (r3 >= r0) goto L2e
            L4.h r11 = new L4.h
            r11.<init>()
            r4[r3] = r11
            int r3 = r3 + 1
            goto L22
        L2e:
            r9.<init>(r2, r1, r10, r4)
            return r9
        L32:
            if (r0 != 0) goto L3e
            ud.c r0 = new ud.c
            L4.h r9 = r9.e(r10, r11)
            r0.<init>(r2, r1, r9, r4)
            return r0
        L3e:
            java.lang.annotation.Annotation[][] r4 = r10.f1249b
            if (r4 != 0) goto L48
            java.lang.annotation.Annotation[][] r4 = r1.getParameterAnnotations()
            r10.f1249b = r4
        L48:
            int r5 = r4.length
            r6 = 0
            if (r0 == r5) goto La9
            java.lang.Class r5 = r1.getDeclaringClass()
            boolean r7 = r5.isEnum()
            if (r7 == 0) goto L69
            int r7 = r4.length
            r8 = 2
            int r7 = r7 + r8
            if (r0 != r7) goto L69
            int r5 = r4.length
            int r5 = r5 + r8
            java.lang.annotation.Annotation[][] r5 = new java.lang.annotation.Annotation[r5][]
            int r7 = r4.length
            java.lang.System.arraycopy(r4, r3, r5, r8, r7)
            L4.h[] r6 = r9.f(r5, r6)
        L67:
            r4 = r5
            goto L85
        L69:
            boolean r5 = r5.isMemberClass()
            if (r5 == 0) goto L85
            int r5 = r4.length
            r7 = 1
            int r5 = r5 + r7
            if (r0 != r5) goto L85
            int r5 = r4.length
            int r5 = r5 + r7
            java.lang.annotation.Annotation[][] r5 = new java.lang.annotation.Annotation[r5][]
            int r8 = r4.length
            java.lang.System.arraycopy(r4, r3, r5, r7, r8)
            java.lang.annotation.Annotation[] r4 = p422ud.q.f76814c
            r5[r3] = r4
            L4.h[] r6 = r9.f(r5, r6)
            goto L67
        L85:
            if (r6 == 0) goto L88
            goto Lbd
        L88:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.Class r10 = r1.getDeclaringClass()
            java.lang.String r10 = r10.getName()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r0)
            int r0 = r4.length
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r10 = new java.lang.Object[]{r10, r11, r0}
            java.lang.String r11 = "Internal error: constructor for %s has mismatch: %d parameters; %d sets of annotations"
            java.lang.String r10 = java.lang.String.format(r11, r10)
            r9.<init>(r10)
            throw r9
        La9:
            if (r11 != 0) goto Lac
            goto Lb9
        Lac:
            java.lang.annotation.Annotation[][] r0 = r11.f1249b
            if (r0 != 0) goto Lb8
            java.lang.reflect.Constructor<?> r0 = r11.f1248a
            java.lang.annotation.Annotation[][] r0 = r0.getParameterAnnotations()
            r11.f1249b = r0
        Lb8:
            r6 = r0
        Lb9:
            L4.h[] r6 = r9.f(r4, r6)
        Lbd:
            ud.c r0 = new ud.c
            L4.h r9 = r9.e(r10, r11)
            r0.<init>(r2, r1, r9, r6)
            return r0
    }
}
