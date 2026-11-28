package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9454c;

    public /* synthetic */ H(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f9452a = r2
            r0.f9453b = r1
            r0.f9454c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r9) {
            r8 = this;
            java.lang.Object r0 = r8.f9454c
            java.lang.Object r1 = r8.f9453b
            int r8 = r8.f9452a
            switch(r8) {
                case 0: goto L77;
                case 1: goto L65;
                case 2: goto L54;
                case 3: goto L3f;
                case 4: goto L34;
                case 5: goto L15;
                default: goto L9;
            }
        L9:
            java.lang.Long r9 = (java.lang.Long) r9
            oi.p r1 = (p308oi.p) r1
            java.lang.Long r0 = (java.lang.Long) r0
            r1.invoke(r9, r0)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L15:
            z0.S r9 = (p506z0.S) r9
            int r8 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            java.lang.String r8 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r9, r8)
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            java.lang.Object r8 = r1.getValue()
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            r8.booleanValue()
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            r0.setValue(r8)
            com.apple.android.music.library3.LibraryComposeContentFragment$h r8 = new com.apple.android.music.library3.LibraryComposeContentFragment$h
            r8.<init>()
            return r8
        L34:
            o5.a r9 = (p295o5.a) r9
            com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl r1 = (com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl) r1
            java.util.List r0 = (java.util.List) r0
            kotlin.Unit r8 = com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl.j(r1, r0, r9)
            return r8
        L3f:
            z1.Q r9 = (p507z1.Q) r9
            b0.T1 r1 = (p024b0.T1) r1
            if (r1 == 0) goto L4a
            z0.C0 r8 = r1.f34376a
            r8.setValue(r9)
        L4a:
            oi.l r0 = (p308oi.l) r0
            if (r0 == 0) goto L51
            r0.invoke(r9)
        L51:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L54:
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r9 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r9
            java.lang.String r8 = "listener"
            kotlin.jvm.internal.l.g(r9, r8)
            Y9.f r1 = (Y9.f) r1
            java.util.List r0 = (java.util.List) r0
            r9.onPlaybackQueueChanged(r1, r0)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L65:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r8 = r9.booleanValue()
            kotlin.jvm.internal.B r1 = (kotlin.jvm.internal.B) r1
            r1.f62965a = r8
            oi.l r0 = (p308oi.l) r0
            r0.invoke(r9)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L77:
            X0.c r9 = (X0.c) r9
            r9.Z1()
            V0.X r1 = (V0.X) r1
            r5 = 0
            r6 = 0
            r2 = r0
            V0.i0 r2 = (V0.i0) r2
            r3 = 0
            r4 = 0
            r7 = 60
            r0 = r9
            X0.e.A(r0, r1, r2, r3, r4, r5, r6, r7)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
