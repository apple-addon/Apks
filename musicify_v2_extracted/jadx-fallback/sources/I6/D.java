package I6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D extends I6.V<com.apple.android.medialibrary.results.SVMediaError> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.content.Context f7219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f7220g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Xh.c f7221h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Xh.c f7222i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.apple.android.medialibrary.library.a.b f7223j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.lang.String f7224k;

    public static void v(java.io.File r5) {
            boolean r0 = r5.isDirectory()
            if (r0 == 0) goto L2f
            java.io.File[] r0 = r5.listFiles()
            if (r0 == 0) goto L2f
            java.io.File[] r5 = r5.listFiles()
            int r0 = r5.length
            r1 = 0
        L12:
            if (r1 >= r0) goto L2f
            r2 = r5[r1]
            java.lang.String r3 = r2.getName()
            java.lang.String r4 = "MediaLibrary"
            boolean r3 = r3.startsWith(r4)
            if (r3 == 0) goto L29
            r2.toString()
            r2.delete()
            goto L2c
        L29:
            r2.toString()
        L2c:
            int r1 = r1 + 1
            goto L12
        L2f:
            return
    }

    @Override // I6.V
    public final boolean t() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // I6.V
    public final void u(p522zh.o<? super com.apple.android.medialibrary.results.SVMediaError> r9) {
            r8 = this;
            G6.g r0 = r8.f7271c
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.state()
            java.util.Objects.toString(r0)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.IDLE
            com.apple.android.medialibrary.library.a$b r1 = r8.f7223j
            r1.b(r0)
            r2 = 0
            r1.a(r2)
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r1 = r8.f7220g
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r1 = r1.get()
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$MediaError r1 = r1.reset()
            com.apple.android.medialibrary.results.SVMediaError r3 = new com.apple.android.medialibrary.results.SVMediaError
            int r4 = r1.errorCode()
            r3.<init>(r4)
            r1.deallocate()
            android.content.Context r1 = r8.f7219f
            L6.a r4 = L6.a.d(r1)
            B6.h r5 = new B6.h
            r5.<init>()
            r4.b(r5)
            android.content.SharedPreferences r4 = r4.f11624a
            android.content.SharedPreferences$Editor r4 = r4.edit()
            java.lang.String r5 = "cloud_revision"
            r6 = 0
            android.content.SharedPreferences$Editor r4 = r4.putLong(r5, r6)
            r4.apply()
            java.lang.String r4 = r8.f7224k
            if (r4 == 0) goto L85
            android.content.res.Resources r5 = r1.getResources()
            r6 = 2131034120(0x7f050008, float:1.7678749E38)
            boolean r5 = r5.getBoolean(r6)
            if (r5 == 0) goto L7d
            java.io.File r2 = r1.getExternalFilesDir(r2)
            java.lang.String r2 = r2.getAbsolutePath()
            java.io.File r4 = new java.io.File
            java.lang.StringBuilder r2 = G3.f.c(r2)
            java.lang.String r5 = java.io.File.separator
            java.lang.String r6 = "Fuse"
            java.lang.String r2 = J3.B.a(r2, r5, r6)
            r4.<init>(r2)
            boolean r2 = r4.exists()
            if (r2 == 0) goto L85
            v(r4)
            goto L85
        L7d:
            java.io.File r2 = new java.io.File
            r2.<init>(r4)
            v(r2)
        L85:
            java.lang.String r2 = "context"
            kotlin.jvm.internal.l.g(r1, r2)
            N5.Z r2 = N5.Z.f(r1)
            java.lang.String r4 = "getInstance(...)"
            kotlin.jvm.internal.l.f(r2, r4)
            java.lang.String r5 = "DeorphaningWorker"
            r2.c(r5)
            N5.Z r2 = N5.Z.f(r1)
            kotlin.jvm.internal.l.f(r2, r4)
            java.lang.String r5 = "RefreshMetadataWorker"
            r2.c(r5)
            N5.Z r2 = N5.Z.f(r1)
            kotlin.jvm.internal.l.f(r2, r4)
            java.lang.String r4 = "UpdateSubsPlaylistsWrk"
            r2.c(r4)
            com.apple.android.medialibrary.results.SVMediaError$a r2 = r3.code()
            com.apple.android.medialibrary.results.SVMediaError$a r4 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
            if (r2 != r4) goto Lbd
            G6.f r2 = G6.f.INSTANCE
            r2.e(r1)
        Lbd:
            Xh.c r1 = r8.f7221h
            boolean r2 = r1.q()
            if (r2 == 0) goto Lc8
            r1.c(r0)
        Lc8:
            r1.b()
            Xh.c r0 = r8.f7222i
            r0.b()
            Ah.b r8 = r8.f7272d
            if (r8 == 0) goto Ldb
            boolean r8 = r8.e()
            if (r8 == 0) goto Ldb
            return
        Ldb:
            r9.onSuccess(r3)
            return
    }
}
