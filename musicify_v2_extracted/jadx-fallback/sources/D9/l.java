package D9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements Dh.e, p326pg.d, Dh.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2818b;

    public /* synthetic */ l(com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction r1, boolean r2, M6.d r3) {
            r0 = this;
            r0.<init>()
            r0.f2817a = r1
            r0.f2818b = r3
            return
    }

    public /* synthetic */ l(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.f2817a = r1
            r0.f2818b = r2
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r4) {
            r3 = this;
            com.apple.android.medialibrary.results.SVMediaError r4 = (com.apple.android.medialibrary.results.SVMediaError) r4
            java.lang.Object r0 = r3.f2817a
            com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction r0 = (com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction) r0
            r0.getClass()
            com.apple.android.medialibrary.results.SVMediaError$a r1 = r4.code()
            com.apple.android.medialibrary.results.SVMediaError$a r2 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
            if (r1 != r2) goto L15
            r0.c()
            return
        L15:
            r0.a()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "RemoveOfflineAvailableMLAction1111 There was an error while trying to clear the item downloaded state  of an entity with type "
            r1.<init>(r2)
            java.lang.Object r3 = r3.f2818b
            M6.d r3 = (M6.d) r3
            com.apple.android.medialibrary.library.MediaLibrary$e r3 = r3.c()
            r1.append(r3)
            java.lang.String r3 = " and ERROR is "
            r1.append(r3)
            com.apple.android.medialibrary.results.SVMediaError$a r3 = r4.code()
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            com.apple.android.music.model.BaseContentItem r4 = r0.f45406g
            r0.q(r4, r3)
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r5) {
            r4 = this;
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            int r0 = com.apple.android.music.common.views.p0.f42629d
            java.lang.Object r0 = r4.f2817a
            com.apple.android.music.common.views.p0 r0 = (com.apple.android.music.common.views.p0) r0
            r0.getClass()
            boolean r5 = r5.booleanValue()
            r1 = 0
            if (r5 != 0) goto L18
            com.apple.android.mediaservices.utils.b r4 = new com.apple.android.mediaservices.utils.b
            r4.<init>(r1)
            return r4
        L18:
            int r5 = r0.getMeasuredWidth()
            int r2 = r0.getMeasuredHeight()
            android.graphics.Bitmap$Config r3 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r5 = android.graphics.Bitmap.createBitmap(r5, r2, r3)
            android.graphics.Canvas r2 = new android.graphics.Canvas
            r2.<init>(r5)
            r0.draw(r2)
            java.lang.Object r4 = r4.f2818b
            android.content.Context r4 = (android.content.Context) r4
            java.io.File r4 = r4.getExternalFilesDir(r1)
            java.io.File r2 = new java.io.File
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = r4.getAbsolutePath()
            r3.append(r4)
            java.lang.String r4 = "/"
            r3.append(r4)
            java.lang.String r4 = r0.getBitmapName()
            r3.append(r4)
            java.lang.String r4 = r3.toString()
            r2.<init>(r4)
            java.lang.Thread r4 = java.lang.Thread.currentThread()
            r4.getName()
            r2.getAbsolutePath()
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L7f java.io.FileNotFoundException -> L81
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L7f java.io.FileNotFoundException -> L81
            android.graphics.Bitmap$CompressFormat r0 = android.graphics.Bitmap.CompressFormat.PNG     // Catch: java.lang.Throwable -> L7c java.io.FileNotFoundException -> L82
            r3 = 100
            r5.compress(r0, r3, r4)     // Catch: java.lang.Throwable -> L7c java.io.FileNotFoundException -> L82
            r4.flush()     // Catch: java.lang.Throwable -> L7c java.io.FileNotFoundException -> L82
            r4.close()     // Catch: java.lang.Throwable -> L7c java.io.FileNotFoundException -> L82
            com.apple.android.mediaservices.utils.b r5 = new com.apple.android.mediaservices.utils.b     // Catch: java.lang.Throwable -> L7c java.io.FileNotFoundException -> L82
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L7c java.io.FileNotFoundException -> L82
            r4.close()
            return r5
        L7c:
            r5 = move-exception
            r1 = r4
            goto L8d
        L7f:
            r5 = move-exception
            goto L8d
        L81:
            r4 = r1
        L82:
            com.apple.android.mediaservices.utils.b r5 = new com.apple.android.mediaservices.utils.b     // Catch: java.lang.Throwable -> L7c
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L7c
            if (r4 == 0) goto L8c
            r4.close()
        L8c:
            return r5
        L8d:
            if (r1 == 0) goto L92
            r1.close()
        L92:
            throw r5
    }

    @Override // p326pg.d
    public java.lang.Object c(p326pg.v r2) {
            r1 = this;
            java.lang.Object r0 = r1.f2817a
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r1.f2818b
            pg.a r1 = (p326pg.a) r1
            android.os.Trace.beginSection(r0)     // Catch: java.lang.Throwable -> L15
            pg.d<T> r1 = r1.f68560f     // Catch: java.lang.Throwable -> L15
            java.lang.Object r1 = r1.c(r2)     // Catch: java.lang.Throwable -> L15
            android.os.Trace.endSection()
            return r1
        L15:
            r1 = move-exception
            android.os.Trace.endSection()
            throw r1
    }
}
