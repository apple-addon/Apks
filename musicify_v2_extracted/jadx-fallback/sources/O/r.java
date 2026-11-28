package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14220c;

    public /* synthetic */ r(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f14218a = r2
            r0.f14219b = r1
            r0.f14220c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f14218a
            switch(r0) {
                case 0: goto L6a;
                case 1: goto L55;
                case 2: goto L46;
                case 3: goto L29;
                default: goto L5;
            }
        L5:
            w1.L r3 = (p447w1.L) r3
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Object r1 = r2.f14219b
            java.lang.String r1 = (java.lang.String) r1
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            java.lang.Object r2 = r2.f14220c
            java.lang.String r2 = (java.lang.String) r2
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            p447w1.H.h(r2, r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L29:
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Object r0 = r2.f14220c
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            r0.setValue(r3)
            java.lang.Object r2 = r2.f14219b
            com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment r2 = (com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment) r2
            com.apple.android.music.social.viewmodel.SocialProfileSetupViewModel r2 = r2.h1()
            r3 = 1
            r2.setHasProfileChanged(r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L46:
            java.lang.Object r0 = r2.f14220c
            com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r0 = (com.apple.android.music.data.emoji.db.entities.EmojiSubGroup) r0
            o5.a r3 = (p295o5.a) r3
            java.lang.Object r2 = r2.f14219b
            com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl r2 = (com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl) r2
            kotlin.Unit r2 = com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl.h(r2, r0, r3)
            return r2
        L55:
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r3 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r3
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Object r0 = r2.f14219b
            Y9.f r0 = (Y9.f) r0
            java.lang.Object r2 = r2.f14220c
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded r2 = (com.apple.android.music.playback.queue.PlaybackQueueItemsAdded) r2
            r3.onPlaybackQueueItemsAdded(r0, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L6a:
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            java.lang.Object r3 = r2.f14219b
            O.s r3 = (O.C1773s) r3
            B0.c<O.w$a> r3 = r3.f14231a
            java.lang.Object r2 = r2.f14220c
            O.w$a r2 = (O.C1781w.a) r2
            r3.s(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
