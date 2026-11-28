package androidx.mediarouter.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o extends p212k.r {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public N4.m.g f32282H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final long f32283L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public long f32284M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final androidx.mediarouter.app.o.a f32285Q;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final N4.m f32286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.mediarouter.app.o.c f32287g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final android.content.Context f32288h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public N4.l f32289j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.util.ArrayList f32290k;
    public androidx.mediarouter.app.o.d l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public androidx.recyclerview.widget.RecyclerView f32291x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f32292y;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.os.Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.mediarouter.app.o f32293a;

        public a(androidx.mediarouter.app.o r1) {
                r0 = this;
                r0.f32293a = r1
                r0.<init>()
                return
        }

        @Override // android.os.Handler
        public final void handleMessage(android.os.Message r3) {
                r2 = this;
                int r0 = r3.what
                r1 = 1
                if (r0 == r1) goto L6
                return
            L6:
                java.lang.Object r3 = r3.obj
                java.util.List r3 = (java.util.List) r3
                androidx.mediarouter.app.o r2 = r2.f32293a
                r2.getClass()
                long r0 = android.os.SystemClock.uptimeMillis()
                r2.f32284M = r0
                java.util.ArrayList r0 = r2.f32290k
                r0.clear()
                java.util.ArrayList r0 = r2.f32290k
                r0.addAll(r3)
                androidx.mediarouter.app.o$d r2 = r2.l
                r2.w()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.mediarouter.app.o f32294a;

        public b(androidx.mediarouter.app.o r1) {
                r0 = this;
                r0.<init>()
                r0.f32294a = r1
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r1) {
                r0 = this;
                androidx.mediarouter.app.o r0 = r0.f32294a
                r0.dismiss()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c extends N4.m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.mediarouter.app.o f32295a;

        public c(androidx.mediarouter.app.o r1) {
                r0 = this;
                r0.f32295a = r1
                r0.<init>()
                return
        }

        @Override // N4.m.a
        public final void onRouteAdded(N4.m r1, N4.m.g r2) {
                r0 = this;
                androidx.mediarouter.app.o r0 = r0.f32295a
                r0.e()
                return
        }

        @Override // N4.m.a
        public final void onRouteChanged(N4.m r1, N4.m.g r2) {
                r0 = this;
                androidx.mediarouter.app.o r0 = r0.f32295a
                r0.e()
                return
        }

        @Override // N4.m.a
        public final void onRouteRemoved(N4.m r1, N4.m.g r2) {
                r0 = this;
                androidx.mediarouter.app.o r0 = r0.f32295a
                r0.e()
                return
        }

        @Override // N4.m.a
        public final void onRouteSelected(N4.m r1, N4.m.g r2) {
                r0 = this;
                androidx.mediarouter.app.o r0 = r0.f32295a
                r0.dismiss()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class d extends androidx.recyclerview.widget.RecyclerView.f<androidx.recyclerview.widget.RecyclerView.D> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.ArrayList<androidx.mediarouter.app.o.d.b> f32296d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final android.view.LayoutInflater f32297e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final android.graphics.drawable.Drawable f32298f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final android.graphics.drawable.Drawable f32299g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final android.graphics.drawable.Drawable f32300h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final android.graphics.drawable.Drawable f32301i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ androidx.mediarouter.app.o f32302j;

        /* JADX INFO: compiled from: MusicApp */
        public class a extends androidx.recyclerview.widget.RecyclerView.D {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public android.widget.TextView f32303u;
        }

        /* JADX INFO: compiled from: MusicApp */
        public class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final java.lang.Object f32304a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f32305b;

            public b(java.lang.Object r2) {
                    r1 = this;
                    r1.<init>()
                    r1.f32304a = r2
                    boolean r0 = r2 instanceof java.lang.String
                    if (r0 == 0) goto Ld
                    r2 = 1
                    r1.f32305b = r2
                    return
                Ld:
                    boolean r2 = r2 instanceof N4.m.g
                    if (r2 == 0) goto L15
                    r2 = 2
                    r1.f32305b = r2
                    return
                L15:
                    java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                    r1.<init>()
                    throw r1
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public class c extends androidx.recyclerview.widget.RecyclerView.D {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public final android.view.View f32306u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public final android.widget.ImageView f32307v;
            public final android.widget.ProgressBar w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            public final android.widget.TextView f32308x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            public final /* synthetic */ androidx.mediarouter.app.o.d f32309y;

            public c(androidx.mediarouter.app.o.d r3, android.view.View r4) {
                    r2 = this;
                    r2.f32309y = r3
                    r2.<init>(r4)
                    r2.f32306u = r4
                    r0 = 2131363825(0x7f0a07f1, float:1.834747E38)
                    android.view.View r0 = r4.findViewById(r0)
                    android.widget.ImageView r0 = (android.widget.ImageView) r0
                    r2.f32307v = r0
                    r0 = 2131363827(0x7f0a07f3, float:1.8347474E38)
                    android.view.View r0 = r4.findViewById(r0)
                    android.widget.ProgressBar r0 = (android.widget.ProgressBar) r0
                    r2.w = r0
                    r1 = 2131363826(0x7f0a07f2, float:1.8347472E38)
                    android.view.View r4 = r4.findViewById(r1)
                    android.widget.TextView r4 = (android.widget.TextView) r4
                    r2.f32308x = r4
                    androidx.mediarouter.app.o r2 = r3.f32302j
                    android.content.Context r2 = r2.f32288h
                    androidx.mediarouter.app.s.i(r2, r0)
                    return
            }
        }

        public d(androidx.mediarouter.app.o r2) {
                r1 = this;
                r1.f32302j = r2
                r1.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.f32296d = r0
                android.content.Context r0 = r2.f32288h
                android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
                r1.f32297e = r0
                android.content.Context r2 = r2.f32288h
                r0 = 2130969568(0x7f0403e0, float:1.7547822E38)
                android.graphics.drawable.Drawable r0 = androidx.mediarouter.app.s.d(r2, r0)
                r1.f32298f = r0
                r0 = 2130969577(0x7f0403e9, float:1.754784E38)
                android.graphics.drawable.Drawable r0 = androidx.mediarouter.app.s.d(r2, r0)
                r1.f32299g = r0
                r0 = 2130969574(0x7f0403e6, float:1.7547834E38)
                android.graphics.drawable.Drawable r0 = androidx.mediarouter.app.s.d(r2, r0)
                r1.f32300h = r0
                r0 = 2130969573(0x7f0403e5, float:1.7547832E38)
                android.graphics.drawable.Drawable r2 = androidx.mediarouter.app.s.d(r2, r0)
                r1.f32301i = r2
                r1.w()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final int d() {
                r0 = this;
                java.util.ArrayList<androidx.mediarouter.app.o$d$b> r0 = r0.f32296d
                int r0 = r0.size()
                return r0
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final int f(int r1) {
                r0 = this;
                java.util.ArrayList<androidx.mediarouter.app.o$d$b> r0 = r0.f32296d
                java.lang.Object r0 = r0.get(r1)
                androidx.mediarouter.app.o$d$b r0 = (androidx.mediarouter.app.o.d.b) r0
                int r0 = r0.f32305b
                return r0
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final void l(androidx.recyclerview.widget.RecyclerView.D r6, int r7) {
                r5 = this;
                int r0 = r5.f(r7)
                java.util.ArrayList<androidx.mediarouter.app.o$d$b> r5 = r5.f32296d
                java.lang.Object r5 = r5.get(r7)
                androidx.mediarouter.app.o$d$b r5 = (androidx.mediarouter.app.o.d.b) r5
                r7 = 1
                if (r0 == r7) goto L73
                r1 = 2
                if (r0 == r1) goto L13
                goto L72
            L13:
                androidx.mediarouter.app.o$d$c r6 = (androidx.mediarouter.app.o.d.c) r6
                java.lang.Object r5 = r5.f32304a
                N4.m$g r5 = (N4.m.g) r5
                r0 = 0
                android.view.View r2 = r6.f32306u
                r2.setVisibility(r0)
                android.widget.ProgressBar r0 = r6.w
                r3 = 4
                r0.setVisibility(r3)
                androidx.mediarouter.app.p r0 = new androidx.mediarouter.app.p
                r0.<init>(r6, r5)
                r2.setOnClickListener(r0)
                java.lang.String r0 = r5.f12854d
                android.widget.TextView r2 = r6.f32308x
                r2.setText(r0)
                androidx.mediarouter.app.o$d r0 = r6.f32309y
                r0.getClass()
                android.net.Uri r2 = r5.f12856f
                if (r2 == 0) goto L54
                androidx.mediarouter.app.o r3 = r0.f32302j     // Catch: java.io.IOException -> L51
                android.content.Context r3 = r3.f32288h     // Catch: java.io.IOException -> L51
                android.content.ContentResolver r3 = r3.getContentResolver()     // Catch: java.io.IOException -> L51
                java.io.InputStream r3 = r3.openInputStream(r2)     // Catch: java.io.IOException -> L51
                r4 = 0
                android.graphics.drawable.Drawable r2 = android.graphics.drawable.Drawable.createFromStream(r3, r4)     // Catch: java.io.IOException -> L51
                if (r2 == 0) goto L54
                goto L6d
            L51:
                r2.toString()
            L54:
                int r2 = r5.f12863n
                if (r2 == r7) goto L6a
                if (r2 == r1) goto L67
                boolean r5 = r5.e()
                if (r5 == 0) goto L64
                android.graphics.drawable.Drawable r5 = r0.f32301i
            L62:
                r2 = r5
                goto L6d
            L64:
                android.graphics.drawable.Drawable r5 = r0.f32298f
                goto L62
            L67:
                android.graphics.drawable.Drawable r5 = r0.f32300h
                goto L62
            L6a:
                android.graphics.drawable.Drawable r5 = r0.f32299g
                goto L62
            L6d:
                android.widget.ImageView r5 = r6.f32307v
                r5.setImageDrawable(r2)
            L72:
                return
            L73:
                androidx.mediarouter.app.o$d$a r6 = (androidx.mediarouter.app.o.d.a) r6
                java.lang.Object r5 = r5.f32304a
                java.lang.String r5 = r5.toString()
                android.widget.TextView r6 = r6.f32303u
                r6.setText(r5)
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final androidx.recyclerview.widget.RecyclerView.D n(android.view.ViewGroup r4, int r5) {
                r3 = this;
                r0 = 1
                r1 = 0
                android.view.LayoutInflater r2 = r3.f32297e
                if (r5 == r0) goto L1c
                r0 = 2
                if (r5 != r0) goto L16
                r5 = 2131559508(0x7f0d0454, float:1.8744362E38)
                android.view.View r4 = r2.inflate(r5, r4, r1)
                androidx.mediarouter.app.o$d$c r5 = new androidx.mediarouter.app.o$d$c
                r5.<init>(r3, r4)
                return r5
            L16:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                r3.<init>()
                throw r3
            L1c:
                r3 = 2131559507(0x7f0d0453, float:1.874436E38)
                android.view.View r3 = r2.inflate(r3, r4, r1)
                androidx.mediarouter.app.o$d$a r4 = new androidx.mediarouter.app.o$d$a
                r4.<init>(r3)
                r5 = 2131363823(0x7f0a07ef, float:1.8347466E38)
                android.view.View r3 = r3.findViewById(r5)
                android.widget.TextView r3 = (android.widget.TextView) r3
                r4.f32303u = r3
                return r4
        }

        public final void w() {
                r5 = this;
                java.util.ArrayList<androidx.mediarouter.app.o$d$b> r0 = r5.f32296d
                r0.clear()
                androidx.mediarouter.app.o$d$b r1 = new androidx.mediarouter.app.o$d$b
                androidx.mediarouter.app.o r2 = r5.f32302j
                android.content.Context r3 = r2.f32288h
                r4 = 2132018956(0x7f14070c, float:1.9676233E38)
                java.lang.String r3 = r3.getString(r4)
                r1.<init>(r3)
                r0.add(r1)
                java.util.ArrayList r1 = r2.f32290k
                java.util.Iterator r1 = r1.iterator()
            L1e:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L33
                java.lang.Object r2 = r1.next()
                N4.m$g r2 = (N4.m.g) r2
                androidx.mediarouter.app.o$d$b r3 = new androidx.mediarouter.app.o$d$b
                r3.<init>(r2)
                r0.add(r3)
                goto L1e
            L33:
                r5.g()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements java.util.Comparator<N4.m.g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final androidx.mediarouter.app.o.e f32310a = null;

        static {
                androidx.mediarouter.app.o$e r0 = new androidx.mediarouter.app.o$e
                r0.<init>()
                androidx.mediarouter.app.o.e.f32310a = r0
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

    public o(android.content.Context r3) {
            r2 = this;
            r0 = 0
            android.view.ContextThemeWrapper r3 = androidx.mediarouter.app.s.a(r0, r3, r0)
            r0 = 2130969576(0x7f0403e8, float:1.7547838E38)
            int r0 = androidx.mediarouter.app.s.g(r3, r0)
            if (r0 != 0) goto L12
            int r0 = androidx.mediarouter.app.s.e(r3)
        L12:
            r2.<init>(r3, r0)
            N4.l r3 = N4.l.f12822c
            r2.f32289j = r3
            androidx.mediarouter.app.o$a r3 = new androidx.mediarouter.app.o$a
            r3.<init>(r2)
            r2.f32285Q = r3
            android.content.Context r3 = r2.getContext()
            N4.m r0 = N4.m.d(r3)
            r2.f32286f = r0
            androidx.mediarouter.app.o$c r0 = new androidx.mediarouter.app.o$c
            r0.<init>(r2)
            r2.f32287g = r0
            r2.f32288h = r3
            android.content.res.Resources r3 = r3.getResources()
            r0 = 2131427412(0x7f0b0054, float:1.847644E38)
            int r3 = r3.getInteger(r0)
            long r0 = (long) r3
            r2.f32283L = r0
            return
    }

    public final void e() {
            r7 = this;
            N4.m$g r0 = r7.f32282H
            if (r0 == 0) goto L5
            goto L75
        L5:
            boolean r0 = r7.f32292y
            if (r0 == 0) goto L75
            java.util.ArrayList r0 = new java.util.ArrayList
            N4.m r1 = r7.f32286f
            r1.getClass()
            java.util.ArrayList r1 = N4.m.f()
            r0.<init>(r1)
            int r1 = r0.size()
        L1b:
            int r2 = r1 + (-1)
            if (r1 <= 0) goto L3d
            java.lang.Object r1 = r0.get(r2)
            N4.m$g r1 = (N4.m.g) r1
            boolean r3 = r1.d()
            if (r3 != 0) goto L38
            boolean r3 = r1.f12857g
            if (r3 == 0) goto L38
            N4.l r3 = r7.f32289j
            boolean r1 = r1.h(r3)
            if (r1 == 0) goto L38
            goto L3b
        L38:
            r0.remove(r2)
        L3b:
            r1 = r2
            goto L1b
        L3d:
            androidx.mediarouter.app.o$e r1 = androidx.mediarouter.app.o.e.f32310a
            java.util.Collections.sort(r0, r1)
            long r1 = android.os.SystemClock.uptimeMillis()
            long r3 = r7.f32284M
            long r1 = r1 - r3
            long r3 = r7.f32283L
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 < 0) goto L65
            long r1 = android.os.SystemClock.uptimeMillis()
            r7.f32284M = r1
            java.util.ArrayList r1 = r7.f32290k
            r1.clear()
            java.util.ArrayList r1 = r7.f32290k
            r1.addAll(r0)
            androidx.mediarouter.app.o$d r7 = r7.l
            r7.w()
            return
        L65:
            androidx.mediarouter.app.o$a r1 = r7.f32285Q
            r2 = 1
            r1.removeMessages(r2)
            android.os.Message r0 = r1.obtainMessage(r2, r0)
            long r5 = r7.f32284M
            long r5 = r5 + r3
            r1.sendMessageAtTime(r0, r5)
        L75:
            return
    }

    public final void f(N4.l r4) {
            r3 = this;
            if (r4 == 0) goto L1f
            N4.l r0 = r3.f32289j
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L1e
            r3.f32289j = r4
            boolean r0 = r3.f32292y
            if (r0 == 0) goto L1b
            N4.m r0 = r3.f32286f
            androidx.mediarouter.app.o$c r1 = r3.f32287g
            r0.j(r1)
            r2 = 1
            r0.a(r4, r1, r2)
        L1b:
            r3.e()
        L1e:
            return
        L1f:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "selector must not be null"
            r3.<init>(r4)
            throw r3
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
            r4 = this;
            super.onAttachedToWindow()
            r0 = 1
            r4.f32292y = r0
            N4.l r1 = r4.f32289j
            androidx.mediarouter.app.o$c r2 = r4.f32287g
            N4.m r3 = r4.f32286f
            r3.a(r1, r2, r0)
            r4.e()
            return
    }

    @Override // p212k.r, p089e.m, android.app.Dialog
    public final void onCreate(android.os.Bundle r4) {
            r3 = this;
            super.onCreate(r4)
            r4 = 2131559506(0x7f0d0452, float:1.8744358E38)
            r3.setContentView(r4)
            android.content.Context r4 = r3.f32288h
            android.view.Window r0 = r3.getWindow()
            android.view.View r0 = r0.getDecorView()
            boolean r1 = androidx.mediarouter.app.s.h(r4)
            if (r1 == 0) goto L1d
            r1 = 2131100540(0x7f06037c, float:1.7813464E38)
            goto L20
        L1d:
            r1 = 2131100539(0x7f06037b, float:1.7813462E38)
        L20:
            int r4 = r4.getColor(r1)
            r0.setBackgroundColor(r4)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r3.f32290k = r4
            r4 = 2131363822(0x7f0a07ee, float:1.8347464E38)
            android.view.View r4 = r3.findViewById(r4)
            android.widget.ImageButton r4 = (android.widget.ImageButton) r4
            androidx.mediarouter.app.o$b r0 = new androidx.mediarouter.app.o$b
            r0.<init>(r3)
            r4.setOnClickListener(r0)
            androidx.mediarouter.app.o$d r4 = new androidx.mediarouter.app.o$d
            r4.<init>(r3)
            r3.l = r4
            r4 = 2131363824(0x7f0a07f0, float:1.8347468E38)
            android.view.View r4 = r3.findViewById(r4)
            androidx.recyclerview.widget.RecyclerView r4 = (androidx.recyclerview.widget.RecyclerView) r4
            r3.f32291x = r4
            androidx.mediarouter.app.o$d r0 = r3.l
            r4.setAdapter(r0)
            androidx.recyclerview.widget.RecyclerView r4 = r3.f32291x
            androidx.recyclerview.widget.LinearLayoutManager r0 = new androidx.recyclerview.widget.LinearLayoutManager
            r1 = 1
            r0.<init>(r1)
            r4.setLayoutManager(r0)
            android.content.Context r4 = r3.f32288h
            android.content.res.Resources r0 = r4.getResources()
            r1 = 2131034133(0x7f050015, float:1.7678775E38)
            boolean r0 = r0.getBoolean(r1)
            r2 = -1
            if (r0 != 0) goto L73
            r0 = r2
            goto L77
        L73:
            int r0 = androidx.mediarouter.app.n.a(r4)
        L77:
            android.content.res.Resources r4 = r4.getResources()
            boolean r4 = r4.getBoolean(r1)
            if (r4 != 0) goto L82
            goto L83
        L82:
            r2 = -2
        L83:
            android.view.Window r3 = r3.getWindow()
            r3.setLayout(r0, r2)
            return
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
            r2 = this;
            super.onDetachedFromWindow()
            r0 = 0
            r2.f32292y = r0
            N4.m r0 = r2.f32286f
            androidx.mediarouter.app.o$c r1 = r2.f32287g
            r0.j(r1)
            androidx.mediarouter.app.o$a r2 = r2.f32285Q
            r0 = 1
            r2.removeMessages(r0)
            return
    }
}
