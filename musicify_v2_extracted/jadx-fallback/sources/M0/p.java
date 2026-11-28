package M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f11918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f11919c;

    public /* synthetic */ p(int r2, java.util.Collection r3) {
            r1 = this;
            r0 = 0
            r1.f11917a = r0
            r1.<init>()
            r1.f11918b = r2
            r1.f11919c = r3
            return
    }

    public /* synthetic */ p(Y9.f r2, int r3) {
            r1 = this;
            r0 = 1
            r1.f11917a = r0
            r1.<init>()
            r1.f11919c = r2
            r1.f11918b = r3
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f11917a
            switch(r0) {
                case 0: goto L18;
                default: goto L5;
            }
        L5:
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r2 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r2
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r0 = r1.f11919c
            Y9.f r0 = (Y9.f) r0
            int r1 = r1.f11918b
            r2.onPlaybackRepeatModeChanged(r0, r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L18:
            java.util.List r2 = (java.util.List) r2
            int r0 = r1.f11918b
            java.lang.Object r1 = r1.f11919c
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r2.addAll(r0, r1)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
    }
}
