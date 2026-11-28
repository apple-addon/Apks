package com.apple.android.music.storeapi.stores;

import D1.v;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"removeCookieByName", "", "Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;", "name", "", "StoreApi_musicRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class StoreExtensionsKt {
    public static final void removeCookieByName(CookieStoreInterface cookieStoreInterface, String name) {
        l.g(cookieStoreInterface, "<this>");
        l.g(name, "name");
        p243lb.b bVarE = v.e();
        CookieStoreInterface cookieStoreInterfaceE = bVarE.e();
        Account accountActiveAccount = bVarE.a().activeAccount();
        cookieStoreInterfaceE.removeCookieByName(name, accountActiveAccount != null ? accountActiveAccount.getDsid() : -1L);
    }
}
