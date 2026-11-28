package com.apple.android.music.listennow;

import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10423g0;
import com.apple.android.music.C15655x0;

/* JADX INFO: renamed from: com.apple.android.music.listennow.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C13185f implements InterfaceC10423g0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f46462a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f46463b;

    public /* synthetic */ C13185f(boolean z10, int i10) {
        this.f46462a = i10;
        this.f46463b = z10;
    }

    @Override // com.airbnb.epoxy.InterfaceC10423g0
    /* JADX INFO: renamed from: d */
    public final void mo220d(AbstractC10469w abstractC10469w, Object obj) {
        int i10 = this.f46462a;
        C15655x0 c15655x0 = (C15655x0) abstractC10469w;
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        boolean z10 = this.f46463b;
        switch (i10) {
            case 0:
                ListenNowEpoxyController.buildModels$lambda$22$lambda$21(z10, c15655x0, aVar);
                break;
            default:
                ListenNowUnsubscribedEpoxyController.buildModels$lambda$7$lambda$6(z10, c15655x0, aVar);
                break;
        }
    }
}
