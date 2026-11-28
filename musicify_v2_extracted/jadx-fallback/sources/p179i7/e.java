package p179i7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReference<Ic.f> f59690a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.regex.Pattern f59691b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.regex.Pattern f59692c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.regex.Pattern[] f59693d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static p015ad.h f59694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f59695f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int[] f59696g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i7.e.a f59697h = null;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements p015ad.g<android.graphics.Bitmap> {
        @Override // p015ad.g
        public final void c(java.lang.Object r1, java.lang.Object r2, Ic.a r3, boolean r4) {
                r0 = this;
                android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
                java.util.concurrent.atomic.AtomicReference<Ic.f> r0 = p179i7.e.f59690a
                java.util.Objects.toString(r2)
                return
        }

        @Override // p015ad.g
        public final void j(Kc.q r1, java.lang.Object r2, p037bd.i r3) {
                r0 = this;
                java.util.concurrent.atomic.AtomicReference<Ic.f> r0 = p179i7.e.f59690a
                java.util.Objects.toString(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements i7.k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f59698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p037bd.h f59699b;

        public b(p037bd.h r1) {
                r0 = this;
                r0.<init>()
                r0.f59699b = r1
                r1 = 1
                r0.f59698a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.String f59700a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f59701b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f59702c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p015ad.h f59703d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public p199j7.a f59704e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final p037bd.i<android.graphics.Bitmap> f59705f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public android.view.View f59706g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public java.lang.Object f59707h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f59708i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public java.lang.String f59709j;

        public c(java.lang.String r1, int r2, int r3, p037bd.g r4) {
                r0 = this;
                r0.<init>()
                r0.f59700a = r1
                r0.f59701b = r2
                r0.f59702c = r3
                r0.f59705f = r4
                return
        }

        public c(java.lang.String r1, android.view.View r2, p037bd.i<android.graphics.Bitmap> r3) {
                r0 = this;
                r0.<init>()
                r0.f59700a = r1
                r0.f59706g = r2
                r1 = 1
                r0.f59708i = r1
                r0.f59705f = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d<R> implements p015ad.g<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.String f59710a;

        @Override // p015ad.g
        public final void c(java.lang.Object r1, java.lang.Object r2, Ic.a r3, boolean r4) {
                r0 = this;
                java.util.concurrent.atomic.AtomicReference<Ic.f> r0 = p179i7.e.f59690a
                java.util.Objects.toString(r2)
                return
        }

        @Override // p015ad.g
        public final void j(Kc.q r1, java.lang.Object r2, p037bd.i r3) {
                r0 = this;
                java.util.concurrent.atomic.AtomicReference<Ic.f> r1 = p179i7.e.f59690a
                java.util.Objects.toString(r2)
                java.lang.String r1 = r0.f59710a
                if (r1 == 0) goto L23
                gc.d r1 = p144gc.d.d()
                com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
                r1.getClass()
                boolean r1 = p144gc.d.c(r2)
                if (r1 == 0) goto L23
                java.lang.String r0 = r0.f59710a
                i7.j r1 = p179i7.j.INSTANCE
                r1.v(r0)
            L23:
                return
        }
    }

    static {
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            dd.d r1 = new dd.d
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.<init>(r2)
            r0.<init>(r1)
            p179i7.e.f59690a = r0
            java.lang.String r0 = "([0-9]+x[0-9]+)"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            p179i7.e.f59691b = r0
            java.lang.String r0 = "([0-9]+x[0-9]+)+[a-z][a-z]"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            p179i7.e.f59692c = r0
            java.lang.String r0 = "cover[0-9]+x[0-9]+\\.jpeg"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            java.lang.String r1 = "600x600bb-85\\.jpg"
            java.util.regex.Pattern r1 = java.util.regex.Pattern.compile(r1)
            java.lang.String r2 = "600x600sr\\.jpg"
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2)
            java.util.regex.Pattern[] r0 = new java.util.regex.Pattern[]{r0, r1, r2}
            p179i7.e.f59693d = r0
            r0 = 10000(0x2710, float:1.4013E-41)
            p179i7.e.f59695f = r0
            android.os.Handler r0 = new android.os.Handler
            r0.<init>()
            i7.e$a r0 = new i7.e$a
            r0.<init>()
            p179i7.e.f59697h = r0
            return
    }

    public static java.lang.String a(java.lang.String r3) {
            r0 = 0
            java.lang.String r3 = b(r3, r0)
            java.lang.String r0 = "{w}"
            r1 = 600(0x258, float:8.41E-43)
            java.lang.String r2 = java.lang.String.valueOf(r1)
            java.lang.String r3 = r3.replace(r0, r2)
            java.lang.String r0 = "{h}"
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r3 = r3.replace(r0, r1)
            return r3
    }

    public static java.lang.String b(java.lang.String r3, boolean r4) {
            if (r3 != 0) goto L4
            r3 = 0
            return r3
        L4:
            r0 = 47
            int r0 = r3.lastIndexOf(r0)
            r1 = -1
            if (r0 != r1) goto Le
            goto L64
        Le:
            int r1 = r3.length()
            java.lang.String r1 = r3.substring(r0, r1)
            r2 = 0
            if (r4 == 0) goto L3f
            java.util.regex.Pattern r4 = p179i7.e.f59692c
            java.util.regex.Matcher r4 = r4.matcher(r1)
            boolean r1 = r4.find()
            if (r1 == 0) goto L64
            java.lang.String r1 = "{w}x{h}{c}"
            java.lang.String r4 = r4.replaceFirst(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = r3.substring(r2, r0)
            r1.append(r3)
            r1.append(r4)
            java.lang.String r3 = r1.toString()
            return r3
        L3f:
            java.util.regex.Pattern r4 = p179i7.e.f59691b
            java.util.regex.Matcher r4 = r4.matcher(r1)
            boolean r1 = r4.find()
            if (r1 == 0) goto L64
            java.lang.String r1 = "{w}x{h}"
            java.lang.String r4 = r4.replaceFirst(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = r3.substring(r2, r0)
            r1.append(r3)
            r1.append(r4)
            java.lang.String r3 = r1.toString()
        L64:
            return r3
    }

    public static com.bumptech.glide.l c(i7.e.c r1) {
            android.view.View r1 = r1.f59706g
            if (r1 == 0) goto L9
            com.bumptech.glide.l r1 = com.bumptech.glide.c.e(r1)
            return r1
        L9:
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            Xc.i r0 = com.bumptech.glide.c.b(r1)
            com.bumptech.glide.l r1 = r0.c(r1)
            return r1
    }

    public static void d(android.view.View r3, p037bd.h r4) {
            i7.e$b r0 = new i7.e$b
            r0.<init>(r4)
            r4 = 2131364699(0x7f0a0b5b, float:1.8349242E38)
            java.lang.Object r1 = r3.getTag(r4)
            boolean r2 = r1 instanceof p179i7.k
            if (r2 == 0) goto L18
            i7.k r1 = (p179i7.k) r1
            r1.f59720b = r0
            r1.b()
            return
        L18:
            i7.k r1 = new i7.k
            r1.<init>()
            r2 = -1
            r1.f59721c = r2
            r1.f59722d = r2
            r2 = 0
            r1.f59723e = r2
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
            r2.<init>(r3)
            r1.f59719a = r2
            r1.f59720b = r0
            r3.addOnAttachStateChangeListener(r1)
            r1.b()
            r3.setTag(r4, r1)
            return
    }

    public static boolean e(java.lang.String r5) {
            r0 = 0
            if (r5 != 0) goto L4
            return r0
        L4:
            r1 = 63
            int r1 = r5.indexOf(r1)
            if (r1 < 0) goto L10
            java.lang.String r5 = r5.substring(r0, r1)
        L10:
            r1 = 47
            int r1 = r5.lastIndexOf(r1)
            r2 = -1
            if (r1 != r2) goto L1a
            return r0
        L1a:
            java.lang.String r5 = r5.substring(r1)
            java.util.regex.Pattern[] r1 = p179i7.e.f59693d
            int r2 = r1.length
            r3 = r0
        L22:
            if (r3 >= r2) goto L34
            r4 = r1[r3]
            java.util.regex.Matcher r4 = r4.matcher(r5)
            boolean r4 = r4.find()
            if (r4 == 0) goto L31
            return r0
        L31:
            int r3 = r3 + 1
            goto L22
        L34:
            java.lang.String r1 = "{w}x{h}"
            boolean r1 = r5.contains(r1)
            if (r1 != 0) goto L4a
            java.util.regex.Pattern r1 = p179i7.a.f59679b
            java.util.regex.Matcher r5 = r1.matcher(r5)
            boolean r5 = r5.find()
            if (r5 == 0) goto L49
            goto L4a
        L49:
            return r0
        L4a:
            r5 = 1
            return r5
    }

    public static void f(i7.e.c r4) {
            boolean r0 = r4.f59708i
            r1 = 0
            if (r0 == 0) goto L21
            android.view.View r0 = r4.f59706g
            java.lang.String r2 = "View shouldn't be null"
            P0.o.h(r0, r2)
            java.lang.String r0 = r4.f59700a
            if (r0 != 0) goto L16
            r4.f59707h = r1
            g(r4)
            return
        L16:
            android.view.View r0 = r4.f59706g
            i7.d r1 = new i7.d
            r1.<init>(r4)
            d(r0, r1)
            return
        L21:
            ad.h r0 = r4.f59703d
            if (r0 != 0) goto L30
            ad.h r0 = new ad.h
            r0.<init>()
            ad.a r0 = r0.c()
            ad.h r0 = (p015ad.h) r0
        L30:
            int r2 = r4.f59701b
            int r3 = r4.f59702c
            ad.a r0 = r0.t(r2, r3)
            ad.h r0 = (p015ad.h) r0
            r4.f59703d = r0
            android.view.View r0 = r4.f59706g
            if (r0 == 0) goto L4e
            java.lang.String r0 = r4.f59700a
            if (r0 != 0) goto L4a
            r4.f59707h = r1
            g(r4)
            return
        L4a:
            h(r4)
            return
        L4e:
            h(r4)
            return
    }

    public static void g(i7.e.c r5) {
            r0 = 0
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            android.view.View r2 = r5.f59706g
            if (r2 == 0) goto Lf
            android.content.Context r1 = r2.getContext()
        Lf:
            boolean r2 = r1 instanceof androidx.lifecycle.C
            if (r2 == 0) goto L21
            androidx.lifecycle.C r1 = (androidx.lifecycle.C) r1
            androidx.lifecycle.u r1 = r1.getLifecycle()
            androidx.lifecycle.u$b r1 = r1.b()
            androidx.lifecycle.u$b r2 = androidx.lifecycle.AbstractC2922u.b.DESTROYED
            if (r1 == r2) goto L8f
        L21:
            ad.h r1 = r5.f59703d
            if (r1 != 0) goto L27
            ad.h r1 = p179i7.e.f59694e
        L27:
            int r2 = p179i7.e.f59695f
            ad.a r1 = r1.C(r2)
            ad.h r1 = (p015ad.h) r1
            java.lang.Object r2 = r5.f59707h
            java.util.Objects.toString(r2)
            bd.i<android.graphics.Bitmap> r2 = r5.f59705f
            if (r2 == 0) goto L3a
            r3 = r2
            goto L3c
        L3a:
            android.view.View r3 = r5.f59706g
        L3c:
            java.util.Objects.toString(r3)
            com.bumptech.glide.l r3 = c(r5)
            com.bumptech.glide.k r3 = r3.j()
            Ic.b r4 = Ic.b.PREFER_ARGB_8888
            ad.a r3 = r3.k(r4)
            com.bumptech.glide.k r3 = (com.bumptech.glide.k) r3
            java.lang.Object r4 = r5.f59707h
            com.bumptech.glide.k r3 = r3.S(r4)
            com.bumptech.glide.k r1 = r3.J(r1)
            i7.e$a r3 = p179i7.e.f59697h
            com.bumptech.glide.k r1 = r1.I(r3)
            i7.e$d r3 = new i7.e$d
            r3.<init>()
            r3.f59710a = r0
            java.lang.String r4 = r5.f59709j
            r3.f59710a = r4
            com.bumptech.glide.k r1 = r1.I(r3)
            if (r1 == 0) goto L8f
            if (r2 == 0) goto L80
            com.bumptech.glide.k r5 = i(r5)
            com.bumptech.glide.k r5 = r1.N(r5)
            ed.e$a r1 = p103ed.e.f57228a
            r5.P(r2, r0, r5, r1)
            return
        L80:
            com.bumptech.glide.k r0 = i(r5)
            com.bumptech.glide.k r0 = r1.N(r0)
            android.view.View r5 = r5.f59706g
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            r0.O(r5)
        L8f:
            return
    }

    public static void h(i7.e.c r5) {
            int r0 = r5.f59701b
            r1 = 1
            if (r0 <= 0) goto Lb
            int r0 = r5.f59702c
            if (r0 <= 0) goto Lb
            r0 = r1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            java.lang.String r2 = "Dimensions are not valid."
            P0.o.f(r2, r0)
            java.lang.String r0 = r5.f59700a
            boolean r0 = p179i7.a.k(r0)
            if (r0 == 0) goto L29
            java.lang.String r0 = r5.f59700a
            int r1 = r5.f59701b
            int r2 = r5.f59702c
            java.io.File r0 = p179i7.h.a(r1, r2, r0)
            r5.f59707h = r0
            g(r5)
            return
        L29:
            java.lang.String r0 = r5.f59700a
            boolean r0 = e(r0)
            if (r0 == 0) goto Lac
            java.lang.String r0 = r5.f59700a
            android.net.Uri r0 = android.net.Uri.parse(r0)
            java.lang.String r2 = r0.getScheme()
            if (r2 == 0) goto L4d
            java.lang.String r3 = "content"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L4d
            java.lang.String r0 = r5.f59700a
            r5.f59707h = r0
            g(r5)
            return
        L4d:
            if (r2 == 0) goto L63
            java.lang.String r3 = "file"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L63
            java.lang.String r0 = r5.f59700a
            android.net.Uri r0 = android.net.Uri.parse(r0)
            r5.f59707h = r0
            g(r5)
            return
        L63:
            int r2 = r5.f59702c
            float r2 = (float) r2
            int r3 = r5.f59701b
            float r4 = (float) r3
            float r2 = r2 / r4
            int r4 = r3 % 50
            if (r4 == 0) goto L71
            int r4 = 50 - r4
            int r3 = r3 + r4
        L71:
            float r4 = (float) r3
            float r4 = r4 * r2
            int r2 = (int) r4
            java.util.List r0 = r0.getPathSegments()
            boolean r4 = r0.isEmpty()
            if (r4 != 0) goto L9a
            java.lang.Object r0 = J3.C1366x.b(r1, r0)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = "0x0"
            boolean r4 = r0.startsWith(r1)
            if (r4 == 0) goto L9a
            java.lang.String r4 = "{w}x{h}"
            java.lang.String r1 = r0.replace(r1, r4)
            java.lang.String r4 = r5.f59700a
            java.lang.String r0 = r4.replace(r0, r1)
            r5.f59700a = r0
        L9a:
            java.lang.String r0 = r5.f59700a
            j7.a r1 = r5.f59704e
            java.lang.String r0 = k(r0, r1, r3, r2)
            r5.f59701b = r3
            r5.f59702c = r2
            r5.f59707h = r0
            g(r5)
            return
        Lac:
            java.lang.String r0 = r5.f59700a
            r5.f59707h = r0
            g(r5)
            return
    }

    public static com.bumptech.glide.k<android.graphics.Bitmap> i(i7.e.c r2) {
            java.lang.Object r0 = r2.f59707h
            boolean r1 = r0 instanceof V8.d
            if (r1 == 0) goto L28
            V8.d r0 = (V8.d) r0
            r0.getClass()
            boolean r0 = p202ja.C5143u0.h()
            r1 = 0
            if (r0 != 0) goto L27
            com.bumptech.glide.l r2 = c(r2)
            com.bumptech.glide.k r2 = r2.j()
            Ic.b r0 = Ic.b.PREFER_ARGB_8888
            ad.a r2 = r2.k(r0)
            com.bumptech.glide.k r2 = (com.bumptech.glide.k) r2
            com.bumptech.glide.k r2 = r2.T(r1)
            return r2
        L27:
            throw r1
        L28:
            com.bumptech.glide.l r0 = c(r2)
            com.bumptech.glide.k r0 = r0.j()
            Ic.b r1 = Ic.b.PREFER_ARGB_8888
            ad.a r0 = r0.k(r1)
            com.bumptech.glide.k r0 = (com.bumptech.glide.k) r0
            java.lang.Object r2 = r2.f59707h
            com.bumptech.glide.k r2 = r0.S(r2)
            return r2
    }

    public static java.lang.String j(java.lang.String r3, p199j7.a r4) {
            if (r3 == 0) goto L45
            if (r4 != 0) goto L5
            return r3
        L5:
            java.lang.String r0 = "{c}"
            boolean r1 = r3.contains(r0)
            if (r1 == 0) goto L16
            java.lang.String r4 = r4.a()
            java.lang.String r3 = r3.replace(r0, r4)
            return r3
        L16:
            java.lang.String r0 = ".jpg"
            int r1 = r3.lastIndexOf(r0)
            r2 = -1
            if (r1 == r2) goto L45
            int r2 = r3.length()
            int r2 = r2 + (-4)
            if (r1 != r2) goto L45
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = r4.a()
            java.lang.String r4 = A.c.d(r4, r0)
            int r1 = r1 + (-2)
            r0 = 0
            java.lang.String r3 = r3.substring(r0, r1)
            r2.append(r3)
            r2.append(r4)
            java.lang.String r3 = r2.toString()
        L45:
            return r3
    }

    public static java.lang.String k(java.lang.String r2, p199j7.a r3, int r4, int r5) {
            if (r2 == 0) goto L31
            if (r3 != 0) goto L6
            j7.a r3 = p199j7.a.SQUARE_CENTER_CROP
        L6:
            float r5 = (float) r5
            float r0 = (float) r4
            float r5 = r5 / r0
            float r5 = r5 * r0
            int r5 = (int) r5
            java.lang.String r0 = "{f}"
            java.lang.String r1 = "jpg"
            java.lang.String r2 = r2.replace(r0, r1)
            java.lang.String r0 = "{w}"
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r2 = r2.replace(r0, r4)
            java.lang.String r4 = "{h}"
            java.lang.String r5 = java.lang.String.valueOf(r5)
            java.lang.String r2 = r2.replace(r4, r5)
            java.lang.String r4 = "{c}"
            java.lang.String r3 = r3.a()
            java.lang.String r2 = r2.replace(r4, r3)
        L31:
            return r2
    }
}
