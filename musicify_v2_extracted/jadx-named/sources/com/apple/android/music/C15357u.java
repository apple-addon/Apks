package com.apple.android.music;

import com.apple.android.music.listennow.ListenNowViewModel;
import com.apple.android.music.storeapi.stores.proxy.CookieStoreProxy;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C15357u implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f52003a;

    public /* synthetic */ C15357u(int i10) {
        this.f52003a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f52003a) {
            case 0:
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                return "Google Play Age Signals API is not available";
            case 1:
                return ListenNowViewModel.mMediaApi_delegate$lambda$0();
            default:
                return CookieStoreProxy.INSTANCE.create();
        }
    }
}
