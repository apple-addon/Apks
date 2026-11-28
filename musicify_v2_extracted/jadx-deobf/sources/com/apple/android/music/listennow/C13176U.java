package com.apple.android.music.listennow;

import android.content.Context;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C10567H1;
import com.apple.android.music.mediaapi.models.internals.Offer;

/* JADX INFO: renamed from: com.apple.android.music.listennow.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C13176U implements InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f46437a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ListenNowUnsubscribedEpoxyController f46438b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Offer f46439c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f46440d;

    public /* synthetic */ C13176U(Context context, ListenNowUnsubscribedEpoxyController listenNowUnsubscribedEpoxyController, Offer offer, boolean z10) {
        this.f46437a = context;
        this.f46438b = listenNowUnsubscribedEpoxyController;
        this.f46439c = offer;
        this.f46440d = z10;
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        ListenNowUnsubscribedEpoxyController.buildModels$lambda$13$lambda$12$lambda$11(this.f46437a, this.f46438b, this.f46439c, this.f46440d, (C10567H1) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }
}
