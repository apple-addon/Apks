package com.apple.android.music.commerce.fragments;

import android.view.View;
import androidx.fragment.app.DialogFragment;
import com.apple.android.music.common.ReactionsFragment;
import com.apple.android.music.utils.ExtensionsKt;
import p087E.C0911a;
import p292Nj.C4101g;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC11398t implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41464a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ DialogFragment f41465b;

    public /* synthetic */ ViewOnClickListenerC11398t(DialogFragment dialogFragment, int i10) {
        this.f41464a = i10;
        this.f41465b = dialogFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        DialogFragment dialogFragment = this.f41465b;
        switch (this.f41464a) {
            case 0:
                OffersFragment offersFragment = (OffersFragment) dialogFragment;
                offersFragment.getClass();
                C4101g.m6221c(C0911a.m1575g(offersFragment), null, null, new C11399u(offersFragment, null), 3);
                break;
            default:
                ExtensionsKt.m19317w((ReactionsFragment) dialogFragment);
                break;
        }
    }
}
