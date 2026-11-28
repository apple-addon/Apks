package com.apple.android.music.provider;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/provider/WidgetImageProvider;", "Landroid/content/ContentProvider;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WidgetImageProvider extends android.content.ContentProvider {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f47961b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uj.C2505d f47962a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                int r0 = com.apple.android.music.provider.WidgetImageProvider.f47961b
                return
        }
    }

    static {
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.HOURS
            r1 = 24
            r0.toMillis(r1)
            return
    }

    public WidgetImageProvider() {
            r4 = this;
            r4.<init>()
            Nj.L0 r0 = Gj.p.c()
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            r1.getClass()
            Xj.j r1 = Xj.j.f26494b
            r2 = 4
            java.lang.String r3 = "WidgetImageProvider"
            Nj.C r1 = r1.v0(r2, r3)
            ei.e r0 = ei.e.a.C0675a.c(r0, r1)
            Nj.D$a r1 = Nj.D.a.f13561a
            com.apple.android.music.provider.WidgetImageProvider$a r2 = new com.apple.android.music.provider.WidgetImageProvider$a
            r2.<init>(r1)
            ei.e r0 = r0.plus(r2)
            Uj.d r0 = Nj.H.a(r0)
            r4.f47962a = r0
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
    public final android.os.ParcelFileDescriptor openFile(android.net.Uri r13, java.lang.String r14) {
            r12 = this;
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.String r0 = "mode"
            kotlin.jvm.internal.l.g(r14, r0)
            java.lang.String r0 = "r"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L17
            android.os.ParcelFileDescriptor r12 = super.openFile(r13, r14)
            return r12
        L17:
            java.util.List r14 = r13.getPathSegments()
            java.lang.String r0 = "getPathSegments(...)"
            kotlin.jvm.internal.l.f(r14, r0)
            java.lang.Object r14 = p042bi.v.d0(r14)
            java.lang.String r14 = (java.lang.String) r14
            java.lang.String r1 = "image"
            boolean r1 = kotlin.jvm.internal.l.c(r14, r1)
            r2 = 1
            if (r1 == 0) goto Lc4
            android.content.Context r14 = r12.getContext()
            if (r14 != 0) goto L3b
            com.apple.android.music.AppleMusicApplication r14 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r14 = com.apple.android.music.AppleMusicApplication.a.a()
        L3b:
            r9 = r14
            java.lang.String r14 = "url"
            java.lang.String r5 = r13.getQueryParameter(r14)
            if (r5 == 0) goto Lbc
            java.lang.String r14 = "size"
            java.lang.String r14 = r13.getQueryParameter(r14)
            if (r14 == 0) goto L57
            java.lang.Float r14 = Gj.v.p(r14)
            if (r14 == 0) goto L57
            float r14 = r14.floatValue()
            goto L59
        L57:
            r14 = 1113587712(0x42600000, float:56.0)
        L59:
            java.lang.String r0 = "cornerRadius"
            java.lang.String r0 = r13.getQueryParameter(r0)
            if (r0 == 0) goto L6c
            java.lang.Float r0 = Gj.v.p(r0)
            if (r0 == 0) goto L6c
            float r0 = r0.floatValue()
            goto L6d
        L6c:
            r0 = 0
        L6d:
            float r14 = com.apple.android.music.utils.f1.b(r14, r9)
            int r10 = (int) r14
            float r6 = com.apple.android.music.utils.f1.b(r0, r9)
            java.lang.String r14 = "outline"
            java.lang.String r13 = r13.getQueryParameter(r14)
            r14 = 0
            if (r13 == 0) goto L81
            r7 = r2
            goto L82
        L81:
            r7 = r14
        L82:
            r13 = 1065353216(0x3f800000, float:1.0)
            float r8 = com.apple.android.music.utils.f1.b(r13, r9)
            android.os.ParcelFileDescriptor[] r13 = android.os.ParcelFileDescriptor.createPipe()
            kotlin.jvm.internal.l.d(r13)
            r14 = r13[r14]
            r4 = r13[r2]
            Uj.d r12 = r12.f47962a     // Catch: java.lang.Exception -> La4
            ma.a r3 = new ma.a     // Catch: java.lang.Exception -> La4
            r11 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> La4
            r13 = 3
            r0 = 0
            Nj.C1699g.c(r12, r0, r0, r3, r13)     // Catch: java.lang.Exception -> La4
            kotlin.jvm.internal.l.d(r14)
            return r14
        La4:
            r0 = move-exception
            r12 = r0
            r14.close()
            r4.close()
            java.io.FileNotFoundException r13 = new java.io.FileNotFoundException
            java.lang.String r12 = r12.getMessage()
            java.lang.String r14 = "Failed to schedule image load: "
            java.lang.String r12 = A.b.e(r14, r12)
            r13.<init>(r12)
            throw r13
        Lbc:
            java.io.FileNotFoundException r12 = new java.io.FileNotFoundException
            java.lang.String r13 = "Missing url parameter"
            r12.<init>(r13)
            throw r12
        Lc4:
            java.lang.String r1 = "bitmap"
            boolean r14 = kotlin.jvm.internal.l.c(r14, r1)
            if (r14 == 0) goto L12d
            android.content.Context r12 = r12.getContext()
            if (r12 != 0) goto Ld8
            com.apple.android.music.AppleMusicApplication r12 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r12 = com.apple.android.music.AppleMusicApplication.a.a()
        Ld8:
            java.util.List r13 = r13.getPathSegments()
            kotlin.jvm.internal.l.f(r13, r0)
            java.lang.Object r13 = p042bi.v.e0(r2, r13)
            java.lang.String r13 = (java.lang.String) r13
            if (r13 == 0) goto L125
            java.io.File r14 = new java.io.File
            java.io.File r0 = new java.io.File
            java.io.File r12 = r12.getCacheDir()
            java.lang.String r1 = "widget_bitmaps"
            r0.<init>(r12, r1)
            r0.mkdirs()
            java.lang.String r12 = ".png"
            java.lang.String r12 = r13.concat(r12)
            r14.<init>(r0, r12)
            boolean r12 = r14.exists()
            if (r12 == 0) goto L119
            long r12 = java.lang.System.currentTimeMillis()
            r14.setLastModified(r12)
            r12 = 268435456(0x10000000, float:2.524355E-29)
            android.os.ParcelFileDescriptor r12 = android.os.ParcelFileDescriptor.open(r14, r12)
            java.lang.String r13 = "open(...)"
            kotlin.jvm.internal.l.f(r12, r13)
            return r12
        L119:
            java.io.FileNotFoundException r12 = new java.io.FileNotFoundException
            java.lang.String r14 = "Bitmap not found: "
            java.lang.String r13 = r14.concat(r13)
            r12.<init>(r13)
            throw r12
        L125:
            java.io.FileNotFoundException r12 = new java.io.FileNotFoundException
            java.lang.String r13 = "Missing bitmap key"
            r12.<init>(r13)
            throw r12
        L12d:
            java.io.FileNotFoundException r12 = new java.io.FileNotFoundException
            java.lang.String r14 = "Unknown path: "
            java.lang.String r13 = J3.C.e(r13, r14)
            r12.<init>(r13)
            throw r12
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
