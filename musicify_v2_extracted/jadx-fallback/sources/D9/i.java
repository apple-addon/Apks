package D9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends D9.q {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f2809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f2810h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.apple.android.music.model.BaseContentItem f2811i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Hh.f f2812j;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends E9.b {
    }

    public i(java.lang.String r2, long r3, com.apple.android.music.model.BaseContentItem r5) {
            r1 = this;
            java.lang.String r0 = "playlistId"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.f2809g = r2
            r1.f2810h = r3
            r1.f2811i = r5
            return
    }

    @Override // D9.e
    public final void e(Dh.e<com.apple.android.medialibrary.results.SVMediaError> r9) {
            r8 = this;
            com.apple.android.music.model.BaseContentItem r0 = r8.f2811i
            int r4 = r0.getPositionInPlaylist()
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            M6.d$b r1 = M6.d.b.ID_TYPE_PID
            M6.d r3 = new M6.d
            long r5 = r8.f2810h
            r3.<init>(r0, r1, r5)
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L8b
            r5 = r0
            com.apple.android.medialibrary.library.a r5 = (com.apple.android.medialibrary.library.a) r5
            boolean r0 = r5.isReady()
            if (r0 == 0) goto L71
            int r0 = I6.B.f7212i
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r2 = r5.f37778g
            java.lang.String r0 = "library"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "operationManager"
            E6.a r7 = r5.f37775d
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "idGenerator"
            E5.b r1 = r5.f37776e
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = r1
            I6.B r1 = new I6.B
            java.lang.Object r0 = r0.f3194a
            java.util.concurrent.atomic.AtomicInteger r0 = (java.util.concurrent.atomic.AtomicInteger) r0
            int r6 = r0.getAndIncrement()
            r1.<init>(r2, r3, r4, r5, r6)
            java.util.concurrent.ExecutorService r0 = I6.V.f7270e
            Oh.o r2 = Wh.a.f25060a
            Oh.d r2 = new Oh.d
            r2.<init>(r0)
            Mh.o r0 = r1.l(r2)
            G6.i r2 = new G6.i
            r2.<init>(r1, r7)
            Mh.f r3 = new Mh.f
            r3.<init>(r0, r2)
            G6.h r0 = new G6.h
            r0.<init>(r1, r7)
            Mh.d r2 = new Mh.d
            r2.<init>(r3, r0)
            G6.j r0 = new G6.j
            r0.<init>(r1, r7)
            Mh.g r1 = new Mh.g
            r1.<init>(r2, r0)
            goto L9c
        L71:
            A6.b r0 = new A6.b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "removeItemFromPlaylist error, state = "
            r1.<init>(r2)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = r5.f37779h
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            Mh.h r1 = p522zh.m.e(r0)
            goto L9c
        L8b:
            java.lang.Throwable r0 = new java.lang.Throwable
            java.lang.String r1 = "i"
            java.lang.String r2 = " : removeFromPlaylist: MediaLibrary is null"
            java.lang.String r1 = r1.concat(r2)
            r0.<init>(r1)
            Mh.h r1 = p522zh.m.e(r0)
        L9c:
            C2.e r0 = new C2.e
            r2 = 1
            r0.<init>(r8, r2)
            Hh.f r9 = r1.j(r9, r0)
            r8.f2812j = r9
            return
    }

    @Override // D9.e
    public final java.lang.Object f() {
            r4 = this;
            com.apple.android.music.model.BaseContentItem r0 = r4.f2811i
            r1 = 0
            r0.setLoading(r1)
            Hh.f r1 = r4.f2812j
            if (r1 == 0) goto L17
            boolean r1 = r1.e()
            if (r1 != 0) goto L17
            Hh.f r1 = r4.f2812j
            if (r1 == 0) goto L17
            Eh.b.a(r1)
        L17:
            E9.c r1 = new E9.c
            long r2 = r0.getPersistentId()
            java.lang.String r4 = r4.f2809g
            r1.<init>(r4, r2)
            return r1
    }

    @Override // D9.e
    public final java.lang.Object g() {
            r4 = this;
            com.apple.android.music.model.BaseContentItem r4 = r4.f2811i
            r0 = 1
            r4.setLoading(r0)
            D9.i$a r0 = new D9.i$a
            java.lang.String r1 = r4.getId()
            long r2 = r4.getPersistentId()
            int r4 = r4.getContentType()
            r0.<init>(r4, r2, r1)
            return r0
    }

    @Override // D9.e
    public final java.lang.Object h() {
            r7 = this;
            com.apple.android.music.medialibrary.events.RemoveFromPlaylistSuccessMLEvent r0 = new com.apple.android.music.medialibrary.events.RemoveFromPlaylistSuccessMLEvent
            com.apple.android.music.model.BaseContentItem r6 = r7.f2811i
            java.lang.String r4 = r6.getId()
            long r2 = r6.getPersistentId()
            int r1 = r6.getContentType()
            int r5 = r7.f2834f
            r0.<init>(r1, r2, r4, r5)
            r6.getCollectionId()
            Hh.f r1 = r7.f2812j
            if (r1 == 0) goto L29
            boolean r1 = r1.e()
            if (r1 != 0) goto L29
            Hh.f r7 = r7.f2812j
            if (r7 == 0) goto L29
            Eh.b.a(r7)
        L29:
            return r0
    }

    @Override // D9.e
    public final int i() {
            r0 = this;
            r0 = 84
            return r0
    }

    @Override // D9.e
    public final int j() {
            r0 = this;
            r0 = 85
            return r0
    }

    @Override // D9.e
    public final int k() {
            r0 = this;
            r0 = 73
            return r0
    }

    @Override // D9.q
    public final android.view.View.OnClickListener l() {
            r2 = this;
            D9.h r0 = new D9.h
            r1 = 0
            r0.<init>(r2, r1)
            return r0
    }

    @Override // D9.q
    public final int n() {
            r0 = this;
            com.apple.android.music.model.BaseContentItem r0 = r0.f2811i
            r0.getContentType()
            r0 = 2132019810(0x7f140a62, float:1.9677965E38)
            return r0
    }
}
