package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController;
import com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController$addHeader$1$1;
import com.apple.android.music.utils.ExtensionsKt;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC11023t implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40466a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40467b;

    public /* synthetic */ ViewOnClickListenerC11023t(Object obj, int i10) {
        this.f40466a = i10;
        this.f40467b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f40467b;
        switch (this.f40466a) {
            case 0:
                ExtensionsKt.m19317w((CollaboratorDetailsFragment) obj);
                break;
            default:
                OffersEpoxyController$addHeader$1$1.onModelBound$lambda$0((OffersEpoxyController) obj, view);
                break;
        }
    }
}
