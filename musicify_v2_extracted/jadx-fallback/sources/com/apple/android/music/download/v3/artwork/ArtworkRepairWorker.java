package com.apple.android.music.download.v3.artwork;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00020\u00050\u0004B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/apple/android/music/download/v3/artwork/ArtworkRepairWorker;", "Landroidx/work/Worker;", "LDh/e;", "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;", "Lzh/k;", "LO7/d;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ArtworkRepairWorker extends androidx.work.Worker implements Dh.e<com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState>, p522zh.k<O7.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Hh.i f43057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Ah.b f43058b;

    public ArtworkRepairWorker(android.content.Context r2, androidx.work.WorkerParameters r3) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "workerParams"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2, r3)
            return
    }

    @Override // p522zh.k
    public final void a(Ah.b r2) {
            r1 = this;
            java.lang.String r0 = "disposable"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.f43058b = r2
            return
    }

    @Override // Dh.e
    public final void accept(com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState r2) {
            r1 = this;
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = (com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState) r2
            java.lang.String r0 = "mediaLibraryState"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIALIZED
            if (r2 != r0) goto L2a
            O7.g r2 = O7.g.c()
            r2.g()
            O7.g r2 = O7.g.c()
            Xh.b r2 = r2.f14795e
            r2.d(r1)
            O7.g r2 = O7.g.c()
            r2.e()
            Hh.i r1 = r1.f43057a
            if (r1 == 0) goto L35
            Eh.b.a(r1)
            return
        L2a:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR
            if (r2 != r0) goto L35
            Hh.i r1 = r1.f43057a
            if (r1 == 0) goto L35
            Eh.b.a(r1)
        L35:
            return
    }

    @Override // p522zh.k
    public final void b() {
            r1 = this;
            Hh.i r0 = r1.f43057a
            if (r0 == 0) goto L7
            Eh.b.a(r0)
        L7:
            Ah.b r1 = r1.f43058b
            if (r1 == 0) goto Le
            r1.dispose()
        Le:
            return
    }

    @Override // p522zh.k
    public final void c(O7.d r4) {
            r3 = this;
            O7.d r4 = (O7.d) r4
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r4.f14783a
            r1 = 2
            r2 = 0
            if (r0 == r1) goto L1b
            r4 = 4
            if (r0 == r4) goto L11
            return
        L11:
            Ah.b r4 = r3.f43058b
            if (r4 == 0) goto L18
            r4.dispose()
        L18:
            r3.f43058b = r2
            return
        L1b:
            int r0 = r4.f14784b
            if (r0 <= 0) goto L29
            O7.g r3 = O7.g.c()
            java.util.List<v6.a$a> r4 = r4.f14785c
            r3.d(r4)
            return
        L29:
            Ah.b r4 = r3.f43058b
            if (r4 == 0) goto L30
            r4.dispose()
        L30:
            r3.f43058b = r2
            return
    }

    @Override // androidx.work.Worker
    public final androidx.work.c.a doWork() {
            r3 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto Lc
            androidx.work.c$a$a r3 = new androidx.work.c$a$a
            r3.<init>()
            return r3
        Lc:
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = r0.f37779h
            java.util.Objects.toString(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR
            if (r1 != r2) goto L1d
            androidx.work.c$a$a r3 = new androidx.work.c$a$a
            r3.<init>()
            return r3
        L1d:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIALIZED
            if (r1 != r2) goto L39
            O7.g r0 = O7.g.c()
            r0.g()
            O7.g r0 = O7.g.c()
            Xh.b r0 = r0.f14795e
            r0.d(r3)
            O7.g r3 = O7.g.c()
            r3.e()
            goto L49
        L39:
            Oh.f r1 = Wh.a.f25062c
            Xh.c r0 = r0.f37786p
            Kh.u r0 = r0.l(r1)
            Fh.a$j r1 = Fh.a.f4432e
            Hh.i r0 = r0.j(r3, r1)
            r3.f43057a = r0
        L49:
            androidx.work.c$a$c r3 = new androidx.work.c$a$c
            r3.<init>()
            return r3
    }

    @Override // p522zh.k
    public final void onError(java.lang.Throwable r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            Ah.b r2 = r1.f43058b
            if (r2 == 0) goto Lc
            r2.dispose()
        Lc:
            r2 = 0
            r1.f43058b = r2
            return
    }
}
