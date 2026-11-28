package Pc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e<DataT> implements Oc.r<android.net.Uri, DataT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f15378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Oc.r<java.io.File, DataT> f15379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Oc.r<android.net.Uri, DataT> f15380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Class<DataT> f15381d;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<DataT> implements Oc.s<android.net.Uri, DataT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Context f15382a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.Class<DataT> f15383b;

        public a(android.content.Context r1, java.lang.Class<DataT> r2) {
                r0 = this;
                r0.<init>()
                r0.f15382a = r1
                r0.f15383b = r2
                return
        }

        @Override // Oc.s
        public final Oc.r<android.net.Uri, DataT> c(Oc.v r5) {
                r4 = this;
                Pc.e r0 = new Pc.e
                java.lang.Class<DataT> r1 = r4.f15383b
                java.lang.Class<java.io.File> r2 = java.io.File.class
                Oc.r r2 = r5.b(r2, r1)
                java.lang.Class<android.net.Uri> r3 = android.net.Uri.class
                Oc.r r5 = r5.b(r3, r1)
                android.content.Context r4 = r4.f15382a
                r0.<init>(r4, r2, r5, r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends Pc.e.a<android.os.ParcelFileDescriptor> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends Pc.e.a<java.io.InputStream> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<DataT> implements com.bumptech.glide.load.data.d<DataT> {
        public static final java.lang.String[] l = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Context f15384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Oc.r<java.io.File, DataT> f15385b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Oc.r<android.net.Uri, DataT> f15386c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final android.net.Uri f15387d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f15388e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f15389f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Ic.i f15390g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final java.lang.Class<DataT> f15391h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public volatile boolean f15392j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public volatile com.bumptech.glide.load.data.d<DataT> f15393k;

        static {
                java.lang.String r0 = "_data"
                java.lang.String[] r0 = new java.lang.String[]{r0}
                Pc.e.d.l = r0
                return
        }

        public d(android.content.Context r1, Oc.r<java.io.File, DataT> r2, Oc.r<android.net.Uri, DataT> r3, android.net.Uri r4, int r5, int r6, Ic.i r7, java.lang.Class<DataT> r8) {
                r0 = this;
                r0.<init>()
                android.content.Context r1 = r1.getApplicationContext()
                r0.f15384a = r1
                r0.f15385b = r2
                r0.f15386c = r3
                r0.f15387d = r4
                r0.f15388e = r5
                r0.f15389f = r6
                r0.f15390g = r7
                r0.f15391h = r8
                return
        }

        @Override // com.bumptech.glide.load.data.d
        public final java.lang.Class<DataT> a() {
                r0 = this;
                java.lang.Class<DataT> r0 = r0.f15391h
                return r0
        }

        @Override // com.bumptech.glide.load.data.d
        public final void b() {
                r0 = this;
                com.bumptech.glide.load.data.d<DataT> r0 = r0.f15393k
                if (r0 == 0) goto L7
                r0.b()
            L7:
                return
        }

        public final com.bumptech.glide.load.data.d<DataT> c() throws java.io.FileNotFoundException {
                r13 = this;
                boolean r0 = android.os.Environment.isExternalStorageLegacy()
                r1 = 0
                android.content.Context r2 = r13.f15384a
                Ic.i r3 = r13.f15390g
                int r4 = r13.f15389f
                int r5 = r13.f15388e
                if (r0 == 0) goto L79
                android.net.Uri r7 = r13.f15387d
                java.lang.String r0 = "Failed to media store entry for: "
                java.lang.String r12 = "File path was empty in media store for: "
                android.content.ContentResolver r6 = r2.getContentResolver()     // Catch: java.lang.Throwable -> L71
                java.lang.String[] r8 = Pc.e.d.l     // Catch: java.lang.Throwable -> L71
                r9 = 0
                r10 = 0
                r11 = 0
                android.database.Cursor r2 = r6.query(r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L71
                if (r2 == 0) goto L5f
                boolean r6 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L49
                if (r6 == 0) goto L5f
                java.lang.String r0 = "_data"
                int r0 = r2.getColumnIndexOrThrow(r0)     // Catch: java.lang.Throwable -> L49
                java.lang.String r0 = r2.getString(r0)     // Catch: java.lang.Throwable -> L49
                boolean r6 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L49
                if (r6 != 0) goto L4d
                java.io.File r6 = new java.io.File     // Catch: java.lang.Throwable -> L49
                r6.<init>(r0)     // Catch: java.lang.Throwable -> L49
                r2.close()
                Oc.r<java.io.File, DataT> r13 = r13.f15385b
                Oc.r$a r13 = r13.b(r6, r5, r4, r3)
                goto La4
            L49:
                r0 = move-exception
                r13 = r0
                r1 = r2
                goto L73
            L4d:
                java.io.FileNotFoundException r13 = new java.io.FileNotFoundException     // Catch: java.lang.Throwable -> L49
                java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L49
                r0.<init>(r12)     // Catch: java.lang.Throwable -> L49
                r0.append(r7)     // Catch: java.lang.Throwable -> L49
                java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L49
                r13.<init>(r0)     // Catch: java.lang.Throwable -> L49
                throw r13     // Catch: java.lang.Throwable -> L49
            L5f:
                java.io.FileNotFoundException r13 = new java.io.FileNotFoundException     // Catch: java.lang.Throwable -> L49
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L49
                r1.<init>(r0)     // Catch: java.lang.Throwable -> L49
                r1.append(r7)     // Catch: java.lang.Throwable -> L49
                java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L49
                r13.<init>(r0)     // Catch: java.lang.Throwable -> L49
                throw r13     // Catch: java.lang.Throwable -> L49
            L71:
                r0 = move-exception
                r13 = r0
            L73:
                if (r1 == 0) goto L78
                r1.close()
            L78:
                throw r13
            L79:
                android.net.Uri r0 = r13.f15387d
                boolean r6 = D1.v.g(r0)
                Oc.r<android.net.Uri, DataT> r13 = r13.f15386c
                if (r6 == 0) goto L94
                java.util.List r6 = r0.getPathSegments()
                java.lang.String r7 = "picker"
                boolean r6 = r6.contains(r7)
                if (r6 == 0) goto L94
                Oc.r$a r13 = r13.b(r0, r5, r4, r3)
                goto La4
            L94:
                java.lang.String r6 = "android.permission.ACCESS_MEDIA_LOCATION"
                int r2 = r2.checkSelfPermission(r6)
                if (r2 != 0) goto La0
                android.net.Uri r0 = android.provider.MediaStore.setRequireOriginal(r0)
            La0:
                Oc.r$a r13 = r13.b(r0, r5, r4, r3)
            La4:
                if (r13 == 0) goto La9
                com.bumptech.glide.load.data.d<Data> r13 = r13.f14975c
                return r13
            La9:
                return r1
        }

        @Override // com.bumptech.glide.load.data.d
        public final void cancel() {
                r1 = this;
                r0 = 1
                r1.f15392j = r0
                com.bumptech.glide.load.data.d<DataT> r1 = r1.f15393k
                if (r1 == 0) goto La
                r1.cancel()
            La:
                return
        }

        @Override // com.bumptech.glide.load.data.d
        public final Ic.a d() {
                r0 = this;
                Ic.a r0 = Ic.a.LOCAL
                return r0
        }

        @Override // com.bumptech.glide.load.data.d
        public final void e(com.bumptech.glide.g r3, com.bumptech.glide.load.data.d.a<? super DataT> r4) {
                r2 = this;
                java.lang.String r0 = "Failed to build fetcher for: "
                com.bumptech.glide.load.data.d r1 = r2.c()     // Catch: java.io.FileNotFoundException -> L1f
                if (r1 != 0) goto L21
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException     // Catch: java.io.FileNotFoundException -> L1f
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.io.FileNotFoundException -> L1f
                r1.<init>(r0)     // Catch: java.io.FileNotFoundException -> L1f
                android.net.Uri r2 = r2.f15387d     // Catch: java.io.FileNotFoundException -> L1f
                r1.append(r2)     // Catch: java.io.FileNotFoundException -> L1f
                java.lang.String r2 = r1.toString()     // Catch: java.io.FileNotFoundException -> L1f
                r3.<init>(r2)     // Catch: java.io.FileNotFoundException -> L1f
                r4.c(r3)     // Catch: java.io.FileNotFoundException -> L1f
                return
            L1f:
                r2 = move-exception
                goto L2f
            L21:
                r2.f15393k = r1     // Catch: java.io.FileNotFoundException -> L1f
                boolean r0 = r2.f15392j     // Catch: java.io.FileNotFoundException -> L1f
                if (r0 == 0) goto L2b
                r2.cancel()     // Catch: java.io.FileNotFoundException -> L1f
                return
            L2b:
                r1.e(r3, r4)     // Catch: java.io.FileNotFoundException -> L1f
                return
            L2f:
                r4.c(r2)
                return
        }
    }

    public e(android.content.Context r1, Oc.r<java.io.File, DataT> r2, Oc.r<android.net.Uri, DataT> r3, java.lang.Class<DataT> r4) {
            r0 = this;
            r0.<init>()
            android.content.Context r1 = r1.getApplicationContext()
            r0.f15378a = r1
            r0.f15379b = r2
            r0.f15380c = r3
            r0.f15381d = r4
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
    public final Oc.r.a b(android.net.Uri r11, int r12, int r13, Ic.i r14) {
            r10 = this;
            r4 = r11
            android.net.Uri r4 = (android.net.Uri) r4
            Oc.r$a r11 = new Oc.r$a
            dd.d r9 = new dd.d
            r9.<init>(r4)
            Pc.e$d r0 = new Pc.e$d
            Oc.r<android.net.Uri, DataT> r3 = r10.f15380c
            java.lang.Class<DataT> r8 = r10.f15381d
            android.content.Context r1 = r10.f15378a
            Oc.r<java.io.File, DataT> r2 = r10.f15379b
            r5 = r12
            r6 = r13
            r7 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r11.<init>(r9, r0)
            return r11
    }
}
