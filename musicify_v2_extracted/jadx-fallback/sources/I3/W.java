package I3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W implements M0.e, com.airbnb.epoxy.b0, Dh.e, C3.InterfaceC0997o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7005b;

    public /* synthetic */ W(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f7004a = r2
            r0.f7005b = r1
            r0.<init>()
            return
    }

    public float a(float r1) {
            r0 = this;
            java.lang.Object r0 = r0.f7005b
            U1.G r0 = (U1.G) r0
            O1.c r0 = r0.f21770k
            float r0 = r0.getDensity()
            float r0 = r0 * r1
            return r0
    }

    @Override // Dh.e
    public void accept(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f7004a
            switch(r0) {
                case 4: goto L20;
                case 5: goto Lf;
                default: goto L5;
            }
        L5:
            w4.c r3 = (p450w4.c) r3
            java.lang.Object r2 = r2.f7005b
            Uf.E$a r2 = (Uf.E.a) r2
            r2.c(r3)
            return
        Lf:
            com.apple.android.medialibrary.results.l r3 = (com.apple.android.medialibrary.results.l) r3
            java.lang.Object r2 = r2.f7005b
            com.apple.android.music.settings.fragment.e r2 = (com.apple.android.music.settings.fragment.e) r2
            Ka.c r0 = r2.f49185g
            r1 = 27
            r0.t(r3, r1)
            r2.u1()
            return
        L20:
            java.lang.Object r2 = r2.f7005b
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider r2 = (com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider) r2
            com.apple.android.medialibrary.results.l r3 = (com.apple.android.medialibrary.results.l) r3
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.f(r2, r3)
            return
    }

    @Override // M0.e
    public void dispose() {
            r2 = this;
            java.lang.Object r2 = r2.f7005b
            U5.i r2 = (U5.C2435i) r2
            java.lang.Object r0 = M0.n.f11908c
            monitor-enter(r0)
            java.lang.Object r1 = M0.n.f11914i     // Catch: java.lang.Throwable -> L1a
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L1a
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> L1a
            java.util.ArrayList r2 = p042bi.v.q0(r1, r2)     // Catch: java.lang.Throwable -> L1a
            M0.n.f11914i = r2     // Catch: java.lang.Throwable -> L1a
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r0)
            M0.n.a()
            return
        L1a:
            r2 = move-exception
            monitor-exit(r0)
            throw r2
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, int r3) {
            r0 = this;
            com.apple.android.music.k1 r1 = (com.apple.android.music.C3614k1) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f7005b
            com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r0 = (com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController) r0
            com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController.m(r0, r1, r2, r3)
            return
    }
}
