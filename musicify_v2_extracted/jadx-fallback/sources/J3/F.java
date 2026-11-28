package J3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F implements C3.C1004w.a, p468x2.InterfaceC6773q, Dh.e, com.google.android.exoplayer2.extractor.ExtractorsFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7867a;

    public /* synthetic */ F(int r1) {
            r0 = this;
            r0.f7867a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ F(J3.InterfaceC1328b.a r1, int r2, long r3, long r5) {
            r0 = this;
            r1 = 0
            r0.f7867a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ F(com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment r1) {
            r0 = this;
            r1 = 5
            r0.f7867a = r1
            r0.<init>()
            return
    }

    public static int a(int r0, int r1, int r2, int r3) {
            int r0 = r0 * r1
            int r0 = r0 / r2
            int r0 = r0 + r3
            return r0
    }

    public static long b() {
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            long r0 = r0.dsid()
            return r0
    }

    public static java.lang.String c(int r1, int r2, java.lang.String r3) {
            int r0 = r3.length()
            int r0 = r0 - r1
            java.lang.String r1 = r3.substring(r2, r0)
            return r1
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.a(r1)
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public com.google.android.exoplayer2.extractor.Extractor[] mo2createExtractors() {
            r0 = this;
            com.google.android.exoplayer2.extractor.Extractor[] r0 = com.google.android.exoplayer2.extractor.mp3.Mp3Extractor.a()
            return r0
    }

    @Override // p468x2.InterfaceC6773q
    public p468x2.V f(android.view.View r6, p468x2.V r7) {
            r5 = this;
            r0 = 0
            r1 = 519(0x207, float:7.27E-43)
            java.lang.String r2 = "v"
            int r5 = r5.f7867a
            switch(r5) {
                case 3: goto L56;
                default: goto La;
            }
        La:
            int r5 = com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment.f48920u0
            kotlin.jvm.internal.l.g(r6, r2)
            android.content.res.Resources r5 = r6.getResources()
            r2 = 2131034119(0x7f050007, float:1.7678747E38)
            boolean r5 = r5.getBoolean(r2)
            if (r5 == 0) goto L52
            x2.V$k r5 = r7.f82818a
            n2.b r5 = r5.h(r1)
            java.lang.String r2 = "getInsetsIgnoringVisibility(...)"
            kotlin.jvm.internal.l.f(r5, r2)
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 34
            if (r2 < r3) goto L33
            x2.V$c r2 = new x2.V$c
            r2.<init>()
            goto L38
        L33:
            x2.V$b r2 = new x2.V$b
            r2.<init>()
        L38:
            int r3 = r5.f65672c
            int r4 = r5.f65670a
            int r5 = r5.f65671b
            n2.b r5 = p272n2.b.a(r4, r5, r3, r0)
            r2.h(r1, r5)
            x2.V r5 = r2.b()
            java.lang.String r0 = "build(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            p468x2.E.g(r6, r5)
            goto L55
        L52:
            p468x2.E.g(r6, r7)
        L55:
            return r7
        L56:
            java.util.HashMap<java.lang.String, java.lang.String> r5 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            kotlin.jvm.internal.l.g(r6, r2)
            x2.V$k r5 = r7.f82818a
            n2.b r5 = r5.g(r1)
            java.lang.String r1 = "getInsets(...)"
            kotlin.jvm.internal.l.f(r5, r1)
            int r1 = r5.f65670a
            int r5 = r5.f65672c
            r6.setPadding(r1, r0, r5, r0)
            return r7
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}
