package com.apple.android.music.commerce.fragments;

import Nj.C1699g;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import com.apple.android.music.common.ReactionsFragment;
import com.apple.android.music.utils.ExtensionsKt;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3385t implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DialogFragment f40282b;

    public /* synthetic */ ViewOnClickListenerC3385t(DialogFragment dialogFragment, int i10) {
        this.f40281a = i10;
        this.f40282b = dialogFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        DialogFragment dialogFragment = this.f40282b;
        switch (this.f40281a) {
            case 0:
                OffersFragment offersFragment = (OffersFragment) dialogFragment;
                offersFragment.getClass();
                C1699g.c(E.a.g(offersFragment), null, null, new C3386u(offersFragment, null), 3);
                break;
            default:
                ExtensionsKt.w((ReactionsFragment) dialogFragment);
                break;
        }
    }
}
