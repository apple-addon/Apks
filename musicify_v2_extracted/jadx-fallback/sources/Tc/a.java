package Tc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f21445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lc.g f21446b;

    /* JADX INFO: renamed from: Tc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0221a implements Kc.v<android.graphics.drawable.Drawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.graphics.drawable.AnimatedImageDrawable f21447a;

        public C0221a(android.graphics.drawable.AnimatedImageDrawable r1) {
                r0 = this;
                r0.<init>()
                r0.f21447a = r1
                return
        }

        @Override // Kc.v
        public final void b() {
                r0 = this;
                android.graphics.drawable.AnimatedImageDrawable r0 = r0.f21447a
                r0.stop()
                r0.clearAnimationCallbacks()
                return
        }

        @Override // Kc.v
        public final java.lang.Class<android.graphics.drawable.Drawable> c() {
                r0 = this;
                java.lang.Class<android.graphics.drawable.Drawable> r0 = android.graphics.drawable.Drawable.class
                return r0
        }

        @Override // Kc.v
        public final android.graphics.drawable.Drawable get() {
                r0 = this;
                android.graphics.drawable.AnimatedImageDrawable r0 = r0.f21447a
                return r0
        }

        @Override // Kc.v
        public final int getSize() {
                r1 = this;
                android.graphics.drawable.AnimatedImageDrawable r1 = r1.f21447a
                int r0 = r1.getIntrinsicWidth()
                int r1 = r1.getIntrinsicHeight()
                int r1 = r1 * r0
                android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
                int r0 = p103ed.l.d(r0)
                int r0 = r0 * r1
                int r0 = r0 * 2
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Ic.k<java.nio.ByteBuffer, android.graphics.drawable.Drawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Tc.a f21448a;

        public b(Tc.a r1) {
                r0 = this;
                r0.<init>()
                r0.f21448a = r1
                return
        }

        @Override // Ic.k
        public final boolean a(java.nio.ByteBuffer r1, Ic.i r2) throws java.io.IOException {
                r0 = this;
                java.nio.ByteBuffer r1 = (java.nio.ByteBuffer) r1
                Tc.a r0 = r0.f21448a
                java.util.ArrayList r0 = r0.f21445a
                com.bumptech.glide.load.ImageHeaderParser$ImageType r0 = com.bumptech.glide.load.a.c(r0, r1)
                com.bumptech.glide.load.ImageHeaderParser$ImageType r1 = com.bumptech.glide.load.ImageHeaderParser.ImageType.ANIMATED_WEBP
                if (r0 == r1) goto L1b
                int r1 = android.os.Build.VERSION.SDK_INT
                r2 = 31
                if (r1 < r2) goto L19
                com.bumptech.glide.load.ImageHeaderParser$ImageType r1 = com.bumptech.glide.load.ImageHeaderParser.ImageType.ANIMATED_AVIF
                if (r0 != r1) goto L19
                goto L1b
            L19:
                r0 = 0
                return r0
            L1b:
                r0 = 1
                return r0
        }

        @Override // Ic.k
        public final Kc.v<android.graphics.drawable.Drawable> b(java.nio.ByteBuffer r1, int r2, int r3, Ic.i r4) throws java.io.IOException {
                r0 = this;
                java.nio.ByteBuffer r1 = (java.nio.ByteBuffer) r1
                android.graphics.ImageDecoder$Source r0 = android.graphics.ImageDecoder.createSource(r1)
                Tc.a$a r0 = Tc.a.a(r0, r2, r3, r4)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements Ic.k<java.io.InputStream, android.graphics.drawable.Drawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Tc.a f21449a;

        public c(Tc.a r1) {
                r0 = this;
                r0.<init>()
                r0.f21449a = r1
                return
        }

        @Override // Ic.k
        public final boolean a(java.io.InputStream r1, Ic.i r2) throws java.io.IOException {
                r0 = this;
                java.io.InputStream r1 = (java.io.InputStream) r1
                Tc.a r0 = r0.f21449a
                java.util.ArrayList r2 = r0.f21445a
                Lc.g r0 = r0.f21446b
                com.bumptech.glide.load.ImageHeaderParser$ImageType r0 = com.bumptech.glide.load.a.b(r2, r1, r0)
                com.bumptech.glide.load.ImageHeaderParser$ImageType r1 = com.bumptech.glide.load.ImageHeaderParser.ImageType.ANIMATED_WEBP
                if (r0 == r1) goto L1d
                int r1 = android.os.Build.VERSION.SDK_INT
                r2 = 31
                if (r1 < r2) goto L1b
                com.bumptech.glide.load.ImageHeaderParser$ImageType r1 = com.bumptech.glide.load.ImageHeaderParser.ImageType.ANIMATED_AVIF
                if (r0 != r1) goto L1b
                goto L1d
            L1b:
                r0 = 0
                return r0
            L1d:
                r0 = 1
                return r0
        }

        @Override // Ic.k
        public final Kc.v<android.graphics.drawable.Drawable> b(java.io.InputStream r1, int r2, int r3, Ic.i r4) throws java.io.IOException {
                r0 = this;
                java.io.InputStream r1 = (java.io.InputStream) r1
                java.nio.ByteBuffer r0 = p103ed.a.b(r1)
                android.graphics.ImageDecoder$Source r0 = android.graphics.ImageDecoder.createSource(r0)
                Tc.a$a r0 = Tc.a.a(r0, r2, r3, r4)
                return r0
        }
    }

    public a(java.util.ArrayList r1, Lc.g r2) {
            r0 = this;
            r0.<init>()
            r0.f21445a = r1
            r0.f21446b = r2
            return
    }

    public static Tc.a.C0221a a(android.graphics.ImageDecoder.Source r1, int r2, int r3, Ic.i r4) throws java.io.IOException {
            Qc.a r0 = new Qc.a
            r0.<init>(r2, r3, r4)
            android.graphics.drawable.Drawable r1 = android.graphics.ImageDecoder.decodeDrawable(r1, r0)
            boolean r2 = r1 instanceof android.graphics.drawable.AnimatedImageDrawable
            if (r2 == 0) goto L15
            Tc.a$a r2 = new Tc.a$a
            android.graphics.drawable.AnimatedImageDrawable r1 = (android.graphics.drawable.AnimatedImageDrawable) r1
            r2.<init>(r1)
            return r2
        L15:
            java.io.IOException r2 = new java.io.IOException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Received unexpected drawable type for animated image, failing: "
            r3.<init>(r4)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.<init>(r1)
            throw r2
    }
}
