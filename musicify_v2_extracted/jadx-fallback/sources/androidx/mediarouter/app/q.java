package androidx.mediarouter.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q extends p212k.r {

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final /* synthetic */ int f32313v0 = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final android.content.Context f32314H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f32315L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f32316M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public long f32317Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final androidx.mediarouter.app.q.a f32318T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public androidx.recyclerview.widget.RecyclerView f32319U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public androidx.mediarouter.app.q.h f32320V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public androidx.mediarouter.app.q.j f32321W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public java.util.HashMap f32322X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public N4.m.g f32323Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public java.util.HashMap f32324Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f32325a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f32326b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f32327c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public android.widget.ImageButton f32328d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public android.widget.Button f32329e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final N4.m f32330f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public android.widget.ImageView f32331f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.mediarouter.app.q.g f32332g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public android.view.View f32333g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public N4.l f32334h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public android.widget.ImageView f32335h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public android.widget.TextView f32336i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public N4.m.g f32337j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public android.widget.TextView f32338j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.ArrayList f32339k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public java.lang.String f32340k0;
    public final java.util.ArrayList l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public android.support.v4.media.session.MediaControllerCompat f32341l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final androidx.mediarouter.app.q.e f32342m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public android.support.v4.media.MediaDescriptionCompat f32343n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public androidx.mediarouter.app.q.d f32344o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public android.graphics.Bitmap f32345p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public android.net.Uri f32346q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean f32347r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public android.graphics.Bitmap f32348s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f32349t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final boolean f32350u0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final java.util.ArrayList f32351x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final java.util.ArrayList f32352y;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.os.Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.mediarouter.app.q f32353a;

        public a(androidx.mediarouter.app.q r1) {
                r0 = this;
                r0.f32353a = r1
                r0.<init>()
                return
        }

        @Override // android.os.Handler
        public final void handleMessage(android.os.Message r2) {
                r1 = this;
                int r2 = r2.what
                r0 = 1
                androidx.mediarouter.app.q r1 = r1.f32353a
                if (r2 == r0) goto L16
                r0 = 2
                if (r2 == r0) goto Lb
                goto L15
            Lb:
                N4.m$g r2 = r1.f32323Y
                if (r2 == 0) goto L15
                r2 = 0
                r1.f32323Y = r2
                r1.n()
            L15:
                return
            L16:
                r1.m()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.mediarouter.app.q f32354a;

        public b(androidx.mediarouter.app.q r1) {
                r0 = this;
                r0.<init>()
                r0.f32354a = r1
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r1) {
                r0 = this;
                androidx.mediarouter.app.q r0 = r0.f32354a
                r0.dismiss()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.mediarouter.app.q f32355a;

        public c(androidx.mediarouter.app.q r1) {
                r0 = this;
                r0.<init>()
                r0.f32355a = r1
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r1) {
                r0 = this;
                androidx.mediarouter.app.q r0 = r0.f32355a
                N4.m$g r1 = r0.f32337j
                boolean r1 = r1.g()
                if (r1 == 0) goto L13
                N4.m r1 = r0.f32330f
                r1.getClass()
                r1 = 2
                N4.m.m(r1)
            L13:
                r0.dismiss()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends android.os.AsyncTask<java.lang.Void, java.lang.Void, android.graphics.Bitmap> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.graphics.Bitmap f32356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.net.Uri f32357b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f32358c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ androidx.mediarouter.app.q f32359d;

        public d(androidx.mediarouter.app.q r4) {
                r3 = this;
                r3.f32359d = r4
                r3.<init>()
                android.support.v4.media.MediaDescriptionCompat r0 = r4.f32343n0
                r1 = 0
                if (r0 != 0) goto Lc
                r0 = r1
                goto Le
            Lc:
                android.graphics.Bitmap r0 = r0.f29190e
            Le:
                if (r0 == 0) goto L17
                boolean r2 = r0.isRecycled()
                if (r2 == 0) goto L17
                r0 = r1
            L17:
                r3.f32356a = r0
                android.support.v4.media.MediaDescriptionCompat r4 = r4.f32343n0
                if (r4 != 0) goto L1e
                goto L20
            L1e:
                android.net.Uri r1 = r4.f29191f
            L20:
                r3.f32357b = r1
                return
        }

        public final java.io.BufferedInputStream a(android.net.Uri r3) throws java.io.IOException {
                r2 = this;
                java.lang.String r0 = r3.getScheme()
                java.lang.String r0 = r0.toLowerCase()
                java.lang.String r1 = "android.resource"
                boolean r1 = r1.equals(r0)
                if (r1 != 0) goto L3b
                java.lang.String r1 = "content"
                boolean r1 = r1.equals(r0)
                if (r1 != 0) goto L3b
                java.lang.String r1 = "file"
                boolean r0 = r1.equals(r0)
                if (r0 == 0) goto L21
                goto L3b
            L21:
                java.net.URL r2 = new java.net.URL
                java.lang.String r3 = r3.toString()
                r2.<init>(r3)
                java.net.URLConnection r2 = r2.openConnection()
                r3 = 30000(0x7530, float:4.2039E-41)
                r2.setConnectTimeout(r3)
                r2.setReadTimeout(r3)
                java.io.InputStream r2 = r2.getInputStream()
                goto L47
            L3b:
                androidx.mediarouter.app.q r2 = r2.f32359d
                android.content.Context r2 = r2.f32314H
                android.content.ContentResolver r2 = r2.getContentResolver()
                java.io.InputStream r2 = r2.openInputStream(r3)
            L47:
                if (r2 != 0) goto L4b
                r2 = 0
                return r2
            L4b:
                java.io.BufferedInputStream r3 = new java.io.BufferedInputStream
                r3.<init>(r2)
                return r3
        }

        @Override // android.os.AsyncTask
        public final android.graphics.Bitmap doInBackground(java.lang.Void[] r8) {
                r7 = this;
                java.lang.Void[] r8 = (java.lang.Void[]) r8
                r8 = 0
                r0 = 1
                r1 = 0
                android.graphics.Bitmap r2 = r7.f32356a
                if (r2 == 0) goto Lb
                goto L8b
            Lb:
                android.net.Uri r2 = r7.f32357b
                if (r2 == 0) goto L8a
                java.io.BufferedInputStream r3 = r7.a(r2)     // Catch: java.lang.Throwable -> L78 java.io.IOException -> L7a
                if (r3 != 0) goto L21
                java.util.Objects.toString(r2)     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L7b
                if (r3 == 0) goto Lca
            L1a:
                r3.close()     // Catch: java.io.IOException -> Lca
                return r1
            L1e:
                r7 = move-exception
                r1 = r3
                goto L84
            L21:
                android.graphics.BitmapFactory$Options r4 = new android.graphics.BitmapFactory$Options     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L7b
                r4.<init>()     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L7b
                r4.inJustDecodeBounds = r0     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L7b
                android.graphics.BitmapFactory.decodeStream(r3, r1, r4)     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L7b
                int r5 = r4.outWidth     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L7b
                if (r5 == 0) goto L1a
                int r5 = r4.outHeight     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L7b
                if (r5 != 0) goto L34
                goto L1a
            L34:
                r3.reset()     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L38
                goto L4b
            L38:
                r3.close()     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L7b
                java.io.BufferedInputStream r3 = r7.a(r2)     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L7b
                if (r3 != 0) goto L4b
                java.util.Objects.toString(r2)     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L7b
                if (r3 == 0) goto Lca
            L46:
                r3.close()     // Catch: java.io.IOException -> Lca
                goto Lca
            L4b:
                r4.inJustDecodeBounds = r8     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L7b
                androidx.mediarouter.app.q r5 = r7.f32359d     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L7b
                android.content.Context r5 = r5.f32314H     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L7b
                android.content.res.Resources r5 = r5.getResources()     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L7b
                r6 = 2131166220(0x7f07040c, float:1.794668E38)
                int r5 = r5.getDimensionPixelSize(r6)     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L7b
                int r6 = r4.outHeight     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L7b
                int r6 = r6 / r5
                int r5 = java.lang.Integer.highestOneBit(r6)     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L7b
                int r5 = java.lang.Math.max(r0, r5)     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L7b
                r4.inSampleSize = r5     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L7b
                boolean r5 = r7.isCancelled()     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L7b
                if (r5 == 0) goto L70
                goto L46
            L70:
                android.graphics.Bitmap r2 = android.graphics.BitmapFactory.decodeStream(r3, r1, r4)     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L7b
                r3.close()     // Catch: java.io.IOException -> L8b
                goto L8b
            L78:
                r7 = move-exception
                goto L84
            L7a:
                r3 = r1
            L7b:
                java.util.Objects.toString(r2)     // Catch: java.lang.Throwable -> L1e
                if (r3 == 0) goto L8a
                r3.close()     // Catch: java.io.IOException -> L8a
                goto L8a
            L84:
                if (r1 == 0) goto L89
                r1.close()     // Catch: java.io.IOException -> L89
            L89:
                throw r7
            L8a:
                r2 = r1
            L8b:
                if (r2 == 0) goto L97
                boolean r3 = r2.isRecycled()
                if (r3 == 0) goto L97
                java.util.Objects.toString(r2)
                goto Lca
            L97:
                if (r2 == 0) goto Lc9
                int r1 = r2.getWidth()
                int r3 = r2.getHeight()
                if (r1 >= r3) goto Lc9
                V4.b$b r1 = new V4.b$b
                r1.<init>(r2)
                r1.f23477c = r0
                V4.b r0 = r1.a()
                java.util.ArrayList r0 = r0.f23471a
                java.util.List r1 = java.util.Collections.unmodifiableList(r0)
                boolean r1 = r1.isEmpty()
                if (r1 == 0) goto Lbb
                goto Lc7
            Lbb:
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                java.lang.Object r8 = r0.get(r8)
                V4.b$d r8 = (V4.b.d) r8
                int r8 = r8.f23484d
            Lc7:
                r7.f32358c = r8
            Lc9:
                r1 = r2
            Lca:
                return r1
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(android.graphics.Bitmap r5) {
                r4 = this;
                android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
                androidx.mediarouter.app.q r0 = r4.f32359d
                r1 = 0
                r0.f32344o0 = r1
                android.graphics.Bitmap r1 = r0.f32345p0
                android.graphics.Bitmap r2 = r4.f32356a
                boolean r1 = java.util.Objects.equals(r1, r2)
                android.net.Uri r3 = r4.f32357b
                if (r1 == 0) goto L1d
                android.net.Uri r1 = r0.f32346q0
                boolean r1 = java.util.Objects.equals(r1, r3)
                if (r1 != 0) goto L1c
                goto L1d
            L1c:
                return
            L1d:
                r0.f32345p0 = r2
                r0.f32348s0 = r5
                r0.f32346q0 = r3
                int r4 = r4.f32358c
                r0.f32349t0 = r4
                r4 = 1
                r0.f32347r0 = r4
                r0.k()
                return
        }

        @Override // android.os.AsyncTask
        public final void onPreExecute() {
                r2 = this;
                androidx.mediarouter.app.q r2 = r2.f32359d
                r0 = 0
                r2.f32347r0 = r0
                r1 = 0
                r2.f32348s0 = r1
                r2.f32349t0 = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class e extends android.support.v4.media.session.MediaControllerCompat.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ androidx.mediarouter.app.q f32360d;

        public e(androidx.mediarouter.app.q r1) {
                r0 = this;
                r0.f32360d = r1
                r0.<init>()
                return
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.a
        public final void a(android.support.v4.media.MediaMetadataCompat r1) {
                r0 = this;
                if (r1 != 0) goto L4
                r1 = 0
                goto L8
            L4:
                android.support.v4.media.MediaDescriptionCompat r1 = r1.a()
            L8:
                androidx.mediarouter.app.q r0 = r0.f32360d
                r0.f32343n0 = r1
                r0.f()
                r0.k()
                return
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.a
        public final void c() {
                r2 = this;
                androidx.mediarouter.app.q r2 = r2.f32360d
                android.support.v4.media.session.MediaControllerCompat r0 = r2.f32341l0
                if (r0 == 0) goto Le
                androidx.mediarouter.app.q$e r1 = r2.f32342m0
                r0.e(r1)
                r0 = 0
                r2.f32341l0 = r0
            Le:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public abstract class f extends androidx.recyclerview.widget.RecyclerView.D {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public N4.m.g f32361u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final android.widget.ImageButton f32362v;
        public final androidx.mediarouter.app.MediaRouteVolumeSlider w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ androidx.mediarouter.app.q f32363x;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.view.View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ androidx.mediarouter.app.q.f f32364a;

            public a(androidx.mediarouter.app.q.f r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f32364a = r1
                    return
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View r5) {
                    r4 = this;
                    androidx.mediarouter.app.q$f r4 = r4.f32364a
                    androidx.mediarouter.app.q r0 = r4.f32363x
                    N4.m$g r1 = r0.f32323Y
                    r2 = 2
                    if (r1 == 0) goto Le
                    androidx.mediarouter.app.q$a r0 = r0.f32318T
                    r0.removeMessages(r2)
                Le:
                    androidx.mediarouter.app.q r0 = r4.f32363x
                    N4.m$g r1 = r4.f32361u
                    r0.f32323Y = r1
                    boolean r5 = r5.isActivated()
                    r1 = r5 ^ 1
                    if (r5 != 0) goto L1e
                    r5 = 0
                    goto L37
                L1e:
                    java.util.HashMap r5 = r0.f32324Z
                    N4.m$g r3 = r4.f32361u
                    java.lang.String r3 = r3.f12853c
                    java.lang.Object r5 = r5.get(r3)
                    java.lang.Integer r5 = (java.lang.Integer) r5
                    r3 = 1
                    if (r5 != 0) goto L2f
                    r5 = r3
                    goto L37
                L2f:
                    int r5 = r5.intValue()
                    int r5 = java.lang.Math.max(r3, r5)
                L37:
                    r4.t(r1)
                    androidx.mediarouter.app.MediaRouteVolumeSlider r1 = r4.w
                    r1.setProgress(r5)
                    N4.m$g r4 = r4.f32361u
                    r4.j(r5)
                    androidx.mediarouter.app.q$a r4 = r0.f32318T
                    r0 = 500(0x1f4, double:2.47E-321)
                    r4.sendEmptyMessageDelayed(r2, r0)
                    return
            }
        }

        public f(androidx.mediarouter.app.q r2, android.view.View r3, android.widget.ImageButton r4, androidx.mediarouter.app.MediaRouteVolumeSlider r5) {
                r1 = this;
                r1.f32363x = r2
                r1.<init>(r3)
                r1.f32362v = r4
                r1.w = r5
                android.content.Context r1 = r2.f32314H
                r3 = 2131232530(0x7f080712, float:1.8081172E38)
                android.graphics.drawable.Drawable r3 = Bj.a.f(r1, r3)
                boolean r0 = androidx.mediarouter.app.s.h(r1)
                if (r0 == 0) goto L22
                r0 = 2131100544(0x7f060380, float:1.7813472E38)
                int r1 = r1.getColor(r0)
                r3.setTint(r1)
            L22:
                r4.setImageDrawable(r3)
                android.content.Context r1 = r2.f32314H
                boolean r2 = androidx.mediarouter.app.s.h(r1)
                if (r2 == 0) goto L3c
                r2 = 2131100536(0x7f060378, float:1.7813456E38)
                int r2 = r1.getColor(r2)
                r3 = 2131100534(0x7f060376, float:1.7813452E38)
                int r1 = r1.getColor(r3)
                goto L4a
            L3c:
                r2 = 2131100535(0x7f060377, float:1.7813454E38)
                int r2 = r1.getColor(r2)
                r3 = 2131100533(0x7f060375, float:1.781345E38)
                int r1 = r1.getColor(r3)
            L4a:
                r5.a(r2, r1)
                return
        }

        public final void s(N4.m.g r4) {
                r3 = this;
                r3.f32361u = r4
                int r0 = r4.f12865p
                if (r0 != 0) goto L8
                r1 = 1
                goto L9
            L8:
                r1 = 0
            L9:
                android.widget.ImageButton r2 = r3.f32362v
                r2.setActivated(r1)
                androidx.mediarouter.app.q$f$a r1 = new androidx.mediarouter.app.q$f$a
                r1.<init>(r3)
                r2.setOnClickListener(r1)
                N4.m$g r1 = r3.f32361u
                androidx.mediarouter.app.MediaRouteVolumeSlider r2 = r3.w
                r2.setTag(r1)
                int r4 = r4.f12866q
                r2.setMax(r4)
                r2.setProgress(r0)
                androidx.mediarouter.app.q r3 = r3.f32363x
                androidx.mediarouter.app.q$j r3 = r3.f32321W
                r2.setOnSeekBarChangeListener(r3)
                return
        }

        public final void t(boolean r3) {
                r2 = this;
                android.widget.ImageButton r0 = r2.f32362v
                boolean r1 = r0.isActivated()
                if (r1 != r3) goto L9
                return
            L9:
                r0.setActivated(r3)
                androidx.mediarouter.app.q r0 = r2.f32363x
                if (r3 == 0) goto L24
                java.util.HashMap r3 = r0.f32324Z
                N4.m$g r0 = r2.f32361u
                java.lang.String r0 = r0.f12853c
                androidx.mediarouter.app.MediaRouteVolumeSlider r2 = r2.w
                int r2 = r2.getProgress()
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                r3.put(r0, r2)
                return
            L24:
                java.util.HashMap r3 = r0.f32324Z
                N4.m$g r2 = r2.f32361u
                java.lang.String r2 = r2.f12853c
                r3.remove(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class g extends N4.m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.mediarouter.app.q f32365a;

        public g(androidx.mediarouter.app.q r1) {
                r0 = this;
                r0.f32365a = r1
                r0.<init>()
                return
        }

        @Override // N4.m.a
        public final void onRouteAdded(N4.m r1, N4.m.g r2) {
                r0 = this;
                androidx.mediarouter.app.q r0 = r0.f32365a
                r0.m()
                return
        }

        @Override // N4.m.a
        public final void onRouteChanged(N4.m r2, N4.m.g r3) {
                r1 = this;
                androidx.mediarouter.app.q r1 = r1.f32365a
                N4.m$g r2 = r1.f32337j
                if (r3 != r2) goto L5a
                r3.getClass()
                N4.i$b r2 = N4.m.g.b()
                if (r2 == 0) goto L5a
                N4.m$f r2 = r3.f12851a
                r2.getClass()
                N4.m.b()
                java.util.ArrayList r2 = r2.f12847b
                java.util.List r2 = java.util.Collections.unmodifiableList(r2)
                java.util.Iterator r2 = r2.iterator()
            L21:
                boolean r3 = r2.hasNext()
                if (r3 == 0) goto L5a
                java.lang.Object r3 = r2.next()
                N4.m$g r3 = (N4.m.g) r3
                N4.m$g r0 = r1.f32337j
                java.util.ArrayList r0 = r0.f12871v
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                boolean r0 = r0.contains(r3)
                if (r0 == 0) goto L3c
                goto L21
            L3c:
                N4.m$g r0 = r1.f32337j
                N4.m$d r0 = r0.a()
                if (r0 != 0) goto L45
                goto L21
            L45:
                boolean r0 = r0.o(r3)
                if (r0 == 0) goto L21
                java.util.ArrayList r0 = r1.l
                boolean r3 = r0.contains(r3)
                if (r3 != 0) goto L21
                r1.n()
                r1.l()
                return
            L5a:
                r1.m()
                return
        }

        @Override // N4.m.a
        public final void onRouteRemoved(N4.m r1, N4.m.g r2) {
                r0 = this;
                androidx.mediarouter.app.q r0 = r0.f32365a
                r0.m()
                return
        }

        @Override // N4.m.a
        public final void onRouteSelected(N4.m r1, N4.m.g r2) {
                r0 = this;
                androidx.mediarouter.app.q r0 = r0.f32365a
                r0.f32337j = r2
                r0.n()
                r0.l()
                return
        }

        @Override // N4.m.a
        public final void onRouteUnselected(N4.m r1, N4.m.g r2) {
                r0 = this;
                androidx.mediarouter.app.q r0 = r0.f32365a
                r0.m()
                return
        }

        @Override // N4.m.a
        public final void onRouteVolumeChanged(N4.m r1, N4.m.g r2) {
                r0 = this;
                int r1 = r2.f12865p
                int r1 = androidx.mediarouter.app.q.f32313v0
                androidx.mediarouter.app.q r0 = r0.f32365a
                N4.m$g r1 = r0.f32323Y
                if (r1 == r2) goto L27
                java.util.HashMap r0 = r0.f32322X
                java.lang.String r1 = r2.f12853c
                java.lang.Object r0 = r0.get(r1)
                androidx.mediarouter.app.q$f r0 = (androidx.mediarouter.app.q.f) r0
                if (r0 == 0) goto L27
                N4.m$g r1 = r0.f32361u
                int r1 = r1.f12865p
                if (r1 != 0) goto L1e
                r2 = 1
                goto L1f
            L1e:
                r2 = 0
            L1f:
                r0.t(r2)
                androidx.mediarouter.app.MediaRouteVolumeSlider r0 = r0.w
                r0.setProgress(r1)
            L27:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class h extends androidx.recyclerview.widget.RecyclerView.f<androidx.recyclerview.widget.RecyclerView.D> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.ArrayList<androidx.mediarouter.app.q.h.f> f32366d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final android.view.LayoutInflater f32367e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final android.graphics.drawable.Drawable f32368f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final android.graphics.drawable.Drawable f32369g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final android.graphics.drawable.Drawable f32370h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final android.graphics.drawable.Drawable f32371i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public androidx.mediarouter.app.q.h.f f32372j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f32373k;
        public final android.view.animation.AccelerateDecelerateInterpolator l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final /* synthetic */ androidx.mediarouter.app.q f32374m;

        /* JADX INFO: compiled from: MusicApp */
        public class a extends android.view.animation.Animation {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f32375a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f32376b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ android.view.View f32377c;

            public a(android.view.View r1, int r2, int r3) {
                    r0 = this;
                    r0.f32375a = r2
                    r0.f32376b = r3
                    r0.f32377c = r1
                    r0.<init>()
                    return
            }

            @Override // android.view.animation.Animation
            public final void applyTransformation(float r2, android.view.animation.Transformation r3) {
                    r1 = this;
                    int r3 = r1.f32375a
                    int r0 = r1.f32376b
                    int r3 = r3 - r0
                    float r3 = (float) r3
                    float r3 = r3 * r2
                    int r2 = (int) r3
                    int r0 = r0 + r2
                    int r2 = androidx.mediarouter.app.q.f32313v0
                    android.view.View r1 = r1.f32377c
                    android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
                    r2.height = r0
                    r1.setLayoutParams(r2)
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public class b implements android.view.animation.Animation.AnimationListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ androidx.mediarouter.app.q.h f32378a;

            public b(androidx.mediarouter.app.q.h r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f32378a = r1
                    return
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(android.view.animation.Animation r1) {
                    r0 = this;
                    androidx.mediarouter.app.q$h r0 = r0.f32378a
                    androidx.mediarouter.app.q r0 = r0.f32374m
                    r1 = 0
                    r0.f32325a0 = r1
                    r0.n()
                    return
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(android.view.animation.Animation r1) {
                    r0 = this;
                    return
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(android.view.animation.Animation r1) {
                    r0 = this;
                    androidx.mediarouter.app.q$h r0 = r0.f32378a
                    androidx.mediarouter.app.q r0 = r0.f32374m
                    r1 = 1
                    r0.f32325a0 = r1
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public class c extends androidx.recyclerview.widget.RecyclerView.D {

            /* JADX INFO: renamed from: A, reason: collision with root package name */
            public final /* synthetic */ androidx.mediarouter.app.q.h f32379A;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public final android.view.View f32380u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public final android.widget.ImageView f32381v;
            public final android.widget.ProgressBar w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            public final android.widget.TextView f32382x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            public final float f32383y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            public N4.m.g f32384z;

            public c(androidx.mediarouter.app.q.h r3, android.view.View r4) {
                    r2 = this;
                    r2.f32379A = r3
                    r2.<init>(r4)
                    r2.f32380u = r4
                    r0 = 2131363777(0x7f0a07c1, float:1.8347372E38)
                    android.view.View r0 = r4.findViewById(r0)
                    android.widget.ImageView r0 = (android.widget.ImageView) r0
                    r2.f32381v = r0
                    r0 = 2131363779(0x7f0a07c3, float:1.8347376E38)
                    android.view.View r0 = r4.findViewById(r0)
                    android.widget.ProgressBar r0 = (android.widget.ProgressBar) r0
                    r2.w = r0
                    r1 = 2131363778(0x7f0a07c2, float:1.8347374E38)
                    android.view.View r4 = r4.findViewById(r1)
                    android.widget.TextView r4 = (android.widget.TextView) r4
                    r2.f32382x = r4
                    androidx.mediarouter.app.q r4 = r3.f32374m
                    android.content.Context r4 = r4.f32314H
                    float r4 = androidx.mediarouter.app.s.c(r4)
                    r2.f32383y = r4
                    androidx.mediarouter.app.q r2 = r3.f32374m
                    android.content.Context r2 = r2.f32314H
                    androidx.mediarouter.app.s.i(r2, r0)
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public class d extends androidx.mediarouter.app.q.f {

            /* JADX INFO: renamed from: A, reason: collision with root package name */
            public final /* synthetic */ androidx.mediarouter.app.q.h f32385A;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            public final android.widget.TextView f32386y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            public final int f32387z;

            public d(androidx.mediarouter.app.q.h r4, android.view.View r5) {
                    r3 = this;
                    r3.f32385A = r4
                    androidx.mediarouter.app.q r0 = r4.f32374m
                    r1 = 2131363787(0x7f0a07cb, float:1.8347393E38)
                    android.view.View r1 = r5.findViewById(r1)
                    android.widget.ImageButton r1 = (android.widget.ImageButton) r1
                    r2 = 2131363793(0x7f0a07d1, float:1.8347405E38)
                    android.view.View r2 = r5.findViewById(r2)
                    androidx.mediarouter.app.MediaRouteVolumeSlider r2 = (androidx.mediarouter.app.MediaRouteVolumeSlider) r2
                    r3.<init>(r0, r5, r1, r2)
                    r0 = 2131363819(0x7f0a07eb, float:1.8347458E38)
                    android.view.View r5 = r5.findViewById(r0)
                    android.widget.TextView r5 = (android.widget.TextView) r5
                    r3.f32386y = r5
                    androidx.mediarouter.app.q r4 = r4.f32374m
                    android.content.Context r4 = r4.f32314H
                    android.content.res.Resources r4 = r4.getResources()
                    android.util.DisplayMetrics r5 = r4.getDisplayMetrics()
                    android.util.TypedValue r0 = new android.util.TypedValue
                    r0.<init>()
                    r1 = 2131166234(0x7f07041a, float:1.7946708E38)
                    r2 = 1
                    r4.getValue(r1, r0, r2)
                    float r4 = r0.getDimension(r5)
                    int r4 = (int) r4
                    r3.f32387z = r4
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public class e extends androidx.recyclerview.widget.RecyclerView.D {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public final android.widget.TextView f32388u;

            public e(android.view.View r2) {
                    r1 = this;
                    r1.<init>(r2)
                    r0 = 2131363780(0x7f0a07c4, float:1.8347378E38)
                    android.view.View r2 = r2.findViewById(r0)
                    android.widget.TextView r2 = (android.widget.TextView) r2
                    r1.f32388u = r2
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public class f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final java.lang.Object f32389a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f32390b;

            public f(java.lang.Object r1, int r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f32389a = r1
                    r0.f32390b = r2
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public class g extends androidx.mediarouter.app.q.f {

            /* JADX INFO: renamed from: A, reason: collision with root package name */
            public final android.widget.ProgressBar f32391A;

            /* JADX INFO: renamed from: B, reason: collision with root package name */
            public final android.widget.TextView f32392B;

            /* JADX INFO: renamed from: C, reason: collision with root package name */
            public final android.widget.RelativeLayout f32393C;

            /* JADX INFO: renamed from: D, reason: collision with root package name */
            public final android.widget.CheckBox f32394D;

            /* JADX INFO: renamed from: E, reason: collision with root package name */
            public final float f32395E;

            /* JADX INFO: renamed from: F, reason: collision with root package name */
            public final int f32396F;

            /* JADX INFO: renamed from: G, reason: collision with root package name */
            public final androidx.mediarouter.app.q.h.g.a f32397G;

            /* JADX INFO: renamed from: H, reason: collision with root package name */
            public final /* synthetic */ androidx.mediarouter.app.q.h f32398H;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            public final android.view.View f32399y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            public final android.widget.ImageView f32400z;

            /* JADX INFO: compiled from: MusicApp */
            public class a implements android.view.View.OnClickListener {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ androidx.mediarouter.app.q.h.g f32401a;

                public a(androidx.mediarouter.app.q.h.g r1) {
                        r0 = this;
                        r0.<init>()
                        r0.f32401a = r1
                        return
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View r12) {
                        r11 = this;
                        androidx.mediarouter.app.q$h$g r11 = r11.f32401a
                        N4.m$g r12 = r11.f32361u
                        boolean r12 = r11.u(r12)
                        r0 = r12 ^ 1
                        N4.m$g r1 = r11.f32361u
                        boolean r1 = r1.e()
                        r2 = 1
                        androidx.mediarouter.app.q$h r3 = r11.f32398H
                        java.lang.String r4 = "route must not be null"
                        r5 = 0
                        java.lang.String r6 = "There is no currently selected dynamic group route."
                        if (r12 != 0) goto L8a
                        androidx.mediarouter.app.q r7 = r3.f32374m
                        N4.m$g r8 = r11.f32361u
                        N4.m r7 = r7.f32330f
                        r7.getClass()
                        if (r8 == 0) goto L84
                        N4.m.b()
                        N4.a r4 = N4.m.c()
                        N4.m$g r7 = r4.f12720d
                        N4.m$d r7 = r7.a()
                        if (r7 != 0) goto L36
                        goto L104
                    L36:
                        boolean r9 = r7.o(r8)
                        if (r9 != 0) goto L41
                        r8.toString()
                        goto L104
                    L41:
                        java.util.ArrayList r9 = r7.f12871v
                        java.util.List r9 = java.util.Collections.unmodifiableList(r9)
                        boolean r9 = r9.contains(r8)
                        if (r9 == 0) goto L52
                        r8.toString()
                        goto L104
                    L52:
                        boolean r9 = r7.g()
                        if (r9 == 0) goto L6d
                        N4.i$e r4 = r4.f12721e
                        boolean r5 = r4 instanceof N4.i.b
                        if (r5 == 0) goto L67
                        N4.i$b r4 = (N4.i.b) r4
                        java.lang.String r5 = r8.f12852b
                        r4.m(r5)
                        goto L104
                    L67:
                        java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                        r11.<init>(r6)
                        throw r11
                    L6d:
                        boolean r6 = r7.n()
                        if (r6 == 0) goto L7f
                        N4.a$g r4 = r4.f(r7)
                        if (r4 != 0) goto L7e
                        r7.toString()
                        goto L104
                    L7e:
                        throw r5
                    L7f:
                        r7.toString()
                        goto L104
                    L84:
                        java.lang.NullPointerException r11 = new java.lang.NullPointerException
                        r11.<init>(r4)
                        throw r11
                    L8a:
                        androidx.mediarouter.app.q r7 = r3.f32374m
                        N4.m$g r8 = r11.f32361u
                        N4.m r7 = r7.f32330f
                        r7.getClass()
                        if (r8 == 0) goto L1c4
                        N4.m.b()
                        N4.a r4 = N4.m.c()
                        N4.m$g r7 = r4.f12720d
                        N4.m$d r7 = r7.a()
                        if (r7 != 0) goto La5
                        goto L104
                    La5:
                        F.a r9 = r7.f12834x
                        java.lang.String r10 = r8.f12853c
                        java.lang.Object r9 = r9.get(r10)
                        N4.i$b$a r9 = (N4.i.b.a) r9
                        if (r9 == 0) goto L101
                        boolean r9 = r9.f12809c
                        if (r9 == 0) goto L101
                        java.util.ArrayList r9 = r7.f12871v
                        java.util.List r9 = java.util.Collections.unmodifiableList(r9)
                        boolean r9 = r9.contains(r8)
                        if (r9 != 0) goto Lc5
                        r8.toString()
                        goto L104
                    Lc5:
                        java.util.ArrayList r9 = r7.f12871v
                        java.util.List r9 = java.util.Collections.unmodifiableList(r9)
                        int r9 = r9.size()
                        if (r9 > r2) goto Ld2
                        goto L104
                    Ld2:
                        boolean r9 = r7.g()
                        if (r9 == 0) goto Lec
                        N4.i$e r4 = r4.f12721e
                        boolean r5 = r4 instanceof N4.i.b
                        if (r5 == 0) goto Le6
                        N4.i$b r4 = (N4.i.b) r4
                        java.lang.String r5 = r8.f12852b
                        r4.n(r5)
                        goto L104
                    Le6:
                        java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                        r11.<init>(r6)
                        throw r11
                    Lec:
                        boolean r6 = r7.n()
                        if (r6 == 0) goto Lfd
                        N4.a$g r4 = r4.f(r7)
                        if (r4 != 0) goto Lfc
                        r7.toString()
                        goto L104
                    Lfc:
                        throw r5
                    Lfd:
                        r7.toString()
                        goto L104
                    L101:
                        r8.toString()
                    L104:
                        r4 = r1 ^ 1
                        r11.v(r0, r4)
                        if (r1 == 0) goto L149
                        androidx.mediarouter.app.q r1 = r3.f32374m
                        N4.m$g r1 = r1.f32337j
                        java.util.ArrayList r1 = r1.f12871v
                        java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                        N4.m$g r4 = r11.f32361u
                        java.util.ArrayList r4 = r4.f12871v
                        java.util.List r4 = java.util.Collections.unmodifiableList(r4)
                        java.util.Iterator r4 = r4.iterator()
                    L121:
                        boolean r5 = r4.hasNext()
                        if (r5 == 0) goto L149
                        java.lang.Object r5 = r4.next()
                        N4.m$g r5 = (N4.m.g) r5
                        boolean r6 = r1.contains(r5)
                        if (r6 == r0) goto L121
                        androidx.mediarouter.app.q r6 = r3.f32374m
                        java.util.HashMap r6 = r6.f32322X
                        java.lang.String r5 = r5.f12853c
                        java.lang.Object r5 = r6.get(r5)
                        androidx.mediarouter.app.q$f r5 = (androidx.mediarouter.app.q.f) r5
                        boolean r6 = r5 instanceof androidx.mediarouter.app.q.h.g
                        if (r6 == 0) goto L121
                        androidx.mediarouter.app.q$h$g r5 = (androidx.mediarouter.app.q.h.g) r5
                        r5.v(r0, r2)
                        goto L121
                    L149:
                        N4.m$g r11 = r11.f32361u
                        androidx.mediarouter.app.q r1 = r3.f32374m
                        N4.m$g r4 = r1.f32337j
                        java.util.ArrayList r4 = r4.f12871v
                        java.util.List r4 = java.util.Collections.unmodifiableList(r4)
                        int r5 = r4.size()
                        int r5 = java.lang.Math.max(r2, r5)
                        boolean r6 = r11.e()
                        r7 = -1
                        if (r6 == 0) goto L187
                        java.util.ArrayList r11 = r11.f12871v
                        java.util.List r11 = java.util.Collections.unmodifiableList(r11)
                        java.util.Iterator r11 = r11.iterator()
                    L16e:
                        boolean r6 = r11.hasNext()
                        if (r6 == 0) goto L18b
                        java.lang.Object r6 = r11.next()
                        N4.m$g r6 = (N4.m.g) r6
                        boolean r6 = r4.contains(r6)
                        if (r6 == r0) goto L16e
                        if (r12 != 0) goto L184
                        r6 = r2
                        goto L185
                    L184:
                        r6 = r7
                    L185:
                        int r5 = r5 + r6
                        goto L16e
                    L187:
                        if (r12 != 0) goto L18a
                        r7 = r2
                    L18a:
                        int r5 = r5 + r7
                    L18b:
                        androidx.mediarouter.app.q r11 = r3.f32374m
                        boolean r12 = r11.f32350u0
                        r0 = 0
                        if (r12 == 0) goto L1a2
                        N4.m$g r11 = r11.f32337j
                        java.util.ArrayList r11 = r11.f12871v
                        java.util.List r11 = java.util.Collections.unmodifiableList(r11)
                        int r11 = r11.size()
                        if (r11 <= r2) goto L1a2
                        r11 = r2
                        goto L1a3
                    L1a2:
                        r11 = r0
                    L1a3:
                        boolean r12 = r1.f32350u0
                        if (r12 == 0) goto L1ab
                        r12 = 2
                        if (r5 < r12) goto L1ab
                        goto L1ac
                    L1ab:
                        r2 = r0
                    L1ac:
                        if (r11 == r2) goto L1c3
                        androidx.recyclerview.widget.RecyclerView r11 = r1.f32319U
                        androidx.recyclerview.widget.RecyclerView$D r11 = r11.J(r0)
                        boolean r12 = r11 instanceof androidx.mediarouter.app.q.h.d
                        if (r12 == 0) goto L1c3
                        androidx.mediarouter.app.q$h$d r11 = (androidx.mediarouter.app.q.h.d) r11
                        android.view.View r12 = r11.f33215a
                        if (r2 == 0) goto L1c0
                        int r0 = r11.f32387z
                    L1c0:
                        r3.w(r12, r0)
                    L1c3:
                        return
                    L1c4:
                        java.lang.NullPointerException r11 = new java.lang.NullPointerException
                        r11.<init>(r4)
                        throw r11
                }
            }

            public g(androidx.mediarouter.app.q.h r5, android.view.View r6) {
                    r4 = this;
                    r4.f32398H = r5
                    androidx.mediarouter.app.q r0 = r5.f32374m
                    r1 = 2131363787(0x7f0a07cb, float:1.8347393E38)
                    android.view.View r1 = r6.findViewById(r1)
                    android.widget.ImageButton r1 = (android.widget.ImageButton) r1
                    r2 = 2131363793(0x7f0a07d1, float:1.8347405E38)
                    android.view.View r2 = r6.findViewById(r2)
                    androidx.mediarouter.app.MediaRouteVolumeSlider r2 = (androidx.mediarouter.app.MediaRouteVolumeSlider) r2
                    r4.<init>(r0, r6, r1, r2)
                    androidx.mediarouter.app.q$h$g$a r0 = new androidx.mediarouter.app.q$h$g$a
                    r0.<init>(r4)
                    r4.f32397G = r0
                    r4.f32399y = r6
                    r0 = 2131363788(0x7f0a07cc, float:1.8347395E38)
                    android.view.View r0 = r6.findViewById(r0)
                    android.widget.ImageView r0 = (android.widget.ImageView) r0
                    r4.f32400z = r0
                    r0 = 2131363790(0x7f0a07ce, float:1.8347399E38)
                    android.view.View r0 = r6.findViewById(r0)
                    android.widget.ProgressBar r0 = (android.widget.ProgressBar) r0
                    r4.f32391A = r0
                    r1 = 2131363789(0x7f0a07cd, float:1.8347397E38)
                    android.view.View r1 = r6.findViewById(r1)
                    android.widget.TextView r1 = (android.widget.TextView) r1
                    r4.f32392B = r1
                    r1 = 2131363792(0x7f0a07d0, float:1.8347403E38)
                    android.view.View r1 = r6.findViewById(r1)
                    android.widget.RelativeLayout r1 = (android.widget.RelativeLayout) r1
                    r4.f32393C = r1
                    r1 = 2131363774(0x7f0a07be, float:1.8347366E38)
                    android.view.View r6 = r6.findViewById(r1)
                    android.widget.CheckBox r6 = (android.widget.CheckBox) r6
                    r4.f32394D = r6
                    androidx.mediarouter.app.q r5 = r5.f32374m
                    android.content.Context r1 = r5.f32314H
                    r2 = 2131232528(0x7f080710, float:1.8081168E38)
                    android.graphics.drawable.Drawable r2 = Bj.a.f(r1, r2)
                    boolean r3 = androidx.mediarouter.app.s.h(r1)
                    if (r3 == 0) goto L74
                    r3 = 2131100544(0x7f060380, float:1.7813472E38)
                    int r1 = r1.getColor(r3)
                    r2.setTint(r1)
                L74:
                    r6.setButtonDrawable(r2)
                    android.content.Context r6 = r5.f32314H
                    androidx.mediarouter.app.s.i(r6, r0)
                    android.content.Context r6 = r5.f32314H
                    float r6 = androidx.mediarouter.app.s.c(r6)
                    r4.f32395E = r6
                    android.content.Context r5 = r5.f32314H
                    android.content.res.Resources r5 = r5.getResources()
                    android.util.DisplayMetrics r6 = r5.getDisplayMetrics()
                    android.util.TypedValue r0 = new android.util.TypedValue
                    r0.<init>()
                    r1 = 2131166233(0x7f070419, float:1.7946706E38)
                    r2 = 1
                    r5.getValue(r1, r0, r2)
                    float r5 = r0.getDimension(r6)
                    int r5 = (int) r5
                    r4.f32396F = r5
                    return
            }

            public final boolean u(N4.m.g r2) {
                    r1 = this;
                    boolean r0 = r2.g()
                    if (r0 == 0) goto L7
                    goto L26
                L7:
                    androidx.mediarouter.app.q$h r1 = r1.f32398H
                    androidx.mediarouter.app.q r1 = r1.f32374m
                    N4.m$g r1 = r1.f32337j
                    N4.m$d r1 = r1.a()
                    if (r1 == 0) goto L28
                    F.a r1 = r1.f12834x
                    java.lang.String r2 = r2.f12853c
                    java.lang.Object r1 = r1.get(r2)
                    N4.i$b$a r1 = (N4.i.b.a) r1
                    if (r1 == 0) goto L22
                    int r1 = r1.f12808b
                    goto L23
                L22:
                    r1 = 4
                L23:
                    r2 = 3
                    if (r1 != r2) goto L28
                L26:
                    r1 = 1
                    return r1
                L28:
                    r1 = 0
                    return r1
            }

            public final void v(boolean r4, boolean r5) {
                    r3 = this;
                    android.widget.CheckBox r0 = r3.f32394D
                    r1 = 0
                    r0.setEnabled(r1)
                    android.view.View r2 = r3.f32399y
                    r2.setEnabled(r1)
                    r0.setChecked(r4)
                    if (r4 == 0) goto L1b
                    android.widget.ImageView r0 = r3.f32400z
                    r2 = 4
                    r0.setVisibility(r2)
                    android.widget.ProgressBar r0 = r3.f32391A
                    r0.setVisibility(r1)
                L1b:
                    if (r5 == 0) goto L28
                    if (r4 == 0) goto L21
                    int r1 = r3.f32396F
                L21:
                    androidx.mediarouter.app.q$h r4 = r3.f32398H
                    android.widget.RelativeLayout r3 = r3.f32393C
                    r4.w(r3, r1)
                L28:
                    return
            }
        }

        public h(androidx.mediarouter.app.q r2) {
                r1 = this;
                r1.f32374m = r2
                r1.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.f32366d = r0
                android.content.Context r0 = r2.f32314H
                android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
                r1.f32367e = r0
                android.content.Context r2 = r2.f32314H
                r0 = 2130969568(0x7f0403e0, float:1.7547822E38)
                android.graphics.drawable.Drawable r0 = androidx.mediarouter.app.s.d(r2, r0)
                r1.f32368f = r0
                r0 = 2130969577(0x7f0403e9, float:1.754784E38)
                android.graphics.drawable.Drawable r0 = androidx.mediarouter.app.s.d(r2, r0)
                r1.f32369g = r0
                r0 = 2130969574(0x7f0403e6, float:1.7547834E38)
                android.graphics.drawable.Drawable r0 = androidx.mediarouter.app.s.d(r2, r0)
                r1.f32370h = r0
                r0 = 2130969573(0x7f0403e5, float:1.7547832E38)
                android.graphics.drawable.Drawable r0 = androidx.mediarouter.app.s.d(r2, r0)
                r1.f32371i = r0
                android.content.res.Resources r2 = r2.getResources()
                r0 = 2131427408(0x7f0b0050, float:1.8476431E38)
                int r2 = r2.getInteger(r0)
                r1.f32373k = r2
                android.view.animation.AccelerateDecelerateInterpolator r2 = new android.view.animation.AccelerateDecelerateInterpolator
                r2.<init>()
                r1.l = r2
                r1.z()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final int d() {
                r0 = this;
                java.util.ArrayList<androidx.mediarouter.app.q$h$f> r0 = r0.f32366d
                int r0 = r0.size()
                int r0 = r0 + 1
                return r0
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final int f(int r1) {
                r0 = this;
                if (r1 != 0) goto L5
                androidx.mediarouter.app.q$h$f r0 = r0.f32372j
                goto Lf
            L5:
                int r1 = r1 + (-1)
                java.util.ArrayList<androidx.mediarouter.app.q$h$f> r0 = r0.f32366d
                java.lang.Object r0 = r0.get(r1)
                androidx.mediarouter.app.q$h$f r0 = (androidx.mediarouter.app.q.h.f) r0
            Lf:
                int r0 = r0.f32390b
                return r0
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final void l(androidx.recyclerview.widget.RecyclerView.D r10, int r11) {
                r9 = this;
                java.util.ArrayList<androidx.mediarouter.app.q$h$f> r0 = r9.f32366d
                if (r11 != 0) goto L7
                androidx.mediarouter.app.q$h$f r1 = r9.f32372j
                goto Lf
            L7:
                int r1 = r11 + (-1)
                java.lang.Object r1 = r0.get(r1)
                androidx.mediarouter.app.q$h$f r1 = (androidx.mediarouter.app.q.h.f) r1
            Lf:
                int r1 = r1.f32390b
                r2 = 1
                if (r11 != 0) goto L17
                androidx.mediarouter.app.q$h$f r11 = r9.f32372j
                goto L1e
            L17:
                int r11 = r11 - r2
                java.lang.Object r11 = r0.get(r11)
                androidx.mediarouter.app.q$h$f r11 = (androidx.mediarouter.app.q.h.f) r11
            L1e:
                androidx.mediarouter.app.q r9 = r9.f32374m
                r0 = 0
                if (r1 == r2) goto L18c
                r3 = 2
                if (r1 == r3) goto L17e
                r4 = 3
                r5 = 1065353216(0x3f800000, float:1.0)
                r6 = 4
                if (r1 == r4) goto L7c
                if (r1 != r6) goto L76
                androidx.mediarouter.app.q$h$c r10 = (androidx.mediarouter.app.q.h.c) r10
                java.lang.Object r9 = r11.f32389a
                N4.m$g r9 = (N4.m.g) r9
                r10.f32384z = r9
                android.widget.ImageView r11 = r10.f32381v
                r11.setVisibility(r0)
                android.widget.ProgressBar r1 = r10.w
                r1.setVisibility(r6)
                androidx.mediarouter.app.q$h r1 = r10.f32379A
                androidx.mediarouter.app.q r3 = r1.f32374m
                N4.m$g r3 = r3.f32337j
                java.util.ArrayList r3 = r3.f12871v
                java.util.List r3 = java.util.Collections.unmodifiableList(r3)
                int r4 = r3.size()
                if (r4 != r2) goto L5a
                java.lang.Object r0 = r3.get(r0)
                if (r0 != r9) goto L5a
                float r5 = r10.f32383y
            L5a:
                android.view.View r0 = r10.f32380u
                r0.setAlpha(r5)
                androidx.mediarouter.app.r r2 = new androidx.mediarouter.app.r
                r2.<init>(r10)
                r0.setOnClickListener(r2)
                android.graphics.drawable.Drawable r0 = r1.x(r9)
                r11.setImageDrawable(r0)
                java.lang.String r9 = r9.f12854d
                android.widget.TextView r10 = r10.f32382x
                r10.setText(r9)
                return
            L76:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                r9.<init>()
                throw r9
            L7c:
                java.lang.Object r1 = r11.f32389a
                N4.m$g r1 = (N4.m.g) r1
                java.util.HashMap r9 = r9.f32322X
                java.lang.String r1 = r1.f12853c
                r4 = r10
                androidx.mediarouter.app.q$f r4 = (androidx.mediarouter.app.q.f) r4
                r9.put(r1, r4)
                androidx.mediarouter.app.q$h$g r10 = (androidx.mediarouter.app.q.h.g) r10
                java.lang.Object r9 = r11.f32389a
                N4.m$g r9 = (N4.m.g) r9
                androidx.mediarouter.app.q$h r11 = r10.f32398H
                androidx.mediarouter.app.q r1 = r11.f32374m
                N4.m$g r4 = r1.f32337j
                if (r9 != r4) goto Lc3
                java.util.ArrayList r4 = r9.f12871v
                java.util.List r4 = java.util.Collections.unmodifiableList(r4)
                int r4 = r4.size()
                if (r4 <= 0) goto Lc3
                java.util.ArrayList r4 = r9.f12871v
                java.util.List r4 = java.util.Collections.unmodifiableList(r4)
                java.util.Iterator r4 = r4.iterator()
            Lae:
                boolean r7 = r4.hasNext()
                if (r7 == 0) goto Lc3
                java.lang.Object r7 = r4.next()
                N4.m$g r7 = (N4.m.g) r7
                java.util.ArrayList r8 = r1.l
                boolean r8 = r8.contains(r7)
                if (r8 != 0) goto Lae
                r9 = r7
            Lc3:
                r10.s(r9)
                android.graphics.drawable.Drawable r11 = r11.x(r9)
                android.widget.ImageView r4 = r10.f32400z
                r4.setImageDrawable(r11)
                java.lang.String r11 = r9.f12854d
                android.widget.TextView r7 = r10.f32392B
                r7.setText(r11)
                android.widget.CheckBox r11 = r10.f32394D
                r11.setVisibility(r0)
                boolean r7 = r10.u(r9)
                java.util.ArrayList r8 = r1.f32352y
                boolean r8 = r8.contains(r9)
                if (r8 == 0) goto Le9
            Le7:
                r9 = r0
                goto L11d
            Le9:
                boolean r8 = r10.u(r9)
                if (r8 == 0) goto Lfe
                N4.m$g r8 = r1.f32337j
                java.util.ArrayList r8 = r8.f12871v
                java.util.List r8 = java.util.Collections.unmodifiableList(r8)
                int r8 = r8.size()
                if (r8 >= r3) goto Lfe
                goto Le7
            Lfe:
                boolean r3 = r10.u(r9)
                if (r3 == 0) goto L11c
                N4.m$g r1 = r1.f32337j
                N4.m$d r1 = r1.a()
                if (r1 == 0) goto Le7
                F.a r1 = r1.f12834x
                java.lang.String r9 = r9.f12853c
                java.lang.Object r9 = r1.get(r9)
                N4.i$b$a r9 = (N4.i.b.a) r9
                if (r9 == 0) goto Le7
                boolean r9 = r9.f12809c
                if (r9 == 0) goto Le7
            L11c:
                r9 = r2
            L11d:
                r11.setChecked(r7)
                android.widget.ProgressBar r1 = r10.f32391A
                r1.setVisibility(r6)
                r4.setVisibility(r0)
                android.view.View r1 = r10.f32399y
                r1.setEnabled(r9)
                r11.setEnabled(r9)
                if (r9 != 0) goto L137
                if (r7 == 0) goto L135
                goto L137
            L135:
                r3 = r0
                goto L138
            L137:
                r3 = r2
            L138:
                android.widget.ImageButton r4 = r10.f32362v
                r4.setEnabled(r3)
                if (r9 != 0) goto L143
                if (r7 == 0) goto L142
                goto L143
            L142:
                r2 = r0
            L143:
                androidx.mediarouter.app.MediaRouteVolumeSlider r3 = r10.w
                r3.setEnabled(r2)
                androidx.mediarouter.app.q$h$g$a r2 = r10.f32397G
                r1.setOnClickListener(r2)
                r11.setOnClickListener(r2)
                if (r7 == 0) goto L15c
                N4.m$g r2 = r10.f32361u
                boolean r2 = r2.e()
                if (r2 != 0) goto L15c
                int r0 = r10.f32396F
            L15c:
                android.widget.RelativeLayout r2 = r10.f32393C
                android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
                r3.height = r0
                r2.setLayoutParams(r3)
                float r10 = r10.f32395E
                if (r9 != 0) goto L170
                if (r7 == 0) goto L16e
                goto L170
            L16e:
                r0 = r10
                goto L171
            L170:
                r0 = r5
            L171:
                r1.setAlpha(r0)
                if (r9 != 0) goto L17a
                if (r7 != 0) goto L179
                goto L17a
            L179:
                r5 = r10
            L17a:
                r11.setAlpha(r5)
                return
            L17e:
                androidx.mediarouter.app.q$h$e r10 = (androidx.mediarouter.app.q.h.e) r10
                java.lang.Object r9 = r11.f32389a
                java.lang.String r9 = r9.toString()
                android.widget.TextView r10 = r10.f32388u
                r10.setText(r9)
                return
            L18c:
                java.lang.Object r1 = r11.f32389a
                N4.m$g r1 = (N4.m.g) r1
                java.util.HashMap r9 = r9.f32322X
                java.lang.String r1 = r1.f12853c
                r3 = r10
                androidx.mediarouter.app.q$f r3 = (androidx.mediarouter.app.q.f) r3
                r9.put(r1, r3)
                androidx.mediarouter.app.q$h$d r10 = (androidx.mediarouter.app.q.h.d) r10
                androidx.mediarouter.app.q$h r9 = r10.f32385A
                androidx.mediarouter.app.q r9 = r9.f32374m
                boolean r1 = r9.f32350u0
                if (r1 == 0) goto L1b4
                N4.m$g r9 = r9.f32337j
                java.util.ArrayList r9 = r9.f12871v
                java.util.List r9 = java.util.Collections.unmodifiableList(r9)
                int r9 = r9.size()
                if (r9 <= r2) goto L1b4
                int r0 = r10.f32387z
            L1b4:
                android.view.View r9 = r10.f33215a
                android.view.ViewGroup$LayoutParams r1 = r9.getLayoutParams()
                r1.height = r0
                r9.setLayoutParams(r1)
                java.lang.Object r9 = r11.f32389a
                N4.m$g r9 = (N4.m.g) r9
                r10.s(r9)
                java.lang.String r9 = r9.f12854d
                android.widget.TextView r10 = r10.f32386y
                r10.setText(r9)
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final androidx.recyclerview.widget.RecyclerView.D n(android.view.ViewGroup r4, int r5) {
                r3 = this;
                r0 = 1
                r1 = 0
                android.view.LayoutInflater r2 = r3.f32367e
                if (r5 == r0) goto L3c
                r0 = 2
                if (r5 == r0) goto L2f
                r0 = 3
                if (r5 == r0) goto L22
                r0 = 4
                if (r5 != r0) goto L1c
                r5 = 2131559497(0x7f0d0449, float:1.874434E38)
                android.view.View r4 = r2.inflate(r5, r4, r1)
                androidx.mediarouter.app.q$h$c r5 = new androidx.mediarouter.app.q$h$c
                r5.<init>(r3, r4)
                return r5
            L1c:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                r3.<init>()
                throw r3
            L22:
                r5 = 2131559501(0x7f0d044d, float:1.8744348E38)
                android.view.View r4 = r2.inflate(r5, r4, r1)
                androidx.mediarouter.app.q$h$g r5 = new androidx.mediarouter.app.q$h$g
                r5.<init>(r3, r4)
                return r5
            L2f:
                r3 = 2131559499(0x7f0d044b, float:1.8744344E38)
                android.view.View r3 = r2.inflate(r3, r4, r1)
                androidx.mediarouter.app.q$h$e r4 = new androidx.mediarouter.app.q$h$e
                r4.<init>(r3)
                return r4
            L3c:
                r5 = 2131559498(0x7f0d044a, float:1.8744342E38)
                android.view.View r4 = r2.inflate(r5, r4, r1)
                androidx.mediarouter.app.q$h$d r5 = new androidx.mediarouter.app.q$h$d
                r5.<init>(r3, r4)
                return r5
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final void s(androidx.recyclerview.widget.RecyclerView.D r1) {
                r0 = this;
                androidx.mediarouter.app.q r0 = r0.f32374m
                java.util.HashMap r0 = r0.f32322X
                java.util.Collection r0 = r0.values()
                r0.remove(r1)
                return
        }

        public final void w(android.view.View r5, int r6) {
                r4 = this;
                android.view.ViewGroup$LayoutParams r0 = r5.getLayoutParams()
                int r0 = r0.height
                androidx.mediarouter.app.q$h$a r1 = new androidx.mediarouter.app.q$h$a
                r1.<init>(r5, r6, r0)
                androidx.mediarouter.app.q$h$b r6 = new androidx.mediarouter.app.q$h$b
                r6.<init>(r4)
                r1.setAnimationListener(r6)
                int r6 = r4.f32373k
                long r2 = (long) r6
                r1.setDuration(r2)
                android.view.animation.AccelerateDecelerateInterpolator r4 = r4.l
                r1.setInterpolator(r4)
                r5.startAnimation(r1)
                return
        }

        public final android.graphics.drawable.Drawable x(N4.m.g r4) {
                r3 = this;
                android.net.Uri r0 = r4.f12856f
                if (r0 == 0) goto L1b
                androidx.mediarouter.app.q r1 = r3.f32374m     // Catch: java.io.IOException -> L18
                android.content.Context r1 = r1.f32314H     // Catch: java.io.IOException -> L18
                android.content.ContentResolver r1 = r1.getContentResolver()     // Catch: java.io.IOException -> L18
                java.io.InputStream r1 = r1.openInputStream(r0)     // Catch: java.io.IOException -> L18
                r2 = 0
                android.graphics.drawable.Drawable r0 = android.graphics.drawable.Drawable.createFromStream(r1, r2)     // Catch: java.io.IOException -> L18
                if (r0 == 0) goto L1b
                return r0
            L18:
                r0.toString()
            L1b:
                int r0 = r4.f12863n
                r1 = 1
                if (r0 == r1) goto L32
                r1 = 2
                if (r0 == r1) goto L2f
                boolean r4 = r4.e()
                if (r4 == 0) goto L2c
                android.graphics.drawable.Drawable r3 = r3.f32371i
                goto L34
            L2c:
                android.graphics.drawable.Drawable r3 = r3.f32368f
                goto L34
            L2f:
                android.graphics.drawable.Drawable r3 = r3.f32370h
                goto L34
            L32:
                android.graphics.drawable.Drawable r3 = r3.f32369g
            L34:
                return r3
        }

        public final void y() {
                r7 = this;
                androidx.mediarouter.app.q r0 = r7.f32374m
                java.util.ArrayList r1 = r0.f32352y
                r1.clear()
                java.util.ArrayList r2 = r0.l
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>()
                N4.m$g r4 = r0.f32337j
                N4.m$d r4 = r4.a()
                if (r4 == 0) goto L40
                N4.m$g r0 = r0.f32337j
                N4.m$f r0 = r0.f12851a
                r0.getClass()
                N4.m.b()
                java.util.ArrayList r0 = r0.f12847b
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                java.util.Iterator r0 = r0.iterator()
            L2a:
                boolean r5 = r0.hasNext()
                if (r5 == 0) goto L40
                java.lang.Object r5 = r0.next()
                N4.m$g r5 = (N4.m.g) r5
                boolean r6 = r4.o(r5)
                if (r6 == 0) goto L2a
                r3.add(r5)
                goto L2a
            L40:
                java.util.HashSet r0 = new java.util.HashSet
                r0.<init>(r2)
                r0.removeAll(r3)
                r1.addAll(r0)
                r7.g()
                return
        }

        public final void z() {
                r12 = this;
                java.util.ArrayList<androidx.mediarouter.app.q$h$f> r0 = r12.f32366d
                r0.clear()
                androidx.mediarouter.app.q$h$f r1 = new androidx.mediarouter.app.q$h$f
                androidx.mediarouter.app.q r2 = r12.f32374m
                N4.m$g r3 = r2.f32337j
                r4 = 1
                r1.<init>(r3, r4)
                r12.f32372j = r1
                java.util.ArrayList r1 = r2.f32339k
                boolean r3 = r1.isEmpty()
                r5 = 3
                if (r3 != 0) goto L33
                java.util.Iterator r3 = r1.iterator()
            L1e:
                boolean r6 = r3.hasNext()
                if (r6 == 0) goto L3d
                java.lang.Object r6 = r3.next()
                N4.m$g r6 = (N4.m.g) r6
                androidx.mediarouter.app.q$h$f r7 = new androidx.mediarouter.app.q$h$f
                r7.<init>(r6, r5)
                r0.add(r7)
                goto L1e
            L33:
                androidx.mediarouter.app.q$h$f r3 = new androidx.mediarouter.app.q$h$f
                N4.m$g r6 = r2.f32337j
                r3.<init>(r6, r5)
                r0.add(r3)
            L3d:
                java.util.ArrayList r3 = r2.l
                boolean r6 = r3.isEmpty()
                r7 = 2
                r8 = 0
                r9 = 0
                if (r6 != 0) goto L93
                java.util.Iterator r3 = r3.iterator()
                r6 = r9
            L4d:
                boolean r10 = r3.hasNext()
                if (r10 == 0) goto L93
                java.lang.Object r10 = r3.next()
                N4.m$g r10 = (N4.m.g) r10
                boolean r11 = r1.contains(r10)
                if (r11 != 0) goto L4d
                if (r6 != 0) goto L8a
                N4.m$g r6 = r2.f32337j
                r6.getClass()
                N4.i$b r6 = N4.m.g.b()
                if (r6 == 0) goto L71
                java.lang.String r6 = r6.j()
                goto L72
            L71:
                r6 = r8
            L72:
                boolean r11 = android.text.TextUtils.isEmpty(r6)
                if (r11 == 0) goto L81
                android.content.Context r6 = r2.f32314H
                r11 = 2132018979(0x7f140723, float:1.967628E38)
                java.lang.String r6 = r6.getString(r11)
            L81:
                androidx.mediarouter.app.q$h$f r11 = new androidx.mediarouter.app.q$h$f
                r11.<init>(r6, r7)
                r0.add(r11)
                r6 = r4
            L8a:
                androidx.mediarouter.app.q$h$f r11 = new androidx.mediarouter.app.q$h$f
                r11.<init>(r10, r5)
                r0.add(r11)
                goto L4d
            L93:
                java.util.ArrayList r1 = r2.f32351x
                boolean r3 = r1.isEmpty()
                if (r3 != 0) goto Le2
                java.util.Iterator r1 = r1.iterator()
            L9f:
                boolean r3 = r1.hasNext()
                if (r3 == 0) goto Le2
                java.lang.Object r3 = r1.next()
                N4.m$g r3 = (N4.m.g) r3
                N4.m$g r5 = r2.f32337j
                if (r5 == r3) goto L9f
                if (r9 != 0) goto Ld8
                r5.getClass()
                N4.i$b r5 = N4.m.g.b()
                if (r5 == 0) goto Lbf
                java.lang.String r5 = r5.k()
                goto Lc0
            Lbf:
                r5 = r8
            Lc0:
                boolean r6 = android.text.TextUtils.isEmpty(r5)
                if (r6 == 0) goto Lcf
                android.content.Context r5 = r2.f32314H
                r6 = 2132018980(0x7f140724, float:1.9676282E38)
                java.lang.String r5 = r5.getString(r6)
            Lcf:
                androidx.mediarouter.app.q$h$f r6 = new androidx.mediarouter.app.q$h$f
                r6.<init>(r5, r7)
                r0.add(r6)
                r9 = r4
            Ld8:
                androidx.mediarouter.app.q$h$f r5 = new androidx.mediarouter.app.q$h$f
                r6 = 4
                r5.<init>(r3, r6)
                r0.add(r5)
                goto L9f
            Le2:
                r12.y()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements java.util.Comparator<N4.m.g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final androidx.mediarouter.app.q.i f32402a = null;

        static {
                androidx.mediarouter.app.q$i r0 = new androidx.mediarouter.app.q$i
                r0.<init>()
                androidx.mediarouter.app.q.i.f32402a = r0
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
    public class j implements android.widget.SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.mediarouter.app.q f32403a;

        public j(androidx.mediarouter.app.q r1) {
                r0 = this;
                r0.<init>()
                r0.f32403a = r1
                return
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(android.widget.SeekBar r1, int r2, boolean r3) {
                r0 = this;
                if (r3 == 0) goto L21
                java.lang.Object r1 = r1.getTag()
                N4.m$g r1 = (N4.m.g) r1
                androidx.mediarouter.app.q r0 = r0.f32403a
                java.util.HashMap r0 = r0.f32322X
                java.lang.String r3 = r1.f12853c
                java.lang.Object r0 = r0.get(r3)
                androidx.mediarouter.app.q$f r0 = (androidx.mediarouter.app.q.f) r0
                if (r0 == 0) goto L1e
                if (r2 != 0) goto L1a
                r3 = 1
                goto L1b
            L1a:
                r3 = 0
            L1b:
                r0.t(r3)
            L1e:
                r1.j(r2)
            L21:
                return
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(android.widget.SeekBar r3) {
                r2 = this;
                androidx.mediarouter.app.q r2 = r2.f32403a
                N4.m$g r0 = r2.f32323Y
                if (r0 == 0) goto Lc
                androidx.mediarouter.app.q$a r0 = r2.f32318T
                r1 = 2
                r0.removeMessages(r1)
            Lc:
                java.lang.Object r3 = r3.getTag()
                N4.m$g r3 = (N4.m.g) r3
                r2.f32323Y = r3
                return
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(android.widget.SeekBar r3) {
                r2 = this;
                androidx.mediarouter.app.q r2 = r2.f32403a
                r3 = 2
                r0 = 500(0x1f4, double:2.47E-321)
                androidx.mediarouter.app.q$a r2 = r2.f32318T
                r2.sendEmptyMessageDelayed(r3, r0)
                return
        }
    }

    static {
            java.lang.String r0 = "MediaRouteCtrlDialog"
            r1 = 3
            android.util.Log.isLoggable(r0, r1)
            return
    }

    public q(android.content.Context r2) {
            r1 = this;
            r0 = 0
            android.view.ContextThemeWrapper r2 = androidx.mediarouter.app.s.a(r0, r2, r0)
            r0 = 2130969576(0x7f0403e8, float:1.7547838E38)
            int r0 = androidx.mediarouter.app.s.g(r2, r0)
            if (r0 != 0) goto L12
            int r0 = androidx.mediarouter.app.s.e(r2)
        L12:
            r1.<init>(r2, r0)
            N4.l r2 = N4.l.f12822c
            r1.f32334h = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f32339k = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.l = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f32351x = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f32352y = r2
            androidx.mediarouter.app.q$a r2 = new androidx.mediarouter.app.q$a
            r2.<init>(r1)
            r1.f32318T = r2
            android.content.Context r2 = r1.getContext()
            r1.f32314H = r2
            N4.m r2 = N4.m.d(r2)
            r1.f32330f = r2
            boolean r2 = N4.m.h()
            r1.f32350u0 = r2
            androidx.mediarouter.app.q$g r2 = new androidx.mediarouter.app.q$g
            r2.<init>(r1)
            r1.f32332g = r2
            N4.m$g r2 = N4.m.g()
            r1.f32337j = r2
            androidx.mediarouter.app.q$e r2 = new androidx.mediarouter.app.q$e
            r2.<init>(r1)
            r1.f32342m0 = r2
            android.support.v4.media.session.MediaSessionCompat$Token r2 = N4.m.e()
            r1.h(r2)
            return
    }

    public final void e(java.util.List<N4.m.g> r4) {
            r3 = this;
            int r0 = r4.size()
            int r0 = r0 + (-1)
        L6:
            if (r0 < 0) goto L2b
            java.lang.Object r1 = r4.get(r0)
            N4.m$g r1 = (N4.m.g) r1
            boolean r2 = r1.d()
            if (r2 != 0) goto L25
            boolean r2 = r1.f12857g
            if (r2 == 0) goto L25
            N4.l r2 = r3.f32334h
            boolean r2 = r1.h(r2)
            if (r2 == 0) goto L25
            N4.m$g r2 = r3.f32337j
            if (r2 == r1) goto L25
            goto L28
        L25:
            r4.remove(r0)
        L28:
            int r0 = r0 + (-1)
            goto L6
        L2b:
            return
    }

    public final void f() {
            r4 = this;
            android.support.v4.media.MediaDescriptionCompat r0 = r4.f32343n0
            r1 = 0
            if (r0 != 0) goto L7
            r2 = r1
            goto L9
        L7:
            android.graphics.Bitmap r2 = r0.f29190e
        L9:
            if (r0 != 0) goto Lc
            goto Le
        Lc:
            android.net.Uri r1 = r0.f29191f
        Le:
            androidx.mediarouter.app.q$d r0 = r4.f32344o0
            if (r0 != 0) goto L15
            android.graphics.Bitmap r3 = r4.f32345p0
            goto L17
        L15:
            android.graphics.Bitmap r3 = r0.f32356a
        L17:
            if (r0 != 0) goto L1c
            android.net.Uri r0 = r4.f32346q0
            goto L1e
        L1c:
            android.net.Uri r0 = r0.f32357b
        L1e:
            if (r3 != r2) goto L29
            if (r3 != 0) goto L28
            boolean r0 = java.util.Objects.equals(r0, r1)
            if (r0 == 0) goto L29
        L28:
            return
        L29:
            androidx.mediarouter.app.q$d r0 = r4.f32344o0
            if (r0 == 0) goto L31
            r1 = 1
            r0.cancel(r1)
        L31:
            androidx.mediarouter.app.q$d r0 = new androidx.mediarouter.app.q$d
            r0.<init>(r4)
            r4.f32344o0 = r0
            r4 = 0
            java.lang.Void[] r4 = new java.lang.Void[r4]
            r0.execute(r4)
            return
    }

    public final void h(android.support.v4.media.session.MediaSessionCompat.Token r5) {
            r4 = this;
            android.support.v4.media.session.MediaControllerCompat r0 = r4.f32341l0
            androidx.mediarouter.app.q$e r1 = r4.f32342m0
            r2 = 0
            if (r0 == 0) goto Lc
            r0.e(r1)
            r4.f32341l0 = r2
        Lc:
            if (r5 != 0) goto Lf
            goto L13
        Lf:
            boolean r0 = r4.f32316M
            if (r0 != 0) goto L14
        L13:
            return
        L14:
            android.support.v4.media.session.MediaControllerCompat r0 = new android.support.v4.media.session.MediaControllerCompat
            android.content.Context r3 = r4.f32314H
            r0.<init>(r3, r5)
            r4.f32341l0 = r0
            r0.d(r1, r2)
            android.support.v4.media.session.MediaControllerCompat r5 = r4.f32341l0
            android.support.v4.media.MediaMetadataCompat r5 = r5.b()
            if (r5 != 0) goto L29
            goto L2d
        L29:
            android.support.v4.media.MediaDescriptionCompat r2 = r5.a()
        L2d:
            r4.f32343n0 = r2
            r4.f()
            r4.k()
            return
    }

    public final void i(N4.l r4) {
            r3 = this;
            if (r4 == 0) goto L1f
            N4.l r0 = r3.f32334h
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L1e
            r3.f32334h = r4
            boolean r0 = r3.f32316M
            if (r0 == 0) goto L1e
            N4.m r0 = r3.f32330f
            androidx.mediarouter.app.q$g r1 = r3.f32332g
            r0.j(r1)
            r2 = 1
            r0.a(r4, r1, r2)
            r3.l()
        L1e:
            return
        L1f:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "selector must not be null"
            r3.<init>(r4)
            throw r3
    }

    public final void j() {
            r4 = this;
            android.content.Context r0 = r4.f32314H
            android.content.res.Resources r1 = r0.getResources()
            r2 = 2131034133(0x7f050015, float:1.7678775E38)
            boolean r1 = r1.getBoolean(r2)
            r3 = -1
            if (r1 != 0) goto L12
            r1 = r3
            goto L16
        L12:
            int r1 = androidx.mediarouter.app.n.a(r0)
        L16:
            android.content.res.Resources r0 = r0.getResources()
            boolean r0 = r0.getBoolean(r2)
            if (r0 != 0) goto L21
            goto L22
        L21:
            r3 = -2
        L22:
            android.view.Window r0 = r4.getWindow()
            r0.setLayout(r1, r3)
            r0 = 0
            r4.f32345p0 = r0
            r4.f32346q0 = r0
            r4.f()
            r4.k()
            r4.m()
            return
    }

    public final void k() {
            r10 = this;
            N4.m$g r0 = r10.f32323Y
            r1 = 1
            if (r0 != 0) goto Le
            boolean r0 = r10.f32325a0
            if (r0 == 0) goto La
            goto Le
        La:
            boolean r0 = r10.f32315L
            r0 = r0 ^ r1
            goto Lf
        Le:
            r0 = r1
        Lf:
            if (r0 == 0) goto L14
            r10.f32327c0 = r1
            return
        L14:
            r0 = 0
            r10.f32327c0 = r0
            N4.m$g r2 = r10.f32337j
            boolean r2 = r2.g()
            if (r2 == 0) goto L27
            N4.m$g r2 = r10.f32337j
            boolean r2 = r2.d()
            if (r2 == 0) goto L2a
        L27:
            r10.dismiss()
        L2a:
            boolean r2 = r10.f32347r0
            r3 = 0
            r4 = 8
            if (r2 == 0) goto L9c
            android.graphics.Bitmap r2 = r10.f32348s0
            if (r2 == 0) goto L3c
            boolean r2 = r2.isRecycled()
            if (r2 == 0) goto L3c
            goto L9c
        L3c:
            android.graphics.Bitmap r2 = r10.f32348s0
            if (r2 == 0) goto L9c
            android.widget.ImageView r2 = r10.f32335h0
            r2.setVisibility(r0)
            android.widget.ImageView r2 = r10.f32335h0
            android.graphics.Bitmap r5 = r10.f32348s0
            r2.setImageBitmap(r5)
            android.widget.ImageView r2 = r10.f32335h0
            int r5 = r10.f32349t0
            r2.setBackgroundColor(r5)
            android.view.View r2 = r10.f32333g0
            r2.setVisibility(r0)
            android.graphics.Bitmap r2 = r10.f32348s0
            android.content.Context r5 = r10.f32314H
            android.renderscript.RenderScript r5 = android.renderscript.RenderScript.create(r5)
            android.renderscript.Allocation r6 = android.renderscript.Allocation.createFromBitmap(r5, r2)
            android.renderscript.Type r7 = r6.getType()
            android.renderscript.Allocation r7 = android.renderscript.Allocation.createTyped(r5, r7)
            android.renderscript.Element r8 = android.renderscript.Element.U8_4(r5)
            android.renderscript.ScriptIntrinsicBlur r8 = android.renderscript.ScriptIntrinsicBlur.create(r5, r8)
            r9 = 1092616192(0x41200000, float:10.0)
            r8.setRadius(r9)
            r8.setInput(r6)
            r8.forEach(r7)
            android.graphics.Bitmap$Config r9 = r2.getConfig()
            android.graphics.Bitmap r1 = r2.copy(r9, r1)
            r7.copyTo(r1)
            r6.destroy()
            r7.destroy()
            r8.destroy()
            r5.destroy()
            android.widget.ImageView r2 = r10.f32331f0
            r2.setImageBitmap(r1)
            goto Lba
        L9c:
            android.graphics.Bitmap r1 = r10.f32348s0
            if (r1 == 0) goto Lab
            boolean r1 = r1.isRecycled()
            if (r1 == 0) goto Lab
            android.graphics.Bitmap r1 = r10.f32348s0
            java.util.Objects.toString(r1)
        Lab:
            android.widget.ImageView r1 = r10.f32335h0
            r1.setVisibility(r4)
            android.view.View r1 = r10.f32333g0
            r1.setVisibility(r4)
            android.widget.ImageView r1 = r10.f32331f0
            r1.setImageBitmap(r3)
        Lba:
            r10.f32347r0 = r0
            r10.f32348s0 = r3
            r10.f32349t0 = r0
            android.support.v4.media.MediaDescriptionCompat r1 = r10.f32343n0
            if (r1 != 0) goto Lc6
            r1 = r3
            goto Lc8
        Lc6:
            java.lang.CharSequence r1 = r1.f29187b
        Lc8:
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            android.support.v4.media.MediaDescriptionCompat r5 = r10.f32343n0
            if (r5 != 0) goto Ld1
            goto Ld3
        Ld1:
            java.lang.CharSequence r3 = r5.f29188c
        Ld3:
            boolean r5 = android.text.TextUtils.isEmpty(r3)
            if (r2 != 0) goto Ldf
            android.widget.TextView r2 = r10.f32336i0
            r2.setText(r1)
            goto Le6
        Ldf:
            android.widget.TextView r1 = r10.f32336i0
            java.lang.String r2 = r10.f32340k0
            r1.setText(r2)
        Le6:
            if (r5 != 0) goto Lf3
            android.widget.TextView r1 = r10.f32338j0
            r1.setText(r3)
            android.widget.TextView r10 = r10.f32338j0
            r10.setVisibility(r0)
            return
        Lf3:
            android.widget.TextView r10 = r10.f32338j0
            r10.setVisibility(r4)
            return
    }

    public final void l() {
            r8 = this;
            java.util.ArrayList r0 = r8.f32339k
            r0.clear()
            java.util.ArrayList r1 = r8.l
            r1.clear()
            java.util.ArrayList r2 = r8.f32351x
            r2.clear()
            N4.m$g r3 = r8.f32337j
            java.util.ArrayList r3 = r3.f12871v
            java.util.List r3 = java.util.Collections.unmodifiableList(r3)
            r0.addAll(r3)
            N4.m$g r3 = r8.f32337j
            N4.m$d r3 = r3.a()
            if (r3 == 0) goto L5f
            N4.m$g r4 = r8.f32337j
            N4.m$f r4 = r4.f12851a
            r4.getClass()
            N4.m.b()
            java.util.ArrayList r4 = r4.f12847b
            java.util.List r4 = java.util.Collections.unmodifiableList(r4)
            java.util.Iterator r4 = r4.iterator()
        L36:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L5f
            java.lang.Object r5 = r4.next()
            N4.m$g r5 = (N4.m.g) r5
            boolean r6 = r3.o(r5)
            if (r6 == 0) goto L4b
            r1.add(r5)
        L4b:
            F.a r6 = r3.f12834x
            java.lang.String r7 = r5.f12853c
            java.lang.Object r6 = r6.get(r7)
            N4.i$b$a r6 = (N4.i.b.a) r6
            if (r6 == 0) goto L36
            boolean r6 = r6.f12811e
            if (r6 == 0) goto L36
            r2.add(r5)
            goto L36
        L5f:
            r8.e(r1)
            r8.e(r2)
            androidx.mediarouter.app.q$i r3 = androidx.mediarouter.app.q.i.f32402a
            java.util.Collections.sort(r0, r3)
            java.util.Collections.sort(r1, r3)
            java.util.Collections.sort(r2, r3)
            androidx.mediarouter.app.q$h r8 = r8.f32320V
            r8.z()
            return
    }

    public final void m() {
            r6 = this;
            boolean r0 = r6.f32316M
            if (r0 == 0) goto L52
            long r0 = android.os.SystemClock.uptimeMillis()
            long r2 = r6.f32317Q
            long r0 = r0 - r2
            r2 = 300(0x12c, double:1.48E-321)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 < 0) goto L47
            N4.m$g r0 = r6.f32323Y
            if (r0 != 0) goto L1f
            boolean r0 = r6.f32325a0
            if (r0 == 0) goto L1b
            goto L1f
        L1b:
            boolean r0 = r6.f32315L
            r0 = r0 ^ r1
            goto L20
        L1f:
            r0 = r1
        L20:
            if (r0 == 0) goto L25
            r6.f32326b0 = r1
            return
        L25:
            r0 = 0
            r6.f32326b0 = r0
            N4.m$g r0 = r6.f32337j
            boolean r0 = r0.g()
            if (r0 == 0) goto L38
            N4.m$g r0 = r6.f32337j
            boolean r0 = r0.d()
            if (r0 == 0) goto L3b
        L38:
            r6.dismiss()
        L3b:
            long r0 = android.os.SystemClock.uptimeMillis()
            r6.f32317Q = r0
            androidx.mediarouter.app.q$h r6 = r6.f32320V
            r6.y()
            return
        L47:
            androidx.mediarouter.app.q$a r0 = r6.f32318T
            r0.removeMessages(r1)
            long r4 = r6.f32317Q
            long r4 = r4 + r2
            r0.sendEmptyMessageAtTime(r1, r4)
        L52:
            return
    }

    public final void n() {
            r1 = this;
            boolean r0 = r1.f32326b0
            if (r0 == 0) goto L7
            r1.m()
        L7:
            boolean r0 = r1.f32327c0
            if (r0 == 0) goto Le
            r1.k()
        Le:
            return
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
            r4 = this;
            super.onAttachedToWindow()
            r0 = 1
            r4.f32316M = r0
            N4.l r1 = r4.f32334h
            androidx.mediarouter.app.q$g r2 = r4.f32332g
            N4.m r3 = r4.f32330f
            r3.a(r1, r2, r0)
            r4.l()
            android.support.v4.media.session.MediaSessionCompat$Token r0 = N4.m.e()
            r4.h(r0)
            return
    }

    @Override // p212k.r, p089e.m, android.app.Dialog
    public final void onCreate(android.os.Bundle r5) {
            r4 = this;
            super.onCreate(r5)
            r5 = 2131559496(0x7f0d0448, float:1.8744338E38)
            r4.setContentView(r5)
            android.content.Context r5 = r4.f32314H
            android.view.Window r0 = r4.getWindow()
            android.view.View r0 = r0.getDecorView()
            boolean r1 = androidx.mediarouter.app.s.h(r5)
            if (r1 == 0) goto L1d
            r1 = 2131100540(0x7f06037c, float:1.7813464E38)
            goto L20
        L1d:
            r1 = 2131100539(0x7f06037b, float:1.7813462E38)
        L20:
            int r1 = r5.getColor(r1)
            r0.setBackgroundColor(r1)
            r0 = 2131363775(0x7f0a07bf, float:1.8347368E38)
            android.view.View r0 = r4.findViewById(r0)
            android.widget.ImageButton r0 = (android.widget.ImageButton) r0
            r4.f32328d0 = r0
            r1 = -1
            r0.setColorFilter(r1)
            android.widget.ImageButton r0 = r4.f32328d0
            androidx.mediarouter.app.q$b r2 = new androidx.mediarouter.app.q$b
            r2.<init>(r4)
            r0.setOnClickListener(r2)
            r0 = 2131363791(0x7f0a07cf, float:1.83474E38)
            android.view.View r0 = r4.findViewById(r0)
            android.widget.Button r0 = (android.widget.Button) r0
            r4.f32329e0 = r0
            r0.setTextColor(r1)
            android.widget.Button r0 = r4.f32329e0
            androidx.mediarouter.app.q$c r2 = new androidx.mediarouter.app.q$c
            r2.<init>(r4)
            r0.setOnClickListener(r2)
            androidx.mediarouter.app.q$h r0 = new androidx.mediarouter.app.q$h
            r0.<init>(r4)
            r4.f32320V = r0
            r0 = 2131363781(0x7f0a07c5, float:1.834738E38)
            android.view.View r0 = r4.findViewById(r0)
            androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
            r4.f32319U = r0
            androidx.mediarouter.app.q$h r2 = r4.f32320V
            r0.setAdapter(r2)
            androidx.recyclerview.widget.RecyclerView r0 = r4.f32319U
            androidx.recyclerview.widget.LinearLayoutManager r2 = new androidx.recyclerview.widget.LinearLayoutManager
            r3 = 1
            r2.<init>(r3)
            r0.setLayoutManager(r2)
            androidx.mediarouter.app.q$j r0 = new androidx.mediarouter.app.q$j
            r0.<init>(r4)
            r4.f32321W = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r4.f32322X = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r4.f32324Z = r0
            r0 = 2131363783(0x7f0a07c7, float:1.8347385E38)
            android.view.View r0 = r4.findViewById(r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r4.f32331f0 = r0
            r0 = 2131363784(0x7f0a07c8, float:1.8347387E38)
            android.view.View r0 = r4.findViewById(r0)
            r4.f32333g0 = r0
            r0 = 2131363782(0x7f0a07c6, float:1.8347383E38)
            android.view.View r0 = r4.findViewById(r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r4.f32335h0 = r0
            r0 = 2131363786(0x7f0a07ca, float:1.834739E38)
            android.view.View r0 = r4.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r4.f32336i0 = r0
            r0.setTextColor(r1)
            r0 = 2131363785(0x7f0a07c9, float:1.8347389E38)
            android.view.View r0 = r4.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r4.f32338j0 = r0
            r0.setTextColor(r1)
            android.content.res.Resources r5 = r5.getResources()
            r0 = 2132018953(0x7f140709, float:1.9676227E38)
            java.lang.String r5 = r5.getString(r0)
            r4.f32340k0 = r5
            r4.f32315L = r3
            r4.j()
            return
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
            r2 = this;
            super.onDetachedFromWindow()
            r0 = 0
            r2.f32316M = r0
            N4.m r0 = r2.f32330f
            androidx.mediarouter.app.q$g r1 = r2.f32332g
            r0.j(r1)
            androidx.mediarouter.app.q$a r0 = r2.f32318T
            r1 = 0
            r0.removeCallbacksAndMessages(r1)
            r2.h(r1)
            return
    }
}
