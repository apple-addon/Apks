package A6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Dh.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.medialibrary.library.a f336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.v f337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ M6.d f338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.util.List f339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f340e;

    public /* synthetic */ h(com.apple.android.medialibrary.library.a r1, com.apple.android.music.collection.mediaapi.viewmodel.v r2, M6.d r3, java.util.List r4, java.lang.String r5) {
            r0 = this;
            r0.<init>()
            r0.f336a = r1
            r0.f337b = r2
            r0.f338c = r3
            r0.f339d = r4
            r0.f340e = r5
            return
    }

    @Override // Dh.i
    public final java.lang.Object get() {
            r9 = this;
            com.apple.android.medialibrary.library.a r4 = r9.f336a
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin r0 = r4.f37770C
            com.apple.android.music.collection.mediaapi.viewmodel.v r7 = r9.f337b
            boolean r0 = r0.tryAcquire(r7)
            if (r0 != 0) goto L13
            java.lang.String r9 = "addItemsToPlaylist: another add-with-dialog is already in progress"
            Mh.h r9 = A6.m.a(r9)
            return r9
        L13:
            boolean r0 = r4.isReady()
            if (r0 == 0) goto L74
            int r0 = I6.C1310f.f7292k
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r1 = r4.f37778g
            java.lang.String r0 = "library"
            kotlin.jvm.internal.l.g(r1, r0)
            M6.d r2 = r9.f338c
            java.lang.String r0 = "playlist"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.List r3 = r9.f339d
            java.lang.String r0 = "operationManager"
            E6.a r8 = r4.f37775d
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "idGenerator"
            E5.b r5 = r4.f37776e
            kotlin.jvm.internal.l.g(r5, r0)
            I6.f r0 = new I6.f
            java.lang.Object r5 = r5.f3194a
            java.util.concurrent.atomic.AtomicInteger r5 = (java.util.concurrent.atomic.AtomicInteger) r5
            int r5 = r5.getAndIncrement()
            java.lang.String r6 = r9.f340e
            r0.<init>(r1, r2, r3, r4, r5, r6)
            java.util.concurrent.ExecutorService r9 = I6.V.f7270e
            Oh.o r1 = Wh.a.f25060a
            Oh.d r1 = new Oh.d
            r1.<init>(r9)
            Mh.o r9 = r0.l(r1)
            G6.i r1 = new G6.i
            r1.<init>(r0, r8)
            Mh.f r2 = new Mh.f
            r2.<init>(r9, r1)
            G6.h r9 = new G6.h
            r9.<init>(r0, r8)
            Mh.d r1 = new Mh.d
            r1.<init>(r2, r9)
            G6.j r9 = new G6.j
            r9.<init>(r0, r8)
            Mh.g r0 = new Mh.g
            r0.<init>(r1, r9)
            goto L8d
        L74:
            A6.b r9 = new A6.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "addItemToPlaylist error, state = "
            r0.<init>(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = r4.f37779h
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r9.<init>(r0)
            Mh.h r0 = p522zh.m.e(r9)
        L8d:
            A6.l r9 = new A6.l
            r9.<init>(r4, r7)
            Mh.c r1 = new Mh.c
            r1.<init>(r0, r9)
            return r1
    }
}
