package com.apple.android.music.collection.mediaapi.fragment;

import android.os.Bundle;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController;
import com.apple.android.music.commerce.fragments.AbstractC11394p;
import com.apple.android.music.commerce.fragments.PriceChangeFragment;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import com.apple.android.music.player.viewmodel.EmojiBar;
import kotlin.jvm.internal.C19981l;
import p196J4.C2775r4;
import p196J4.C2806x;
import p692ia.C19132a;
import p829q8.AbstractC22519la;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC10918Q implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40146a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40147b;

    public /* synthetic */ ViewOnClickListenerC10918Q(Object obj, int i10) {
        this.f40146a = i10;
        this.f40147b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f40146a) {
            case 0:
                ManageCollabEpoxyController.buildModels$lambda$9$lambda$8$lambda$7((ManageCollabEpoxyController) this.f40147b, view);
                return;
            case 1:
                AbstractC11394p.m15728d1((PriceChangeFragment) this.f40147b, 2);
                return;
            case 2:
                int i10 = BaseActivity.f42337R0;
                ((BaseActivity) this.f40147b).m15961G0(false);
                return;
            case 3:
                PlaybackQueueItemProvider playbackQueueItemProvider = (PlaybackQueueItemProvider) this.f40147b;
                C2806x c2806x = C19132a.f61314f;
                if (c2806x != null) {
                    Bundle bundle = new Bundle(2);
                    bundle.putParcelable(MediaSessionConstants.ACTION_ARGUMENT_PROVIDER, playbackQueueItemProvider);
                    bundle.putInt(MediaSessionConstants.ACTION_ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE, 6);
                    c2806x.m4128q0(new C2775r4(MediaSessionConstants.ACTION_PLAY_PROVIDER, bundle), bundle);
                    return;
                }
                return;
            case 4:
                PlayerSongViewFragment playerSongViewFragment = (PlayerSongViewFragment) this.f40147b;
                AbstractC22519la abstractC22519la = playerSongViewFragment.f47962b0;
                if (abstractC22519la == null) {
                    C19981l.m26531m("songViewBinding");
                    throw null;
                }
                EmojiBar emojiBar = (EmojiBar) abstractC22519la.f74590c0.f72678Y.findViewById(R.id.now_playing_emoji_bar_id);
                if (emojiBar != null) {
                    view.setClickable(false);
                    playerSongViewFragment.m17417T1(emojiBar);
                    return;
                }
                return;
            default:
                ((NewPlaylistPageController) this.f40147b).callbacks.setOnCustomImageClick();
                return;
        }
    }
}
