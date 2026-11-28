package N3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends H3.h<H3.f, N3.e, N3.c> {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final android.content.Context f12679n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f12680o;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Context f12681a;

        public a(android.content.Context r1) {
                r0 = this;
                r0.<init>()
                r1.getClass()
                r0.f12681a = r1
                return
        }

        public final int a(p509z3.r r5) {
                r4 = this;
                r4 = 4
                r0 = 1
                java.lang.String r1 = r5.f86915o
                r2 = 0
                if (r1 == 0) goto L7f
                boolean r1 = p509z3.A.k(r1)
                if (r1 != 0) goto Lf
                goto L7f
            Lf:
                int r1 = C3.d0.f1720a
                java.lang.String r5 = r5.f86915o
                r5.getClass()
                r1 = -1
                int r3 = r5.hashCode()
                switch(r3) {
                    case -1487656890: goto L61;
                    case -1487464693: goto L56;
                    case -1487464690: goto L4b;
                    case -1487394660: goto L40;
                    case -1487018032: goto L35;
                    case -879272239: goto L2a;
                    case -879258763: goto L1f;
                    default: goto L1e;
                }
            L1e:
                goto L6b
            L1f:
                java.lang.String r3 = "image/png"
                boolean r5 = r5.equals(r3)
                if (r5 != 0) goto L28
                goto L6b
            L28:
                r1 = 6
                goto L6b
            L2a:
                java.lang.String r3 = "image/bmp"
                boolean r5 = r5.equals(r3)
                if (r5 != 0) goto L33
                goto L6b
            L33:
                r1 = 5
                goto L6b
            L35:
                java.lang.String r3 = "image/webp"
                boolean r5 = r5.equals(r3)
                if (r5 != 0) goto L3e
                goto L6b
            L3e:
                r1 = r4
                goto L6b
            L40:
                java.lang.String r3 = "image/jpeg"
                boolean r5 = r5.equals(r3)
                if (r5 != 0) goto L49
                goto L6b
            L49:
                r1 = 3
                goto L6b
            L4b:
                java.lang.String r3 = "image/heif"
                boolean r5 = r5.equals(r3)
                if (r5 != 0) goto L54
                goto L6b
            L54:
                r1 = 2
                goto L6b
            L56:
                java.lang.String r3 = "image/heic"
                boolean r5 = r5.equals(r3)
                if (r5 != 0) goto L5f
                goto L6b
            L5f:
                r1 = r0
                goto L6b
            L61:
                java.lang.String r3 = "image/avif"
                boolean r5 = r5.equals(r3)
                if (r5 != 0) goto L6a
                goto L6b
            L6a:
                r1 = r2
            L6b:
                switch(r1) {
                    case 0: goto L6f;
                    case 1: goto L75;
                    case 2: goto L75;
                    case 3: goto L75;
                    case 4: goto L75;
                    case 5: goto L75;
                    case 6: goto L75;
                    default: goto L6e;
                }
            L6e:
                goto L7a
            L6f:
                int r5 = android.os.Build.VERSION.SDK_INT
                r1 = 34
                if (r5 < r1) goto L7a
            L75:
                int r4 = androidx.media3.exoplayer.k.e(r4, r2, r2, r2)
                return r4
            L7a:
                int r4 = androidx.media3.exoplayer.k.e(r0, r2, r2, r2)
                return r4
            L7f:
                int r4 = androidx.media3.exoplayer.k.e(r2, r2, r2, r2)
                return r4
        }
    }

    public b(android.content.Context r3) {
            r2 = this;
            r0 = 1
            H3.f[] r1 = new H3.f[r0]
            N3.e[] r0 = new N3.e[r0]
            r2.<init>(r1, r0)
            r2.f12679n = r3
            r3 = -1
            r2.f12680o = r3
            return
    }

    @Override // H3.h
    public final H3.f c() {
            r1 = this;
            H3.f r1 = new H3.f
            r0 = 1
            r1.<init>(r0)
            return r1
    }

    @Override // H3.h
    public final H3.g d() {
            r1 = this;
            N3.a r0 = new N3.a
            r0.<init>(r1)
            return r0
    }

    @Override // H3.h
    public final H3.e e(java.lang.Throwable r2) {
            r1 = this;
            N3.c r1 = new N3.c
            java.lang.String r0 = "Unexpected decode error"
            r1.<init>(r0, r2)
            return r1
    }

    @Override // H3.h
    public final H3.e f(H3.f r6, H3.g r7, boolean r8) {
            r5 = this;
            N3.e r7 = (N3.e) r7
            java.nio.ByteBuffer r8 = r6.f6068d
            r8.getClass()
            boolean r0 = r8.hasArray()
            F3.m.y(r0)
            int r0 = r8.arrayOffset()
            r1 = 1
            if (r0 != 0) goto L17
            r0 = r1
            goto L18
        L17:
            r0 = 0
        L18:
            F3.m.n(r0)
            int r0 = r5.f12680o     // Catch: java.io.IOException -> L5a p509z3.B -> L61
            r2 = -1
            if (r0 == r2) goto L21
            goto L46
        L21:
            android.content.Context r5 = r5.f12679n     // Catch: java.io.IOException -> L5a p509z3.B -> L61
            if (r5 == 0) goto L44
            android.graphics.Point r5 = C3.d0.v(r5)     // Catch: java.io.IOException -> L5a p509z3.B -> L61
            int r0 = r5.x     // Catch: java.io.IOException -> L5a p509z3.B -> L61
            int r5 = r5.y     // Catch: java.io.IOException -> L5a p509z3.B -> L61
            z3.r r3 = r6.f6066b     // Catch: java.io.IOException -> L5a p509z3.B -> L61
            if (r3 == 0) goto L3b
            int r4 = r3.f86892N     // Catch: java.io.IOException -> L5a p509z3.B -> L61
            if (r4 == r2) goto L36
            int r0 = r0 * r4
        L36:
            int r3 = r3.f86893O     // Catch: java.io.IOException -> L5a p509z3.B -> L61
            if (r3 == r2) goto L3b
            int r5 = r5 * r3
        L3b:
            int r5 = java.lang.Math.max(r0, r5)     // Catch: java.io.IOException -> L5a p509z3.B -> L61
            int r5 = r5 * 2
            int r0 = r5 + (-1)
            goto L46
        L44:
            r0 = 4096(0x1000, float:5.74E-42)
        L46:
            byte[] r5 = r8.array()     // Catch: java.io.IOException -> L5a p509z3.B -> L61
            int r8 = r8.remaining()     // Catch: java.io.IOException -> L5a p509z3.B -> L61
            android.graphics.Bitmap r5 = F3.C1120c.a(r5, r8, r0)     // Catch: java.io.IOException -> L5a p509z3.B -> L61
            r7.f12682d = r5     // Catch: java.io.IOException -> L5a p509z3.B -> L61
            long r5 = r6.f6070f
            r7.f6073b = r5
            r5 = 0
            return r5
        L5a:
            r5 = move-exception
            N3.c r6 = new N3.c
            r6.<init>(r5)
            goto L69
        L61:
            r5 = move-exception
            N3.c r6 = new N3.c
            java.lang.String r7 = "Could not decode image data with BitmapFactory."
            r6.<init>(r7, r5)
        L69:
            return r6
    }
}
