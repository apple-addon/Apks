package p466x0;

/* JADX INFO: renamed from: x0.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6752v<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p035bb.a f82709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.a<java.lang.Float> f82710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I.A0 f82711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p308oi.l<T, java.lang.Boolean> f82712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p466x0.C6729d0 f82713e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p466x0.C6751u f82714f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p506z0.C0 f82715g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p506z0.M f82716h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p506z0.M f82717i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p506z0.C7012z0 f82718j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p506z0.C7012z0 f82719k;
    public final p506z0.C0 l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p506z0.C0 f82720m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p466x0.C6749s f82721n;

    public C6752v(p446w0.EnumC6468o4 r1, p035bb.a r2, p308oi.a r3, I.A0 r4, p308oi.l r5) {
            r0 = this;
            r0.<init>()
            r0.f82709a = r2
            r0.f82710b = r3
            r0.f82711c = r4
            r0.f82712d = r5
            x0.d0 r2 = new x0.d0
            r2.<init>()
            r0.f82713e = r2
            x0.u r2 = new x0.u
            r2.<init>(r0)
            r0.f82714f = r2
            z0.C0 r1 = C4.f.h(r1)
            r0.f82715g = r1
            Ck.C r1 = new Ck.C
            r2 = 8
            r1.<init>(r0, r2)
            z0.M r1 = C4.f.f(r1)
            r0.f82716h = r1
            Ck.D r1 = new Ck.D
            r1.<init>(r0, r2)
            z0.M r1 = C4.f.f(r1)
            r0.f82717i = r1
            z0.z0 r1 = new z0.z0
            r2 = 2143289344(0x7fc00000, float:NaN)
            r1.<init>(r2)
            r0.f82718j = r1
            z0.G1 r1 = p506z0.G1.f85886a
            K.b r2 = new K.b
            r3 = 6
            r2.<init>(r0, r3)
            C4.f.g(r2, r1)
            z0.z0 r1 = new z0.z0
            r2 = 0
            r1.<init>(r2)
            r0.f82719k = r1
            r1 = 0
            z0.C0 r1 = C4.f.h(r1)
            r0.l = r1
            x0.f0 r1 = new x0.f0
            bi.y r2 = p042bi.y.f36259a
            r1.<init>(r2)
            z0.C0 r1 = C4.f.h(r1)
            r0.f82720m = r1
            x0.s r1 = new x0.s
            r1.<init>(r0)
            r0.f82721n = r1
            return
    }

    public final java.lang.Object a(K.O0 r9, p466x0.C6750t r10, p150gi.c r11) {
            r8 = this;
            boolean r0 = r11 instanceof p466x0.C6746o
            if (r0 == 0) goto L13
            r0 = r11
            x0.o r0 = (p466x0.C6746o) r0
            int r1 = r0.f82655c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f82655c = r1
            goto L18
        L13:
            x0.o r0 = new x0.o
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.f82653a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f82655c
            oi.l<T, java.lang.Boolean> r3 = r8.f82712d
            r4 = 1056964608(0x3f000000, float:0.5)
            r5 = 1
            z0.z0 r6 = r8.f82718j
            if (r2 == 0) goto L37
            if (r2 != r5) goto L2f
            p020ai.r.b(r11)     // Catch: java.lang.Throwable -> L2d
            goto L53
        L2d:
            r9 = move-exception
            goto L88
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            p020ai.r.b(r11)
            x0.d0 r11 = r8.f82713e     // Catch: java.lang.Throwable -> L2d
            x0.p r2 = new x0.p     // Catch: java.lang.Throwable -> L2d
            r7 = 0
            r2.<init>(r7, r10, r8)     // Catch: java.lang.Throwable -> L2d
            r0.f82655c = r5     // Catch: java.lang.Throwable -> L2d
            r11.getClass()     // Catch: java.lang.Throwable -> L2d
            x0.e0 r10 = new x0.e0     // Catch: java.lang.Throwable -> L2d
            r10.<init>(r9, r11, r2, r7)     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r9 = Nj.H.e(r10, r0)     // Catch: java.lang.Throwable -> L2d
            if (r9 != r1) goto L53
            return r1
        L53:
            x0.V r9 = r8.e()
            float r10 = r6.a()
            java.lang.Object r9 = r9.b(r10)
            if (r9 == 0) goto L85
            float r10 = r6.a()
            x0.V r11 = r8.e()
            float r11 = r11.c(r9)
            float r10 = r10 - r11
            float r10 = java.lang.Math.abs(r10)
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r10 > 0) goto L85
            java.lang.Object r10 = r3.invoke(r9)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L85
            r8.h(r9)
        L85:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L88:
            x0.V r10 = r8.e()
            float r11 = r6.a()
            java.lang.Object r10 = r10.b(r11)
            if (r10 == 0) goto Lba
            float r11 = r6.a()
            x0.V r0 = r8.e()
            float r0 = r0.c(r10)
            float r11 = r11 - r0
            float r11 = java.lang.Math.abs(r11)
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r11 > 0) goto Lba
            java.lang.Object r11 = r3.invoke(r10)
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto Lba
            r8.h(r10)
        Lba:
            throw r9
    }

    public final java.lang.Object b(java.lang.Object r9, K.O0 r10, p308oi.r r11, p150gi.c r12) {
            r8 = this;
            boolean r0 = r12 instanceof p466x0.C6748q
            if (r0 == 0) goto L13
            r0 = r12
            x0.q r0 = (p466x0.C6748q) r0
            int r1 = r0.f82669c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f82669c = r1
            goto L18
        L13:
            x0.q r0 = new x0.q
            r0.<init>(r8, r12)
        L18:
            java.lang.Object r12 = r0.f82667a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f82669c
            r3 = 0
            oi.l<T, java.lang.Boolean> r4 = r8.f82712d
            r5 = 1056964608(0x3f000000, float:0.5)
            r6 = 1
            z0.z0 r7 = r8.f82718j
            if (r2 == 0) goto L38
            if (r2 != r6) goto L30
            p020ai.r.b(r12)     // Catch: java.lang.Throwable -> L2e
            goto L5d
        L2e:
            r9 = move-exception
            goto L93
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L38:
            p020ai.r.b(r12)
            x0.V r12 = r8.e()
            boolean r12 = r12.f(r9)
            if (r12 == 0) goto Lc9
            x0.d0 r12 = r8.f82713e     // Catch: java.lang.Throwable -> L2e
            x0.r r2 = new x0.r     // Catch: java.lang.Throwable -> L2e
            r2.<init>(r8, r9, r11, r3)     // Catch: java.lang.Throwable -> L2e
            r0.f82669c = r6     // Catch: java.lang.Throwable -> L2e
            r12.getClass()     // Catch: java.lang.Throwable -> L2e
            x0.e0 r9 = new x0.e0     // Catch: java.lang.Throwable -> L2e
            r9.<init>(r10, r12, r2, r3)     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r9 = Nj.H.e(r9, r0)     // Catch: java.lang.Throwable -> L2e
            if (r9 != r1) goto L5d
            return r1
        L5d:
            r8.i(r3)
            x0.V r9 = r8.e()
            float r10 = r7.a()
            java.lang.Object r9 = r9.b(r10)
            if (r9 == 0) goto Lcc
            float r10 = r7.a()
            x0.V r11 = r8.e()
            float r11 = r11.c(r9)
            float r10 = r10 - r11
            float r10 = java.lang.Math.abs(r10)
            int r10 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r10 > 0) goto Lcc
            java.lang.Object r10 = r4.invoke(r9)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto Lcc
            r8.h(r9)
            goto Lcc
        L93:
            r8.i(r3)
            x0.V r10 = r8.e()
            float r11 = r7.a()
            java.lang.Object r10 = r10.b(r11)
            if (r10 == 0) goto Lc8
            float r11 = r7.a()
            x0.V r12 = r8.e()
            float r12 = r12.c(r10)
            float r11 = r11 - r12
            float r11 = java.lang.Math.abs(r11)
            int r11 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r11 > 0) goto Lc8
            java.lang.Object r11 = r4.invoke(r10)
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto Lc8
            r8.h(r10)
        Lc8:
            throw r9
        Lc9:
            r8.h(r9)
        Lcc:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }

    public final java.lang.Object c(float r6, float r7, java.lang.Object r8) {
            r5 = this;
            x0.V r0 = r5.e()
            float r1 = r0.c(r8)
            oi.a<java.lang.Float> r2 = r5.f82710b
            java.lang.Object r2 = r2.invoke()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            int r3 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r3 != 0) goto L1a
            goto La8
        L1a:
            boolean r4 = java.lang.Float.isNaN(r1)
            if (r4 == 0) goto L22
            goto La8
        L22:
            bb.a r5 = r5.f82709a
            if (r3 >= 0) goto L60
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            r2 = 1
            if (r7 < 0) goto L33
            java.lang.Object r5 = r0.a(r6, r2)
            kotlin.jvm.internal.l.d(r5)
            return r5
        L33:
            java.lang.Object r7 = r0.a(r6, r2)
            kotlin.jvm.internal.l.d(r7)
            float r0 = r0.c(r7)
            float r0 = r0 - r1
            float r0 = java.lang.Math.abs(r0)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r5 = r5.invoke(r0)
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            float r5 = java.lang.Math.abs(r5)
            float r5 = r5 + r1
            float r5 = java.lang.Math.abs(r5)
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 >= 0) goto L5f
            goto La8
        L5f:
            return r7
        L60:
            float r2 = -r2
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            r2 = 0
            if (r7 > 0) goto L6e
            java.lang.Object r5 = r0.a(r6, r2)
            kotlin.jvm.internal.l.d(r5)
            return r5
        L6e:
            java.lang.Object r7 = r0.a(r6, r2)
            kotlin.jvm.internal.l.d(r7)
            float r0 = r0.c(r7)
            float r0 = r1 - r0
            float r0 = java.lang.Math.abs(r0)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r5 = r5.invoke(r0)
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            float r5 = java.lang.Math.abs(r5)
            float r1 = r1 - r5
            float r5 = java.lang.Math.abs(r1)
            r0 = 0
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 >= 0) goto La4
            float r6 = java.lang.Math.abs(r6)
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 >= 0) goto La9
            goto La8
        La4:
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 <= 0) goto La9
        La8:
            return r8
        La9:
            return r7
    }

    public final float d(float r2) {
            r1 = this;
            float r2 = r1.f(r2)
            z0.z0 r1 = r1.f82718j
            float r0 = r1.a()
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L12
            r0 = 0
            goto L16
        L12:
            float r0 = r1.a()
        L16:
            r1.o(r2)
            float r2 = r2 - r0
            return r2
    }

    public final p466x0.V<T> e() {
            r0 = this;
            z0.C0 r0 = r0.f82720m
            java.lang.Object r0 = r0.getValue()
            x0.V r0 = (p466x0.V) r0
            return r0
    }

    public final float f(float r3) {
            r2 = this;
            z0.z0 r0 = r2.f82718j
            float r1 = r0.a()
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto Le
            r0 = 0
            goto L12
        Le:
            float r0 = r0.a()
        L12:
            float r0 = r0 + r3
            x0.V r3 = r2.e()
            float r3 = r3.d()
            x0.V r2 = r2.e()
            float r2 = r2.e()
            float r2 = p425ui.j.g(r0, r3, r2)
            return r2
    }

    public final float g() {
            r1 = this;
            z0.z0 r1 = r1.f82718j
            float r0 = r1.a()
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L11
            float r1 = r1.a()
            return r1
        L11:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?"
            r1.<init>(r0)
            throw r1
    }

    public final void h(T r1) {
            r0 = this;
            z0.C0 r0 = r0.f82715g
            r0.setValue(r1)
            return
    }

    public final void i(T r1) {
            r0 = this;
            z0.C0 r0 = r0.l
            r0.setValue(r1)
            return
    }
}
