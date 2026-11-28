package com.apple.android.music.settings.services;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class DownloadManagerMigrationStepService extends android.app.IntentService {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f49216c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f49217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.io.File f49218b;

    public DownloadManagerMigrationStepService() {
            r1 = this;
            java.lang.String r0 = "DownloadManagerMigrationStepService"
            r1.<init>(r0)
            r0 = 0
            r1.f49217a = r0
            return
    }

    @Override // android.app.IntentService
    public final void onHandleIntent(android.content.Intent r3) {
            r2 = this;
            ja.J r3 = p202ja.J.f60481a
            r3.getClass()
            ja.E0 r3 = p202ja.J.g()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r1 = p202ja.J.f60486f
            java.lang.Object r3 = r3.d(r1, r0)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L52
            ja.E0 r3 = p202ja.J.g()
            O2.e$a<java.lang.Boolean> r1 = p202ja.J.f60485e
            java.lang.Object r3 = r3.d(r1, r0)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto L52
            com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
            if (r3 == 0) goto L52
            com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r3 = (com.apple.android.medialibrary.library.a) r3
            boolean r3 = r3.isReady()
            if (r3 == 0) goto L52
            com.apple.android.music.library.model.LibraryQueryHelper r3 = new com.apple.android.music.library.model.LibraryQueryHelper
            r0 = 1
            r3.<init>(r0)
            zh.m r3 = r3.getAllDownloadedAssets()
            C2.c r0 = new C2.c
            r1 = 6
            r0.<init>(r2, r1)
            Fh.a$j r2 = Fh.a.f4432e
            r3.j(r0, r2)
        L52:
            return
    }
}
