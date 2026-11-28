package p468x2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x2.W.a f82834a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends x2.W.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.view.WindowInsetsController f82835a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p468x2.C6777v f82836b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final android.view.Window f82837c;

        public a(android.view.Window r2, p468x2.C6777v r3) {
                r1 = this;
                android.view.WindowInsetsController r0 = r2.getInsetsController()
                r1.<init>(r0, r3)
                r1.f82837c = r2
                return
        }

        public a(android.view.WindowInsetsController r2, p468x2.C6777v r3) {
                r1 = this;
                r1.<init>()
                F.b0 r0 = new F.b0
                r0.<init>()
                r1.f82835a = r2
                r1.f82836b = r3
                return
        }

        public boolean a() {
                r1 = this;
                android.view.WindowInsetsController r1 = r1.f82835a
                r0 = 0
                r1.setSystemBarsAppearance(r0, r0)
                int r1 = r1.getSystemBarsAppearance()
                r1 = r1 & 16
                if (r1 == 0) goto L10
                r1 = 1
                return r1
            L10:
                return r0
        }

        public boolean b() {
                r1 = this;
                android.view.WindowInsetsController r1 = r1.f82835a
                r0 = 0
                r1.setSystemBarsAppearance(r0, r0)
                int r1 = r1.getSystemBarsAppearance()
                r1 = r1 & 8
                if (r1 == 0) goto L10
                r1 = 1
                return r1
            L10:
                return r0
        }

        public void c() {
                r3 = this;
                android.view.Window r0 = r3.f82837c
                r1 = 2
                if (r0 == 0) goto L1e
                android.view.View r0 = r0.getDecorView()
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                r2 = 356039078(0x1538b9a6, float:3.7304955E-26)
                r0.setTag(r2, r1)
                r0 = 2048(0x800, float:2.87E-42)
                r3.e(r0)
                r0 = 4096(0x1000, float:5.74E-42)
                r3.d(r0)
                return
            L1e:
                android.view.WindowInsetsController r3 = r3.f82835a
                r3.setSystemBarsBehavior(r1)
                return
        }

        public final void d(int r2) {
                r1 = this;
                android.view.Window r1 = r1.f82837c
                android.view.View r1 = r1.getDecorView()
                int r0 = r1.getSystemUiVisibility()
                r2 = r2 | r0
                r1.setSystemUiVisibility(r2)
                return
        }

        public final void e(int r2) {
                r1 = this;
                android.view.Window r1 = r1.f82837c
                android.view.View r1 = r1.getDecorView()
                int r0 = r1.getSystemUiVisibility()
                int r2 = ~r2
                r2 = r2 & r0
                r1.setSystemUiVisibility(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends x2.W.a {
        @Override // x2.W.a
        public final void c() {
                r1 = this;
                r0 = 2
                android.view.WindowInsetsController r1 = r1.f82835a
                r1.setSystemBarsBehavior(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends x2.W.b {
        @Override // x2.W.a
        public final boolean a() {
                r0 = this;
                android.view.WindowInsetsController r0 = r0.f82835a
                int r0 = r0.getSystemBarsAppearance()
                r0 = r0 & 16
                if (r0 == 0) goto Lc
                r0 = 1
                return r0
            Lc:
                r0 = 0
                return r0
        }

        @Override // x2.W.a
        public final boolean b() {
                r0 = this;
                android.view.WindowInsetsController r0 = r0.f82835a
                int r0 = r0.getSystemBarsAppearance()
                r0 = r0 & 8
                if (r0 == 0) goto Lc
                r0 = 1
                return r0
            Lc:
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {
    }

    public W(android.view.Window r3, android.view.View r4) {
            r2 = this;
            r2.<init>()
            x2.v r0 = new x2.v
            r0.<init>(r4)
            int r4 = android.os.Build.VERSION.SDK_INT
            r1 = 35
            if (r4 < r1) goto L16
            x2.W$c r4 = new x2.W$c
            r4.<init>(r3, r0)
            r2.f82834a = r4
            return
        L16:
            x2.W$a r4 = new x2.W$a
            r4.<init>(r3, r0)
            r2.f82834a = r4
            return
    }

    @java.lang.Deprecated
    public W(android.view.WindowInsetsController r3) {
            r2 = this;
            r2.<init>()
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 35
            if (r0 < r1) goto L16
            x2.W$c r0 = new x2.W$c
            x2.v r1 = new x2.v
            r1.<init>(r3)
            r0.<init>(r3, r1)
            r2.f82834a = r0
            return
        L16:
            x2.W$a r0 = new x2.W$a
            x2.v r1 = new x2.v
            r1.<init>(r3)
            r0.<init>(r3, r1)
            r2.f82834a = r0
            return
    }

    public final void a(boolean r4) {
            r3 = this;
            x2.W$a r3 = r3.f82834a
            android.view.WindowInsetsController r0 = r3.f82835a
            android.view.Window r1 = r3.f82837c
            r2 = 16
            if (r4 == 0) goto L13
            if (r1 == 0) goto Lf
            r3.d(r2)
        Lf:
            r0.setSystemBarsAppearance(r2, r2)
            return
        L13:
            if (r1 == 0) goto L18
            r3.e(r2)
        L18:
            r3 = 0
            r0.setSystemBarsAppearance(r3, r2)
            return
    }

    public final void b(boolean r5) {
            r4 = this;
            x2.W$a r4 = r4.f82834a
            android.view.WindowInsetsController r0 = r4.f82835a
            android.view.Window r1 = r4.f82837c
            r2 = 8192(0x2000, float:1.148E-41)
            r3 = 8
            if (r5 == 0) goto L15
            if (r1 == 0) goto L11
            r4.d(r2)
        L11:
            r0.setSystemBarsAppearance(r3, r3)
            return
        L15:
            if (r1 == 0) goto L1a
            r4.e(r2)
        L1a:
            r4 = 0
            r0.setSystemBarsAppearance(r4, r3)
            return
    }
}
