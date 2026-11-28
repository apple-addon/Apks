package com.apple.android.music.commerce.fragments;

import android.view.View;
import androidx.fragment.app.DialogFragment;
import com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC11366W implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41364a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ DialogFragment f41365b;

    public /* synthetic */ ViewOnClickListenerC11366W(DialogFragment dialogFragment, int i10) {
        this.f41364a = i10;
        this.f41365b = dialogFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f41364a) {
            case 0:
                AbstractC11394p.m15728d1((WelcomeUpsellFragment) this.f41365b, 2);
                break;
            default:
                CastControllerDialogFragment.onViewCreated$lambda$5((CastControllerDialogFragment) this.f41365b, view);
                break;
        }
    }
}
