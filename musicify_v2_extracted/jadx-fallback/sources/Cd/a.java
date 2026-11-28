package Cd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends Z0.c implements p506z0.InterfaceC6961c1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.graphics.drawable.Drawable f2122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p506z0.C0 f2123g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p506z0.C0 f2124h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p020ai.t f2125j;

    /* JADX INFO: renamed from: Cd.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C0021a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2126a = null;

        static {
                O1.n[] r0 = O1.n.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                O1.n r1 = O1.n.Ltr     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                O1.n r1 = O1.n.Rtl     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Cd.a.C0021a.f2126a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<Cd.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Cd.a f2127a;

        public b(Cd.a r1) {
                r0 = this;
                r0.f2127a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final Cd.b invoke() {
                r1 = this;
                Cd.b r0 = new Cd.b
                Cd.a r1 = r1.f2127a
                r0.<init>(r1)
                return r0
        }
    }

    public a(android.graphics.drawable.Drawable r5) {
            r4 = this;
            java.lang.String r0 = "drawable"
            kotlin.jvm.internal.l.g(r5, r0)
            r4.<init>()
            r4.f2122f = r5
            r0 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            z0.C0 r1 = C4.f.h(r1)
            r4.f2123g = r1
            java.lang.Object r1 = Cd.c.f2129a
            int r1 = r5.getIntrinsicWidth()
            if (r1 < 0) goto L32
            int r1 = r5.getIntrinsicHeight()
            if (r1 < 0) goto L32
            int r1 = r5.getIntrinsicWidth()
            float r1 = (float) r1
            int r2 = r5.getIntrinsicHeight()
            float r2 = (float) r2
            long r1 = J2.a.b(r1, r2)
            goto L37
        L32:
            r1 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
        L37:
            U0.f r3 = new U0.f
            r3.<init>(r1)
            z0.C0 r1 = C4.f.h(r3)
            r4.f2124h = r1
            Cd.a$b r1 = new Cd.a$b
            r1.<init>(r4)
            ai.t r1 = p020ai.l.b(r1)
            r4.f2125j = r1
            int r4 = r5.getIntrinsicWidth()
            if (r4 < 0) goto L64
            int r4 = r5.getIntrinsicHeight()
            if (r4 < 0) goto L64
            int r4 = r5.getIntrinsicWidth()
            int r1 = r5.getIntrinsicHeight()
            r5.setBounds(r0, r0, r4, r1)
        L64:
            return
    }

    @Override // Z0.c
    public final boolean a(float r3) {
            r2 = this;
            r0 = 255(0xff, float:3.57E-43)
            float r1 = (float) r0
            float r3 = r3 * r1
            int r3 = p347qi.a.b(r3)
            r1 = 0
            int r3 = p425ui.j.h(r3, r1, r0)
            android.graphics.drawable.Drawable r2 = r2.f2122f
            r2.setAlpha(r3)
            r2 = 1
            return r2
    }

    @Override // Z0.c
    public final boolean b(V0.C2559z r1) {
            r0 = this;
            if (r1 == 0) goto L5
            android.graphics.ColorFilter r1 = r1.f23314a
            goto L6
        L5:
            r1 = 0
        L6:
            android.graphics.drawable.Drawable r0 = r0.f2122f
            r0.setColorFilter(r1)
            r0 = 1
            return r0
    }

    @Override // Z0.c
    public final void c(O1.n r3) {
            r2 = this;
            java.lang.String r0 = "layoutDirection"
            kotlin.jvm.internal.l.g(r3, r0)
            int[] r0 = Cd.a.C0021a.f2126a
            int r3 = r3.ordinal()
            r3 = r0[r3]
            r0 = 1
            if (r3 == r0) goto L1a
            r1 = 2
            if (r3 != r1) goto L14
            goto L1b
        L14:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
        L1a:
            r0 = 0
        L1b:
            android.graphics.drawable.Drawable r2 = r2.f2122f
            r2.setLayoutDirection(r0)
            return
    }

    @Override // p506z0.InterfaceC6961c1
    public final void d() {
            r1 = this;
            ai.t r0 = r1.f2125j
            java.lang.Object r0 = r0.getValue()
            android.graphics.drawable.Drawable$Callback r0 = (android.graphics.drawable.Drawable.Callback) r0
            android.graphics.drawable.Drawable r1 = r1.f2122f
            r1.setCallback(r0)
            r0 = 1
            r1.setVisible(r0, r0)
            boolean r0 = r1 instanceof android.graphics.drawable.Animatable
            if (r0 == 0) goto L1a
            android.graphics.drawable.Animatable r1 = (android.graphics.drawable.Animatable) r1
            r1.start()
        L1a:
            return
    }

    @Override // p506z0.InterfaceC6961c1
    public final void e() {
            r0 = this;
            r0.f()
            return
    }

    @Override // p506z0.InterfaceC6961c1
    public final void f() {
            r1 = this;
            android.graphics.drawable.Drawable r1 = r1.f2122f
            boolean r0 = r1 instanceof android.graphics.drawable.Animatable
            if (r0 == 0) goto Lc
            r0 = r1
            android.graphics.drawable.Animatable r0 = (android.graphics.drawable.Animatable) r0
            r0.stop()
        Lc:
            r0 = 0
            r1.setVisible(r0, r0)
            r0 = 0
            r1.setCallback(r0)
            return
    }

    @Override // Z0.c
    public final long h() {
            r2 = this;
            z0.C0 r2 = r2.f2124h
            java.lang.Object r2 = r2.getValue()
            U0.f r2 = (U0.f) r2
            long r0 = r2.f21757a
            return r0
    }

    @Override // Z0.c
    public final void i(X0.e r5) {
            r4 = this;
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r5, r0)
            X0.a$b r0 = r5.E1()
            V0.x r0 = r0.a()
            z0.C0 r1 = r4.f2123g
            java.lang.Object r1 = r1.getValue()
            java.lang.Number r1 = (java.lang.Number) r1
            r1.intValue()
            long r1 = r5.c()
            float r1 = U0.f.d(r1)
            int r1 = p347qi.a.b(r1)
            long r2 = r5.c()
            float r5 = U0.f.b(r2)
            int r5 = p347qi.a.b(r5)
            r2 = 0
            android.graphics.drawable.Drawable r4 = r4.f2122f
            r4.setBounds(r2, r2, r1, r5)
            r0.save()     // Catch: java.lang.Throwable -> L44
            android.graphics.Canvas r5 = V0.C2537c.b(r0)     // Catch: java.lang.Throwable -> L44
            r4.draw(r5)     // Catch: java.lang.Throwable -> L44
            r0.g()
            return
        L44:
            r4 = move-exception
            r0.g()
            throw r4
    }
}
