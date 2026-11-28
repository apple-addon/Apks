package com.apple.android.music.storeapi.stores.interfaces;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u000f\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\bJ!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\f\u0010\rJC\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00122\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u001c\b\u0002\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH&¢\u0006\u0004\b\u0013\u0010\u0014J=\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u001c\b\u0002\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH&¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0017\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00122\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010\u001e\u001a\u00020\u0006H&¢\u0006\u0004\b\u001e\u0010 ¨\u0006!"}, d2 = {"Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;", "", "", "cookieString", "", "dsid", "", "setCookieFromHeaderValue", "(Ljava/lang/String;J)V", "name", "removeCookieByName", "Lcom/apple/android/music/storeapi/model/Cookie;", "findCookieByName", "(Ljava/lang/String;J)Lcom/apple/android/music/storeapi/model/Cookie;", "url", "Lkotlin/Function2;", "", "cookieFilter", "", "getCookieListForHttpHeader", "(Ljava/lang/String;JLoi/p;)Ljava/util/List;", "getCookieForHttpHeader", "(Ljava/lang/String;JLoi/p;)Ljava/lang/String;", "getCookieForUser", "(Ljava/lang/String;J)Ljava/lang/String;", "allCookiesForUser", "(J)Ljava/util/List;", "allow", "setExplicitContentState", "(ZJ)V", "clear", "(J)V", "()V", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CookieStoreInterface {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ java.lang.String getCookieForHttpHeader$default(com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r0, java.lang.String r1, long r2, p308oi.p r4, int r5, java.lang.Object r6) {
                if (r6 != 0) goto Lc
                r5 = r5 & 4
                if (r5 == 0) goto L7
                r4 = 0
            L7:
                java.lang.String r0 = r0.getCookieForHttpHeader(r1, r2, r4)
                return r0
            Lc:
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Super calls with default arguments not supported in this target, function: getCookieForHttpHeader"
                r0.<init>(r1)
                throw r0
        }

        public static /* synthetic */ java.util.List getCookieListForHttpHeader$default(com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r0, java.lang.String r1, long r2, p308oi.p r4, int r5, java.lang.Object r6) {
                if (r6 != 0) goto Lc
                r5 = r5 & 4
                if (r5 == 0) goto L7
                r4 = 0
            L7:
                java.util.List r0 = r0.getCookieListForHttpHeader(r1, r2, r4)
                return r0
            Lc:
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Super calls with default arguments not supported in this target, function: getCookieListForHttpHeader"
                r0.<init>(r1)
                throw r0
        }
    }

    java.util.List<com.apple.android.music.storeapi.model.Cookie> allCookiesForUser(long r1);

    void clear();

    void clear(long r1);

    com.apple.android.music.storeapi.model.Cookie findCookieByName(java.lang.String r1, long r2);

    java.lang.String getCookieForHttpHeader(java.lang.String r1, long r2, p308oi.p<? super java.lang.String, ? super java.lang.String, java.lang.Boolean> r4);

    java.lang.String getCookieForUser(java.lang.String r1, long r2);

    java.util.List<com.apple.android.music.storeapi.model.Cookie> getCookieListForHttpHeader(java.lang.String r1, long r2, p308oi.p<? super java.lang.String, ? super java.lang.String, java.lang.Boolean> r4);

    void removeCookieByName(java.lang.String r1, long r2);

    void setCookieFromHeaderValue(java.lang.String r1, long r2);

    void setExplicitContentState(boolean r1, long r2);
}
