package p330q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final android.graphics.PorterDuff.Mode f68739f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static p330q.N f68740g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final q.N.a f68741h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.WeakHashMap<android.content.Context, F.c0<android.content.res.ColorStateList>> f68742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.WeakHashMap<android.content.Context, F.C1112u<java.lang.ref.WeakReference<android.graphics.drawable.Drawable.ConstantState>>> f68743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.util.TypedValue f68744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f68745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p330q.C5731j.a f68746e;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends F.C1114w<java.lang.Integer, android.graphics.PorterDuffColorFilter> {
    }

    static {
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.SRC_IN
            p330q.N.f68739f = r0
            q.N$a r0 = new q.N$a
            r1 = 6
            r0.<init>(r1)
            p330q.N.f68741h = r0
            return
    }

    public N() {
            r2 = this;
            r2.<init>()
            java.util.WeakHashMap r0 = new java.util.WeakHashMap
            r1 = 0
            r0.<init>(r1)
            r2.f68743b = r0
            return
    }

    public static synchronized p330q.N b() {
            java.lang.Class<q.N> r0 = p330q.N.class
            monitor-enter(r0)
            q.N r1 = p330q.N.f68740g     // Catch: java.lang.Throwable -> Lf
            if (r1 != 0) goto L11
            q.N r1 = new q.N     // Catch: java.lang.Throwable -> Lf
            r1.<init>()     // Catch: java.lang.Throwable -> Lf
            p330q.N.f68740g = r1     // Catch: java.lang.Throwable -> Lf
            goto L11
        Lf:
            r1 = move-exception
            goto L15
        L11:
            q.N r1 = p330q.N.f68740g     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)
            return r1
        L15:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r1
    }

    public static synchronized android.graphics.PorterDuffColorFilter e(int r4, android.graphics.PorterDuff.Mode r5) {
            java.lang.Class<q.N> r0 = p330q.N.class
            monitor-enter(r0)
            q.N$a r1 = p330q.N.f68741h     // Catch: java.lang.Throwable -> L33
            r1.getClass()     // Catch: java.lang.Throwable -> L33
            r2 = 31
            int r3 = r2 + r4
            int r3 = r3 * r2
            int r2 = r5.hashCode()     // Catch: java.lang.Throwable -> L33
            int r2 = r2 + r3
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L33
            java.lang.Object r2 = r1.c(r2)     // Catch: java.lang.Throwable -> L33
            android.graphics.PorterDuffColorFilter r2 = (android.graphics.PorterDuffColorFilter) r2     // Catch: java.lang.Throwable -> L33
            if (r2 != 0) goto L35
            android.graphics.PorterDuffColorFilter r2 = new android.graphics.PorterDuffColorFilter     // Catch: java.lang.Throwable -> L33
            r2.<init>(r4, r5)     // Catch: java.lang.Throwable -> L33
            int r4 = r5.hashCode()     // Catch: java.lang.Throwable -> L33
            int r4 = r4 + r3
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L33
            java.lang.Object r4 = r1.d(r4, r2)     // Catch: java.lang.Throwable -> L33
            android.graphics.PorterDuffColorFilter r4 = (android.graphics.PorterDuffColorFilter) r4     // Catch: java.lang.Throwable -> L33
            goto L35
        L33:
            r4 = move-exception
            goto L37
        L35:
            monitor-exit(r0)
            return r2
        L37:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L33
            throw r4
    }

    public final android.graphics.drawable.Drawable a(android.content.Context r7, int r8) {
            r6 = this;
            android.util.TypedValue r0 = r6.f68744c
            if (r0 != 0) goto Lb
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            r6.f68744c = r0
        Lb:
            android.util.TypedValue r0 = r6.f68744c
            android.content.res.Resources r1 = r7.getResources()
            r2 = 1
            r1.getValue(r8, r0, r2)
            int r1 = r0.assetCookie
            long r1 = (long) r1
            r3 = 32
            long r1 = r1 << r3
            int r3 = r0.data
            long r3 = (long) r3
            long r1 = r1 | r3
            monitor-enter(r6)
            java.util.WeakHashMap<android.content.Context, F.u<java.lang.ref.WeakReference<android.graphics.drawable.Drawable$ConstantState>>> r3 = r6.f68743b     // Catch: java.lang.Throwable -> L47
            java.lang.Object r3 = r3.get(r7)     // Catch: java.lang.Throwable -> L47
            F.u r3 = (F.C1112u) r3     // Catch: java.lang.Throwable -> L47
            r4 = 0
            if (r3 != 0) goto L2d
            monitor-exit(r6)
            goto L4e
        L2d:
            java.lang.Object r5 = r3.b(r1)     // Catch: java.lang.Throwable -> L47
            java.lang.ref.WeakReference r5 = (java.lang.ref.WeakReference) r5     // Catch: java.lang.Throwable -> L47
            if (r5 == 0) goto L4d
            java.lang.Object r5 = r5.get()     // Catch: java.lang.Throwable -> L47
            android.graphics.drawable.Drawable$ConstantState r5 = (android.graphics.drawable.Drawable.ConstantState) r5     // Catch: java.lang.Throwable -> L47
            if (r5 == 0) goto L4a
            android.content.res.Resources r3 = r7.getResources()     // Catch: java.lang.Throwable -> L47
            android.graphics.drawable.Drawable r4 = r5.newDrawable(r3)     // Catch: java.lang.Throwable -> L47
            monitor-exit(r6)
            goto L4e
        L47:
            r7 = move-exception
            goto Lce
        L4a:
            r3.j(r1)     // Catch: java.lang.Throwable -> L47
        L4d:
            monitor-exit(r6)
        L4e:
            if (r4 == 0) goto L51
            return r4
        L51:
            q.j$a r3 = r6.f68746e
            r4 = 0
            if (r3 != 0) goto L57
            goto L9a
        L57:
            r3 = 2131231431(0x7f0802c7, float:1.8078943E38)
            if (r8 != r3) goto L74
            android.graphics.drawable.LayerDrawable r4 = new android.graphics.drawable.LayerDrawable
            r8 = 2131231430(0x7f0802c6, float:1.807894E38)
            android.graphics.drawable.Drawable r8 = r6.d(r7, r8)
            r3 = 2131231432(0x7f0802c8, float:1.8078945E38)
            android.graphics.drawable.Drawable r3 = r6.d(r7, r3)
            android.graphics.drawable.Drawable[] r8 = new android.graphics.drawable.Drawable[]{r8, r3}
            r4.<init>(r8)
            goto L9a
        L74:
            r3 = 2131231466(0x7f0802ea, float:1.8079014E38)
            if (r8 != r3) goto L81
            r8 = 2131165243(0x7f07003b, float:1.7944698E38)
            android.graphics.drawable.LayerDrawable r4 = p330q.C5731j.a.c(r6, r7, r8)
            goto L9a
        L81:
            r3 = 2131231465(0x7f0802e9, float:1.8079012E38)
            if (r8 != r3) goto L8e
            r8 = 2131165244(0x7f07003c, float:1.79447E38)
            android.graphics.drawable.LayerDrawable r4 = p330q.C5731j.a.c(r6, r7, r8)
            goto L9a
        L8e:
            r3 = 2131231467(0x7f0802eb, float:1.8079016E38)
            if (r8 != r3) goto L9a
            r8 = 2131165245(0x7f07003d, float:1.7944702E38)
            android.graphics.drawable.LayerDrawable r4 = p330q.C5731j.a.c(r6, r7, r8)
        L9a:
            if (r4 == 0) goto Lcd
            int r8 = r0.changingConfigurations
            r4.setChangingConfigurations(r8)
            monitor-enter(r6)
            android.graphics.drawable.Drawable$ConstantState r8 = r4.getConstantState()     // Catch: java.lang.Throwable -> Lbd
            if (r8 == 0) goto Lc9
            java.util.WeakHashMap<android.content.Context, F.u<java.lang.ref.WeakReference<android.graphics.drawable.Drawable$ConstantState>>> r0 = r6.f68743b     // Catch: java.lang.Throwable -> Lbd
            java.lang.Object r0 = r0.get(r7)     // Catch: java.lang.Throwable -> Lbd
            F.u r0 = (F.C1112u) r0     // Catch: java.lang.Throwable -> Lbd
            if (r0 != 0) goto Lbf
            F.u r0 = new F.u     // Catch: java.lang.Throwable -> Lbd
            r0.<init>()     // Catch: java.lang.Throwable -> Lbd
            java.util.WeakHashMap<android.content.Context, F.u<java.lang.ref.WeakReference<android.graphics.drawable.Drawable$ConstantState>>> r3 = r6.f68743b     // Catch: java.lang.Throwable -> Lbd
            r3.put(r7, r0)     // Catch: java.lang.Throwable -> Lbd
            goto Lbf
        Lbd:
            r7 = move-exception
            goto Lcb
        Lbf:
            java.lang.ref.WeakReference r7 = new java.lang.ref.WeakReference     // Catch: java.lang.Throwable -> Lbd
            r7.<init>(r8)     // Catch: java.lang.Throwable -> Lbd
            r0.i(r1, r7)     // Catch: java.lang.Throwable -> Lbd
            monitor-exit(r6)
            goto Lca
        Lc9:
            monitor-exit(r6)
        Lca:
            return r4
        Lcb:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Lbd
            throw r7
        Lcd:
            return r4
        Lce:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L47
            throw r7
    }

    public final synchronized android.graphics.drawable.Drawable c(int r3, android.content.Context r4, boolean r5) {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.f68745d     // Catch: java.lang.Throwable -> L37
            if (r0 == 0) goto L6
            goto L26
        L6:
            r0 = 1
            r2.f68745d = r0     // Catch: java.lang.Throwable -> L37
            r0 = 2131231493(0x7f080305, float:1.8079069E38)
            android.graphics.drawable.Drawable r0 = r2.d(r4, r0)     // Catch: java.lang.Throwable -> L37
            if (r0 == 0) goto L40
            boolean r1 = r0 instanceof p451w5.f     // Catch: java.lang.Throwable -> L37
            if (r1 != 0) goto L26
            java.lang.Class r0 = r0.getClass()     // Catch: java.lang.Throwable -> L37
            java.lang.String r0 = r0.getName()     // Catch: java.lang.Throwable -> L37
            java.lang.String r1 = "android.graphics.drawable.VectorDrawable"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L37
            if (r0 == 0) goto L40
        L26:
            android.graphics.drawable.Drawable r0 = r2.a(r4, r3)     // Catch: java.lang.Throwable -> L37
            if (r0 != 0) goto L30
            android.graphics.drawable.Drawable r0 = r4.getDrawable(r3)     // Catch: java.lang.Throwable -> L37
        L30:
            if (r0 == 0) goto L39
            android.graphics.drawable.Drawable r0 = r2.g(r4, r3, r5, r0)     // Catch: java.lang.Throwable -> L37
            goto L39
        L37:
            r3 = move-exception
            goto L4b
        L39:
            if (r0 == 0) goto L3e
            p330q.F.a(r0)     // Catch: java.lang.Throwable -> L37
        L3e:
            monitor-exit(r2)
            return r0
        L40:
            r3 = 0
            r2.f68745d = r3     // Catch: java.lang.Throwable -> L37
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L37
            java.lang.String r4 = "This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat."
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L37
            throw r3     // Catch: java.lang.Throwable -> L37
        L4b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L37
            throw r3
    }

    public final synchronized android.graphics.drawable.Drawable d(android.content.Context r2, int r3) {
            r1 = this;
            monitor-enter(r1)
            r0 = 0
            android.graphics.drawable.Drawable r2 = r1.c(r3, r2, r0)     // Catch: java.lang.Throwable -> L8
            monitor-exit(r1)
            return r2
        L8:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8
            throw r2
    }

    public final synchronized android.content.res.ColorStateList f(android.content.Context r4, int r5) {
            r3 = this;
            monitor-enter(r3)
            java.util.WeakHashMap<android.content.Context, F.c0<android.content.res.ColorStateList>> r0 = r3.f68742a     // Catch: java.lang.Throwable -> L47
            r1 = 0
            if (r0 == 0) goto L15
            java.lang.Object r0 = r0.get(r4)     // Catch: java.lang.Throwable -> L47
            F.c0 r0 = (F.c0) r0     // Catch: java.lang.Throwable -> L47
            if (r0 == 0) goto L15
            java.lang.Object r0 = r0.e(r5)     // Catch: java.lang.Throwable -> L47
            android.content.res.ColorStateList r0 = (android.content.res.ColorStateList) r0     // Catch: java.lang.Throwable -> L47
            goto L16
        L15:
            r0 = r1
        L16:
            if (r0 != 0) goto L49
            q.j$a r0 = r3.f68746e     // Catch: java.lang.Throwable -> L47
            if (r0 != 0) goto L1d
            goto L21
        L1d:
            android.content.res.ColorStateList r1 = r0.d(r4, r5)     // Catch: java.lang.Throwable -> L47
        L21:
            if (r1 == 0) goto L45
            java.util.WeakHashMap<android.content.Context, F.c0<android.content.res.ColorStateList>> r0 = r3.f68742a     // Catch: java.lang.Throwable -> L47
            if (r0 != 0) goto L2e
            java.util.WeakHashMap r0 = new java.util.WeakHashMap     // Catch: java.lang.Throwable -> L47
            r0.<init>()     // Catch: java.lang.Throwable -> L47
            r3.f68742a = r0     // Catch: java.lang.Throwable -> L47
        L2e:
            java.util.WeakHashMap<android.content.Context, F.c0<android.content.res.ColorStateList>> r0 = r3.f68742a     // Catch: java.lang.Throwable -> L47
            java.lang.Object r0 = r0.get(r4)     // Catch: java.lang.Throwable -> L47
            F.c0 r0 = (F.c0) r0     // Catch: java.lang.Throwable -> L47
            if (r0 != 0) goto L42
            F.c0 r0 = new F.c0     // Catch: java.lang.Throwable -> L47
            r0.<init>()     // Catch: java.lang.Throwable -> L47
            java.util.WeakHashMap<android.content.Context, F.c0<android.content.res.ColorStateList>> r2 = r3.f68742a     // Catch: java.lang.Throwable -> L47
            r2.put(r4, r0)     // Catch: java.lang.Throwable -> L47
        L42:
            r0.a(r5, r1)     // Catch: java.lang.Throwable -> L47
        L45:
            r0 = r1
            goto L49
        L47:
            r4 = move-exception
            goto L4b
        L49:
            monitor-exit(r3)
            return r0
        L4b:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L47
            throw r4
    }

    public final android.graphics.drawable.Drawable g(android.content.Context r8, int r9, boolean r10, android.graphics.drawable.Drawable r11) {
            r7 = this;
            android.content.res.ColorStateList r0 = r7.f(r8, r9)
            r1 = 0
            if (r0 == 0) goto L20
            android.graphics.drawable.Drawable r8 = r11.mutate()
            r8.setTintList(r0)
            q.j$a r7 = r7.f68746e
            if (r7 != 0) goto L13
            goto L1a
        L13:
            r7 = 2131231480(0x7f0802f8, float:1.8079042E38)
            if (r9 != r7) goto L1a
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.MULTIPLY
        L1a:
            if (r1 == 0) goto L1f
            r8.setTintMode(r1)
        L1f:
            return r8
        L20:
            q.j$a r0 = r7.f68746e
            if (r0 == 0) goto L94
            r0 = 2131231475(0x7f0802f3, float:1.8079032E38)
            r2 = 16908301(0x102000d, float:2.3877265E-38)
            r3 = 16908303(0x102000f, float:2.387727E-38)
            r4 = 16908288(0x1020000, float:2.387723E-38)
            r5 = 2130968913(0x7f040151, float:1.7546493E38)
            r6 = 2130968915(0x7f040153, float:1.7546497E38)
            if (r9 != r0) goto L5e
            r7 = r11
            android.graphics.drawable.LayerDrawable r7 = (android.graphics.drawable.LayerDrawable) r7
            android.graphics.drawable.Drawable r9 = r7.findDrawableByLayerId(r4)
            int r10 = p330q.S.c(r8, r6)
            android.graphics.PorterDuff$Mode r0 = p330q.C5731j.f68838b
            p330q.C5731j.a.e(r9, r10, r0)
            android.graphics.drawable.Drawable r9 = r7.findDrawableByLayerId(r3)
            int r10 = p330q.S.c(r8, r6)
            p330q.C5731j.a.e(r9, r10, r0)
            android.graphics.drawable.Drawable r7 = r7.findDrawableByLayerId(r2)
            int r8 = p330q.S.c(r8, r5)
            p330q.C5731j.a.e(r7, r8, r0)
            return r11
        L5e:
            r0 = 2131231466(0x7f0802ea, float:1.8079014E38)
            if (r9 == r0) goto L6d
            r0 = 2131231465(0x7f0802e9, float:1.8079012E38)
            if (r9 == r0) goto L6d
            r0 = 2131231467(0x7f0802eb, float:1.8079016E38)
            if (r9 != r0) goto L94
        L6d:
            r7 = r11
            android.graphics.drawable.LayerDrawable r7 = (android.graphics.drawable.LayerDrawable) r7
            android.graphics.drawable.Drawable r9 = r7.findDrawableByLayerId(r4)
            int r10 = p330q.S.b(r8, r6)
            android.graphics.PorterDuff$Mode r0 = p330q.C5731j.f68838b
            p330q.C5731j.a.e(r9, r10, r0)
            android.graphics.drawable.Drawable r9 = r7.findDrawableByLayerId(r3)
            int r10 = p330q.S.c(r8, r5)
            p330q.C5731j.a.e(r9, r10, r0)
            android.graphics.drawable.Drawable r7 = r7.findDrawableByLayerId(r2)
            int r8 = p330q.S.c(r8, r5)
            p330q.C5731j.a.e(r7, r8, r0)
            return r11
        L94:
            q.j$a r7 = r7.f68746e
            r0 = 0
            if (r7 == 0) goto Lfa
            android.graphics.PorterDuff$Mode r2 = p330q.C5731j.f68838b
            int[] r3 = r7.f68841a
            boolean r3 = p330q.C5731j.a.a(r9, r3)
            r4 = 1
            r5 = -1
            if (r3 == 0) goto Lab
            r7 = 2130968915(0x7f040153, float:1.7546497E38)
        La8:
            r3 = r4
        La9:
            r9 = r5
            goto Le3
        Lab:
            int[] r3 = r7.f68843c
            boolean r3 = p330q.C5731j.a.a(r9, r3)
            if (r3 == 0) goto Lb7
            r7 = 2130968913(0x7f040151, float:1.7546493E38)
            goto La8
        Lb7:
            int[] r7 = r7.f68844d
            boolean r7 = p330q.C5731j.a.a(r9, r7)
            r3 = 16842801(0x1010031, float:2.3693695E-38)
            if (r7 == 0) goto Lc6
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.MULTIPLY
        Lc4:
            r7 = r3
            goto La8
        Lc6:
            r7 = 2131231452(0x7f0802dc, float:1.8078985E38)
            if (r9 != r7) goto Lda
            r7 = 1109603123(0x42233333, float:40.8)
            int r7 = java.lang.Math.round(r7)
            r9 = 16842800(0x1010030, float:2.3693693E-38)
            r3 = r9
            r9 = r7
            r7 = r3
            r3 = r4
            goto Le3
        Lda:
            r7 = 2131231434(0x7f0802ca, float:1.8078949E38)
            if (r9 != r7) goto Le0
            goto Lc4
        Le0:
            r7 = r0
            r3 = r7
            goto La9
        Le3:
            if (r3 == 0) goto Lfa
            android.graphics.drawable.Drawable r0 = r11.mutate()
            int r7 = p330q.S.c(r8, r7)
            android.graphics.PorterDuffColorFilter r7 = p330q.C5731j.c(r7, r2)
            r0.setColorFilter(r7)
            if (r9 == r5) goto Lf9
            r0.setAlpha(r9)
        Lf9:
            r0 = r4
        Lfa:
            if (r0 != 0) goto Lff
            if (r10 == 0) goto Lff
            return r1
        Lff:
            return r11
    }
}
