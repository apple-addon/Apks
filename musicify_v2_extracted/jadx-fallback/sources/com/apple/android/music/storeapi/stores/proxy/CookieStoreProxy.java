package com.apple.android.music.storeapi.stores.proxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0015\u0018\u0000 (2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\nJ!\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJA\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u00142\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J;\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\u00142\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010\u0003R\"\u0010\"\u001a\u00020\u00018\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/apple/android/music/storeapi/stores/proxy/CookieStoreProxy;", "Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;", "<init>", "()V", "", "cookieString", "", "dsid", "", "setCookieFromHeaderValue", "(Ljava/lang/String;J)V", "name", "removeCookieByName", "Lcom/apple/android/music/storeapi/model/Cookie;", "findCookieByName", "(Ljava/lang/String;J)Lcom/apple/android/music/storeapi/model/Cookie;", "url", "Lkotlin/Function2;", "", "cookieFilter", "", "getCookieListForHttpHeader", "(Ljava/lang/String;JLoi/p;)Ljava/util/List;", "getCookieForHttpHeader", "(Ljava/lang/String;JLoi/p;)Ljava/lang/String;", "allCookiesForUser", "(J)Ljava/util/List;", "getCookieForUser", "(Ljava/lang/String;J)Ljava/lang/String;", "allow", "setExplicitContentState", "(ZJ)V", "clear", "(J)V", "cookieStore", "Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;", "getCookieStore", "()Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;", "setCookieStore", "(Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;)V", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CookieStoreProxy implements com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface {
    public static final com.apple.android.music.storeapi.stores.proxy.CookieStoreProxy.Companion Companion = null;
    private static final java.lang.String TAG = null;
    public com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface cookieStore;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tR\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/apple/android/music/storeapi/stores/proxy/CookieStoreProxy$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "create", "Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface create() {
                r0 = this;
                com.apple.android.music.storeapi.stores.proxy.CookieStoreProxy.access$getTAG$cp()
                com.apple.android.music.storeapi.stores.CookieStore r0 = new com.apple.android.music.storeapi.stores.CookieStore
                r0.<init>()
                return r0
        }
    }

    static {
            com.apple.android.music.storeapi.stores.proxy.CookieStoreProxy$Companion r0 = new com.apple.android.music.storeapi.stores.proxy.CookieStoreProxy$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.stores.proxy.CookieStoreProxy.Companion = r0
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getSimpleName()
            com.apple.android.music.storeapi.stores.proxy.CookieStoreProxy.TAG = r0
            return
    }

    public CookieStoreProxy() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.storeapi.stores.proxy.CookieStoreProxy.TAG
            return r0
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public java.util.List<com.apple.android.music.storeapi.model.Cookie> allCookiesForUser(long r1) {
            r0 = this;
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r0 = r0.getCookieStore()
            java.util.List r0 = r0.allCookiesForUser(r1)
            return r0
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public void clear() {
            r0 = this;
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r0 = r0.getCookieStore()
            r0.clear()
            return
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public void clear(long r1) {
            r0 = this;
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r0 = r0.getCookieStore()
            r0.clear(r1)
            return
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public com.apple.android.music.storeapi.model.Cookie findCookieByName(java.lang.String r2, long r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r1 = r1.getCookieStore()
            com.apple.android.music.storeapi.model.Cookie r1 = r1.findCookieByName(r2, r3)
            return r1
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public java.lang.String getCookieForHttpHeader(java.lang.String r2, long r3, p308oi.p<? super java.lang.String, ? super java.lang.String, java.lang.Boolean> r5) {
            r1 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r1 = r1.getCookieStore()
            java.lang.String r1 = r1.getCookieForHttpHeader(r2, r3, r5)
            return r1
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public synchronized java.lang.String getCookieForUser(java.lang.String r3, long r4) {
            r2 = this;
            monitor-enter(r2)
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r3, r0)     // Catch: java.lang.Throwable -> L34
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r0 = r2.getCookieStore()     // Catch: java.lang.Throwable -> L34
            java.util.List r4 = r0.allCookiesForUser(r4)     // Catch: java.lang.Throwable -> L34
            java.lang.Iterable r4 = (java.lang.Iterable) r4     // Catch: java.lang.Throwable -> L34
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L34
            r5.<init>()     // Catch: java.lang.Throwable -> L34
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L34
        L19:
            boolean r0 = r4.hasNext()     // Catch: java.lang.Throwable -> L34
            if (r0 == 0) goto L36
            java.lang.Object r0 = r4.next()     // Catch: java.lang.Throwable -> L34
            r1 = r0
            com.apple.android.music.storeapi.model.Cookie r1 = (com.apple.android.music.storeapi.model.Cookie) r1     // Catch: java.lang.Throwable -> L34
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L34
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)     // Catch: java.lang.Throwable -> L34
            if (r1 == 0) goto L19
            r5.add(r0)     // Catch: java.lang.Throwable -> L34
            goto L19
        L34:
            r3 = move-exception
            goto L4c
        L36:
            boolean r3 = r5.isEmpty()     // Catch: java.lang.Throwable -> L34
            if (r3 == 0) goto L3f
            monitor-exit(r2)
            r2 = 0
            return r2
        L3f:
            r3 = 0
            java.lang.Object r3 = r5.get(r3)     // Catch: java.lang.Throwable -> L34
            com.apple.android.music.storeapi.model.Cookie r3 = (com.apple.android.music.storeapi.model.Cookie) r3     // Catch: java.lang.Throwable -> L34
            java.lang.String r3 = r3.getValue()     // Catch: java.lang.Throwable -> L34
            monitor-exit(r2)
            return r3
        L4c:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r3
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public java.util.List<com.apple.android.music.storeapi.model.Cookie> getCookieListForHttpHeader(java.lang.String r2, long r3, p308oi.p<? super java.lang.String, ? super java.lang.String, java.lang.Boolean> r5) {
            r1 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r1 = r1.getCookieStore()
            java.util.List r1 = r1.getCookieListForHttpHeader(r2, r3, r5)
            return r1
    }

    public final com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface getCookieStore() {
            r0 = this;
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r0 = r0.cookieStore
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "cookieStore"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public void removeCookieByName(java.lang.String r2, long r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r1 = r1.getCookieStore()
            r1.removeCookieByName(r2, r3)
            return
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public void setCookieFromHeaderValue(java.lang.String r2, long r3) {
            r1 = this;
            java.lang.String r0 = "cookieString"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r1 = r1.getCookieStore()
            r1.setCookieFromHeaderValue(r2, r3)
            return
    }

    public final void setCookieStore(com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.cookieStore = r2
            return
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public void setExplicitContentState(boolean r1, long r2) {
            r0 = this;
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r0 = r0.getCookieStore()
            r0.setExplicitContentState(r1, r2)
            return
    }
}
