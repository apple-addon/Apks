package p074d6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements p074d6.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X5.n f56579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p276n6.l f56580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p178i6.n f56581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D1.v f56582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p138g6.c f56583e;

    /* JADX INFO: renamed from: d6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0659a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.graphics.drawable.Drawable f56584a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f56585b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Z5.f f56586c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f56587d;

        public C0659a(android.graphics.drawable.Drawable r1, boolean r2, Z5.f r3, java.lang.String r4) {
                r0 = this;
                r0.<init>()
                r0.f56584a = r1
                r0.f56585b = r2
                r0.f56586c = r3
                r0.f56587d = r4
                return
        }
    }

    public a(X5.n r1, p276n6.l r2, p178i6.n r3, D1.v r4) {
            r0 = this;
            r0.<init>()
            r0.f56579a = r1
            r0.f56580b = r2
            r0.f56581c = r3
            r0.f56582d = r4
            g6.c r2 = new g6.c
            r2.<init>(r1, r3, r4)
            r0.f56583e = r2
            return
    }

    public static final java.lang.Object b(p074d6.a r7, p052c6.m r8, X5.b r9, p178i6.g r10, java.lang.Object r11, p178i6.k r12, X5.c r13, p150gi.c r14) {
            r7.getClass()
            boolean r0 = r14 instanceof p074d6.b
            if (r0 == 0) goto L16
            r0 = r14
            d6.b r0 = (p074d6.b) r0
            int r1 = r0.f56598x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f56598x = r1
            goto L1b
        L16:
            d6.b r0 = new d6.b
            r0.<init>(r7, r14)
        L1b:
            java.lang.Object r14 = r0.f56597k
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f56598x
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L4f
            if (r2 != r3) goto L47
            int r7 = r0.f56596j
            X5.c r8 = r0.f56594g
            i6.k r9 = r0.f56593f
            java.lang.Object r10 = r0.f56592e
            i6.g r11 = r0.f56591d
            X5.b r12 = r0.f56590c
            c6.m r13 = r0.f56589b
            d6.a r2 = r0.f56588a
            p020ai.r.b(r14)
            r6 = r2
            r2 = r7
            r7 = r6
            r6 = r13
            r13 = r8
            r8 = r6
            r6 = r12
            r12 = r9
            r9 = r6
            r6 = r11
            r11 = r10
            r10 = r6
            goto La3
        L47:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L4f:
            p020ai.r.b(r14)
            r14 = 0
        L53:
            X5.n r2 = r7.f56579a
            java.util.List<Z5.i$a> r2 = r9.f25793e
            int r5 = r2.size()
            if (r14 >= r5) goto L71
            java.lang.Object r2 = r2.get(r14)
            Z5.i$a r2 = (Z5.i.a) r2
            Z5.b r2 = r2.a(r8, r12)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r2, r14)
            goto L72
        L71:
            r5 = r4
        L72:
            if (r5 == 0) goto Lc6
            java.lang.Object r14 = r5.getFirst()
            Z5.i r14 = (Z5.i) r14
            java.lang.Object r2 = r5.getSecond()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            int r2 = r2 + r3
            r13.getClass()
            r0.f56588a = r7
            r0.f56589b = r8
            r0.f56590c = r9
            r0.f56591d = r10
            r0.f56592e = r11
            r0.f56593f = r12
            r0.f56594g = r13
            r0.f56595h = r14
            r0.f56596j = r2
            r0.f56598x = r3
            java.lang.Object r14 = r14.a(r0)
            if (r14 != r1) goto La3
            return r1
        La3:
            Z5.g r14 = (Z5.g) r14
            r13.getClass()
            if (r14 == 0) goto Lc4
            d6.a$a r7 = new d6.a$a
            Z5.f r9 = r8.f36601c
            Z5.p r8 = r8.f36599a
            boolean r10 = r8 instanceof Z5.o
            if (r10 == 0) goto Lb7
            Z5.o r8 = (Z5.o) r8
            goto Lb8
        Lb7:
            r8 = r4
        Lb8:
            if (r8 == 0) goto Lbc
            java.lang.String r4 = r8.f28180c
        Lbc:
            android.graphics.drawable.BitmapDrawable r8 = r14.f28167a
            boolean r10 = r14.f28168b
            r7.<init>(r8, r10, r9, r4)
            return r7
        Lc4:
            r14 = r2
            goto L53
        Lc6:
            java.lang.String r7 = "Unable to create a decoder that supports: "
            java.lang.String r7 = G4.A.b(r11, r7)
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            throw r8
    }

    public static final java.lang.Object c(p074d6.a r24, p178i6.g r25, java.lang.Object r26, p178i6.k r27, X5.c r28, p150gi.c r29) {
            r0 = r24
            r1 = r29
            r0.getClass()
            boolean r2 = r1 instanceof p074d6.c
            if (r2 == 0) goto L1b
            r2 = r1
            d6.c r2 = (p074d6.c) r2
            int r3 = r2.l
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1b
            int r3 = r3 - r4
            r2.l = r3
        L19:
            r6 = r2
            goto L21
        L1b:
            d6.c r2 = new d6.c
            r2.<init>(r0, r1)
            goto L19
        L21:
            java.lang.Object r1 = r6.f56607j
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r6.l
            r8 = 3
            r9 = 2
            r3 = 1
            r10 = 0
            if (r2 == 0) goto L75
            if (r2 == r3) goto L56
            if (r2 == r9) goto L40
            if (r2 != r8) goto L38
            p020ai.r.b(r1)
            goto L1b2
        L38:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L40:
            kotlin.jvm.internal.F r2 = r6.f56603e
            java.lang.Object r0 = r6.f56602d
            kotlin.jvm.internal.F r0 = (kotlin.jvm.internal.F) r0
            java.lang.Object r3 = r6.f56601c
            X5.c r3 = (X5.c) r3
            i6.g r4 = r6.f56600b
            d6.a r5 = r6.f56599a
            p020ai.r.b(r1)     // Catch: java.lang.Throwable -> L53
            goto L10f
        L53:
            r0 = move-exception
            goto L1d3
        L56:
            kotlin.jvm.internal.F r0 = r6.f56606h
            kotlin.jvm.internal.F r2 = r6.f56605g
            kotlin.jvm.internal.F r3 = r6.f56604f
            kotlin.jvm.internal.F r4 = r6.f56603e
            java.lang.Object r5 = r6.f56602d
            X5.c r5 = (X5.c) r5
            java.lang.Object r11 = r6.f56601c
            i6.g r12 = r6.f56600b
            d6.a r13 = r6.f56599a
            p020ai.r.b(r1)     // Catch: java.lang.Throwable -> L53
            r17 = r3
            r20 = r4
            r21 = r5
            r19 = r11
            r15 = r13
            goto Ld5
        L75:
            kotlin.jvm.internal.F r11 = J3.C1367y.a(r1)
            r1 = r27
            r11.f62969a = r1
            kotlin.jvm.internal.F r12 = new kotlin.jvm.internal.F
            r12.<init>()
            X5.n r1 = r0.f56579a
            X5.b r1 = r1.f25841h
            r12.f62969a = r1
            kotlin.jvm.internal.F r13 = new kotlin.jvm.internal.F
            r13.<init>()
            i6.n r1 = r0.f56581c     // Catch: java.lang.Throwable -> L1d1
            T r2 = r11.f62969a     // Catch: java.lang.Throwable -> L1d1
            i6.k r2 = (p178i6.k) r2     // Catch: java.lang.Throwable -> L1d1
            i6.k r1 = r1.d(r2)     // Catch: java.lang.Throwable -> L1d1
            r11.f62969a = r1     // Catch: java.lang.Throwable -> L1d1
            r25.getClass()     // Catch: java.lang.Throwable -> L1d1
            T r1 = r12.f62969a     // Catch: java.lang.Throwable -> L1d1
            X5.b r1 = (X5.b) r1     // Catch: java.lang.Throwable -> L1d1
            T r2 = r11.f62969a     // Catch: java.lang.Throwable -> L1d1
            r4 = r2
            i6.k r4 = (p178i6.k) r4     // Catch: java.lang.Throwable -> L1d1
            r6.f56599a = r0     // Catch: java.lang.Throwable -> L1d1
            r2 = r25
            r6.f56600b = r2     // Catch: java.lang.Throwable -> L1d1
            r5 = r26
            r6.f56601c = r5     // Catch: java.lang.Throwable -> L1d1
            r14 = r28
            r6.f56602d = r14     // Catch: java.lang.Throwable -> L1d1
            r6.f56603e = r11     // Catch: java.lang.Throwable -> L1d1
            r6.f56604f = r12     // Catch: java.lang.Throwable -> L1d1
            r6.f56605g = r13     // Catch: java.lang.Throwable -> L1d1
            r6.f56606h = r13     // Catch: java.lang.Throwable -> L1d1
            r6.l = r3     // Catch: java.lang.Throwable -> L1d1
            r3 = r5
            r5 = r14
            java.lang.Object r1 = r0.d(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L1d1
            if (r1 != r7) goto Lc7
            goto L1b1
        Lc7:
            r15 = r24
            r19 = r26
            r21 = r28
            r20 = r11
            r17 = r12
            r0 = r13
            r2 = r0
            r12 = r25
        Ld5:
            r0.f62969a = r1     // Catch: java.lang.Throwable -> L53
            T r0 = r2.f62969a     // Catch: java.lang.Throwable -> L53
            r1 = r0
            c6.g r1 = (p052c6.g) r1     // Catch: java.lang.Throwable -> L53
            boolean r3 = r1 instanceof p052c6.m     // Catch: java.lang.Throwable -> L53
            if (r3 == 0) goto L11c
            Nj.C r0 = r12.f59608t     // Catch: java.lang.Throwable -> L53
            d6.d r14 = new d6.d     // Catch: java.lang.Throwable -> L53
            r22 = 0
            r16 = r2
            r18 = r12
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22)     // Catch: java.lang.Throwable -> L117
            r4 = r18
            r11 = r20
            r3 = r21
            r6.f56599a = r15     // Catch: java.lang.Throwable -> L53
            r6.f56600b = r4     // Catch: java.lang.Throwable -> L53
            r6.f56601c = r3     // Catch: java.lang.Throwable -> L53
            r6.f56602d = r11     // Catch: java.lang.Throwable -> L53
            r6.f56603e = r2     // Catch: java.lang.Throwable -> L53
            r6.f56604f = r10     // Catch: java.lang.Throwable -> L53
            r6.f56605g = r10     // Catch: java.lang.Throwable -> L53
            r6.f56606h = r10     // Catch: java.lang.Throwable -> L53
            r6.l = r9     // Catch: java.lang.Throwable -> L53
            java.lang.Object r1 = Nj.C1699g.f(r0, r14, r6)     // Catch: java.lang.Throwable -> L53
            if (r1 != r7) goto L10d
            goto L1b1
        L10d:
            r0 = r11
            r5 = r15
        L10f:
            d6.a$a r1 = (p074d6.a.C0659a) r1     // Catch: java.lang.Throwable -> L53
            r11 = r0
            r15 = r5
        L113:
            r21 = r3
            r12 = r4
            goto L139
        L117:
            r0 = move-exception
            r2 = r16
            goto L1d3
        L11c:
            r4 = r12
            r11 = r20
            r3 = r21
            boolean r1 = r1 instanceof p052c6.f     // Catch: java.lang.Throwable -> L53
            if (r1 == 0) goto L1c9
            d6.a$a r1 = new d6.a$a     // Catch: java.lang.Throwable -> L53
            r5 = r0
            c6.f r5 = (p052c6.f) r5     // Catch: java.lang.Throwable -> L53
            android.graphics.drawable.Drawable r5 = r5.f36574a     // Catch: java.lang.Throwable -> L53
            r9 = r0
            c6.f r9 = (p052c6.f) r9     // Catch: java.lang.Throwable -> L53
            boolean r9 = r9.f36575b     // Catch: java.lang.Throwable -> L53
            c6.f r0 = (p052c6.f) r0     // Catch: java.lang.Throwable -> L53
            Z5.f r0 = r0.f36576c     // Catch: java.lang.Throwable -> L53
            r1.<init>(r5, r9, r0, r10)     // Catch: java.lang.Throwable -> L53
            goto L113
        L139:
            T r0 = r2.f62969a
            boolean r2 = r0 instanceof p052c6.m
            if (r2 == 0) goto L142
            c6.m r0 = (p052c6.m) r0
            goto L143
        L142:
            r0 = r10
        L143:
            if (r0 == 0) goto L14c
            Z5.p r0 = r0.f36599a
            if (r0 == 0) goto L14c
            p276n6.g.a(r0)
        L14c:
            T r0 = r11.f62969a
            r19 = r0
            i6.k r19 = (p178i6.k) r19
            r6.f56599a = r10
            r6.f56600b = r10
            r6.f56601c = r10
            r6.f56602d = r10
            r6.f56603e = r10
            r6.f56604f = r10
            r6.f56605g = r10
            r6.f56606h = r10
            r6.l = r8
            r15.getClass()
            java.util.List<l6.c> r0 = r12.f59596g
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L170
            goto L1af
        L170:
            android.graphics.drawable.Drawable r2 = r1.f56584a
            boolean r3 = r2 instanceof android.graphics.drawable.BitmapDrawable
            if (r3 != 0) goto L195
            boolean r3 = r12.f59600k
            if (r3 != 0) goto L195
            D1.v r0 = r15.f56582d
            if (r0 == 0) goto L1af
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = r2.getCanonicalName()
            java.lang.String r3 = "allowConversionToBitmap=false, skipping transformations for type "
            r4 = 46
            java.lang.String r2 = J3.J.c(r4, r3, r2)
            java.lang.String r3 = "EngineInterceptor"
            r4 = 4
            r0.h(r3, r4, r2, r10)
            goto L1af
        L195:
            d6.h r16 = new d6.h
            r23 = 0
            r20 = r0
            r18 = r1
            r22 = r12
            r17 = r15
            r16.<init>(r17, r18, r19, r20, r21, r22, r23)
            r0 = r16
            r4 = r22
            Nj.C r1 = r4.f59609u
            java.lang.Object r0 = Nj.C1699g.f(r1, r0, r6)
            r1 = r0
        L1af:
            if (r1 != r7) goto L1b2
        L1b1:
            return r7
        L1b2:
            d6.a$a r1 = (p074d6.a.C0659a) r1
            android.graphics.drawable.Drawable r0 = r1.f56584a
            boolean r2 = r0 instanceof android.graphics.drawable.BitmapDrawable
            if (r2 == 0) goto L1bd
            r10 = r0
            android.graphics.drawable.BitmapDrawable r10 = (android.graphics.drawable.BitmapDrawable) r10
        L1bd:
            if (r10 == 0) goto L1c8
            android.graphics.Bitmap r0 = r10.getBitmap()
            if (r0 == 0) goto L1c8
            r0.prepareToDraw()
        L1c8:
            return r1
        L1c9:
            ai.n r0 = new ai.n     // Catch: java.lang.Throwable -> L53
            r0.<init>()     // Catch: java.lang.Throwable -> L53
            throw r0     // Catch: java.lang.Throwable -> L53
        L1cf:
            r2 = r13
            goto L1d3
        L1d1:
            r0 = move-exception
            goto L1cf
        L1d3:
            T r1 = r2.f62969a
            boolean r2 = r1 instanceof p052c6.m
            if (r2 == 0) goto L1dc
            r10 = r1
            c6.m r10 = (p052c6.m) r10
        L1dc:
            if (r10 == 0) goto L1e5
            Z5.p r1 = r10.f36599a
            if (r1 == 0) goto L1e5
            p276n6.g.a(r1)
        L1e5:
            throw r0
    }

    @Override // p074d6.i
    public final java.lang.Object a(p074d6.k r19, kotlin.coroutines.Continuation r20) {
            r18 = this;
            r1 = r18
            r7 = r19
            r0 = r20
            r9 = 1
            g6.c r2 = r1.f56583e
            boolean r3 = r0 instanceof p074d6.f
            if (r3 == 0) goto L1d
            r3 = r0
            d6.f r3 = (p074d6.f) r3
            int r4 = r3.f56631e
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L1d
            int r4 = r4 - r5
            r3.f56631e = r4
        L1b:
            r10 = r3
            goto L25
        L1d:
            d6.f r3 = new d6.f
            gi.c r0 = (p150gi.c) r0
            r3.<init>(r1, r0)
            goto L1b
        L25:
            java.lang.Object r0 = r10.f56629c
            fi.a r11 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r10.f56631e
            if (r3 == 0) goto L44
            if (r3 != r9) goto L3c
            d6.i$a r1 = r10.f56628b
            d6.a r2 = r10.f56627a
            p020ai.r.b(r0)     // Catch: java.lang.Throwable -> L37
            return r0
        L37:
            r0 = move-exception
            r7 = r1
            r1 = r2
            goto Ld0
        L3c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L44:
            p020ai.r.b(r0)
            i6.g r0 = r7.f56659d     // Catch: java.lang.Throwable -> Lcf
            java.lang.Object r3 = r0.f59591b     // Catch: java.lang.Throwable -> Lcf
            j6.g r4 = r7.f56660e     // Catch: java.lang.Throwable -> Lcf
            android.graphics.Bitmap$Config[] r5 = p276n6.g.f65741a     // Catch: java.lang.Throwable -> Lcf
            X5.c r5 = r7.f56661f     // Catch: java.lang.Throwable -> Lcf
            i6.n r6 = r1.f56581c     // Catch: java.lang.Throwable -> Lcf
            i6.k r6 = r6.c(r0, r4)     // Catch: java.lang.Throwable -> Lcf
            j6.f r8 = r6.f59640e     // Catch: java.lang.Throwable -> Lcf
            X5.n r12 = r1.f56579a     // Catch: java.lang.Throwable -> Lcf
            X5.b r12 = r12.f25841h     // Catch: java.lang.Throwable -> Lcf
            java.util.List<kotlin.Pair<f6.d<? extends java.lang.Object, ? extends java.lang.Object>, java.lang.Class<? extends java.lang.Object>>> r12 = r12.f25790b     // Catch: java.lang.Throwable -> Lcf
            int r13 = r12.size()     // Catch: java.lang.Throwable -> Lcf
            r14 = 0
        L64:
            if (r14 >= r13) goto L99
            java.lang.Object r15 = r12.get(r14)     // Catch: java.lang.Throwable -> La7
            kotlin.Pair r15 = (kotlin.Pair) r15     // Catch: java.lang.Throwable -> La7
            java.lang.Object r16 = r15.component1()     // Catch: java.lang.Throwable -> La7
            r17 = r9
            r9 = r16
            f6.d r9 = (p117f6.d) r9     // Catch: java.lang.Throwable -> La7
            java.lang.Object r15 = r15.component2()     // Catch: java.lang.Throwable -> La7
            java.lang.Class r15 = (java.lang.Class) r15     // Catch: java.lang.Throwable -> La7
            java.lang.Class r1 = r3.getClass()     // Catch: java.lang.Throwable -> La7
            boolean r1 = r15.isAssignableFrom(r1)     // Catch: java.lang.Throwable -> La7
            if (r1 == 0) goto L92
            java.lang.String r1 = "null cannot be cast to non-null type coil.map.Mapper<kotlin.Any, *>"
            kotlin.jvm.internal.l.e(r9, r1)     // Catch: java.lang.Throwable -> La7
            java.lang.Object r1 = r9.a(r3, r6)     // Catch: java.lang.Throwable -> La7
            if (r1 == 0) goto L92
            r3 = r1
        L92:
            int r14 = r14 + 1
            r1 = r18
            r9 = r17
            goto L64
        L99:
            r1 = r6
            r17 = r9
            g6.b$a r6 = r2.b(r0, r3, r1, r5)     // Catch: java.lang.Throwable -> La7
            if (r6 == 0) goto Lab
            g6.b$b r2 = r2.a(r0, r6, r4, r8)     // Catch: java.lang.Throwable -> La7
            goto Lac
        La7:
            r0 = move-exception
            r1 = r18
            goto Ld0
        Lab:
            r2 = 0
        Lac:
            if (r2 == 0) goto Lb3
            i6.o r0 = p138g6.c.c(r7, r0, r6, r2)     // Catch: java.lang.Throwable -> La7
            return r0
        Lb3:
            Nj.C r9 = r0.f59607s     // Catch: java.lang.Throwable -> La7
            r2 = r0
            d6.g r0 = new d6.g     // Catch: java.lang.Throwable -> La7
            r8 = 0
            r4 = r1
            r1 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> Lcf
            r10.f56627a = r1     // Catch: java.lang.Throwable -> Lcf
            r10.f56628b = r7     // Catch: java.lang.Throwable -> Lcf
            r2 = r17
            r10.f56631e = r2     // Catch: java.lang.Throwable -> Lcf
            java.lang.Object r0 = Nj.C1699g.f(r9, r0, r10)     // Catch: java.lang.Throwable -> Lcf
            if (r0 != r11) goto Lce
            return r11
        Lce:
            return r0
        Lcf:
            r0 = move-exception
        Ld0:
            boolean r2 = r0 instanceof java.util.concurrent.CancellationException
            if (r2 != 0) goto Ldf
            i6.n r1 = r1.f56581c
            i6.g r1 = r7.getRequest()
            i6.e r0 = p178i6.n.a(r1, r0)
            return r0
        Ldf:
            throw r0
    }

    public final java.lang.Object d(X5.b r18, p178i6.g r19, java.lang.Object r20, p178i6.k r21, X5.c r22, p150gi.c r23) {
            r17 = this;
            r0 = r23
            boolean r1 = r0 instanceof p074d6.e
            if (r1 == 0) goto L17
            r1 = r0
            d6.e r1 = (p074d6.e) r1
            int r2 = r1.l
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.l = r2
            r2 = r17
            goto L1e
        L17:
            d6.e r1 = new d6.e
            r2 = r17
            r1.<init>(r2, r0)
        L1e:
            java.lang.Object r0 = r1.f56625j
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r1.l
            r5 = 1
            r6 = 0
            if (r4 == 0) goto L51
            if (r4 != r5) goto L49
            int r2 = r1.f56624h
            X5.c r4 = r1.f56622f
            i6.k r7 = r1.f56621e
            java.lang.Object r8 = r1.f56620d
            i6.g r9 = r1.f56619c
            X5.b r10 = r1.f56618b
            d6.a r11 = r1.f56617a
            p020ai.r.b(r0)
            r16 = r11
            r11 = r1
            r1 = r9
            r9 = r2
            r2 = r16
            r16 = r8
            r8 = r4
            r4 = r16
            goto Ld6
        L49:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L51:
            p020ai.r.b(r0)
            r0 = 0
            r4 = r20
            r7 = r21
            r8 = r22
            r9 = r0
            r10 = r1
            r0 = r18
            r1 = r19
        L61:
            X5.n r11 = r2.f56579a
            java.util.List<kotlin.Pair<c6.h$a<? extends java.lang.Object>, java.lang.Class<? extends java.lang.Object>>> r11 = r0.f25792d
            int r12 = r11.size()
        L69:
            if (r9 >= r12) goto L9f
            java.lang.Object r13 = r11.get(r9)
            kotlin.Pair r13 = (kotlin.Pair) r13
            java.lang.Object r14 = r13.component1()
            c6.h$a r14 = (c6.h.a) r14
            java.lang.Object r13 = r13.component2()
            java.lang.Class r13 = (java.lang.Class) r13
            java.lang.Class r15 = r4.getClass()
            boolean r13 = r13.isAssignableFrom(r15)
            if (r13 == 0) goto L9c
            java.lang.String r13 = "null cannot be cast to non-null type coil.fetch.Fetcher.Factory<kotlin.Any>"
            kotlin.jvm.internal.l.e(r14, r13)
            c6.h r13 = r14.a(r4, r7)
            if (r13 == 0) goto L9c
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            kotlin.Pair r11 = new kotlin.Pair
            r11.<init>(r13, r9)
            goto La0
        L9c:
            int r9 = r9 + 1
            goto L69
        L9f:
            r11 = r6
        La0:
            if (r11 == 0) goto Lf5
            java.lang.Object r9 = r11.getFirst()
            c6.h r9 = (p052c6.h) r9
            java.lang.Object r11 = r11.getSecond()
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            int r11 = r11 + r5
            r8.getClass()
            r10.f56617a = r2
            r10.f56618b = r0
            r10.f56619c = r1
            r10.f56620d = r4
            r10.f56621e = r7
            r10.f56622f = r8
            r10.f56623g = r9
            r10.f56624h = r11
            r10.l = r5
            java.lang.Object r9 = r9.a(r10)
            if (r9 != r3) goto Lcf
            return r3
        Lcf:
            r16 = r10
            r10 = r0
            r0 = r9
            r9 = r11
            r11 = r16
        Ld6:
            r12 = r0
            c6.g r12 = (p052c6.g) r12
            r8.getClass()     // Catch: java.lang.Throwable -> Le3
            if (r12 == 0) goto Ldf
            return r12
        Ldf:
            r0 = r10
            r10 = r11
            goto L61
        Le3:
            r0 = move-exception
            boolean r1 = r12 instanceof p052c6.m
            if (r1 == 0) goto Leb
            r6 = r12
            c6.m r6 = (p052c6.m) r6
        Leb:
            if (r6 == 0) goto Lf4
            Z5.p r1 = r6.f36599a
            if (r1 == 0) goto Lf4
            p276n6.g.a(r1)
        Lf4:
            throw r0
        Lf5:
            java.lang.String r0 = "Unable to create a fetcher that supports: "
            java.lang.String r0 = G4.A.b(r4, r0)
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }
}
