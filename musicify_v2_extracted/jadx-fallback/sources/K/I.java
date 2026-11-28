package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9458c;

    public /* synthetic */ I(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f9456a = r2
            r0.f9457b = r1
            r0.f9458c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r9) {
            r8 = this;
            r0 = 0
            java.lang.Object r1 = r8.f9458c
            java.lang.Object r2 = r8.f9457b
            int r8 = r8.f9456a
            switch(r8) {
                case 0: goto L67;
                case 1: goto L4a;
                case 2: goto L39;
                case 3: goto L21;
                case 4: goto L16;
                default: goto La;
            }
        La:
            java.lang.Long r9 = (java.lang.Long) r9
            oi.p r2 = (p308oi.p) r2
            java.lang.Long r1 = (java.lang.Long) r1
            r2.invoke(r1, r9)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L16:
            java.lang.Float r1 = (java.lang.Float) r1
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            com.apple.android.music.common.views.VocalAttenuationControl r2 = (com.apple.android.music.common.views.VocalAttenuationControl) r2
            kotlin.Unit r8 = com.apple.android.music.common.views.VocalAttenuationControl.d(r2, r1, r9)
            return r8
        L21:
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r8 = r9.intValue()
            java.util.HashMap<java.lang.String, java.lang.String> r9 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            com.apple.android.music.collection.mediaapi.fragment.y1 r9 = new com.apple.android.music.collection.mediaapi.fragment.y1
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r1
            r9.<init>(r1, r8, r0)
            r8 = 3
            Nj.G r2 = (Nj.G) r2
            Nj.C1699g.c(r2, r0, r0, r9, r8)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L39:
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r9 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r9
            java.lang.String r8 = "listener"
            kotlin.jvm.internal.l.g(r9, r8)
            Y9.f r2 = (Y9.f) r2
            com.apple.android.music.playback.model.PlayerQueueItem r1 = (com.apple.android.music.playback.model.PlayerQueueItem) r1
            r9.onCurrentItemChanged(r2, r0, r1)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L4a:
            x1.e r9 = (p467x1.e) r9
            W.c$a r2 = (W.C2633c.a) r2
            x1.f$a r8 = r2.f24477L
            if (r8 == 0) goto L55
            r8.b()
        L55:
            r2.f24477L = r0
            W.c r1 = (W.C2633c) r1
            Nj.s r8 = r1.f24476b
            if (r8 == 0) goto L62
            kotlin.Unit r9 = kotlin.Unit.f62964a
            r8.m0(r9)
        L62:
            r1.f24476b = r0
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L67:
            r0 = r9
            X0.c r0 = (X0.c) r0
            r0.Z1()
            V0.U$a r2 = (V0.U.a) r2
            V0.k r8 = r2.f23205a
            r5 = 0
            r6 = 0
            r2 = r1
            V0.i0 r2 = (V0.i0) r2
            r3 = 0
            r4 = 0
            r7 = 60
            r1 = r8
            X0.e.A(r0, r1, r2, r3, r4, r5, r6, r7)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
