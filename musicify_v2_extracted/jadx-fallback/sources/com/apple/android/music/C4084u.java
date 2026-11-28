package com.apple.android.music;

/* JADX INFO: renamed from: com.apple.android.music.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4084u implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50631a;

    public /* synthetic */ C4084u(int r1) {
            r0 = this;
            r0.f50631a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r0 = this;
            int r0 = r0.f50631a
            switch(r0) {
                case 0: goto L11;
                case 1: goto Lc;
                default: goto L5;
            }
        L5:
            com.apple.android.music.storeapi.stores.proxy.CookieStoreProxy$Companion r0 = com.apple.android.music.storeapi.stores.proxy.CookieStoreProxy.Companion
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r0 = r0.create()
            return r0
        Lc:
            w9.a r0 = com.apple.android.music.listennow.ListenNowViewModel.e()
            return r0
        L11:
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            java.lang.String r0 = "Google Play Age Signals API is not available"
            return r0
    }
}
