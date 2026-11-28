package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class I0 implements android.view.View.OnClickListener {
    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r5) {
            r4 = this;
            com.apple.android.music.player.L0 r4 = com.apple.android.music.player.L0.f45981a
            r4.getClass()
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            if (r4 == 0) goto L89
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
            boolean r5 = r4.isReady()
            if (r5 != 0) goto L2d
            A6.b r5 = new A6.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "clearHistoryPlaylist error, state = "
            r0.<init>(r1)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r4 = r4.f37779h
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r5.<init>(r4)
            Mh.h r4 = p522zh.m.e(r5)
            goto L78
        L2d:
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r5 = r4.f37778g
            I6.n r0 = new I6.n
            E5.b r1 = r4.f37776e
            java.lang.Object r1 = r1.f3194a
            java.util.concurrent.atomic.AtomicInteger r1 = (java.util.concurrent.atomic.AtomicInteger) r1
            int r1 = r1.getAndIncrement()
            java.lang.String r2 = "n"
            r0.<init>(r1, r2, r4)
            r0.f7329f = r5
            java.util.concurrent.ExecutorService r5 = I6.V.f7270e
            Oh.o r1 = Wh.a.f25060a
            Oh.d r1 = new Oh.d
            r1.<init>(r5)
            Mh.o r5 = r0.l(r1)
            G6.i r1 = new G6.i
            E6.a r2 = r4.f37775d
            r1.<init>(r0, r2)
            Mh.f r3 = new Mh.f
            r3.<init>(r5, r1)
            G6.h r5 = new G6.h
            r5.<init>(r0, r2)
            Mh.d r1 = new Mh.d
            r1.<init>(r3, r5)
            G6.j r5 = new G6.j
            r5.<init>(r0, r2)
            Mh.g r0 = new Mh.g
            r0.<init>(r1, r5)
            A6.j r5 = new A6.j
            r5.<init>(r4)
            Mh.i r4 = r0.f(r5)
        L78:
            zh.l r5 = p502yh.a.a()
            Mh.m r4 = r4.i(r5)
            com.apple.android.music.player.M0 r5 = new com.apple.android.music.player.M0
            r0 = 0
            r5.<init>(r0)
            r4.b(r5)
        L89:
            return
    }
}
