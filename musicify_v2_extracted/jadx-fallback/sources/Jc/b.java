package Jc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements com.bumptech.glide.load.data.d<java.io.InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.net.Uri f9305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Jc.d f9306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.io.InputStream f9307c;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Jc.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final java.lang.String[] f9308b = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.ContentResolver f9309a;

        static {
                java.lang.String r0 = "_data"
                java.lang.String[] r0 = new java.lang.String[]{r0}
                Jc.b.a.f9308b = r0
                return
        }

        public a(android.content.ContentResolver r1) {
                r0 = this;
                r0.<init>()
                r0.f9309a = r1
                return
        }

        @Override // Jc.c
        public final android.database.Cursor a(android.net.Uri r7) {
                r6 = this;
                java.lang.String r7 = r7.getLastPathSegment()
                android.net.Uri r1 = android.provider.MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI
                java.lang.String[] r2 = Jc.b.a.f9308b
                java.lang.String[] r4 = new java.lang.String[]{r7}
                r5 = 0
                android.content.ContentResolver r0 = r6.f9309a
                java.lang.String r3 = "kind = 1 AND image_id = ?"
                android.database.Cursor r6 = r0.query(r1, r2, r3, r4, r5)
                return r6
        }
    }

    /* JADX INFO: renamed from: Jc.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0079b implements Jc.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final java.lang.String[] f9310b = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.ContentResolver f9311a;

        static {
                java.lang.String r0 = "_data"
                java.lang.String[] r0 = new java.lang.String[]{r0}
                Jc.b.C0079b.f9310b = r0
                return
        }

        public C0079b(android.content.ContentResolver r1) {
                r0 = this;
                r0.<init>()
                r0.f9311a = r1
                return
        }

        @Override // Jc.c
        public final android.database.Cursor a(android.net.Uri r7) {
                r6 = this;
                java.lang.String r7 = r7.getLastPathSegment()
                android.net.Uri r1 = android.provider.MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI
                java.lang.String[] r2 = Jc.b.C0079b.f9310b
                java.lang.String[] r4 = new java.lang.String[]{r7}
                r5 = 0
                android.content.ContentResolver r0 = r6.f9311a
                java.lang.String r3 = "kind = 1 AND video_id = ?"
                android.database.Cursor r6 = r0.query(r1, r2, r3, r4, r5)
                return r6
        }
    }

    public b(android.net.Uri r1, Jc.d r2) {
            r0 = this;
            r0.<init>()
            r0.f9305a = r1
            r0.f9306b = r2
            return
    }

    public static Jc.b c(android.content.Context r3, android.net.Uri r4, Jc.c r5) {
            com.bumptech.glide.c r0 = com.bumptech.glide.c.a(r3)
            Lc.g r0 = r0.f52347d
            Jc.d r1 = new Jc.d
            com.bumptech.glide.c r2 = com.bumptech.glide.c.a(r3)
            com.bumptech.glide.e r2 = r2.f52346c
            com.bumptech.glide.h r2 = r2.a()
            java.util.ArrayList r2 = r2.e()
            android.content.ContentResolver r3 = r3.getContentResolver()
            r1.<init>(r2, r5, r0, r3)
            Jc.b r3 = new Jc.b
            r3.<init>(r4, r1)
            return r3
    }

    @Override // com.bumptech.glide.load.data.d
    public final java.lang.Class<java.io.InputStream> a() {
            r0 = this;
            java.lang.Class<java.io.InputStream> r0 = java.io.InputStream.class
            return r0
    }

    @Override // com.bumptech.glide.load.data.d
    public final void b() {
            r0 = this;
            java.io.InputStream r0 = r0.f9307c
            if (r0 == 0) goto L7
            r0.close()     // Catch: java.io.IOException -> L7
        L7:
            return
    }

    @Override // com.bumptech.glide.load.data.d
    public final void cancel() {
            r0 = this;
            return
    }

    @Override // com.bumptech.glide.load.data.d
    public final Ic.a d() {
            r0 = this;
            Ic.a r0 = Ic.a.LOCAL
            return r0
    }

    @Override // com.bumptech.glide.load.data.d
    public final void e(com.bumptech.glide.g r2, com.bumptech.glide.load.data.d.a<? super java.io.InputStream> r3) {
            r1 = this;
            java.io.InputStream r2 = r1.f()     // Catch: java.io.FileNotFoundException -> La
            r1.f9307c = r2     // Catch: java.io.FileNotFoundException -> La
            r3.f(r2)     // Catch: java.io.FileNotFoundException -> La
            return
        La:
            r1 = move-exception
            java.lang.String r2 = "MediaStoreThumbFetcher"
            r0 = 3
            android.util.Log.isLoggable(r2, r0)
            r3.c(r1)
            return
    }

    public final java.io.InputStream f() throws java.io.FileNotFoundException {
            r11 = this;
            java.lang.String r0 = "ThumbStreamOpener"
            android.net.Uri r1 = r11.f9305a
            Jc.d r11 = r11.f9306b
            r2 = 3
            r3 = 0
            Jc.c r4 = r11.f9314b     // Catch: java.lang.Throwable -> L2a java.lang.SecurityException -> L2d
            android.database.Cursor r4 = r4.a(r1)     // Catch: java.lang.Throwable -> L2a java.lang.SecurityException -> L2d
            if (r4 == 0) goto L23
            boolean r5 = r4.moveToFirst()     // Catch: java.lang.Throwable -> L1f java.lang.SecurityException -> L2e
            if (r5 == 0) goto L23
            r5 = 0
            java.lang.String r5 = r4.getString(r5)     // Catch: java.lang.Throwable -> L1f java.lang.SecurityException -> L2e
            r4.close()
            goto L3a
        L1f:
            r11 = move-exception
            r3 = r4
            goto Lc0
        L23:
            if (r4 == 0) goto L28
        L25:
            r4.close()
        L28:
            r5 = r3
            goto L3a
        L2a:
            r11 = move-exception
            goto Lc0
        L2d:
            r4 = r3
        L2e:
            boolean r5 = android.util.Log.isLoggable(r0, r2)     // Catch: java.lang.Throwable -> L1f
            if (r5 == 0) goto L37
            java.util.Objects.toString(r1)     // Catch: java.lang.Throwable -> L1f
        L37:
            if (r4 == 0) goto L28
            goto L25
        L3a:
            boolean r4 = android.text.TextUtils.isEmpty(r5)
            android.content.ContentResolver r6 = r11.f9316d
            if (r4 == 0) goto L44
        L42:
            r4 = r3
            goto L8a
        L44:
            Jc.a r4 = r11.f9313a
            r4.getClass()
            java.io.File r4 = new java.io.File
            r4.<init>(r5)
            boolean r5 = r4.exists()
            if (r5 == 0) goto L42
            long r7 = r4.length()
            r9 = 0
            int r5 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r5 >= 0) goto L42
            android.net.Uri r4 = android.net.Uri.fromFile(r4)
            java.io.InputStream r4 = r6.openInputStream(r4)     // Catch: java.lang.NullPointerException -> L67
            goto L8a
        L67:
            r11 = move-exception
            java.io.FileNotFoundException r0 = new java.io.FileNotFoundException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "NPE opening uri: "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = " -> "
            r2.append(r1)
            r2.append(r4)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            java.lang.Throwable r11 = r0.initCause(r11)
            java.io.FileNotFoundException r11 = (java.io.FileNotFoundException) r11
            throw r11
        L8a:
            r5 = -1
            if (r4 == 0) goto Lb6
            java.io.InputStream r3 = r6.openInputStream(r1)     // Catch: java.lang.Throwable -> L9f java.lang.Throwable -> La1
            java.util.ArrayList r6 = r11.f9317e     // Catch: java.lang.Throwable -> L9f java.lang.Throwable -> La1
            Lc.g r11 = r11.f9315c     // Catch: java.lang.Throwable -> L9f java.lang.Throwable -> La1
            int r11 = com.bumptech.glide.load.a.a(r6, r3, r11)     // Catch: java.lang.Throwable -> L9f java.lang.Throwable -> La1
            if (r3 == 0) goto Lb7
            r3.close()     // Catch: java.io.IOException -> Lb7
            goto Lb7
        L9f:
            r11 = move-exception
            goto Lb0
        La1:
            boolean r11 = android.util.Log.isLoggable(r0, r2)     // Catch: java.lang.Throwable -> L9f
            if (r11 == 0) goto Laa
            java.util.Objects.toString(r1)     // Catch: java.lang.Throwable -> L9f
        Laa:
            if (r3 == 0) goto Lb6
            r3.close()     // Catch: java.io.IOException -> Lb6
            goto Lb6
        Lb0:
            if (r3 == 0) goto Lb5
            r3.close()     // Catch: java.io.IOException -> Lb5
        Lb5:
            throw r11
        Lb6:
            r11 = r5
        Lb7:
            if (r11 == r5) goto Lbf
            com.bumptech.glide.load.data.g r0 = new com.bumptech.glide.load.data.g
            r0.<init>(r11, r4)
            r4 = r0
        Lbf:
            return r4
        Lc0:
            if (r3 == 0) goto Lc5
            r3.close()
        Lc5:
            throw r11
    }
}
