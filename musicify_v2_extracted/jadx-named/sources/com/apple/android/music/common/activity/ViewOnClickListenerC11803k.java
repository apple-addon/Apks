package com.apple.android.music.common.activity;

import android.os.Bundle;
import android.view.View;
import com.apple.android.music.common.views.VocalAttenuationControl;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import p196J4.C2775r4;
import p196J4.C2806x;
import p692ia.C19132a;
import p829q8.AbstractC22399eg;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC11803k implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42516a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f42517b;

    public /* synthetic */ ViewOnClickListenerC11803k(Object obj, int i10) {
        this.f42516a = i10;
        this.f42517b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f42516a) {
            case 0:
                int i10 = BaseActivity.f42337R0;
                ((BaseActivity) this.f42517b).m15961G0(true);
                break;
            case 1:
                VocalAttenuationControl vocalAttenuationControl = (VocalAttenuationControl) this.f42517b;
                int visibility = vocalAttenuationControl.f43708e.f73980Z.getVisibility();
                AbstractC22399eg abstractC22399eg = vocalAttenuationControl.f43708e;
                if (visibility == 0 && abstractC22399eg.f73980Z.isActivated()) {
                    vocalAttenuationControl.m16192r(true);
                    break;
                } else if (abstractC22399eg.f73981a0.getVisibility() == 0 && abstractC22399eg.f73981a0.isActivated()) {
                    vocalAttenuationControl.m16191q(true);
                    break;
                }
                break;
            case 2:
                int i11 = LibraryDetailsPageFragment.f45021w0;
                LibraryDetailsPageFragment libraryDetailsPageFragment = (LibraryDetailsPageFragment) this.f42517b;
                libraryDetailsPageFragment.getClass();
                libraryDetailsPageFragment.m16481K1(view.getContext());
                break;
            default:
                PlaybackQueueItemProvider playbackQueueItemProvider = (PlaybackQueueItemProvider) this.f42517b;
                C2806x c2806x = C19132a.f61314f;
                if (c2806x != null) {
                    Bundle bundle = new Bundle(2);
                    bundle.putParcelable(MediaSessionConstants.ACTION_ARGUMENT_PROVIDER, playbackQueueItemProvider);
                    bundle.putInt(MediaSessionConstants.ACTION_ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE, 5);
                    c2806x.m4128q0(new C2775r4(MediaSessionConstants.ACTION_PLAY_PROVIDER, bundle), bundle);
                }
                break;
        }
    }
}
