package androidx.appcompat.view.menu;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f29482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.appcompat.view.menu.f f29483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f29484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.view.View f29486e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f29487f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f29488g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.appcompat.view.menu.j.a f29489h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p310p.d f29490i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.appcompat.view.menu.i.a f29491j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.appcompat.view.menu.i.a f29492k;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.widget.PopupWindow.OnDismissListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.view.menu.i f29493a;

        public a(androidx.appcompat.view.menu.i r1) {
                r0 = this;
                r0.<init>()
                r0.f29493a = r1
                return
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public final void onDismiss() {
                r0 = this;
                androidx.appcompat.view.menu.i r0 = r0.f29493a
                r0.c()
                return
        }
    }

    public i(int r2, android.content.Context r3, android.view.View r4, androidx.appcompat.view.menu.f r5, boolean r6) {
            r1 = this;
            r1.<init>()
            r0 = 8388611(0x800003, float:1.1754948E-38)
            r1.f29487f = r0
            androidx.appcompat.view.menu.i$a r0 = new androidx.appcompat.view.menu.i$a
            r0.<init>(r1)
            r1.f29492k = r0
            r1.f29482a = r3
            r1.f29483b = r5
            r1.f29486e = r4
            r1.f29484c = r6
            r1.f29485d = r2
            return
    }

    public final p310p.d a() {
            r11 = this;
            p.d r0 = r11.f29490i
            if (r0 != 0) goto L6b
            java.lang.String r0 = "window"
            android.content.Context r1 = r11.f29482a
            java.lang.Object r0 = r1.getSystemService(r0)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            android.view.Display r0 = r0.getDefaultDisplay()
            android.graphics.Point r2 = new android.graphics.Point
            r2.<init>()
            r0.getRealSize(r2)
            int r0 = r2.x
            int r2 = r2.y
            int r0 = java.lang.Math.min(r0, r2)
            android.content.res.Resources r2 = r1.getResources()
            r3 = 2131165206(0x7f070016, float:1.7944623E38)
            int r2 = r2.getDimensionPixelSize(r3)
            if (r0 < r2) goto L3b
            androidx.appcompat.view.menu.b r0 = new androidx.appcompat.view.menu.b
            android.view.View r2 = r11.f29486e
            int r3 = r11.f29485d
            boolean r4 = r11.f29484c
            r0.<init>(r1, r2, r3, r4)
            goto L4b
        L3b:
            androidx.appcompat.view.menu.l r5 = new androidx.appcompat.view.menu.l
            android.view.View r8 = r11.f29486e
            android.content.Context r7 = r11.f29482a
            boolean r10 = r11.f29484c
            androidx.appcompat.view.menu.f r9 = r11.f29483b
            int r6 = r11.f29485d
            r5.<init>(r6, r7, r8, r9, r10)
            r0 = r5
        L4b:
            androidx.appcompat.view.menu.f r1 = r11.f29483b
            r0.m(r1)
            androidx.appcompat.view.menu.i$a r1 = r11.f29492k
            r0.t(r1)
            android.view.View r1 = r11.f29486e
            r0.p(r1)
            androidx.appcompat.view.menu.j$a r1 = r11.f29489h
            r0.d(r1)
            boolean r1 = r11.f29488g
            r0.q(r1)
            int r1 = r11.f29487f
            r0.r(r1)
            r11.f29490i = r0
        L6b:
            p.d r11 = r11.f29490i
            return r11
    }

    public final boolean b() {
            r0 = this;
            p.d r0 = r0.f29490i
            if (r0 == 0) goto Lc
            boolean r0 = r0.b()
            if (r0 == 0) goto Lc
            r0 = 1
            return r0
        Lc:
            r0 = 0
            return r0
    }

    public void c() {
            r1 = this;
            r0 = 0
            r1.f29490i = r0
            androidx.appcompat.view.menu.i$a r1 = r1.f29491j
            if (r1 == 0) goto La
            r1.onDismiss()
        La:
            return
    }

    public final void d(int r3, int r4, boolean r5, boolean r6) {
            r2 = this;
            p.d r0 = r2.a()
            r0.u(r6)
            if (r5 == 0) goto L47
            int r5 = r2.f29487f
            android.view.View r6 = r2.f29486e
            int r6 = r6.getLayoutDirection()
            int r5 = android.view.Gravity.getAbsoluteGravity(r5, r6)
            r5 = r5 & 7
            r6 = 5
            if (r5 != r6) goto L21
            android.view.View r5 = r2.f29486e
            int r5 = r5.getWidth()
            int r3 = r3 - r5
        L21:
            r0.s(r3)
            r0.v(r4)
            android.content.Context r2 = r2.f29482a
            android.content.res.Resources r2 = r2.getResources()
            android.util.DisplayMetrics r2 = r2.getDisplayMetrics()
            float r2 = r2.density
            r5 = 1111490560(0x42400000, float:48.0)
            float r2 = r2 * r5
            r5 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r5
            int r2 = (int) r2
            android.graphics.Rect r5 = new android.graphics.Rect
            int r6 = r3 - r2
            int r1 = r4 - r2
            int r3 = r3 + r2
            int r4 = r4 + r2
            r5.<init>(r6, r1, r3, r4)
            r0.f67486a = r5
        L47:
            r0.a()
            return
    }
}
