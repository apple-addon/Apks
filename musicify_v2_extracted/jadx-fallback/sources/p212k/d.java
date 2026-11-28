package p212k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class d extends androidx.fragment.app.ActivityC2871t implements p212k.e {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public p212k.h f61550c0;

    public d() {
            r3 = this;
            r3.<init>()
            k5.d r0 = r3.f57007d
            k5.c r0 = r0.f61877b
            k.b r1 = new k.b
            r1.<init>(r3)
            java.lang.String r2 = "androidx:appcompat"
            r0.c(r2, r1)
            k.c r0 = new k.c
            r0.<init>(r3)
            r3.J(r0)
            return
    }

    public final p212k.f O() {
            r2 = this;
            k.h r0 = r2.f61550c0
            if (r0 != 0) goto Le
            k.f$c r0 = p212k.f.f61551a
            k.h r0 = new k.h
            r1 = 0
            r0.<init>(r2, r1, r2, r2)
            r2.f61550c0 = r0
        Le:
            k.h r2 = r2.f61550c0
            return r2
    }

    public final p212k.a P() {
            r0 = this;
            k.f r0 = r0.O()
            k.h r0 = (p212k.h) r0
            r0.G()
            k.a r0 = r0.f61580L
            return r0
    }

    public final void Q() {
            r1 = this;
            android.view.Window r0 = r1.getWindow()
            android.view.View r0 = r0.getDecorView()
            Jc.a.e(r0, r1)
            android.view.Window r0 = r1.getWindow()
            android.view.View r0 = r0.getDecorView()
            D1.v.k(r0, r1)
            android.view.Window r0 = r1.getWindow()
            android.view.View r0 = r0.getDecorView()
            W.K.h(r0, r1)
            android.view.Window r0 = r1.getWindow()
            android.view.View r0 = r0.getDecorView()
            Ei.N.h(r0, r1)
            return
    }

    public boolean R() {
            r3 = this;
            android.content.Intent r0 = p215k2.i.b(r3)
            if (r0 == 0) goto L45
            boolean r1 = r3.shouldUpRecreateTask(r0)
            if (r1 == 0) goto L40
            k2.x r0 = new k2.x
            r0.<init>(r3)
            android.content.Intent r1 = p215k2.i.b(r3)
            if (r1 != 0) goto L1b
            android.content.Intent r1 = p215k2.i.b(r3)
        L1b:
            if (r1 == 0) goto L35
            android.content.ComponentName r2 = r1.getComponent()
            if (r2 != 0) goto L2d
            android.content.Context r2 = r0.f61838b
            android.content.pm.PackageManager r2 = r2.getPackageManager()
            android.content.ComponentName r2 = r1.resolveActivity(r2)
        L2d:
            r0.e(r2)
            java.util.ArrayList<android.content.Intent> r2 = r0.f61837a
            r2.add(r1)
        L35:
            r0.f()
            r3.finishAffinity()     // Catch: java.lang.IllegalStateException -> L3c
            goto L43
        L3c:
            r3.finish()
            goto L43
        L40:
            r3.H(r0)
        L43:
            r3 = 1
            return r3
        L45:
            r3 = 0
            return r3
    }

    @Override // p089e.i, android.app.Activity
    public final void addContentView(android.view.View r1, android.view.ViewGroup.LayoutParams r2) {
            r0 = this;
            r0.Q()
            k.f r0 = r0.O()
            r0.c(r1, r2)
            return
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(android.content.Context r9) {
            r8 = this;
            k.f r0 = r8.O()
            k.h r0 = (p212k.h) r0
            r1 = 1
            r0.f61608r0 = r1
            int r2 = r0.f61612v0
            r3 = -100
            if (r2 == r3) goto L10
            goto L12
        L10:
            int r2 = p212k.f.f61552b
        L12:
            int r0 = r0.I(r9, r2)
            boolean r2 = p212k.f.i(r9)
            if (r2 == 0) goto L7f
            boolean r2 = p212k.f.i(r9)
            if (r2 != 0) goto L23
            goto L7f
        L23:
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 33
            if (r2 < r3) goto L39
            boolean r2 = p212k.f.f61556f
            if (r2 != 0) goto L7f
            k.f$c r2 = p212k.f.f61551a
            com.google.android.exoplayer2.offline.a r3 = new com.google.android.exoplayer2.offline.a
            r4 = 1
            r3.<init>(r9, r4)
            r2.execute(r3)
            goto L7f
        L39:
            java.lang.Object r2 = p212k.f.f61559j
            monitor-enter(r2)
            r2.f r3 = p212k.f.f61553c     // Catch: java.lang.Throwable -> L4f
            if (r3 != 0) goto L64
            r2.f r3 = p212k.f.f61554d     // Catch: java.lang.Throwable -> L4f
            if (r3 != 0) goto L51
            java.lang.String r3 = p215k2.e.b(r9)     // Catch: java.lang.Throwable -> L4f
            r2.f r3 = p352r2.f.a(r3)     // Catch: java.lang.Throwable -> L4f
            p212k.f.f61554d = r3     // Catch: java.lang.Throwable -> L4f
            goto L51
        L4f:
            r8 = move-exception
            goto L7d
        L51:
            r2.f r3 = p212k.f.f61554d     // Catch: java.lang.Throwable -> L4f
            r2.h r3 = r3.f74669a     // Catch: java.lang.Throwable -> L4f
            android.os.LocaleList r3 = r3.f74671a     // Catch: java.lang.Throwable -> L4f
            boolean r3 = r3.isEmpty()     // Catch: java.lang.Throwable -> L4f
            if (r3 == 0) goto L5f
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L4f
            goto L7f
        L5f:
            r2.f r3 = p212k.f.f61554d     // Catch: java.lang.Throwable -> L4f
            p212k.f.f61553c = r3     // Catch: java.lang.Throwable -> L4f
            goto L7b
        L64:
            r2.f r4 = p212k.f.f61554d     // Catch: java.lang.Throwable -> L4f
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> L4f
            if (r3 != 0) goto L7b
            r2.f r3 = p212k.f.f61553c     // Catch: java.lang.Throwable -> L4f
            p212k.f.f61554d = r3     // Catch: java.lang.Throwable -> L4f
            r2.h r3 = r3.f74669a     // Catch: java.lang.Throwable -> L4f
            android.os.LocaleList r3 = r3.f74671a     // Catch: java.lang.Throwable -> L4f
            java.lang.String r3 = r3.toLanguageTags()     // Catch: java.lang.Throwable -> L4f
            p215k2.e.a(r9, r3)     // Catch: java.lang.Throwable -> L4f
        L7b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L4f
            goto L7f
        L7d:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L4f
            throw r8
        L7f:
            r2.f r2 = p212k.h.v(r9)
            boolean r3 = r9 instanceof android.view.ContextThemeWrapper
            r4 = 0
            r5 = 0
            if (r3 == 0) goto L95
            android.content.res.Configuration r3 = p212k.h.z(r9, r0, r2, r5, r4)
            r6 = r9
            android.view.ContextThemeWrapper r6 = (android.view.ContextThemeWrapper) r6     // Catch: java.lang.IllegalStateException -> L95
            r6.applyOverrideConfiguration(r3)     // Catch: java.lang.IllegalStateException -> L95
            goto L1e5
        L95:
            boolean r3 = r9 instanceof p289o.d
            if (r3 == 0) goto La5
            android.content.res.Configuration r3 = p212k.h.z(r9, r0, r2, r5, r4)
            r4 = r9
            o.d r4 = (p289o.d) r4     // Catch: java.lang.IllegalStateException -> La5
            r4.a(r3)     // Catch: java.lang.IllegalStateException -> La5
            goto L1e5
        La5:
            boolean r3 = p212k.h.f61568M0
            if (r3 != 0) goto Lab
            goto L1e5
        Lab:
            android.content.res.Configuration r3 = new android.content.res.Configuration
            r3.<init>()
            r4 = -1
            r3.uiMode = r4
            r4 = 0
            r3.fontScale = r4
            android.content.Context r3 = r9.createConfigurationContext(r3)
            android.content.res.Resources r3 = r3.getResources()
            android.content.res.Configuration r3 = r3.getConfiguration()
            android.content.res.Resources r6 = r9.getResources()
            android.content.res.Configuration r6 = r6.getConfiguration()
            int r7 = r6.uiMode
            r3.uiMode = r7
            boolean r7 = r3.equals(r6)
            if (r7 != 0) goto L1c8
            android.content.res.Configuration r5 = new android.content.res.Configuration
            r5.<init>()
            r5.fontScale = r4
            int r4 = r3.diff(r6)
            if (r4 != 0) goto Le3
            goto L1c8
        Le3:
            float r4 = r3.fontScale
            float r7 = r6.fontScale
            int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r4 == 0) goto Led
            r5.fontScale = r7
        Led:
            int r4 = r3.mcc
            int r7 = r6.mcc
            if (r4 == r7) goto Lf5
            r5.mcc = r7
        Lf5:
            int r4 = r3.mnc
            int r7 = r6.mnc
            if (r4 == r7) goto Lfd
            r5.mnc = r7
        Lfd:
            k.h.f.a(r3, r6, r5)
            int r4 = r3.touchscreen
            int r7 = r6.touchscreen
            if (r4 == r7) goto L108
            r5.touchscreen = r7
        L108:
            int r4 = r3.keyboard
            int r7 = r6.keyboard
            if (r4 == r7) goto L110
            r5.keyboard = r7
        L110:
            int r4 = r3.keyboardHidden
            int r7 = r6.keyboardHidden
            if (r4 == r7) goto L118
            r5.keyboardHidden = r7
        L118:
            int r4 = r3.navigation
            int r7 = r6.navigation
            if (r4 == r7) goto L120
            r5.navigation = r7
        L120:
            int r4 = r3.navigationHidden
            int r7 = r6.navigationHidden
            if (r4 == r7) goto L128
            r5.navigationHidden = r7
        L128:
            int r4 = r3.orientation
            int r7 = r6.orientation
            if (r4 == r7) goto L130
            r5.orientation = r7
        L130:
            int r4 = r3.screenLayout
            r4 = r4 & 15
            int r7 = r6.screenLayout
            r7 = r7 & 15
            if (r4 == r7) goto L13f
            int r4 = r5.screenLayout
            r4 = r4 | r7
            r5.screenLayout = r4
        L13f:
            int r4 = r3.screenLayout
            r4 = r4 & 192(0xc0, float:2.69E-43)
            int r7 = r6.screenLayout
            r7 = r7 & 192(0xc0, float:2.69E-43)
            if (r4 == r7) goto L14e
            int r4 = r5.screenLayout
            r4 = r4 | r7
            r5.screenLayout = r4
        L14e:
            int r4 = r3.screenLayout
            r4 = r4 & 48
            int r7 = r6.screenLayout
            r7 = r7 & 48
            if (r4 == r7) goto L15d
            int r4 = r5.screenLayout
            r4 = r4 | r7
            r5.screenLayout = r4
        L15d:
            int r4 = r3.screenLayout
            r4 = r4 & 768(0x300, float:1.076E-42)
            int r7 = r6.screenLayout
            r7 = r7 & 768(0x300, float:1.076E-42)
            if (r4 == r7) goto L16c
            int r4 = r5.screenLayout
            r4 = r4 | r7
            r5.screenLayout = r4
        L16c:
            int r4 = r3.colorMode
            r4 = r4 & 3
            int r7 = r6.colorMode
            r7 = r7 & 3
            if (r4 == r7) goto L17b
            int r4 = r5.colorMode
            r4 = r4 | r7
            r5.colorMode = r4
        L17b:
            int r4 = r3.colorMode
            r4 = r4 & 12
            int r7 = r6.colorMode
            r7 = r7 & 12
            if (r4 == r7) goto L18a
            int r4 = r5.colorMode
            r4 = r4 | r7
            r5.colorMode = r4
        L18a:
            int r4 = r3.uiMode
            r4 = r4 & 15
            int r7 = r6.uiMode
            r7 = r7 & 15
            if (r4 == r7) goto L199
            int r4 = r5.uiMode
            r4 = r4 | r7
            r5.uiMode = r4
        L199:
            int r4 = r3.uiMode
            r4 = r4 & 48
            int r7 = r6.uiMode
            r7 = r7 & 48
            if (r4 == r7) goto L1a8
            int r4 = r5.uiMode
            r4 = r4 | r7
            r5.uiMode = r4
        L1a8:
            int r4 = r3.screenWidthDp
            int r7 = r6.screenWidthDp
            if (r4 == r7) goto L1b0
            r5.screenWidthDp = r7
        L1b0:
            int r4 = r3.screenHeightDp
            int r7 = r6.screenHeightDp
            if (r4 == r7) goto L1b8
            r5.screenHeightDp = r7
        L1b8:
            int r4 = r3.smallestScreenWidthDp
            int r7 = r6.smallestScreenWidthDp
            if (r4 == r7) goto L1c0
            r5.smallestScreenWidthDp = r7
        L1c0:
            int r3 = r3.densityDpi
            int r4 = r6.densityDpi
            if (r3 == r4) goto L1c8
            r5.densityDpi = r4
        L1c8:
            android.content.res.Configuration r0 = p212k.h.z(r9, r0, r2, r5, r1)
            o.d r1 = new o.d
            r2 = 2132083592(0x7f150388, float:1.980733E38)
            r1.<init>(r9, r2)
            r1.a(r0)
            android.content.res.Resources$Theme r9 = r9.getTheme()     // Catch: java.lang.NullPointerException -> L1e4
            if (r9 == 0) goto L1e4
            android.content.res.Resources$Theme r9 = r1.getTheme()
            r9.rebase()
        L1e4:
            r9 = r1
        L1e5:
            super.attachBaseContext(r9)
            return
    }

    @Override // android.app.Activity
    public final void closeOptionsMenu() {
            r3 = this;
            k.a r0 = r3.P()
            android.view.Window r1 = r3.getWindow()
            r2 = 0
            boolean r1 = r1.hasFeature(r2)
            if (r1 == 0) goto L1a
            if (r0 == 0) goto L17
            boolean r0 = r0.a()
            if (r0 != 0) goto L1a
        L17:
            super.closeOptionsMenu()
        L1a:
            return
    }

    @Override // p215k2.f, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(android.view.KeyEvent r4) {
            r3 = this;
            int r0 = r4.getKeyCode()
            k.a r1 = r3.P()
            r2 = 82
            if (r0 != r2) goto L16
            if (r1 == 0) goto L16
            boolean r0 = r1.j(r4)
            if (r0 == 0) goto L16
            r3 = 1
            return r3
        L16:
            boolean r3 = super.dispatchKeyEvent(r4)
            return r3
    }

    @Override // android.app.Activity
    public final <T extends android.view.View> T findViewById(int r1) {
            r0 = this;
            k.f r0 = r0.O()
            android.view.View r0 = r0.e(r1)
            return r0
    }

    public void g(p289o.b r1) {
            r0 = this;
            return
    }

    @Override // android.app.Activity
    public final android.view.MenuInflater getMenuInflater() {
            r2 = this;
            k.f r2 = r2.O()
            k.h r2 = (p212k.h) r2
            o.g r0 = r2.f61581M
            if (r0 != 0) goto L1f
            r2.G()
            o.g r0 = new o.g
            k.a r1 = r2.f61580L
            if (r1 == 0) goto L18
            android.content.Context r1 = r1.e()
            goto L1a
        L18:
            android.content.Context r1 = r2.l
        L1a:
            r0.<init>(r1)
            r2.f61581M = r0
        L1f:
            o.g r2 = r2.f61581M
            return r2
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final android.content.res.Resources getResources() {
            r1 = this;
            int r0 = p330q.c0.f68808a
            android.content.res.Resources r1 = super.getResources()
            return r1
    }

    @Override // android.app.Activity
    public final void invalidateOptionsMenu() {
            r0 = this;
            k.f r0 = r0.O()
            r0.h()
            return
    }

    @Override // p089e.i, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(android.content.res.Configuration r4) {
            r3 = this;
            super.onConfigurationChanged(r4)
            k.f r3 = r3.O()
            k.h r3 = (p212k.h) r3
            boolean r4 = r3.f61598i0
            if (r4 == 0) goto L1b
            boolean r4 = r3.f61592c0
            if (r4 == 0) goto L1b
            r3.G()
            k.a r4 = r3.f61580L
            if (r4 == 0) goto L1b
            r4.g()
        L1b:
            q.j r4 = p330q.C5731j.a()
            android.content.Context r0 = r3.l
            monitor-enter(r4)
            q.N r1 = r4.f68840a     // Catch: java.lang.Throwable -> L4f
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L4f
            java.util.WeakHashMap<android.content.Context, F.u<java.lang.ref.WeakReference<android.graphics.drawable.Drawable$ConstantState>>> r2 = r1.f68743b     // Catch: java.lang.Throwable -> L33
            java.lang.Object r0 = r2.get(r0)     // Catch: java.lang.Throwable -> L33
            F.u r0 = (F.C1112u) r0     // Catch: java.lang.Throwable -> L33
            if (r0 == 0) goto L35
            r0.a()     // Catch: java.lang.Throwable -> L33
            goto L35
        L33:
            r3 = move-exception
            goto L4d
        L35:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r4)
            android.content.res.Configuration r4 = new android.content.res.Configuration
            android.content.Context r0 = r3.l
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            r4.<init>(r0)
            r3.f61611u0 = r4
            r4 = 0
            r3.t(r4, r4)
            return
        L4d:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L33
            throw r3     // Catch: java.lang.Throwable -> L4f
        L4f:
            r3 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            throw r3
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
            r0 = this;
            return
    }

    @Override // androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onDestroy() {
            r0 = this;
            super.onDestroy()
            k.f r0 = r0.O()
            r0.k()
            return
    }

    @Override // androidx.fragment.app.ActivityC2871t, p089e.i, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int r2, android.view.MenuItem r3) {
            r1 = this;
            boolean r2 = super.onMenuItemSelected(r2, r3)
            if (r2 == 0) goto L8
            r1 = 1
            return r1
        L8:
            k.a r2 = r1.P()
            int r3 = r3.getItemId()
            r0 = 16908332(0x102002c, float:2.3877352E-38)
            if (r3 != r0) goto L24
            if (r2 == 0) goto L24
            int r2 = r2.d()
            r2 = r2 & 4
            if (r2 == 0) goto L24
            boolean r1 = r1.R()
            return r1
        L24:
            r1 = 0
            return r1
    }

    @Override // android.app.Activity
    public final void onPostCreate(android.os.Bundle r1) {
            r0 = this;
            super.onPostCreate(r1)
            k.f r0 = r0.O()
            k.h r0 = (p212k.h) r0
            r0.C()
            return
    }

    @Override // androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onPostResume() {
            r1 = this;
            super.onPostResume()
            k.f r1 = r1.O()
            k.h r1 = (p212k.h) r1
            r1.G()
            k.a r1 = r1.f61580L
            if (r1 == 0) goto L14
            r0 = 1
            r1.u(r0)
        L14:
            return
    }

    @Override // androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onStart() {
            r2 = this;
            super.onStart()
            k.f r2 = r2.O()
            k.h r2 = (p212k.h) r2
            r0 = 1
            r1 = 0
            r2.t(r0, r1)
            return
    }

    @Override // androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onStop() {
            r0 = this;
            super.onStop()
            k.f r0 = r0.O()
            r0.l()
            return
    }

    @Override // android.app.Activity
    public final void onTitleChanged(java.lang.CharSequence r1, int r2) {
            r0 = this;
            super.onTitleChanged(r1, r2)
            k.f r0 = r0.O()
            r0.r(r1)
            return
    }

    @Override // android.app.Activity
    public final void openOptionsMenu() {
            r3 = this;
            k.a r0 = r3.P()
            android.view.Window r1 = r3.getWindow()
            r2 = 0
            boolean r1 = r1.hasFeature(r2)
            if (r1 == 0) goto L1a
            if (r0 == 0) goto L17
            boolean r0 = r0.k()
            if (r0 != 0) goto L1a
        L17:
            super.openOptionsMenu()
        L1a:
            return
    }

    public void p(p289o.b r1) {
            r0 = this;
            return
    }

    @Override // p089e.i, android.app.Activity
    public final void setContentView(int r1) {
            r0 = this;
            r0.Q()
            k.f r0 = r0.O()
            r0.o(r1)
            return
    }

    @Override // p089e.i, android.app.Activity
    public void setContentView(android.view.View r1) {
            r0 = this;
            r0.Q()
            k.f r0 = r0.O()
            r0.p(r1)
            return
    }

    @Override // p089e.i, android.app.Activity
    public final void setContentView(android.view.View r1, android.view.ViewGroup.LayoutParams r2) {
            r0 = this;
            r0.Q()
            k.f r0 = r0.O()
            r0.q(r1, r2)
            return
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int r1) {
            r0 = this;
            super.setTheme(r1)
            k.f r0 = r0.O()
            k.h r0 = (p212k.h) r0
            r0.f61613w0 = r1
            return
    }
}
