package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController;
import com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController$addHeader$1$1;
import com.apple.android.music.utils.ExtensionsKt;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3320t implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39289b;

    public /* synthetic */ ViewOnClickListenerC3320t(Object obj, int i10) {
        this.f39288a = i10;
        this.f39289b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f39289b;
        switch (this.f39288a) {
            case 0:
                ExtensionsKt.w((CollaboratorDetailsFragment) obj);
                break;
            default:
                OffersEpoxyController$addHeader$1$1.onModelBound$lambda$0((OffersEpoxyController) obj, view);
                break;
        }
    }
}
