package p276n6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final android.graphics.Bitmap.Config[] f65741a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final android.graphics.Bitmap.Config f65742b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final jk.t f65743c = null;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f65744a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f65745b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f65746c = null;

        static {
                Z5.f[] r0 = Z5.f.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                Z5.f r2 = Z5.f.MEMORY_CACHE     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                Z5.f r3 = Z5.f.MEMORY     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                r3 = 3
                Z5.f r4 = Z5.f.DISK     // Catch: java.lang.NoSuchFieldError -> L22
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r0[r4] = r3     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                r4 = 4
                Z5.f r5 = Z5.f.NETWORK     // Catch: java.lang.NoSuchFieldError -> L2b
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r0[r5] = r4     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                n6.g.a.f65744a = r0
                android.widget.ImageView$ScaleType[] r0 = android.widget.ImageView.ScaleType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                android.widget.ImageView$ScaleType r5 = android.widget.ImageView.ScaleType.FIT_START     // Catch: java.lang.NoSuchFieldError -> L3c
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3c
                r0[r5] = r1     // Catch: java.lang.NoSuchFieldError -> L3c
            L3c:
                android.widget.ImageView$ScaleType r5 = android.widget.ImageView.ScaleType.FIT_CENTER     // Catch: java.lang.NoSuchFieldError -> L44
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L44
                r0[r5] = r2     // Catch: java.lang.NoSuchFieldError -> L44
            L44:
                android.widget.ImageView$ScaleType r5 = android.widget.ImageView.ScaleType.FIT_END     // Catch: java.lang.NoSuchFieldError -> L4c
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4c
                r0[r5] = r3     // Catch: java.lang.NoSuchFieldError -> L4c
            L4c:
                android.widget.ImageView$ScaleType r3 = android.widget.ImageView.ScaleType.CENTER_INSIDE     // Catch: java.lang.NoSuchFieldError -> L54
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L54
                r0[r3] = r4     // Catch: java.lang.NoSuchFieldError -> L54
            L54:
                n6.g.a.f65745b = r0
                j6.f[] r0 = p198j6.f.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                j6.f r3 = p198j6.f.FILL     // Catch: java.lang.NoSuchFieldError -> L65
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L65
                r0[r3] = r1     // Catch: java.lang.NoSuchFieldError -> L65
            L65:
                j6.f r1 = p198j6.f.FIT     // Catch: java.lang.NoSuchFieldError -> L6d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L6d
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L6d
            L6d:
                n6.g.a.f65746c = r0
                return
        }
    }

    static {
            r0 = 2
            android.graphics.Bitmap$Config[] r0 = new android.graphics.Bitmap.Config[r0]
            r1 = 0
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
            r0[r1] = r2
            r1 = 1
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.RGBA_F16
            r0[r1] = r2
            p276n6.g.f65741a = r0
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.HARDWARE
            p276n6.g.f65742b = r0
            jk.t$a r0 = new jk.t$a
            r0.<init>()
            jk.t r0 = r0.e()
            p276n6.g.f65743c = r0
            return
    }

    public static final void a(java.io.Closeable r0) {
            r0.close()     // Catch: java.lang.Exception -> L3 java.lang.RuntimeException -> L4
        L3:
            return
        L4:
            r0 = move-exception
            throw r0
    }

    public static final java.lang.String b(android.webkit.MimeTypeMap r2, java.lang.String r3) {
            if (r3 == 0) goto L28
            boolean r0 = Gj.A.Q(r3)
            if (r0 == 0) goto L9
            goto L28
        L9:
            r0 = 35
            java.lang.String r3 = Gj.A.j0(r3, r0)
            r0 = 63
            java.lang.String r3 = Gj.A.j0(r3, r0)
            r0 = 47
            java.lang.String r3 = Gj.A.f0(r0, r3, r3)
            r0 = 46
            java.lang.String r1 = ""
            java.lang.String r3 = Gj.A.f0(r0, r3, r1)
            java.lang.String r2 = r2.getMimeTypeFromExtension(r3)
            return r2
        L28:
            r2 = 0
            return r2
    }

    public static final p178i6.t c(android.view.View r4) {
            r0 = 2131362407(0x7f0a0267, float:1.8344594E38)
            java.lang.Object r1 = r4.getTag(r0)
            boolean r2 = r1 instanceof p178i6.t
            r3 = 0
            if (r2 == 0) goto Lf
            i6.t r1 = (p178i6.t) r1
            goto L10
        Lf:
            r1 = r3
        L10:
            if (r1 != 0) goto L33
            monitor-enter(r4)
            java.lang.Object r1 = r4.getTag(r0)     // Catch: java.lang.Throwable -> L1f
            boolean r2 = r1 instanceof p178i6.t     // Catch: java.lang.Throwable -> L1f
            if (r2 == 0) goto L21
            r3 = r1
            i6.t r3 = (p178i6.t) r3     // Catch: java.lang.Throwable -> L1f
            goto L21
        L1f:
            r0 = move-exception
            goto L31
        L21:
            if (r3 == 0) goto L24
            goto L2f
        L24:
            i6.t r3 = new i6.t     // Catch: java.lang.Throwable -> L1f
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L1f
            r4.addOnAttachStateChangeListener(r3)     // Catch: java.lang.Throwable -> L1f
            r4.setTag(r0, r3)     // Catch: java.lang.Throwable -> L1f
        L2f:
            monitor-exit(r4)
            return r3
        L31:
            monitor-exit(r4)
            throw r0
        L33:
            return r1
    }

    public static final boolean d(android.net.Uri r2) {
            java.lang.String r0 = r2.getScheme()
            java.lang.String r1 = "file"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L20
            java.util.List r2 = r2.getPathSegments()
            java.lang.Object r2 = p042bi.v.d0(r2)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r0 = "android_asset"
            boolean r2 = kotlin.jvm.internal.l.c(r2, r0)
            if (r2 == 0) goto L20
            r2 = 1
            return r2
        L20:
            r2 = 0
            return r2
    }

    public static final int e(p198j6.a r1, p198j6.f r2) {
            boolean r0 = r1 instanceof p198j6.a.C0719a
            if (r0 == 0) goto L9
            j6.a$a r1 = (p198j6.a.C0719a) r1
            int r1 = r1.f60219a
            return r1
        L9:
            int[] r1 = n6.g.a.f65746c
            int r2 = r2.ordinal()
            r1 = r1[r2]
            r2 = 1
            if (r1 == r2) goto L21
            r2 = 2
            if (r1 != r2) goto L1b
            r1 = 2147483647(0x7fffffff, float:NaN)
            return r1
        L1b:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
        L21:
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            return r1
    }
}
