package com.apple.android.music.storeapi.stores;

import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import lb.C20307b;
import p067D1.C0767v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m26487d2 = {"removeCookieByName", "", "Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;", "name", "", "StoreApi_musicRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class StoreExtensionsKt {
    public static final void removeCookieByName(CookieStoreInterface cookieStoreInterface, String name) {
        C19981l.m26525g(cookieStoreInterface, "<this>");
        C19981l.m26525g(name, "name");
        C20307b c20307bM1394e = C0767v.m1394e();
        CookieStoreInterface cookieStoreInterfaceM26793e = c20307bM1394e.m26793e();
        Account accountActiveAccount = c20307bM1394e.m26791a().activeAccount();
        cookieStoreInterfaceM26793e.removeCookieByName(name, accountActiveAccount != null ? accountActiveAccount.getDsid() : -1L);
    }
}
