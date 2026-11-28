package p446w0;

/* JADX INFO: renamed from: w0.n4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6461n4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f79429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<p446w0.EnumC6468o4, java.lang.Boolean> f79430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public I.InterfaceC1249l<java.lang.Float> f79431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p466x0.C6752v<p446w0.EnumC6468o4> f79432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public I.E<java.lang.Float> f79433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public I.E<java.lang.Float> f79434f;

    public C6461n4(boolean r7, p308oi.a r8, p308oi.a r9, p446w0.EnumC6468o4 r10, p308oi.l r11) {
            r6 = this;
            r6.<init>()
            r6.f79429a = r7
            r6.f79430b = r11
            if (r7 == 0) goto L16
            w0.o4 r7 = p446w0.EnumC6468o4.PartiallyExpanded
            if (r10 == r7) goto Le
            goto L16
        Le:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "The initial value must not be set to PartiallyExpanded if skipPartiallyExpanded is set to true."
            r6.<init>(r7)
            throw r6
        L16:
            I.R0 r7 = p446w0.C6440k4.f79332b
            r6.f79431c = r7
            x0.v r0 = new x0.v
            bb.a r2 = new bb.a
            r7 = 7
            r2.<init>(r8, r7)
            I.A0 r4 = new I.A0
            r7 = 17
            r4.<init>(r6, r7)
            r3 = r9
            r1 = r10
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f79432d = r0
            I.j0 r7 = I.C1251m.d()
            r6.f79433e = r7
            I.j0 r7 = I.C1251m.d()
            r6.f79434f = r7
            return
    }

    public static java.lang.Object a(p446w0.C6461n4 r3, p446w0.EnumC6468o4 r4, I.E r5, p150gi.i r6) {
            x0.v<w0.o4> r0 = r3.f79432d
            z0.z0 r0 = r0.f82719k
            float r0 = r0.a()
            r3.getClass()
            w0.m4 r1 = new w0.m4
            r2 = 0
            r1.<init>(r3, r0, r5, r2)
            x0.v<w0.o4> r3 = r3.f79432d
            K.O0 r5 = K.O0.Default
            java.lang.Object r3 = r3.b(r4, r5, r1, r6)
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L1e
            return r3
        L1e:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    public final java.lang.Object b(p150gi.i r3) {
            r2 = this;
            w0.o4 r0 = p446w0.EnumC6468o4.Expanded
            oi.l<w0.o4, java.lang.Boolean> r1 = r2.f79430b
            java.lang.Object r1 = r1.invoke(r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L1e
            I.E<java.lang.Float> r1 = r2.f79433e
            java.lang.Object r2 = a(r2, r0, r1, r3)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L1b
            return r2
        L1b:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L1e:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    public final java.lang.Object c(p150gi.i r3) {
            r2 = this;
            w0.o4 r0 = p446w0.EnumC6468o4.Hidden
            oi.l<w0.o4, java.lang.Boolean> r1 = r2.f79430b
            java.lang.Object r1 = r1.invoke(r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L1e
            I.E<java.lang.Float> r1 = r2.f79434f
            java.lang.Object r2 = a(r2, r0, r1, r3)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L1b
            return r2
        L1b:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L1e:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    public final boolean d() {
            r1 = this;
            x0.v<w0.o4> r1 = r1.f79432d
            z0.C0 r1 = r1.f82715g
            java.lang.Object r1 = r1.getValue()
            w0.o4 r0 = p446w0.EnumC6468o4.Hidden
            if (r1 == r0) goto Le
            r1 = 1
            return r1
        Le:
            r1 = 0
            return r1
    }

    public final java.lang.Object e(p150gi.i r3) {
            r2 = this;
            boolean r0 = r2.f79429a
            if (r0 != 0) goto L25
            w0.o4 r0 = p446w0.EnumC6468o4.PartiallyExpanded
            oi.l<w0.o4, java.lang.Boolean> r1 = r2.f79430b
            java.lang.Object r1 = r1.invoke(r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L22
            I.E<java.lang.Float> r1 = r2.f79434f
            java.lang.Object r2 = a(r2, r0, r1, r3)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L1f
            return r2
        L1f:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L22:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L25:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function."
            r2.<init>(r3)
            throw r2
    }

    public final java.lang.Object f(p150gi.i r3) {
            r2 = this;
            x0.v<w0.o4> r0 = r2.f79432d
            x0.V r0 = r0.e()
            w0.o4 r1 = p446w0.EnumC6468o4.PartiallyExpanded
            boolean r0 = r0.f(r1)
            if (r0 == 0) goto Lf
            goto L11
        Lf:
            w0.o4 r1 = p446w0.EnumC6468o4.Expanded
        L11:
            oi.l<w0.o4, java.lang.Boolean> r0 = r2.f79430b
            java.lang.Object r0 = r0.invoke(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L2d
            I.E<java.lang.Float> r0 = r2.f79433e
            java.lang.Object r2 = a(r2, r1, r0, r3)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L2a
            return r2
        L2a:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L2d:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
