package com.apple.android.music.collection.mediaapi.fragment;

import com.apple.applemediaservices.onboardingkit.PrivacyLinkWithModalKt;
import kotlin.Unit;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.W0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10944W0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40223a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f40224b;

    public /* synthetic */ C10944W0(InterfaceC25623t0 interfaceC25623t0, int i10) {
        this.f40223a = i10;
        this.f40224b = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f40223a) {
            case 0:
                this.f40224b.setValue(Boolean.FALSE);
                return Unit.f64582a;
            default:
                return PrivacyLinkWithModalKt.PrivacyLinkWithDialog$lambda$6$lambda$5(this.f40224b);
        }
    }
}
