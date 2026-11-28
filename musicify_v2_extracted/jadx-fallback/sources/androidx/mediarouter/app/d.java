package androidx.mediarouter.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends p212k.r {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public android.widget.TextView f32165H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public android.widget.LinearLayout f32166L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public android.widget.Button f32167M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public android.widget.ProgressBar f32168Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public android.widget.ListView f32169T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public androidx.mediarouter.app.d.c f32170U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final androidx.mediarouter.app.d.e f32171V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f32172W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public long f32173X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final androidx.mediarouter.app.d.a f32174Y;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final N4.m f32175f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.mediarouter.app.d.b f32176g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public N4.l f32177h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.util.ArrayList<N4.m.g> f32178j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public android.widget.TextView f32179k;
    public android.widget.TextView l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public android.widget.RelativeLayout f32180x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public android.widget.TextView f32181y;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.os.Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.mediarouter.app.d f32182a;

        public a(androidx.mediarouter.app.d r1) {
                r0 = this;
                r0.f32182a = r1
                r0.<init>()
                return
        }

        @Override // android.os.Handler
        public final void handleMessage(android.os.Message r4) {
                r3 = this;
                int r0 = r4.what
                r1 = 1
                androidx.mediarouter.app.d r3 = r3.f32182a
                if (r0 == r1) goto L49
                r4 = 3
                r2 = 2
                if (r0 == r2) goto L2c
                if (r0 == r4) goto Le
                goto L48
            Le:
                java.util.ArrayList<N4.m$g> r0 = r3.f32178j
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L48
                r3.i(r4)
                androidx.mediarouter.app.d$a r0 = r3.f32174Y
                r0.removeMessages(r2)
                r0.removeMessages(r4)
                r0.removeMessages(r1)
                N4.m r4 = r3.f32175f
                androidx.mediarouter.app.d$b r3 = r3.f32176g
                r4.j(r3)
                return
            L2c:
                java.util.ArrayList<N4.m$g> r0 = r3.f32178j
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L48
                r3.i(r2)
                androidx.mediarouter.app.d$a r3 = r3.f32174Y
                r3.removeMessages(r2)
                r3.removeMessages(r4)
                android.os.Message r4 = r3.obtainMessage(r4)
                r0 = 15000(0x3a98, double:7.411E-320)
                r3.sendMessageDelayed(r4, r0)
            L48:
                return
            L49:
                java.lang.Object r4 = r4.obj
                java.util.List r4 = (java.util.List) r4
                r3.e(r4)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b extends N4.m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.mediarouter.app.d f32183a;

        public b(androidx.mediarouter.app.d r1) {
                r0 = this;
                r0.f32183a = r1
                r0.<init>()
                return
        }

        @Override // N4.m.a
        public final void onRouteAdded(N4.m r1, N4.m.g r2) {
                r0 = this;
                androidx.mediarouter.app.d r0 = r0.f32183a
                r0.f()
                return
        }

        @Override // N4.m.a
        public final void onRouteChanged(N4.m r1, N4.m.g r2) {
                r0 = this;
                androidx.mediarouter.app.d r0 = r0.f32183a
                r0.f()
                return
        }

        @Override // N4.m.a
        public final void onRouteRemoved(N4.m r1, N4.m.g r2) {
                r0 = this;
                androidx.mediarouter.app.d r0 = r0.f32183a
                r0.f()
                return
        }

        @Override // N4.m.a
        public final void onRouteSelected(N4.m r1, N4.m.g r2) {
                r0 = this;
                androidx.mediarouter.app.d r0 = r0.f32183a
                r0.dismiss()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends android.widget.ArrayAdapter<N4.m.g> implements android.widget.AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.view.LayoutInflater f32184a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.graphics.drawable.Drawable f32185b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final android.graphics.drawable.Drawable f32186c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final android.graphics.drawable.Drawable f32187d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final android.graphics.drawable.Drawable f32188e;

        public c(android.content.Context r6, java.util.ArrayList r7) {
                r5 = this;
                r0 = 0
                r5.<init>(r6, r0, r7)
                android.view.LayoutInflater r7 = android.view.LayoutInflater.from(r6)
                r5.f32184a = r7
                android.content.Context r7 = r5.getContext()
                r1 = 2130969568(0x7f0403e0, float:1.7547822E38)
                r2 = 2130969577(0x7f0403e9, float:1.754784E38)
                r3 = 2130969574(0x7f0403e6, float:1.7547834E38)
                r4 = 2130969573(0x7f0403e5, float:1.7547832E38)
                int[] r1 = new int[]{r1, r2, r3, r4}
                android.content.res.TypedArray r7 = r7.obtainStyledAttributes(r1)
                int r1 = r7.getResourceId(r0, r0)
                android.graphics.drawable.Drawable r1 = Bj.a.f(r6, r1)
                r5.f32185b = r1
                r1 = 1
                int r1 = r7.getResourceId(r1, r0)
                android.graphics.drawable.Drawable r1 = Bj.a.f(r6, r1)
                r5.f32186c = r1
                r1 = 2
                int r1 = r7.getResourceId(r1, r0)
                android.graphics.drawable.Drawable r1 = Bj.a.f(r6, r1)
                r5.f32187d = r1
                r1 = 3
                int r0 = r7.getResourceId(r1, r0)
                android.graphics.drawable.Drawable r6 = Bj.a.f(r6, r0)
                r5.f32188e = r6
                r7.recycle()
                return
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public final boolean areAllItemsEnabled() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public final android.view.View getView(int r7, android.view.View r8, android.view.ViewGroup r9) {
                r6 = this;
                r0 = 0
                if (r8 != 0) goto Lc
                android.view.LayoutInflater r8 = r6.f32184a
                r1 = 2131559503(0x7f0d044f, float:1.8744352E38)
                android.view.View r8 = r8.inflate(r1, r9, r0)
            Lc:
                java.lang.Object r7 = r6.getItem(r7)
                N4.m$g r7 = (N4.m.g) r7
                r9 = 2131363799(0x7f0a07d7, float:1.8347417E38)
                android.view.View r9 = r8.findViewById(r9)
                android.widget.TextView r9 = (android.widget.TextView) r9
                r1 = 2131363797(0x7f0a07d5, float:1.8347413E38)
                android.view.View r1 = r8.findViewById(r1)
                android.widget.TextView r1 = (android.widget.TextView) r1
                java.lang.String r2 = r7.f12854d
                r9.setText(r2)
                java.lang.String r2 = r7.f12855e
                int r3 = r7.f12859i
                r4 = 1
                r5 = 2
                if (r3 == r5) goto L33
                if (r3 != r4) goto L45
            L33:
                boolean r3 = android.text.TextUtils.isEmpty(r2)
                if (r3 != 0) goto L45
                r3 = 80
                r9.setGravity(r3)
                r1.setVisibility(r0)
                r1.setText(r2)
                goto L54
            L45:
                r0 = 16
                r9.setGravity(r0)
                r9 = 8
                r1.setVisibility(r9)
                java.lang.String r9 = ""
                r1.setText(r9)
            L54:
                boolean r9 = r7.f12857g
                r8.setEnabled(r9)
                r9 = 2131363798(0x7f0a07d6, float:1.8347415E38)
                android.view.View r9 = r8.findViewById(r9)
                android.widget.ImageView r9 = (android.widget.ImageView) r9
                if (r9 == 0) goto L9b
                android.net.Uri r0 = r7.f12856f
                if (r0 == 0) goto L7f
                android.content.Context r1 = r6.getContext()     // Catch: java.io.IOException -> L7c
                android.content.ContentResolver r1 = r1.getContentResolver()     // Catch: java.io.IOException -> L7c
                java.io.InputStream r1 = r1.openInputStream(r0)     // Catch: java.io.IOException -> L7c
                r2 = 0
                android.graphics.drawable.Drawable r0 = android.graphics.drawable.Drawable.createFromStream(r1, r2)     // Catch: java.io.IOException -> L7c
                if (r0 == 0) goto L7f
                goto L98
            L7c:
                r0.toString()
            L7f:
                int r0 = r7.f12863n
                if (r0 == r4) goto L95
                if (r0 == r5) goto L92
                boolean r7 = r7.e()
                if (r7 == 0) goto L8f
                android.graphics.drawable.Drawable r6 = r6.f32188e
            L8d:
                r0 = r6
                goto L98
            L8f:
                android.graphics.drawable.Drawable r6 = r6.f32185b
                goto L8d
            L92:
                android.graphics.drawable.Drawable r6 = r6.f32187d
                goto L8d
            L95:
                android.graphics.drawable.Drawable r6 = r6.f32186c
                goto L8d
            L98:
                r9.setImageDrawable(r0)
            L9b:
                return r8
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public final boolean isEnabled(int r1) {
                r0 = this;
                java.lang.Object r0 = r0.getItem(r1)
                N4.m$g r0 = (N4.m.g) r0
                boolean r0 = r0.f12857g
                return r0
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(android.widget.AdapterView<?> r1, android.view.View r2, int r3, long r4) {
                r0 = this;
                java.lang.Object r0 = r0.getItem(r3)
                N4.m$g r0 = (N4.m.g) r0
                r1 = 2131363798(0x7f0a07d6, float:1.8347415E38)
                android.view.View r1 = r2.findViewById(r1)
                android.widget.ImageView r1 = (android.widget.ImageView) r1
                r3 = 2131363800(0x7f0a07d8, float:1.834742E38)
                android.view.View r2 = r2.findViewById(r3)
                android.widget.ProgressBar r2 = (android.widget.ProgressBar) r2
                if (r1 == 0) goto L25
                if (r2 == 0) goto L25
                r3 = 8
                r1.setVisibility(r3)
                r1 = 0
                r2.setVisibility(r1)
            L25:
                r1 = 1
                r0.l(r1)
                return
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0379d implements java.util.Comparator<N4.m.g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final androidx.mediarouter.app.d.C0379d f32189a = null;

        static {
                androidx.mediarouter.app.d$d r0 = new androidx.mediarouter.app.d$d
                r0.<init>()
                androidx.mediarouter.app.d.C0379d.f32189a = r0
                return
        }

        @Override // java.util.Comparator
        public final int compare(N4.m.g r1, N4.m.g r2) {
                r0 = this;
                N4.m$g r1 = (N4.m.g) r1
                N4.m$g r2 = (N4.m.g) r2
                java.lang.String r0 = r1.f12854d
                java.lang.String r1 = r2.f12854d
                int r0 = r0.compareToIgnoreCase(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class e extends android.content.BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.mediarouter.app.d f32190a;

        public e(androidx.mediarouter.app.d r1) {
                r0 = this;
                r0.f32190a = r1
                r0.<init>()
                return
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(android.content.Context r1, android.content.Intent r2) {
                r0 = this;
                java.lang.String r1 = "android.intent.action.SCREEN_OFF"
                java.lang.String r2 = r2.getAction()
                boolean r1 = r1.equals(r2)
                if (r1 == 0) goto L11
                androidx.mediarouter.app.d r0 = r0.f32190a
                r0.dismiss()
            L11:
                return
        }
    }

    public d(android.content.Context r2, int r3) {
            r1 = this;
            r0 = 0
            android.view.ContextThemeWrapper r2 = androidx.mediarouter.app.s.a(r3, r2, r0)
            r3 = 2130969576(0x7f0403e8, float:1.7547838E38)
            int r3 = androidx.mediarouter.app.s.g(r2, r3)
            if (r3 != 0) goto L12
            int r3 = androidx.mediarouter.app.s.e(r2)
        L12:
            r1.<init>(r2, r3)
            N4.l r2 = N4.l.f12822c
            r1.f32177h = r2
            androidx.mediarouter.app.d$a r2 = new androidx.mediarouter.app.d$a
            r2.<init>(r1)
            r1.f32174Y = r2
            android.content.Context r2 = r1.getContext()
            N4.m r2 = N4.m.d(r2)
            r1.f32175f = r2
            androidx.mediarouter.app.d$b r2 = new androidx.mediarouter.app.d$b
            r2.<init>(r1)
            r1.f32176g = r2
            androidx.mediarouter.app.d$e r2 = new androidx.mediarouter.app.d$e
            r2.<init>(r1)
            r1.f32171V = r2
            return
    }

    @Override // p212k.r, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
            r2 = this;
            android.content.Context r0 = r2.getContext()     // Catch: java.lang.IllegalArgumentException -> L9
            androidx.mediarouter.app.d$e r1 = r2.f32171V     // Catch: java.lang.IllegalArgumentException -> L9
            r0.unregisterReceiver(r1)     // Catch: java.lang.IllegalArgumentException -> L9
        L9:
            super.dismiss()
            return
    }

    public final void e(java.util.List<N4.m.g> r5) {
            r4 = this;
            long r0 = android.os.SystemClock.uptimeMillis()
            r4.f32173X = r0
            java.util.ArrayList<N4.m$g> r0 = r4.f32178j
            r0.clear()
            java.util.ArrayList<N4.m$g> r0 = r4.f32178j
            r0.addAll(r5)
            androidx.mediarouter.app.d$c r0 = r4.f32170U
            r0.notifyDataSetChanged()
            r0 = 3
            androidx.mediarouter.app.d$a r1 = r4.f32174Y
            r1.removeMessages(r0)
            r0 = 2
            r1.removeMessages(r0)
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L33
            r5 = 0
            r4.i(r5)
            android.os.Message r4 = r1.obtainMessage(r0)
            r2 = 5000(0x1388, double:2.4703E-320)
            r1.sendMessageDelayed(r4, r2)
            return
        L33:
            r5 = 1
            r4.i(r5)
            return
    }

    public final void f() {
            r7 = this;
            boolean r0 = r7.f32172W
            if (r0 == 0) goto L5e
            java.util.ArrayList r0 = new java.util.ArrayList
            N4.m r1 = r7.f32175f
            r1.getClass()
            java.util.ArrayList r1 = N4.m.f()
            r0.<init>(r1)
            int r1 = r0.size()
        L16:
            int r2 = r1 + (-1)
            if (r1 <= 0) goto L38
            java.lang.Object r1 = r0.get(r2)
            N4.m$g r1 = (N4.m.g) r1
            boolean r3 = r1.d()
            if (r3 != 0) goto L33
            boolean r3 = r1.f12857g
            if (r3 == 0) goto L33
            N4.l r3 = r7.f32177h
            boolean r1 = r1.h(r3)
            if (r1 == 0) goto L33
            goto L36
        L33:
            r0.remove(r2)
        L36:
            r1 = r2
            goto L16
        L38:
            androidx.mediarouter.app.d$d r1 = androidx.mediarouter.app.d.C0379d.f32189a
            java.util.Collections.sort(r0, r1)
            long r1 = android.os.SystemClock.uptimeMillis()
            long r3 = r7.f32173X
            long r1 = r1 - r3
            r3 = 300(0x12c, double:1.48E-321)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 < 0) goto L4e
            r7.e(r0)
            return
        L4e:
            androidx.mediarouter.app.d$a r1 = r7.f32174Y
            r2 = 1
            r1.removeMessages(r2)
            android.os.Message r0 = r1.obtainMessage(r2, r0)
            long r5 = r7.f32173X
            long r5 = r5 + r3
            r1.sendMessageAtTime(r0, r5)
        L5e:
            return
    }

    public final void h(N4.l r4) {
            r3 = this;
            if (r4 == 0) goto L1f
            N4.l r0 = r3.f32177h
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L1e
            r3.f32177h = r4
            boolean r0 = r3.f32172W
            if (r0 == 0) goto L1b
            N4.m r0 = r3.f32175f
            androidx.mediarouter.app.d$b r1 = r3.f32176g
            r0.j(r1)
            r2 = 1
            r0.a(r4, r1, r2)
        L1b:
            r3.f()
        L1e:
            return
        L1f:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "selector must not be null"
            r3.<init>(r4)
            throw r3
    }

    public final void i(int r5) {
            r4 = this;
            r0 = 2132018956(0x7f14070c, float:1.9676233E38)
            r1 = 0
            r2 = 8
            if (r5 == 0) goto L8b
            r3 = 1
            if (r5 == r3) goto L64
            r3 = 2
            if (r5 == r3) goto L3c
            r0 = 3
            if (r5 == r0) goto L12
            return
        L12:
            r5 = 2132018964(0x7f140714, float:1.967625E38)
            r4.setTitle(r5)
            android.widget.ListView r5 = r4.f32169T
            r5.setVisibility(r2)
            android.widget.TextView r5 = r4.l
            r5.setVisibility(r2)
            android.widget.ProgressBar r5 = r4.f32168Q
            r5.setVisibility(r2)
            android.widget.LinearLayout r5 = r4.f32166L
            r5.setVisibility(r1)
            android.widget.Button r5 = r4.f32167M
            r5.setVisibility(r1)
            android.widget.TextView r5 = r4.f32165H
            r5.setVisibility(r1)
            android.widget.RelativeLayout r4 = r4.f32180x
            r4.setVisibility(r1)
            return
        L3c:
            r4.setTitle(r0)
            android.widget.ListView r5 = r4.f32169T
            r5.setVisibility(r2)
            android.widget.TextView r5 = r4.l
            r5.setVisibility(r2)
            android.widget.ProgressBar r5 = r4.f32168Q
            r5.setVisibility(r1)
            android.widget.LinearLayout r5 = r4.f32166L
            r5.setVisibility(r2)
            android.widget.Button r5 = r4.f32167M
            r5.setVisibility(r2)
            android.widget.TextView r5 = r4.f32165H
            r0 = 4
            r5.setVisibility(r0)
            android.widget.RelativeLayout r4 = r4.f32180x
            r4.setVisibility(r1)
            return
        L64:
            r4.setTitle(r0)
            android.widget.ListView r5 = r4.f32169T
            r5.setVisibility(r1)
            android.widget.TextView r5 = r4.l
            r5.setVisibility(r2)
            android.widget.ProgressBar r5 = r4.f32168Q
            r5.setVisibility(r2)
            android.widget.LinearLayout r5 = r4.f32166L
            r5.setVisibility(r2)
            android.widget.Button r5 = r4.f32167M
            r5.setVisibility(r2)
            android.widget.TextView r5 = r4.f32165H
            r5.setVisibility(r2)
            android.widget.RelativeLayout r4 = r4.f32180x
            r4.setVisibility(r2)
            return
        L8b:
            r4.setTitle(r0)
            android.widget.ListView r5 = r4.f32169T
            r5.setVisibility(r2)
            android.widget.TextView r5 = r4.l
            r5.setVisibility(r1)
            android.widget.ProgressBar r5 = r4.f32168Q
            r5.setVisibility(r1)
            android.widget.LinearLayout r5 = r4.f32166L
            r5.setVisibility(r2)
            android.widget.Button r5 = r4.f32167M
            r5.setVisibility(r2)
            android.widget.TextView r5 = r4.f32165H
            r5.setVisibility(r2)
            android.widget.RelativeLayout r4 = r4.f32180x
            r4.setVisibility(r2)
            return
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
            r4 = this;
            super.onAttachedToWindow()
            r0 = 1
            r4.f32172W = r0
            N4.l r1 = r4.f32177h
            androidx.mediarouter.app.d$b r2 = r4.f32176g
            N4.m r3 = r4.f32175f
            r3.a(r1, r2, r0)
            r4.f()
            androidx.mediarouter.app.d$a r4 = r4.f32174Y
            r1 = 2
            r4.removeMessages(r1)
            r2 = 3
            r4.removeMessages(r2)
            r4.removeMessages(r0)
            android.os.Message r0 = r4.obtainMessage(r1)
            r1 = 5000(0x1388, double:2.4703E-320)
            r4.sendMessageDelayed(r0, r1)
            return
    }

    @Override // p212k.r, p089e.m, android.app.Dialog
    public final void onCreate(android.os.Bundle r7) {
            r6 = this;
            super.onCreate(r7)
            r7 = 2131559502(0x7f0d044e, float:1.874435E38)
            r6.setContentView(r7)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r6.f32178j = r7
            androidx.mediarouter.app.d$c r7 = new androidx.mediarouter.app.d$c
            android.content.Context r0 = r6.getContext()
            java.util.ArrayList<N4.m$g> r1 = r6.f32178j
            r7.<init>(r0, r1)
            r6.f32170U = r7
            r7 = 2131363803(0x7f0a07db, float:1.8347425E38)
            android.view.View r7 = r6.findViewById(r7)
            android.widget.TextView r7 = (android.widget.TextView) r7
            r6.f32179k = r7
            r7 = 2131363802(0x7f0a07da, float:1.8347423E38)
            android.view.View r7 = r6.findViewById(r7)
            android.widget.TextView r7 = (android.widget.TextView) r7
            r6.l = r7
            r7 = 2131363806(0x7f0a07de, float:1.8347431E38)
            android.view.View r7 = r6.findViewById(r7)
            android.widget.RelativeLayout r7 = (android.widget.RelativeLayout) r7
            r6.f32180x = r7
            r7 = 2131363807(0x7f0a07df, float:1.8347433E38)
            android.view.View r7 = r6.findViewById(r7)
            android.widget.TextView r7 = (android.widget.TextView) r7
            r6.f32181y = r7
            r7 = 2131363804(0x7f0a07dc, float:1.8347427E38)
            android.view.View r7 = r6.findViewById(r7)
            android.widget.TextView r7 = (android.widget.TextView) r7
            r6.f32165H = r7
            r7 = 2131363796(0x7f0a07d4, float:1.834741E38)
            android.view.View r7 = r6.findViewById(r7)
            android.widget.LinearLayout r7 = (android.widget.LinearLayout) r7
            r6.f32166L = r7
            r7 = 2131363795(0x7f0a07d3, float:1.8347409E38)
            android.view.View r7 = r6.findViewById(r7)
            android.widget.Button r7 = (android.widget.Button) r7
            r6.f32167M = r7
            r7 = 2131363801(0x7f0a07d9, float:1.8347421E38)
            android.view.View r7 = r6.findViewById(r7)
            android.widget.ProgressBar r7 = (android.widget.ProgressBar) r7
            r6.f32168Q = r7
            android.content.Context r7 = r6.getContext()
            java.lang.Boolean r0 = androidx.mediarouter.app.a.f32154a
            java.lang.String r1 = "android.hardware.type.automotive"
            java.lang.String r2 = "android.hardware.type.watch"
            r3 = 0
            r4 = 1
            if (r0 != 0) goto Lcc
            boolean r0 = androidx.mediarouter.app.a.b(r7)
            if (r0 != 0) goto Lc5
            android.content.pm.PackageManager r0 = r7.getPackageManager()
            java.lang.Boolean r5 = androidx.mediarouter.app.a.f32158e
            if (r5 != 0) goto L9b
            boolean r0 = r0.hasSystemFeature(r2)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            androidx.mediarouter.app.a.f32158e = r0
        L9b:
            java.lang.Boolean r0 = androidx.mediarouter.app.a.f32158e
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Lc5
            android.content.pm.PackageManager r0 = r7.getPackageManager()
            java.lang.Boolean r5 = androidx.mediarouter.app.a.f32159f
            if (r5 != 0) goto Lb5
            boolean r0 = r0.hasSystemFeature(r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            androidx.mediarouter.app.a.f32159f = r0
        Lb5:
            java.lang.Boolean r0 = androidx.mediarouter.app.a.f32159f
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Lc5
            boolean r0 = androidx.mediarouter.app.a.c(r7)
            if (r0 != 0) goto Lc5
            r0 = r4
            goto Lc6
        Lc5:
            r0 = r3
        Lc6:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            androidx.mediarouter.app.a.f32154a = r0
        Lcc:
            java.lang.Boolean r0 = androidx.mediarouter.app.a.f32154a
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L16e
            java.lang.Boolean r0 = androidx.mediarouter.app.a.f32156c
            if (r0 != 0) goto Lf1
            java.lang.String r0 = "sensor"
            java.lang.Object r0 = r7.getSystemService(r0)
            android.hardware.SensorManager r0 = (android.hardware.SensorManager) r0
            if (r0 == 0) goto Leb
            r5 = 36
            android.hardware.Sensor r0 = r0.getDefaultSensor(r5)
            if (r0 == 0) goto Leb
            r3 = r4
        Leb:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            androidx.mediarouter.app.a.f32156c = r0
        Lf1:
            java.lang.Boolean r0 = androidx.mediarouter.app.a.f32156c
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lfb
            goto L16e
        Lfb:
            boolean r0 = androidx.mediarouter.app.a.b(r7)
            if (r0 != 0) goto L166
            android.content.res.Resources r0 = r7.getResources()
            boolean r0 = androidx.mediarouter.app.a.a(r0)
            if (r0 == 0) goto L10c
            goto L166
        L10c:
            boolean r0 = androidx.mediarouter.app.a.c(r7)
            if (r0 == 0) goto L11a
            r0 = 2132018961(0x7f140711, float:1.9676243E38)
            java.lang.String r7 = r7.getString(r0)
            goto L175
        L11a:
            android.content.pm.PackageManager r0 = r7.getPackageManager()
            java.lang.Boolean r3 = androidx.mediarouter.app.a.f32158e
            if (r3 != 0) goto L12c
            boolean r0 = r0.hasSystemFeature(r2)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            androidx.mediarouter.app.a.f32158e = r0
        L12c:
            java.lang.Boolean r0 = androidx.mediarouter.app.a.f32158e
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L13c
            r0 = 2132018963(0x7f140713, float:1.9676247E38)
            java.lang.String r7 = r7.getString(r0)
            goto L175
        L13c:
            android.content.pm.PackageManager r0 = r7.getPackageManager()
            java.lang.Boolean r2 = androidx.mediarouter.app.a.f32159f
            if (r2 != 0) goto L14e
            boolean r0 = r0.hasSystemFeature(r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            androidx.mediarouter.app.a.f32159f = r0
        L14e:
            java.lang.Boolean r0 = androidx.mediarouter.app.a.f32159f
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L15e
            r0 = 2132018958(0x7f14070e, float:1.9676237E38)
            java.lang.String r7 = r7.getString(r0)
            goto L175
        L15e:
            r0 = 2132018962(0x7f140712, float:1.9676245E38)
            java.lang.String r7 = r7.getString(r0)
            goto L175
        L166:
            r0 = 2132018960(0x7f140710, float:1.9676241E38)
            java.lang.String r7 = r7.getString(r0)
            goto L175
        L16e:
            r0 = 2132018959(0x7f14070f, float:1.967624E38)
            java.lang.String r7 = r7.getString(r0)
        L175:
            android.widget.TextView r0 = r6.f32181y
            r0.setText(r7)
            android.widget.TextView r7 = r6.f32165H
            android.text.method.MovementMethod r0 = android.text.method.LinkMovementMethod.getInstance()
            r7.setMovementMethod(r0)
            android.widget.Button r7 = r6.f32167M
            Gf.x r0 = new Gf.x
            r1 = 1
            r0.<init>(r6, r1)
            r7.setOnClickListener(r0)
            r7 = 2131363794(0x7f0a07d2, float:1.8347407E38)
            android.view.View r7 = r6.findViewById(r7)
            android.widget.ListView r7 = (android.widget.ListView) r7
            r6.f32169T = r7
            androidx.mediarouter.app.d$c r0 = r6.f32170U
            r7.setAdapter(r0)
            android.widget.ListView r7 = r6.f32169T
            androidx.mediarouter.app.d$c r0 = r6.f32170U
            r7.setOnItemClickListener(r0)
            android.widget.ListView r7 = r6.f32169T
            r0 = 16908292(0x1020004, float:2.387724E-38)
            android.view.View r0 = r6.findViewById(r0)
            r7.setEmptyView(r0)
            android.view.Window r7 = r6.getWindow()
            android.content.Context r0 = r6.getContext()
            int r0 = androidx.mediarouter.app.n.a(r0)
            r1 = -2
            r7.setLayout(r0, r1)
            android.content.IntentFilter r7 = new android.content.IntentFilter
            java.lang.String r0 = "android.intent.action.SCREEN_OFF"
            r7.<init>(r0)
            android.content.Context r0 = r6.getContext()
            androidx.mediarouter.app.d$e r6 = r6.f32171V
            r0.registerReceiver(r6, r7)
            return
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
            r2 = this;
            r0 = 0
            r2.f32172W = r0
            N4.m r0 = r2.f32175f
            androidx.mediarouter.app.d$b r1 = r2.f32176g
            r0.j(r1)
            r0 = 1
            androidx.mediarouter.app.d$a r1 = r2.f32174Y
            r1.removeMessages(r0)
            r0 = 2
            r1.removeMessages(r0)
            r0 = 3
            r1.removeMessages(r0)
            super.onDetachedFromWindow()
            return
    }

    @Override // p212k.r, android.app.Dialog
    public final void setTitle(int r1) {
            r0 = this;
            android.widget.TextView r0 = r0.f32179k
            r0.setText(r1)
            return
    }

    @Override // p212k.r, android.app.Dialog
    public final void setTitle(java.lang.CharSequence r1) {
            r0 = this;
            android.widget.TextView r0 = r0.f32179k
            r0.setText(r1)
            return
    }
}
