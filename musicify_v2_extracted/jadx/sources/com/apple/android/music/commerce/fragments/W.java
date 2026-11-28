package com.apple.android.music.commerce.fragments;

import android.view.View;
import androidx.fragment.app.DialogFragment;
import com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class W implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DialogFragment f40183b;

    public /* synthetic */ W(DialogFragment dialogFragment, int i10) {
        this.f40182a = i10;
        this.f40183b = dialogFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f40182a) {
            case 0:
                AbstractC3382p.d1((WelcomeUpsellFragment) this.f40183b, 2);
                break;
            default:
                CastControllerDialogFragment.onViewCreated$lambda$5((CastControllerDialogFragment) this.f40183b, view);
                break;
        }
    }
}
