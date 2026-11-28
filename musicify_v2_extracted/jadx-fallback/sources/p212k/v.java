package p212k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v extends p212k.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.appcompat.widget.c f61673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.view.Window.Callback f61674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k.v.e f61675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f61676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f61677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f61678f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.ArrayList<k.a.b> f61679g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k.v.a f61680h;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p212k.v f61681a;

        public a(p212k.v r1) {
                r0 = this;
                r0.<init>()
                r0.f61681a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r5 = this;
                k.v r5 = r5.f61681a
                android.view.Window$Callback r0 = r5.f61674b
                android.view.Menu r5 = r5.y()
                boolean r1 = r5 instanceof androidx.appcompat.view.menu.f
                r2 = 0
                if (r1 == 0) goto L11
                r1 = r5
                androidx.appcompat.view.menu.f r1 = (androidx.appcompat.view.menu.f) r1
                goto L12
            L11:
                r1 = r2
            L12:
                if (r1 == 0) goto L17
                r1.y()
            L17:
                r5.clear()     // Catch: java.lang.Throwable -> L28
                r3 = 0
                boolean r4 = r0.onCreatePanelMenu(r3, r5)     // Catch: java.lang.Throwable -> L28
                if (r4 == 0) goto L2a
                boolean r0 = r0.onPreparePanel(r3, r2, r5)     // Catch: java.lang.Throwable -> L28
                if (r0 != 0) goto L2d
                goto L2a
            L28:
                r5 = move-exception
                goto L33
            L2a:
                r5.clear()     // Catch: java.lang.Throwable -> L28
            L2d:
                if (r1 == 0) goto L32
                r1.x()
            L32:
                return
            L33:
                if (r1 == 0) goto L38
                r1.x()
            L38:
                throw r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements androidx.appcompat.widget.Toolbar.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p212k.v f61682a;

        public b(p212k.v r1) {
                r0 = this;
                r0.<init>()
                r0.f61682a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c implements androidx.appcompat.view.menu.j.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f61683a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p212k.v f61684b;

        public c(p212k.v r1) {
                r0 = this;
                r0.<init>()
                r0.f61684b = r1
                return
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final void c(androidx.appcompat.view.menu.f r2, boolean r3) {
                r1 = this;
                boolean r3 = r1.f61683a
                if (r3 == 0) goto L5
                return
            L5:
                r3 = 1
                r1.f61683a = r3
                k.v r3 = r1.f61684b
                androidx.appcompat.widget.c r0 = r3.f61673a
                r0.m()
                android.view.Window$Callback r3 = r3.f61674b
                r0 = 108(0x6c, float:1.51E-43)
                r3.onPanelClosed(r0, r2)
                r2 = 0
                r1.f61683a = r2
                return
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final boolean d(androidx.appcompat.view.menu.f r2) {
                r1 = this;
                k.v r1 = r1.f61684b
                android.view.Window$Callback r1 = r1.f61674b
                r0 = 108(0x6c, float:1.51E-43)
                r1.onMenuOpened(r0, r2)
                r1 = 1
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class d implements androidx.appcompat.view.menu.f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p212k.v f61685a;

        public d(p212k.v r1) {
                r0 = this;
                r0.<init>()
                r0.f61685a = r1
                return
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final boolean a(androidx.appcompat.view.menu.f r1, android.view.MenuItem r2) {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final void b(androidx.appcompat.view.menu.f r4) {
                r3 = this;
                k.v r3 = r3.f61685a
                androidx.appcompat.widget.c r0 = r3.f61673a
                androidx.appcompat.widget.Toolbar r0 = r0.f29828a
                androidx.appcompat.widget.ActionMenuView r0 = r0.f29739a
                r1 = 0
                if (r0 == 0) goto L17
                androidx.appcompat.widget.a r0 = r0.f29575V
                if (r0 == 0) goto L17
                boolean r0 = r0.m()
                if (r0 == 0) goto L17
                r0 = 1
                goto L18
            L17:
                r0 = r1
            L18:
                android.view.Window$Callback r3 = r3.f61674b
                r2 = 108(0x6c, float:1.51E-43)
                if (r0 == 0) goto L22
                r3.onPanelClosed(r2, r4)
                return
            L22:
                r0 = 0
                boolean r0 = r3.onPreparePanel(r1, r0, r4)
                if (r0 == 0) goto L2c
                r3.onMenuOpened(r2, r4)
            L2c:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p212k.v f61686a;

        public e(p212k.v r1) {
                r0 = this;
                r0.<init>()
                r0.f61686a = r1
                return
        }
    }

    public v(androidx.appcompat.widget.Toolbar r4, java.lang.CharSequence r5, android.view.Window.Callback r6) {
            r3 = this;
            r3.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.f61679g = r0
            k.v$a r0 = new k.v$a
            r0.<init>(r3)
            r3.f61680h = r0
            k.v$b r0 = new k.v$b
            r0.<init>(r3)
            r4.getClass()
            androidx.appcompat.widget.c r1 = new androidx.appcompat.widget.c
            r2 = 0
            r1.<init>(r4, r2)
            r3.f61673a = r1
            r6.getClass()
            r3.f61674b = r6
            r1.f29838k = r6
            r4.setOnMenuItemClickListener(r0)
            r1.setWindowTitle(r5)
            k.v$e r4 = new k.v$e
            r4.<init>(r3)
            r3.f61675c = r4
            return
    }

    @Override // p212k.a
    public final boolean a() {
            r0 = this;
            androidx.appcompat.widget.c r0 = r0.f61673a
            boolean r0 = r0.c()
            return r0
    }

    @Override // p212k.a
    public final boolean b() {
            r1 = this;
            androidx.appcompat.widget.c r1 = r1.f61673a
            androidx.appcompat.widget.Toolbar r0 = r1.f29828a
            androidx.appcompat.widget.Toolbar$f r0 = r0.f29766r0
            if (r0 == 0) goto L11
            androidx.appcompat.view.menu.h r0 = r0.f29781b
            if (r0 == 0) goto L11
            r1.collapseActionView()
            r1 = 1
            return r1
        L11:
            r1 = 0
            return r1
    }

    @Override // p212k.a
    public final void c(boolean r3) {
            r2 = this;
            boolean r0 = r2.f61678f
            if (r3 != r0) goto L5
            goto L1c
        L5:
            r2.f61678f = r3
            java.util.ArrayList<k.a$b> r2 = r2.f61679g
            int r3 = r2.size()
            r0 = 0
        Le:
            if (r0 >= r3) goto L1c
            java.lang.Object r1 = r2.get(r0)
            k.a$b r1 = (k.a.b) r1
            r1.a()
            int r0 = r0 + 1
            goto Le
        L1c:
            return
    }

    @Override // p212k.a
    public final int d() {
            r0 = this;
            androidx.appcompat.widget.c r0 = r0.f61673a
            int r0 = r0.f29829b
            return r0
    }

    @Override // p212k.a
    public final android.content.Context e() {
            r0 = this;
            androidx.appcompat.widget.c r0 = r0.f61673a
            androidx.appcompat.widget.Toolbar r0 = r0.f29828a
            android.content.Context r0 = r0.getContext()
            return r0
    }

    @Override // p212k.a
    public final boolean f() {
            r2 = this;
            androidx.appcompat.widget.c r0 = r2.f61673a
            androidx.appcompat.widget.Toolbar r1 = r0.f29828a
            k.v$a r2 = r2.f61680h
            r1.removeCallbacks(r2)
            androidx.appcompat.widget.Toolbar r0 = r0.f29828a
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            r0.postOnAnimation(r2)
            r2 = 1
            return r2
    }

    @Override // p212k.a
    public final void g() {
            r0 = this;
            return
    }

    @Override // p212k.a
    public final void h() {
            r1 = this;
            androidx.appcompat.widget.c r0 = r1.f61673a
            androidx.appcompat.widget.Toolbar r0 = r0.f29828a
            k.v$a r1 = r1.f61680h
            r0.removeCallbacks(r1)
            return
    }

    @Override // p212k.a
    public final boolean i(int r4, android.view.KeyEvent r5) {
            r3 = this;
            android.view.Menu r3 = r3.y()
            r0 = 0
            if (r3 == 0) goto L20
            int r1 = r5.getDeviceId()
            android.view.KeyCharacterMap r1 = android.view.KeyCharacterMap.load(r1)
            int r1 = r1.getKeyboardType()
            r2 = 1
            if (r1 == r2) goto L17
            goto L18
        L17:
            r2 = r0
        L18:
            r3.setQwertyMode(r2)
            boolean r3 = r3.performShortcut(r4, r5, r0)
            return r3
        L20:
            return r0
    }

    @Override // p212k.a
    public final boolean j(android.view.KeyEvent r2) {
            r1 = this;
            int r2 = r2.getAction()
            r0 = 1
            if (r2 != r0) goto La
            r1.k()
        La:
            return r0
    }

    @Override // p212k.a
    public final boolean k() {
            r0 = this;
            androidx.appcompat.widget.c r0 = r0.f61673a
            androidx.appcompat.widget.Toolbar r0 = r0.f29828a
            boolean r0 = r0.v()
            return r0
    }

    @Override // p212k.a
    public final void l(boolean r1) {
            r0 = this;
            return
    }

    @Override // p212k.a
    public final void m(boolean r2) {
            r1 = this;
            r0 = 4
            if (r2 == 0) goto L5
            r2 = r0
            goto L6
        L5:
            r2 = 0
        L6:
            r1.z(r2, r0)
            return
    }

    @Override // p212k.a
    public final void n(boolean r2) {
            r1 = this;
            r0 = 2
            if (r2 == 0) goto L5
            r2 = r0
            goto L6
        L5:
            r2 = 0
        L6:
            r1.z(r2, r0)
            return
    }

    @Override // p212k.a
    public final void o(boolean r2) {
            r1 = this;
            r0 = 8
            if (r2 == 0) goto L6
            r2 = r0
            goto L7
        L6:
            r2 = 0
        L7:
            r1.z(r2, r0)
            return
    }

    @Override // p212k.a
    public final void p() {
            r2 = this;
            r0 = 1
            r1 = 0
            r2.z(r1, r0)
            return
    }

    @Override // p212k.a
    public final void q(int r1) {
            r0 = this;
            androidx.appcompat.widget.c r0 = r0.f61673a
            r0.k(r1)
            return
    }

    @Override // p212k.a
    public final void r(java.lang.String r1) {
            r0 = this;
            androidx.appcompat.widget.c r0 = r0.f61673a
            r0.r(r1)
            return
    }

    @Override // p212k.a
    public final void s(p250m.b r1) {
            r0 = this;
            androidx.appcompat.widget.c r0 = r0.f61673a
            r0.s(r1)
            return
    }

    @Override // p212k.a
    public final void t(boolean r1) {
            r0 = this;
            return
    }

    @Override // p212k.a
    public final void u(boolean r1) {
            r0 = this;
            return
    }

    @Override // p212k.a
    public final void v() {
            r1 = this;
            java.lang.String r0 = ""
            androidx.appcompat.widget.c r1 = r1.f61673a
            r1.setTitle(r0)
            return
    }

    @Override // p212k.a
    public final void w(java.lang.CharSequence r1) {
            r0 = this;
            androidx.appcompat.widget.c r0 = r0.f61673a
            r0.setWindowTitle(r1)
            return
    }

    public final android.view.Menu y() {
            r4 = this;
            boolean r0 = r4.f61677e
            androidx.appcompat.widget.c r1 = r4.f61673a
            if (r0 != 0) goto L21
            k.v$c r0 = new k.v$c
            r0.<init>(r4)
            k.v$d r2 = new k.v$d
            r2.<init>(r4)
            androidx.appcompat.widget.Toolbar r3 = r1.f29828a
            r3.f29767s0 = r0
            r3.f29768t0 = r2
            androidx.appcompat.widget.ActionMenuView r3 = r3.f29739a
            if (r3 == 0) goto L1e
            r3.f29576W = r0
            r3.f29577a0 = r2
        L1e:
            r0 = 1
            r4.f61677e = r0
        L21:
            androidx.appcompat.widget.Toolbar r4 = r1.f29828a
            android.view.Menu r4 = r4.getMenu()
            return r4
    }

    public final void z(int r2, int r3) {
            r1 = this;
            androidx.appcompat.widget.c r1 = r1.f61673a
            int r0 = r1.f29829b
            r2 = r2 & r3
            int r3 = ~r3
            r3 = r3 & r0
            r2 = r2 | r3
            r1.i(r2)
            return
    }
}
