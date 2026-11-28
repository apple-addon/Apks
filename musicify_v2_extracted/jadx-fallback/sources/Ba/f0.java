package Ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1117b;

    public /* synthetic */ f0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f1116a = r2
            r0.f1117b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            r0 = 0
            int r1 = r4.f1116a
            switch(r1) {
                case 0: goto Lff;
                case 1: goto Ld0;
                case 2: goto Lae;
                case 3: goto L81;
                case 4: goto L44;
                case 5: goto L39;
                case 6: goto L2a;
                case 7: goto L19;
                default: goto L6;
            }
        L6:
            z0.p0 r5 = (p506z0.C6993p0) r5
            java.lang.Object r4 = r4.f1117b
            z0.o0 r4 = (p506z0.C6991o0) r4
            z0.l1 r4 = r4.f86086a
            z0.a r5 = r5.f86115e
            int r4 = r4.d(r5)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            return r4
        L19:
            X0.e r5 = (X0.e) r5
            java.lang.String r0 = "$this$record"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.Object r4 = r4.f1117b
            X0.c r4 = (X0.c) r4
            r4.Z1()
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L2a:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            r5.booleanValue()
            java.lang.Object r4 = r4.f1117b
            z0.t0 r4 = (p506z0.InterfaceC7000t0) r4
            r4.setValue(r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L39:
            java.lang.Object r4 = r4.f1117b
            com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider r4 = (com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider) r4
            com.apple.android.music.common.v0 r5 = (com.apple.android.music.common.v0) r5
            kotlin.Unit r4 = com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider.a(r4, r5)
            return r4
        L44:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
            java.lang.Object r4 = r4.f1117b
            com.apple.android.music.common.SwipingAddDownloadStateButton r4 = (com.apple.android.music.common.SwipingAddDownloadStateButton) r4
            if (r5 == 0) goto L70
            int r1 = com.apple.android.music.common.SwipingAddDownloadStateButton.f40662L
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r5.getData()
            if (r5 == 0) goto L70
            java.lang.Object r5 = p042bi.n.S(r5)
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
            if (r5 == 0) goto L70
            androidx.lifecycle.MediatorLiveData<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.MediaEntity>> r1 = r4.f40672j
            if (r1 == 0) goto L6d
            com.apple.android.music.common.T0 r2 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r3 = com.apple.android.music.common.U0.SUCCESS
            r2.<init>(r3, r5, r0)
            r1.postValue(r2)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            goto L6e
        L6d:
            r5 = r0
        L6e:
            if (r5 != 0) goto L7e
        L70:
            androidx.lifecycle.MediatorLiveData<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.MediaEntity>> r4 = r4.f40672j
            if (r4 == 0) goto L7e
            com.apple.android.music.common.T0 r5 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL
            r5.<init>(r1, r0, r0)
            r4.postValue(r5)
        L7e:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L81:
            java.lang.String r5 = (java.lang.String) r5
            int r1 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            java.lang.String r1 = "key"
            kotlin.jvm.internal.l.g(r5, r1)
            java.lang.Object r4 = r4.f1117b
            com.apple.android.music.collection2.fragment.AlbumPageFragment r4 = (com.apple.android.music.collection2.fragment.AlbumPageFragment) r4
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r1 = r4.y1()
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = r1.getViewRelationship(r5)
            if (r1 != 0) goto L9b
            kotlin.Unit r4 = kotlin.Unit.f62964a
            goto Lad
        L9b:
            android.view.View r2 = r4.getView()
            if (r2 != 0) goto La4
            kotlin.Unit r4 = kotlin.Unit.f62964a
            goto Lad
        La4:
            com.apple.android.music.common.t0 r4 = r4.getViewController()
            r4.B0(r1, r2, r5, r0)
            kotlin.Unit r4 = kotlin.Unit.f62964a
        Lad:
            return r4
        Lae:
            java.lang.Object r4 = r4.f1117b
            oi.l r4 = (p308oi.l) r4
            M0.l r5 = (M0.l) r5
            java.lang.Object r4 = r4.invoke(r5)
            M0.g r4 = (M0.g) r4
            java.lang.Object r5 = M0.n.f11908c
            monitor-enter(r5)
            M0.l r0 = M0.n.f11909d     // Catch: java.lang.Throwable -> Lcd
            long r1 = r4.g()     // Catch: java.lang.Throwable -> Lcd
            M0.l r0 = r0.q(r1)     // Catch: java.lang.Throwable -> Lcd
            M0.n.f11909d = r0     // Catch: java.lang.Throwable -> Lcd
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lcd
            monitor-exit(r5)
            return r4
        Lcd:
            r4 = move-exception
            monitor-exit(r5)
            throw r4
        Ld0:
            V0.M r5 = (V0.M) r5
            java.lang.String r0 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.Object r4 = r4.f1117b
            Ck.c0 r4 = (Ck.c0) r4
            long r0 = r4.e()
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            r5.F(r0)
            long r0 = r4.e()
            r4 = 32
            long r0 = r0 >> r4
            int r4 = (int) r0
            float r4 = java.lang.Float.intBitsToFloat(r4)
            r5.L1(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        Lff:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r5 = r5 ^ 1
            java.lang.Object r4 = r4.f1117b
            com.apple.android.music.viewmodel.FloatingElementsViewModel r4 = (com.apple.android.music.viewmodel.FloatingElementsViewModel) r4
            r4.setTopGradientVisible(r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
