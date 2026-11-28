package com.apple.android.music;

import com.apple.android.music.listennow.ListenNowViewModel;
import com.apple.android.music.storeapi.stores.proxy.CookieStoreProxy;

/* JADX INFO: renamed from: com.apple.android.music.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4084u implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50631a;

    public /* synthetic */ C4084u(int i10) {
        this.f50631a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f50631a) {
            case 0:
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                return "Google Play Age Signals API is not available";
            case 1:
                return ListenNowViewModel.mMediaApi_delegate$lambda$0();
            default:
                return CookieStoreProxy.INSTANCE.create();
        }
    }
}
