package com.apple.android.medialibrary.operations.work;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/apple/android/medialibrary/operations/work/UpdateSubscriptionPlaylistsWorker;", "Landroidx/work/Worker;", "LDh/e;", "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "medialibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpdateSubscriptionPlaylistsWorker extends androidx.work.Worker implements Dh.e<com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Hh.i f37803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.CountDownLatch f37804b;

    public UpdateSubscriptionPlaylistsWorker(android.content.Context r2, androidx.work.WorkerParameters r3) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "workerParameters"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2, r3)
            java.util.concurrent.CountDownLatch r2 = new java.util.concurrent.CountDownLatch
            r3 = 1
            r2.<init>(r3)
            r1.f37804b = r2
            return
    }

    public static void g() {
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            r1 = 0
            if (r0 != 0) goto L9
            r0 = 0
            goto L46
        L9:
            java.util.concurrent.Semaphore r2 = new java.util.concurrent.Semaphore
            r2.<init>(r1)
            kotlin.jvm.internal.F r3 = new kotlin.jvm.internal.F
            r3.<init>()
            N6.i$a r4 = new N6.i$a
            r4.<init>()
            N6.i$b r5 = N6.i.b.APPLE_MUSIC_PLAYLISTS
            r4.b(r5)
            r5 = 1
            r4.f13197p = r5
            H6.b r5 = new H6.b
            r6 = 0
            r5.<init>(r3, r6, r2)
            G8.t r6 = new G8.t
            r7 = 1
            r6.<init>(r2, r7)
            N6.g r4 = r4.a()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r0 = r0.R(r4)
            Oh.f r4 = Wh.a.f25062c
            Mh.m r0 = r0.i(r4)
            r0.j(r5, r6)
            r2.acquire()
            T r0 = r3.f62969a
            com.apple.android.medialibrary.results.l r0 = (com.apple.android.medialibrary.results.l) r0
        L46:
            if (r0 != 0) goto L4a
            goto Le1
        L4a:
            int r2 = r0.getItemCount()
            if (r2 <= 0) goto Le1
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r4 = r0.getItemCount()
            if (r4 < 0) goto L9b
        L60:
            com.apple.android.music.model.CollectionItemView r5 = r0.getItemAtIndex(r1)
            com.apple.android.music.model.Playlist r5 = (com.apple.android.music.model.Playlist) r5
            if (r5 == 0) goto L96
            long r6 = r5.getPersistentId()
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L96
            boolean r6 = r5.isSubscribed()
            if (r6 != 0) goto L79
            goto L96
        L79:
            r5.getTitle()
            com.apple.android.medialibrary.library.MediaLibrary$e r6 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            M6.d$b r7 = M6.d.b.ID_TYPE_PID
            long r8 = r5.getPersistentId()
            M6.d r10 = new M6.d
            r10.<init>(r6, r7, r8)
            boolean r5 = r5.isDownloaded()
            if (r5 == 0) goto L93
            r3.add(r10)
            goto L96
        L93:
            r2.add(r10)
        L96:
            if (r1 == r4) goto L9b
            int r1 = r1 + 1
            goto L60
        L9b:
            com.apple.android.medialibrary.library.MediaLibrary$g r0 = com.apple.android.medialibrary.library.MediaLibrary.g.SubscribedPlaylistTTL
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            if (r1 == 0) goto Lbe
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            boolean r4 = r1.isReady()
            if (r4 != 0) goto Lac
            goto Lbe
        Lac:
            zh.m r0 = r1.w0(r2, r0)
            H6.c r1 = new H6.c
            r1.<init>()
            H6.d r2 = new H6.d
            r4 = 0
            r2.<init>(r4)
            r0.j(r1, r2)
        Lbe:
            com.apple.android.medialibrary.library.MediaLibrary$g r0 = com.apple.android.medialibrary.library.MediaLibrary.g.SubscribedPlaylistManual
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            if (r1 == 0) goto Le1
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            boolean r2 = r1.isReady()
            if (r2 != 0) goto Lcf
            goto Le1
        Lcf:
            zh.m r0 = r1.w0(r3, r0)
            H6.c r1 = new H6.c
            r1.<init>()
            H6.d r2 = new H6.d
            r3 = 0
            r2.<init>(r3)
            r0.j(r1, r2)
        Le1:
            return
    }

    @Override // Dh.e
    public final void accept(com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState r2) {
            r1 = this;
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = (com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState) r2
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.name()
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIALIZED
            if (r2 != r0) goto L19
            g()
            Hh.i r1 = r1.f37803a
            if (r1 == 0) goto L29
            Eh.b.a(r1)
            return
        L19:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR
            if (r2 != r0) goto L29
            Hh.i r2 = r1.f37803a
            if (r2 == 0) goto L24
            Eh.b.a(r2)
        L24:
            java.util.concurrent.CountDownLatch r1 = r1.f37804b
            r1.countDown()
        L29:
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
            if (r1 != r2) goto L25
            g()
            goto L35
        L25:
            Oh.f r1 = Wh.a.f25062c
            Xh.c r0 = r0.f37786p
            Kh.u r0 = r0.l(r1)
            Fh.a$j r1 = Fh.a.f4432e
            Hh.i r0 = r0.j(r3, r1)
            r3.f37803a = r0
        L35:
            androidx.work.c$a$c r3 = new androidx.work.c$a$c
            r3.<init>()
            return r3
    }
}
