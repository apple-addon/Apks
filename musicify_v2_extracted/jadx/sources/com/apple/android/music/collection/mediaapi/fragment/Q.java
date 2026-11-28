package com.apple.android.music.collection.mediaapi.fragment;

import J4.C1483x;
import J4.r4;
import android.os.Bundle;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController;
import com.apple.android.music.commerce.fragments.AbstractC3382p;
import com.apple.android.music.commerce.fragments.PriceChangeFragment;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import com.apple.android.music.player.viewmodel.EmojiBar;
import p338q8.AbstractC5995la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Q implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f38973b;

    public /* synthetic */ Q(Object obj, int i10) {
        this.f38972a = i10;
        this.f38973b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f38972a) {
            case 0:
                ManageCollabEpoxyController.buildModels$lambda$9$lambda$8$lambda$7((ManageCollabEpoxyController) this.f38973b, view);
                return;
            case 1:
                AbstractC3382p.d1((PriceChangeFragment) this.f38973b, 2);
                return;
            case 2:
                int i10 = BaseActivity.f41145R0;
                ((BaseActivity) this.f38973b).G0(false);
                return;
            case 3:
                PlaybackQueueItemProvider playbackQueueItemProvider = (PlaybackQueueItemProvider) this.f38973b;
                C1483x c1483x = p182ia.a.f59746f;
                if (c1483x != null) {
                    Bundle bundle = new Bundle(2);
                    bundle.putParcelable(MediaSessionConstants.ACTION_ARGUMENT_PROVIDER, playbackQueueItemProvider);
                    bundle.putInt(MediaSessionConstants.ACTION_ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE, 6);
                    c1483x.q0(new r4(MediaSessionConstants.ACTION_PLAY_PROVIDER, bundle), bundle);
                    return;
                }
                return;
            case 4:
                PlayerSongViewFragment playerSongViewFragment = (PlayerSongViewFragment) this.f38973b;
                AbstractC5995la abstractC5995la = playerSongViewFragment.f46690b0;
                if (abstractC5995la == null) {
                    kotlin.jvm.internal.l.m("songViewBinding");
                    throw null;
                }
                EmojiBar emojiBar = (EmojiBar) abstractC5995la.f72882c0.f70970Y.findViewById(R.id.now_playing_emoji_bar_id);
                if (emojiBar != null) {
                    view.setClickable(false);
                    playerSongViewFragment.T1(emojiBar);
                    return;
                }
                return;
            default:
                ((NewPlaylistPageController) this.f38973b).callbacks.setOnCustomImageClick();
                return;
        }
    }
}
