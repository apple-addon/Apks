package com.apple.android.music.storeapi.stores.proxy;

import com.apple.android.music.storeapi.model.Cookie;
import com.apple.android.music.storeapi.stores.CookieStore;
import com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0015\u0018\u0000 (2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\nJ!\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJA\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u00142\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J;\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\u00142\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010\u0003R\"\u0010\"\u001a\u00020\u00018\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006)"}, m26487d2 = {"Lcom/apple/android/music/storeapi/stores/proxy/CookieStoreProxy;", "Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;", "<init>", "()V", "", "cookieString", "", AccountProperties.DSID, "", "setCookieFromHeaderValue", "(Ljava/lang/String;J)V", "name", "removeCookieByName", "Lcom/apple/android/music/storeapi/model/Cookie;", "findCookieByName", "(Ljava/lang/String;J)Lcom/apple/android/music/storeapi/model/Cookie;", "url", "Lkotlin/Function2;", "", "cookieFilter", "", "getCookieListForHttpHeader", "(Ljava/lang/String;JLoi/p;)Ljava/util/List;", "getCookieForHttpHeader", "(Ljava/lang/String;JLoi/p;)Ljava/lang/String;", "allCookiesForUser", "(J)Ljava/util/List;", "getCookieForUser", "(Ljava/lang/String;J)Ljava/lang/String;", "allow", "setExplicitContentState", "(ZJ)V", "clear", "(J)V", "cookieStore", "Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;", "getCookieStore", "()Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;", "setCookieStore", "(Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;)V", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CookieStoreProxy implements CookieStoreInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final String TAG;
    public CookieStoreInterface cookieStore;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tR\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\n"}, m26487d2 = {"Lcom/apple/android/music/storeapi/stores/proxy/CookieStoreProxy$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "create", "Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final CookieStoreInterface create() {
            String unused = CookieStoreProxy.TAG;
            return new CookieStore();
        }

        private Companion() {
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        TAG = companion.getClass().getSimpleName();
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public List<Cookie> allCookiesForUser(long dsid) {
        return getCookieStore().allCookiesForUser(dsid);
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public void clear(long dsid) {
        getCookieStore().clear(dsid);
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public Cookie findCookieByName(String name, long dsid) {
        C19981l.m26525g(name, "name");
        return getCookieStore().findCookieByName(name, dsid);
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public String getCookieForHttpHeader(String url, long dsid, InterfaceC21237p<? super String, ? super String, Boolean> cookieFilter) {
        C19981l.m26525g(url, "url");
        return getCookieStore().getCookieForHttpHeader(url, dsid, cookieFilter);
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public synchronized String getCookieForUser(String name, long dsid) {
        try {
            C19981l.m26525g(name, "name");
            List<Cookie> listAllCookiesForUser = getCookieStore().allCookiesForUser(dsid);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listAllCookiesForUser) {
                if (C19981l.m26521c(((Cookie) obj).getName(), name)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return ((Cookie) arrayList.get(0)).getValue();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public List<Cookie> getCookieListForHttpHeader(String url, long dsid, InterfaceC21237p<? super String, ? super String, Boolean> cookieFilter) {
        C19981l.m26525g(url, "url");
        return getCookieStore().getCookieListForHttpHeader(url, dsid, cookieFilter);
    }

    public final CookieStoreInterface getCookieStore() {
        CookieStoreInterface cookieStoreInterface = this.cookieStore;
        if (cookieStoreInterface != null) {
            return cookieStoreInterface;
        }
        C19981l.m26531m("cookieStore");
        throw null;
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public void removeCookieByName(String name, long dsid) {
        C19981l.m26525g(name, "name");
        getCookieStore().removeCookieByName(name, dsid);
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public void setCookieFromHeaderValue(String cookieString, long dsid) {
        C19981l.m26525g(cookieString, "cookieString");
        getCookieStore().setCookieFromHeaderValue(cookieString, dsid);
    }

    public final void setCookieStore(CookieStoreInterface cookieStoreInterface) {
        C19981l.m26525g(cookieStoreInterface, "<set-?>");
        this.cookieStore = cookieStoreInterface;
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public void setExplicitContentState(boolean allow, long dsid) {
        getCookieStore().setExplicitContentState(allow, dsid);
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public void clear() {
        getCookieStore().clear();
    }
}
