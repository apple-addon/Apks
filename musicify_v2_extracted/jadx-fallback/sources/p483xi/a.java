package p483xi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static final boolean a(p503yi.a0 r2) {
            boolean r0 = r2 instanceof p445vi.h
            r1 = 1
            if (r0 == 0) goto L3a
            java.lang.reflect.Field r0 = p483xi.b.a(r2)
            if (r0 == 0) goto L10
            boolean r0 = r0.isAccessible()
            goto L11
        L10:
            r0 = r1
        L11:
            if (r0 == 0) goto L5b
            vi.l$b r0 = r2.getGetter()
            java.lang.reflect.Method r0 = p483xi.b.b(r0)
            if (r0 == 0) goto L22
            boolean r0 = r0.isAccessible()
            goto L23
        L22:
            r0 = r1
        L23:
            if (r0 == 0) goto L5b
            vi.h r2 = (p445vi.h) r2
            vi.h$a r2 = r2.e()
            java.lang.reflect.Method r2 = p483xi.b.b(r2)
            if (r2 == 0) goto L36
            boolean r2 = r2.isAccessible()
            goto L37
        L36:
            r2 = r1
        L37:
            if (r2 == 0) goto L5b
            goto L5a
        L3a:
            java.lang.reflect.Field r0 = p483xi.b.a(r2)
            if (r0 == 0) goto L45
            boolean r0 = r0.isAccessible()
            goto L46
        L45:
            r0 = r1
        L46:
            if (r0 == 0) goto L5b
            vi.l$b r2 = r2.getGetter()
            java.lang.reflect.Method r2 = p483xi.b.b(r2)
            if (r2 == 0) goto L57
            boolean r2 = r2.isAccessible()
            goto L58
        L57:
            r2 = r1
        L58:
            if (r2 == 0) goto L5b
        L5a:
            return r1
        L5b:
            r2 = 0
            return r2
    }

    public static final void b(p445vi.c r4) {
            boolean r0 = r4 instanceof p445vi.h
            r1 = 1
            if (r0 == 0) goto L2e
            r0 = r4
            vi.l r0 = (p445vi.l) r0
            java.lang.reflect.Field r2 = p483xi.b.a(r0)
            if (r2 == 0) goto L11
            r2.setAccessible(r1)
        L11:
            vi.l$b r0 = r0.getGetter()
            java.lang.reflect.Method r0 = p483xi.b.b(r0)
            if (r0 == 0) goto L1e
            r0.setAccessible(r1)
        L1e:
            vi.h r4 = (p445vi.h) r4
            vi.h$a r4 = r4.e()
            java.lang.reflect.Method r4 = p483xi.b.b(r4)
            if (r4 == 0) goto Ld9
            r4.setAccessible(r1)
            return
        L2e:
            boolean r0 = r4 instanceof p445vi.l
            if (r0 == 0) goto L4b
            vi.l r4 = (p445vi.l) r4
            java.lang.reflect.Field r0 = p483xi.b.a(r4)
            if (r0 == 0) goto L3d
            r0.setAccessible(r1)
        L3d:
            vi.l$b r4 = r4.getGetter()
            java.lang.reflect.Method r4 = p483xi.b.b(r4)
            if (r4 == 0) goto Ld9
            r4.setAccessible(r1)
            return
        L4b:
            boolean r0 = r4 instanceof vi.l.b
            if (r0 == 0) goto L6b
            r0 = r4
            vi.l$b r0 = (vi.l.b) r0
            vi.l r0 = r0.g()
            java.lang.reflect.Field r0 = p483xi.b.a(r0)
            if (r0 == 0) goto L5f
            r0.setAccessible(r1)
        L5f:
            vi.g r4 = (p445vi.g) r4
            java.lang.reflect.Method r4 = p483xi.b.b(r4)
            if (r4 == 0) goto Ld9
            r4.setAccessible(r1)
            return
        L6b:
            boolean r0 = r4 instanceof vi.h.a
            if (r0 == 0) goto L8b
            r0 = r4
            vi.h$a r0 = (vi.h.a) r0
            vi.l r0 = r0.g()
            java.lang.reflect.Field r0 = p483xi.b.a(r0)
            if (r0 == 0) goto L7f
            r0.setAccessible(r1)
        L7f:
            vi.g r4 = (p445vi.g) r4
            java.lang.reflect.Method r4 = p483xi.b.b(r4)
            if (r4 == 0) goto Ld9
            r4.setAccessible(r1)
            return
        L8b:
            boolean r0 = r4 instanceof p445vi.g
            if (r0 == 0) goto Lda
            r0 = r4
            vi.g r0 = (p445vi.g) r0
            java.lang.reflect.Method r2 = p483xi.b.b(r0)
            if (r2 == 0) goto L9b
            r2.setAccessible(r1)
        L9b:
            yi.p r4 = p503yi.p0.a(r4)
            r2 = 0
            if (r4 == 0) goto Lad
            zi.h r4 = r4.p()
            if (r4 == 0) goto Lad
            java.lang.reflect.Member r4 = r4.a()
            goto Lae
        Lad:
            r4 = r2
        Lae:
            boolean r3 = r4 instanceof java.lang.reflect.AccessibleObject
            if (r3 == 0) goto Lb5
            java.lang.reflect.AccessibleObject r4 = (java.lang.reflect.AccessibleObject) r4
            goto Lb6
        Lb5:
            r4 = r2
        Lb6:
            if (r4 == 0) goto Lbb
            r4.setAccessible(r1)
        Lbb:
            yi.p r4 = p503yi.p0.a(r0)
            if (r4 == 0) goto Lcc
            zi.h r4 = r4.n()
            if (r4 == 0) goto Lcc
            java.lang.reflect.Member r4 = r4.a()
            goto Lcd
        Lcc:
            r4 = r2
        Lcd:
            boolean r0 = r4 instanceof java.lang.reflect.Constructor
            if (r0 == 0) goto Ld4
            r2 = r4
            java.lang.reflect.Constructor r2 = (java.lang.reflect.Constructor) r2
        Ld4:
            if (r2 == 0) goto Ld9
            r2.setAccessible(r1)
        Ld9:
            return
        Lda:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unknown callable: "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r2 = " ("
            r1.append(r2)
            java.lang.Class r4 = r4.getClass()
            r1.append(r4)
            r4 = 41
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r0.<init>(r4)
            throw r0
    }
}
