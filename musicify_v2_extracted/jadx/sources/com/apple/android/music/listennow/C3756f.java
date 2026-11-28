package com.apple.android.music.listennow;

import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.g0;
import com.apple.android.music.C4193x0;

/* JADX INFO: renamed from: com.apple.android.music.listennow.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3756f implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f45229b;

    public /* synthetic */ C3756f(boolean z10, int i10) {
        this.f45228a = i10;
        this.f45229b = z10;
    }

    @Override // com.airbnb.epoxy.g0
    public final void d(AbstractC3245w abstractC3245w, Object obj) {
        int i10 = this.f45228a;
        C4193x0 c4193x0 = (C4193x0) abstractC3245w;
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        boolean z10 = this.f45229b;
        switch (i10) {
            case 0:
                ListenNowEpoxyController.buildModels$lambda$22$lambda$21(z10, c4193x0, aVar);
                break;
            default:
                ListenNowUnsubscribedEpoxyController.buildModels$lambda$7$lambda$6(z10, c4193x0, aVar);
                break;
        }
    }
}
