package com.apple.android.music.provider;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/provider/ArtworkContentProvider;", "Landroid/content/ContentProvider;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ArtworkContentProvider extends android.content.ContentProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final android.content.UriMatcher f47960a = null;

    static {
            android.content.UriMatcher r0 = new android.content.UriMatcher
            r1 = -1
            r0.<init>(r1)
            java.lang.String r1 = "library/#/#"
            java.lang.String r2 = "com.apple.android.music.provider.ArtworkProvider"
            r3 = 1
            r0.addURI(r2, r1, r3)
            java.lang.String r1 = "library/#/#/#"
            r0.addURI(r2, r1, r3)
            com.apple.android.music.provider.ArtworkContentProvider.f47960a = r0
            return
    }

    public ArtworkContentProvider() {
            r0 = this;
            r0.<init>()
            return
    }

    public static java.lang.String a(int r5, long r6, long r8, java.lang.String r10) {
            java.lang.String r0 = java.lang.String.valueOf(r6)
            M6.d r5 = F9.o.i(r5, r0)
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            r1 = 0
            if (r0 != 0) goto L11
            goto L96
        L11:
            java.util.List r2 = Bd.c.l(r5)
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r0 = r0.q(r2)
            java.lang.Object r0 = r0.d()
            java.lang.String r2 = "blockingGet(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            v6.a r0 = (p434v6.a) r0
            java.util.Vector r5 = r0.a(r5)
            r0 = 0
            if (r5 == 0) goto L41
            boolean r2 = r5.isEmpty()
            if (r2 == 0) goto L34
            goto L41
        L34:
            java.lang.Object r5 = r5.get(r0)
            v6.a$a r5 = (p434v6.a.C0853a) r5
            java.lang.String r5 = r5.f77396b
            java.lang.String r5 = p179i7.e.a(r5)
            return r5
        L41:
            r2 = 0
            int r5 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r5 == 0) goto L86
            java.lang.String r2 = java.lang.String.valueOf(r8)
            r3 = 1
            M6.d r2 = F9.o.i(r3, r2)
            com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
            if (r3 == 0) goto L67
            java.util.List r4 = Bd.c.l(r2)
            com.apple.android.medialibrary.library.a r3 = (com.apple.android.medialibrary.library.a) r3
            zh.m r3 = r3.q(r4)
            java.lang.Object r3 = r3.d()
            v6.a r3 = (p434v6.a) r3
            goto L68
        L67:
            r3 = r1
        L68:
            if (r3 == 0) goto L6f
            java.util.Vector r2 = r3.a(r2)
            goto L70
        L6f:
            r2 = r1
        L70:
            if (r2 == 0) goto L86
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L79
            goto L86
        L79:
            java.lang.Object r5 = r2.get(r0)
            v6.a$a r5 = (p434v6.a.C0853a) r5
            java.lang.String r5 = r5.f77396b
            java.lang.String r5 = p179i7.e.a(r5)
            return r5
        L86:
            java.lang.String r6 = b(r6, r10)
            if (r6 == 0) goto L8d
            return r6
        L8d:
            if (r5 == 0) goto L96
            java.lang.String r5 = b(r8, r10)
            if (r5 == 0) goto L96
            return r5
        L96:
            return r1
    }

    public static java.lang.String b(long r1, java.lang.String r3) {
            if (r3 == 0) goto L24
            int r0 = r3.length()     // Catch: java.lang.Exception -> L37
            if (r0 != 0) goto L9
            goto L24
        L9:
            com.apple.android.music.model.ArtworkVariantType r0 = com.apple.android.music.model.ArtworkVariantType.DEFAULT     // Catch: java.lang.Exception -> L37
            java.lang.String r3 = com.apple.android.music.common.N.q(r1, r3, r0)     // Catch: java.lang.Exception -> L37
            if (r3 == 0) goto L24
            i7.j r0 = p179i7.j.INSTANCE     // Catch: java.lang.Exception -> L37
            java.lang.String r3 = r0.q(r3)     // Catch: java.lang.Exception -> L37
            if (r3 == 0) goto L24
            boolean r0 = android.webkit.URLUtil.isValidUrl(r3)     // Catch: java.lang.Exception -> L37
            if (r0 == 0) goto L24
            java.lang.String r1 = p179i7.e.a(r3)     // Catch: java.lang.Exception -> L37
            return r1
        L24:
            i7.j r3 = p179i7.j.INSTANCE     // Catch: java.lang.Exception -> L37
            java.lang.String r1 = r3.p(r1)     // Catch: java.lang.Exception -> L37
            if (r1 == 0) goto L37
            boolean r2 = android.webkit.URLUtil.isValidUrl(r1)     // Catch: java.lang.Exception -> L37
            if (r2 == 0) goto L37
            java.lang.String r1 = p179i7.e.a(r1)     // Catch: java.lang.Exception -> L37
            return r1
        L37:
            r1 = 0
            return r1
    }

    public final void c(int r2, java.io.File r3) {
            r1 = this;
            android.content.Context r1 = r1.getContext()
            if (r1 != 0) goto L7
            goto L29
        L7:
            android.content.res.Resources r1 = r1.getResources()
            android.graphics.Bitmap r1 = android.graphics.BitmapFactory.decodeResource(r1, r2)
            if (r1 != 0) goto L12
            goto L29
        L12:
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Exception -> L29
            r2.<init>(r3)     // Catch: java.lang.Exception -> L29
            android.graphics.Bitmap$CompressFormat r3 = android.graphics.Bitmap.CompressFormat.PNG     // Catch: java.lang.Throwable -> L22
            r0 = 100
            r1.compress(r3, r0, r2)     // Catch: java.lang.Throwable -> L22
            r2.close()     // Catch: java.lang.Exception -> L29
            return
        L22:
            r1 = move-exception
            throw r1     // Catch: java.lang.Throwable -> L24
        L24:
            r3 = move-exception
            Bd.c.g(r2, r1)     // Catch: java.lang.Exception -> L29
            throw r3     // Catch: java.lang.Exception -> L29
        L29:
            return
    }

    @Override // android.content.ContentProvider
    public final int delete(android.net.Uri r1, java.lang.String r2, java.lang.String[] r3) {
            r0 = this;
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 0
            return r0
    }

    @Override // android.content.ContentProvider
    public final java.lang.String getType(android.net.Uri r1) {
            r0 = this;
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 0
            return r0
    }

    @Override // android.content.ContentProvider
    public final android.net.Uri insert(android.net.Uri r1, android.content.ContentValues r2) {
            r0 = this;
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 0
            return r0
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // android.content.ContentProvider
    public final android.os.ParcelFileDescriptor openFile(android.net.Uri r18, java.lang.String r19) {
            r17 = this;
            r0 = r18
            r1 = r19
            java.lang.String r2 = "get(...)"
            java.lang.String r3 = "uri"
            kotlin.jvm.internal.l.g(r0, r3)
            java.lang.String r3 = "mode"
            kotlin.jvm.internal.l.g(r1, r3)
            android.content.UriMatcher r3 = com.apple.android.music.provider.ArtworkContentProvider.f47960a
            int r3 = r3.match(r0)
            r4 = 1
            if (r3 != r4) goto L21
            java.lang.String r3 = "r"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L25
        L21:
            r3 = r17
            goto L132
        L25:
            android.content.Context r1 = r17.getContext()
            r3 = 0
            if (r1 != 0) goto L2d
            return r3
        L2d:
            java.lang.String r5 = r0.getPath()
            java.lang.String r6 = "Invalid URI"
            if (r5 == 0) goto L12c
            java.io.File r7 = new java.io.File
            java.io.File r8 = r1.getCacheDir()
            r7.<init>(r8, r5)
            boolean r5 = r7.exists()
            r8 = 268435456(0x10000000, float:2.524355E-29)
            if (r5 != 0) goto L127
            java.util.List r5 = r0.getPathSegments()     // Catch: java.lang.NumberFormatException -> L121 java.lang.Exception -> L127
            java.lang.Object r4 = r5.get(r4)     // Catch: java.lang.NumberFormatException -> L121 java.lang.Exception -> L127
            kotlin.jvm.internal.l.f(r4, r2)     // Catch: java.lang.NumberFormatException -> L121 java.lang.Exception -> L127
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.NumberFormatException -> L121 java.lang.Exception -> L127
            int r9 = java.lang.Integer.parseInt(r4)     // Catch: java.lang.NumberFormatException -> L121 java.lang.Exception -> L127
            r4 = 2
            java.lang.Object r4 = r5.get(r4)     // Catch: java.lang.NumberFormatException -> L121 java.lang.Exception -> L127
            kotlin.jvm.internal.l.f(r4, r2)     // Catch: java.lang.NumberFormatException -> L121 java.lang.Exception -> L127
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.NumberFormatException -> L121 java.lang.Exception -> L127
            long r10 = java.lang.Long.parseLong(r4)     // Catch: java.lang.NumberFormatException -> L121 java.lang.Exception -> L127
            int r4 = r5.size()     // Catch: java.lang.NumberFormatException -> L121 java.lang.Exception -> L127
            r12 = 3
            if (r4 <= r12) goto L7a
            java.lang.Object r4 = r5.get(r12)     // Catch: java.lang.NumberFormatException -> L121 java.lang.Exception -> L127
            kotlin.jvm.internal.l.f(r4, r2)     // Catch: java.lang.NumberFormatException -> L121 java.lang.Exception -> L127
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.NumberFormatException -> L121 java.lang.Exception -> L127
            int r2 = java.lang.Integer.parseInt(r4)     // Catch: java.lang.NumberFormatException -> L121 java.lang.Exception -> L127
            goto L7b
        L7a:
            r2 = 0
        L7b:
            java.lang.String r4 = "token"
            java.lang.String r14 = r0.getQueryParameter(r4)     // Catch: java.lang.NumberFormatException -> L121 java.lang.Exception -> L127
            java.lang.String r4 = "trackPid"
            java.lang.String r0 = r0.getQueryParameter(r4)     // Catch: java.lang.NumberFormatException -> L121 java.lang.Exception -> L127
            r4 = 0
            if (r0 == 0) goto L96
            java.lang.Long r0 = Gj.v.r(r0)     // Catch: java.lang.NumberFormatException -> L121 java.lang.Exception -> L127
            if (r0 == 0) goto L96
            long r12 = r0.longValue()     // Catch: java.lang.NumberFormatException -> L121 java.lang.Exception -> L127
            goto L97
        L96:
            r12 = r4
        L97:
            boolean r0 = p179i7.a.i(r10)     // Catch: java.lang.NumberFormatException -> L121 java.lang.Exception -> L127
            r15 = 600(0x258, float:8.41E-43)
            if (r0 == 0) goto La8
            java.lang.String r0 = p179i7.a.f(r10)     // Catch: java.lang.NumberFormatException -> L121 java.lang.Exception -> L127
            java.io.File r3 = p179i7.h.a(r15, r15, r0)     // Catch: java.lang.NumberFormatException -> L121 java.lang.Exception -> L127
            goto Lba
        La8:
            int r0 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r0 == 0) goto Lba
            boolean r0 = p179i7.a.i(r12)     // Catch: java.lang.NumberFormatException -> L121 java.lang.Exception -> L127
            if (r0 == 0) goto Lba
            java.lang.String r0 = p179i7.a.f(r12)     // Catch: java.lang.NumberFormatException -> L121 java.lang.Exception -> L127
            java.io.File r3 = p179i7.h.a(r15, r15, r0)     // Catch: java.lang.NumberFormatException -> L121 java.lang.Exception -> L127
        Lba:
            if (r3 == 0) goto Lcf
            boolean r0 = r3.exists()     // Catch: java.lang.NumberFormatException -> L121 java.lang.Exception -> L127
            if (r0 == 0) goto Lcf
            long r15 = r3.length()     // Catch: java.lang.NumberFormatException -> L121 java.lang.Exception -> L127
            int r0 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r0 <= 0) goto Lcf
            android.os.ParcelFileDescriptor r0 = android.os.ParcelFileDescriptor.open(r3, r8)     // Catch: java.lang.NumberFormatException -> L121 java.lang.Exception -> L127
            return r0
        Lcf:
            java.lang.String r0 = a(r9, r10, r12, r14)     // Catch: java.lang.NumberFormatException -> L121 java.lang.Exception -> L127
            if (r0 == 0) goto L113
            int r3 = r0.length()     // Catch: java.lang.NumberFormatException -> L121 java.lang.Exception -> L127
            if (r3 != 0) goto Ldc
            goto L113
        Ldc:
            Xc.i r3 = com.bumptech.glide.c.b(r1)     // Catch: java.lang.Exception -> L113
            com.bumptech.glide.l r1 = r3.c(r1)     // Catch: java.lang.Exception -> L113
            com.bumptech.glide.k r1 = r1.m()     // Catch: java.lang.Exception -> L113
            com.bumptech.glide.k r0 = r1.T(r0)     // Catch: java.lang.Exception -> L113
            ad.f r1 = new ad.f     // Catch: java.lang.Exception -> L113
            r1.<init>()     // Catch: java.lang.Exception -> L113
            ed.e$b r3 = p103ed.e.f57229b     // Catch: java.lang.Exception -> L113
            r0.P(r1, r1, r0, r3)     // Catch: java.lang.Exception -> L113
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Exception -> L113
            r3 = 30
            java.lang.Object r0 = r1.get(r3, r0)     // Catch: java.lang.Exception -> L113
            java.io.File r0 = (java.io.File) r0     // Catch: java.lang.Exception -> L113
            boolean r1 = r0.renameTo(r7)     // Catch: java.lang.Exception -> L113
            if (r1 != 0) goto L107
            r7 = r0
        L107:
            lh.b r0 = p248lh.b.b()     // Catch: java.lang.Exception -> L113
            com.apple.android.music.eventbus.PlayerImageUpdate r1 = new com.apple.android.music.eventbus.PlayerImageUpdate     // Catch: java.lang.Exception -> L113
            r1.<init>()     // Catch: java.lang.Exception -> L113
            r0.f(r1)     // Catch: java.lang.Exception -> L113
        L113:
            boolean r0 = r7.exists()     // Catch: java.lang.NumberFormatException -> L121 java.lang.Exception -> L127
            if (r0 != 0) goto L127
            if (r2 == 0) goto L127
            r3 = r17
            r3.c(r2, r7)     // Catch: java.lang.NumberFormatException -> L121 java.lang.Exception -> L127
            goto L127
        L121:
            java.io.FileNotFoundException r0 = new java.io.FileNotFoundException
            r0.<init>(r6)
            throw r0
        L127:
            android.os.ParcelFileDescriptor r0 = android.os.ParcelFileDescriptor.open(r7, r8)
            return r0
        L12c:
            java.io.FileNotFoundException r0 = new java.io.FileNotFoundException
            r0.<init>(r6)
            throw r0
        L132:
            android.os.ParcelFileDescriptor r0 = super.openFile(r18, r19)
            return r0
    }

    @Override // android.content.ContentProvider
    public final android.database.Cursor query(android.net.Uri r1, java.lang.String[] r2, java.lang.String r3, java.lang.String[] r4, java.lang.String r5) {
            r0 = this;
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 0
            return r0
    }

    @Override // android.content.ContentProvider
    public final int update(android.net.Uri r1, android.content.ContentValues r2, java.lang.String r3, java.lang.String[] r4) {
            r0 = this;
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 0
            return r0
    }
}
