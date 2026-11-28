package com.apple.android.music.storeapi.stores.interfaces;

import com.apple.android.music.storeapi.model.Cookie;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import java.util.List;
import kotlin.Metadata;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u000f\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\bJ!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\f\u0010\rJC\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00122\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u001c\b\u0002\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH&¢\u0006\u0004\b\u0013\u0010\u0014J=\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u001c\b\u0002\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH&¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0017\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00122\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010\u001e\u001a\u00020\u0006H&¢\u0006\u0004\b\u001e\u0010 ¨\u0006!"}, m26487d2 = {"Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;", "", "", "cookieString", "", AccountProperties.DSID, "", "setCookieFromHeaderValue", "(Ljava/lang/String;J)V", "name", "removeCookieByName", "Lcom/apple/android/music/storeapi/model/Cookie;", "findCookieByName", "(Ljava/lang/String;J)Lcom/apple/android/music/storeapi/model/Cookie;", "url", "Lkotlin/Function2;", "", "cookieFilter", "", "getCookieListForHttpHeader", "(Ljava/lang/String;JLoi/p;)Ljava/util/List;", "getCookieForHttpHeader", "(Ljava/lang/String;JLoi/p;)Ljava/lang/String;", "getCookieForUser", "(Ljava/lang/String;J)Ljava/lang/String;", "allCookiesForUser", "(J)Ljava/util/List;", "allow", "setExplicitContentState", "(ZJ)V", "clear", "(J)V", "()V", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface CookieStoreInterface {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ String getCookieForHttpHeader$default(CookieStoreInterface cookieStoreInterface, String str, long j10, InterfaceC21237p interfaceC21237p, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCookieForHttpHeader");
            }
            if ((i10 & 4) != 0) {
                interfaceC21237p = null;
            }
            return cookieStoreInterface.getCookieForHttpHeader(str, j10, interfaceC21237p);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ List getCookieListForHttpHeader$default(CookieStoreInterface cookieStoreInterface, String str, long j10, InterfaceC21237p interfaceC21237p, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCookieListForHttpHeader");
            }
            if ((i10 & 4) != 0) {
                interfaceC21237p = null;
            }
            return cookieStoreInterface.getCookieListForHttpHeader(str, j10, interfaceC21237p);
        }
    }

    List<Cookie> allCookiesForUser(long dsid);

    void clear();

    void clear(long dsid);

    Cookie findCookieByName(String name, long dsid);

    String getCookieForHttpHeader(String url, long dsid, InterfaceC21237p<? super String, ? super String, Boolean> cookieFilter);

    String getCookieForUser(String name, long dsid);

    List<Cookie> getCookieListForHttpHeader(String url, long dsid, InterfaceC21237p<? super String, ? super String, Boolean> cookieFilter);

    void removeCookieByName(String name, long dsid);

    void setCookieFromHeaderValue(String cookieString, long dsid);

    void setExplicitContentState(boolean allow, long dsid);
}
