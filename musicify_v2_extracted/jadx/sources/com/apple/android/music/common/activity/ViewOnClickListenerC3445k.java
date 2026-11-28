package com.apple.android.music.common.activity;

import J4.C1483x;
import J4.r4;
import android.os.Bundle;
import android.view.View;
import com.apple.android.music.common.views.VocalAttenuationControl;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import p338q8.eg;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3445k implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f41325b;

    public /* synthetic */ ViewOnClickListenerC3445k(Object obj, int i10) {
        this.f41324a = i10;
        this.f41325b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f41324a) {
            case 0:
                int i10 = BaseActivity.f41145R0;
                ((BaseActivity) this.f41325b).G0(true);
                break;
            case 1:
                VocalAttenuationControl vocalAttenuationControl = (VocalAttenuationControl) this.f41325b;
                int visibility = vocalAttenuationControl.f42506e.f72272Z.getVisibility();
                eg egVar = vocalAttenuationControl.f42506e;
                if (visibility == 0 && egVar.f72272Z.isActivated()) {
                    vocalAttenuationControl.r(true);
                    break;
                } else if (egVar.f72273a0.getVisibility() == 0 && egVar.f72273a0.isActivated()) {
                    vocalAttenuationControl.q(true);
                    break;
                }
                break;
            case 2:
                int i11 = LibraryDetailsPageFragment.f43795w0;
                LibraryDetailsPageFragment libraryDetailsPageFragment = (LibraryDetailsPageFragment) this.f41325b;
                libraryDetailsPageFragment.getClass();
                libraryDetailsPageFragment.K1(view.getContext());
                break;
            default:
                PlaybackQueueItemProvider playbackQueueItemProvider = (PlaybackQueueItemProvider) this.f41325b;
                C1483x c1483x = p182ia.a.f59746f;
                if (c1483x != null) {
                    Bundle bundle = new Bundle(2);
                    bundle.putParcelable(MediaSessionConstants.ACTION_ARGUMENT_PROVIDER, playbackQueueItemProvider);
                    bundle.putInt(MediaSessionConstants.ACTION_ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE, 5);
                    c1483x.q0(new r4(MediaSessionConstants.ACTION_PLAY_PROVIDER, bundle), bundle);
                }
                break;
        }
    }
}
