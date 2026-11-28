package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Q implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f38973b;

    public /* synthetic */ Q(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f38972a = r2
            r0.f38973b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r4) {
            r3 = this;
            r0 = 2
            r1 = 0
            int r2 = r3.f38972a
            switch(r2) {
                case 0: goto L6d;
                case 1: goto L65;
                case 2: goto L5b;
                case 3: goto L38;
                case 4: goto L13;
                default: goto L7;
            }
        L7:
            java.lang.Object r3 = r3.f38973b
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r3 = (com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController) r3
            o7.J r3 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getCallbacks$p(r3)
            r3.setOnCustomImageClick()
            return
        L13:
            java.lang.Object r3 = r3.f38973b
            com.apple.android.music.player.fragment.PlayerSongViewFragment r3 = (com.apple.android.music.player.fragment.PlayerSongViewFragment) r3
            q8.la r0 = r3.f46690b0
            if (r0 == 0) goto L31
            q8.R0 r0 = r0.f72882c0
            android.widget.FrameLayout r0 = r0.f70970Y
            r2 = 2131363928(0x7f0a0858, float:1.8347679E38)
            android.view.View r0 = r0.findViewById(r2)
            com.apple.android.music.player.viewmodel.EmojiBar r0 = (com.apple.android.music.player.viewmodel.EmojiBar) r0
            if (r0 == 0) goto L30
            r4.setClickable(r1)
            r3.T1(r0)
        L30:
            return
        L31:
            java.lang.String r3 = "songViewBinding"
            kotlin.jvm.internal.l.m(r3)
            r3 = 0
            throw r3
        L38:
            java.lang.Object r3 = r3.f38973b
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r3
            J4.x r4 = p182ia.a.f59746f
            if (r4 == 0) goto L5a
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>(r0)
            java.lang.String r0 = "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_ITEM_PROVIDER"
            r1.putParcelable(r0, r3)
            java.lang.String r3 = "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"
            r0 = 6
            r1.putInt(r3, r0)
            J4.r4 r3 = new J4.r4
            java.lang.String r0 = "com.apple.android.music.playback.action.PLAY_PROVIDER"
            r3.<init>(r0, r1)
            r4.q0(r3, r1)
        L5a:
            return
        L5b:
            int r4 = com.apple.android.music.common.activity.BaseActivity.f41145R0
            java.lang.Object r3 = r3.f38973b
            com.apple.android.music.common.activity.BaseActivity r3 = (com.apple.android.music.common.activity.BaseActivity) r3
            r3.G0(r1)
            return
        L65:
            java.lang.Object r3 = r3.f38973b
            com.apple.android.music.commerce.fragments.PriceChangeFragment r3 = (com.apple.android.music.commerce.fragments.PriceChangeFragment) r3
            com.apple.android.music.commerce.fragments.AbstractC3382p.d1(r3, r0)
            return
        L6d:
            java.lang.Object r3 = r3.f38973b
            com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController r3 = (com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController) r3
            com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController.b(r3, r4)
            return
    }
}
