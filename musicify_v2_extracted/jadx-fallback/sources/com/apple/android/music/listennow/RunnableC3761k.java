package com.apple.android.music.listennow;

/* JADX INFO: renamed from: com.apple.android.music.listennow.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC3761k implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f45240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f45241c;

    public /* synthetic */ RunnableC3761k(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f45239a = r2
            r0.f45240b = r1
            r0.f45241c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            int r0 = r2.f45239a
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r2.f45240b
            com.google.android.exoplayer2.video.VideoRendererEventListener$EventDispatcher r0 = (com.google.android.exoplayer2.video.VideoRendererEventListener.EventDispatcher) r0
            java.lang.Object r2 = r2.f45241c
            android.view.Surface r2 = (android.view.Surface) r2
            com.google.android.exoplayer2.video.VideoRendererEventListener.EventDispatcher.c(r0, r2)
            return
        L11:
            java.lang.Object r0 = r2.f45241c
            q8.Me r0 = (p338q8.Me) r0
            com.apple.android.music.common.views.CustomTextView r1 = r0.f70585b0
            int r1 = r1.getLineCount()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r2 = r2.f45240b
            com.apple.android.music.listennow.ListenNowEpoxyController$m r2 = (com.apple.android.music.listennow.ListenNowEpoxyController.C3737m) r2
            r2.f45016b = r1
            java.lang.Integer r1 = r2.f45015a
            if (r1 == 0) goto L2c
            r2.a(r0)
        L2c:
            return
    }
}
