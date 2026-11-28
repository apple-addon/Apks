package com.apple.android.music.common.activity;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3445k implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f41325b;

    public /* synthetic */ ViewOnClickListenerC3445k(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f41324a = r2
            r0.f41325b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r3) {
            r2 = this;
            r0 = 1
            int r1 = r2.f41324a
            switch(r1) {
                case 0: goto L6b;
                case 1: goto L3b;
                case 2: goto L2a;
                default: goto L6;
            }
        L6:
            java.lang.Object r2 = r2.f41325b
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r2
            J4.x r3 = p182ia.a.f59746f
            if (r3 == 0) goto L29
            android.os.Bundle r0 = new android.os.Bundle
            r1 = 2
            r0.<init>(r1)
            java.lang.String r1 = "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_ITEM_PROVIDER"
            r0.putParcelable(r1, r2)
            java.lang.String r2 = "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"
            r1 = 5
            r0.putInt(r2, r1)
            J4.r4 r2 = new J4.r4
            java.lang.String r1 = "com.apple.android.music.playback.action.PLAY_PROVIDER"
            r2.<init>(r1, r0)
            r3.q0(r2, r0)
        L29:
            return
        L2a:
            int r0 = com.apple.android.music.library.fragments.LibraryDetailsPageFragment.f43795w0
            java.lang.Object r2 = r2.f41325b
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r2 = (com.apple.android.music.library.fragments.LibraryDetailsPageFragment) r2
            r2.getClass()
            android.content.Context r3 = r3.getContext()
            r2.K1(r3)
            return
        L3b:
            java.lang.Object r2 = r2.f41325b
            com.apple.android.music.common.views.VocalAttenuationControl r2 = (com.apple.android.music.common.views.VocalAttenuationControl) r2
            q8.eg r3 = r2.f42506e
            android.widget.ImageView r3 = r3.f72272Z
            int r3 = r3.getVisibility()
            q8.eg r1 = r2.f42506e
            if (r3 != 0) goto L57
            android.widget.ImageView r3 = r1.f72272Z
            boolean r3 = r3.isActivated()
            if (r3 == 0) goto L57
            r2.r(r0)
            goto L6a
        L57:
            com.apple.android.music.common.views.MaskingView r3 = r1.f72273a0
            int r3 = r3.getVisibility()
            if (r3 != 0) goto L6a
            com.apple.android.music.common.views.MaskingView r3 = r1.f72273a0
            boolean r3 = r3.isActivated()
            if (r3 == 0) goto L6a
            r2.q(r0)
        L6a:
            return
        L6b:
            int r3 = com.apple.android.music.common.activity.BaseActivity.f41145R0
            java.lang.Object r2 = r2.f41325b
            com.apple.android.music.common.activity.BaseActivity r2 = (com.apple.android.music.common.activity.BaseActivity) r2
            r2.G0(r0)
            return
    }
}
