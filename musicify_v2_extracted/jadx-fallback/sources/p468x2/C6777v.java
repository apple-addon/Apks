package p468x2;

/* JADX INFO: renamed from: x2.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6777v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p468x2.C6777v.b f82884a;

    /* JADX INFO: renamed from: x2.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p468x2.C6777v.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.view.View f82885a;

        public a(android.view.View r1) {
                r0 = this;
                r0.<init>()
                r0.f82885a = r1
                return
        }

        public void a() {
                r2 = this;
                android.view.View r2 = r2.f82885a
                if (r2 == 0) goto L18
                android.content.Context r0 = r2.getContext()
                java.lang.String r1 = "input_method"
                java.lang.Object r0 = r0.getSystemService(r1)
                android.view.inputmethod.InputMethodManager r0 = (android.view.inputmethod.InputMethodManager) r0
                android.os.IBinder r2 = r2.getWindowToken()
                r1 = 0
                r0.hideSoftInputFromWindow(r2, r1)
            L18:
                return
        }

        public void b() {
                r2 = this;
                android.view.View r2 = r2.f82885a
                if (r2 != 0) goto L5
                goto L3d
            L5:
                boolean r0 = r2.isInEditMode()
                if (r0 != 0) goto L1b
                boolean r0 = r2.onCheckIsTextEditor()
                if (r0 == 0) goto L12
                goto L1b
            L12:
                android.view.View r0 = r2.getRootView()
                android.view.View r0 = r0.findFocus()
                goto L1f
            L1b:
                r2.requestFocus()
                r0 = r2
            L1f:
                if (r0 != 0) goto L2c
                android.view.View r2 = r2.getRootView()
                r0 = 16908290(0x1020002, float:2.3877235E-38)
                android.view.View r0 = r2.findViewById(r0)
            L2c:
                if (r0 == 0) goto L3d
                boolean r2 = r0.hasWindowFocus()
                if (r2 == 0) goto L3d
                com.apple.android.music.collection.mediaapi.fragment.K r2 = new com.apple.android.music.collection.mediaapi.fragment.K
                r1 = 1
                r2.<init>(r0, r1)
                r0.post(r2)
            L3d:
                return
        }
    }

    /* JADX INFO: renamed from: x2.v$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends p468x2.C6777v.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public android.view.View f82886b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public android.view.WindowInsetsController f82887c;

        @Override // p468x2.C6777v.a
        public final void a() {
                r5 = this;
                android.view.View r0 = r5.f82886b
                android.view.WindowInsetsController r1 = r5.f82887c
                if (r1 == 0) goto L7
                goto Lf
            L7:
                if (r0 == 0) goto Le
                android.view.WindowInsetsController r1 = r0.getWindowInsetsController()
                goto Lf
            Le:
                r1 = 0
            Lf:
                if (r1 == 0) goto L45
                java.util.concurrent.atomic.AtomicBoolean r5 = new java.util.concurrent.atomic.AtomicBoolean
                r2 = 0
                r5.<init>(r2)
                x2.w r3 = new x2.w
                r3.<init>(r5)
                r1.addOnControllableInsetsChangedListener(r3)
                boolean r5 = r5.get()
                if (r5 != 0) goto L3a
                if (r0 == 0) goto L3a
                android.content.Context r5 = r0.getContext()
                java.lang.String r4 = "input_method"
                java.lang.Object r5 = r5.getSystemService(r4)
                android.view.inputmethod.InputMethodManager r5 = (android.view.inputmethod.InputMethodManager) r5
                android.os.IBinder r0 = r0.getWindowToken()
                r5.hideSoftInputFromWindow(r0, r2)
            L3a:
                r1.removeOnControllableInsetsChangedListener(r3)
                int r5 = android.view.WindowInsets.Type.ime()
                r1.hide(r5)
                return
            L45:
                super.a()
                return
        }

        @Override // p468x2.C6777v.a
        public final void b() {
                r3 = this;
                android.view.View r0 = r3.f82886b
                if (r0 == 0) goto L19
                int r1 = android.os.Build.VERSION.SDK_INT
                r2 = 33
                if (r1 >= r2) goto L19
                android.content.Context r1 = r0.getContext()
                java.lang.String r2 = "input_method"
                java.lang.Object r1 = r1.getSystemService(r2)
                android.view.inputmethod.InputMethodManager r1 = (android.view.inputmethod.InputMethodManager) r1
                r1.isActive()
            L19:
                android.view.WindowInsetsController r1 = r3.f82887c
                if (r1 == 0) goto L1e
                goto L26
            L1e:
                if (r0 == 0) goto L25
                android.view.WindowInsetsController r1 = r0.getWindowInsetsController()
                goto L26
            L25:
                r1 = 0
            L26:
                if (r1 == 0) goto L2f
                int r0 = android.view.WindowInsets.Type.ime()
                r1.show(r0)
            L2f:
                super.b()
                return
        }
    }

    /* JADX INFO: renamed from: x2.v$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {
    }

    public C6777v(android.view.View r2) {
            r1 = this;
            r1.<init>()
            x2.v$b r0 = new x2.v$b
            r0.<init>(r2)
            r0.f82886b = r2
            r1.f82884a = r0
            return
    }

    @java.lang.Deprecated
    public C6777v(android.view.WindowInsetsController r3) {
            r2 = this;
            r2.<init>()
            x2.v$b r0 = new x2.v$b
            r1 = 0
            r0.<init>(r1)
            r0.f82887c = r3
            r2.f82884a = r0
            return
    }
}
