package com.apple.android.music.listennow;

import android.content.Context;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.apple.android.music.H1;
import com.apple.android.music.mediaapi.models.internals.Offer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class U implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f45203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ListenNowUnsubscribedEpoxyController f45204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Offer f45205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f45206d;

    public /* synthetic */ U(Context context, ListenNowUnsubscribedEpoxyController listenNowUnsubscribedEpoxyController, Offer offer, boolean z10) {
        this.f45203a = context;
        this.f45204b = listenNowUnsubscribedEpoxyController;
        this.f45205c = offer;
        this.f45206d = z10;
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        ListenNowUnsubscribedEpoxyController.buildModels$lambda$13$lambda$12$lambda$11(this.f45203a, this.f45204b, this.f45205c, this.f45206d, (H1) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }
}
