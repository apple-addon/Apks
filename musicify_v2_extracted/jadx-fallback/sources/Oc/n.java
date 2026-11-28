package Oc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n implements Oc.r<android.net.Uri, java.io.File> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f14963a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Oc.s<android.net.Uri, java.io.File> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Context f14964a;

        public a(android.content.Context r1) {
                r0 = this;
                r0.<init>()
                r0.f14964a = r1
                return
        }

        @Override // Oc.s
        public final Oc.r<android.net.Uri, java.io.File> c(Oc.v r1) {
                r0 = this;
                Oc.n r1 = new Oc.n
                android.content.Context r0 = r0.f14964a
                r1.<init>(r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements com.bumptech.glide.load.data.d<java.io.File> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final java.lang.String[] f14965c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Context f14966a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.net.Uri f14967b;

        static {
                java.lang.String r0 = "_data"
                java.lang.String[] r0 = new java.lang.String[]{r0}
                Oc.n.b.f14965c = r0
                return
        }

        public b(android.content.Context r1, android.net.Uri r2) {
                r0 = this;
                r0.<init>()
                r0.f14966a = r1
                r0.f14967b = r2
                return
        }

        @Override // com.bumptech.glide.load.data.d
        public final java.lang.Class<java.io.File> a() {
                r0 = this;
                java.lang.Class<java.io.File> r0 = java.io.File.class
                return r0
        }

        @Override // com.bumptech.glide.load.data.d
        public final void b() {
                r0 = this;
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
        public final void e(com.bumptech.glide.g r7, com.bumptech.glide.load.data.d.a<? super java.io.File> r8) {
                r6 = this;
                android.content.Context r7 = r6.f14966a
                android.content.ContentResolver r0 = r7.getContentResolver()
                java.lang.String[] r2 = Oc.n.b.f14965c
                android.net.Uri r1 = r6.f14967b
                r3 = 0
                r4 = 0
                r5 = 0
                android.database.Cursor r7 = r0.query(r1, r2, r3, r4, r5)
                r0 = 0
                if (r7 == 0) goto L30
                boolean r1 = r7.moveToFirst()     // Catch: java.lang.Throwable -> L25
                if (r1 == 0) goto L28
                java.lang.String r0 = "_data"
                int r0 = r7.getColumnIndexOrThrow(r0)     // Catch: java.lang.Throwable -> L25
                java.lang.String r0 = r7.getString(r0)     // Catch: java.lang.Throwable -> L25
                goto L28
            L25:
                r0 = move-exception
                r6 = r0
                goto L2c
            L28:
                r7.close()
                goto L30
            L2c:
                r7.close()
                throw r6
            L30:
                boolean r7 = android.text.TextUtils.isEmpty(r0)
                if (r7 == 0) goto L4f
                java.io.FileNotFoundException r7 = new java.io.FileNotFoundException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Failed to find file path for: "
                r0.<init>(r1)
                android.net.Uri r6 = r6.f14967b
                r0.append(r6)
                java.lang.String r6 = r0.toString()
                r7.<init>(r6)
                r8.c(r7)
                return
            L4f:
                java.io.File r6 = new java.io.File
                r6.<init>(r0)
                r8.f(r6)
                return
        }
    }

    public n(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            r0.f14963a = r1
            return
    }

    @Override // Oc.r
    public final boolean a(android.net.Uri r1) {
            r0 = this;
            android.net.Uri r1 = (android.net.Uri) r1
            boolean r0 = D1.v.g(r1)
            return r0
    }

    @Override // Oc.r
    public final Oc.r.a<java.io.File> b(android.net.Uri r1, int r2, int r3, Ic.i r4) {
            r0 = this;
            android.net.Uri r1 = (android.net.Uri) r1
            Oc.r$a r2 = new Oc.r$a
            dd.d r3 = new dd.d
            r3.<init>(r1)
            Oc.n$b r4 = new Oc.n$b
            android.content.Context r0 = r0.f14963a
            r4.<init>(r0, r1)
            r2.<init>(r3, r4)
            return r2
    }
}
