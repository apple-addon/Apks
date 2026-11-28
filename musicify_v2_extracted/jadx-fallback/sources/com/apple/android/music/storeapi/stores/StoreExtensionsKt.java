package com.apple.android.music.storeapi.stores;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"removeCookieByName", "", "Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;", "name", "", "StoreApi_musicRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class StoreExtensionsKt {
    public static final void removeCookieByName(com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r3, java.lang.String r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r3 = "name"
            kotlin.jvm.internal.l.g(r4, r3)
            lb.b r3 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r0 = r3.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r3 = r3.a()
            com.apple.android.music.storeapi.model.Account r3 = r3.activeAccount()
            if (r3 == 0) goto L21
            long r1 = r3.getDsid()
            goto L23
        L21:
            r1 = -1
        L23:
            r0.removeCookieByName(r4, r1)
            return
    }
}
