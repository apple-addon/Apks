package com.apple.android.music.storeapi.stores;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 42\u00020\u00012\u00020\u0002:\u000245B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u001f\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0015JA\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u001a\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001f\u0010 J;\u0010!\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u001a\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t\u0018\u00010\u0019H\u0016¢\u0006\u0004\b!\u0010\"J\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b#\u0010$J!\u0010%\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010*\u001a\u00020\u0005H\u0016¢\u0006\u0004\b*\u0010\u0004R\u0014\u0010,\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u0010-R\u001c\u0010/\u001a\n .*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u00066"}, d2 = {"Lcom/apple/android/music/storeapi/stores/CookieStore;", "Lcom/apple/android/music/storeapi/stores/BaseStore;", "Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;", "<init>", "()V", "", "dumpCookieStore", "normalizeDomains", "clearExpiredCookies", "", "existsJsonPreferenceFile", "()Z", "loadJsonPreferenceFile", "saveJsonPreferenceFile", "clearJsonPreferenceFile", "runMigration", "", "cookieString", "", "dsid", "setCookieFromHeaderValue", "(Ljava/lang/String;J)V", "name", "removeCookieByName", "url", "Lkotlin/Function2;", "cookieFilter", "", "Lcom/apple/android/music/storeapi/model/Cookie;", "getCookieListForHttpHeader", "(Ljava/lang/String;JLoi/p;)Ljava/util/List;", "findCookieByName", "(Ljava/lang/String;J)Lcom/apple/android/music/storeapi/model/Cookie;", "getCookieForHttpHeader", "(Ljava/lang/String;JLoi/p;)Ljava/lang/String;", "allCookiesForUser", "(J)Ljava/util/List;", "getCookieForUser", "(Ljava/lang/String;J)Ljava/lang/String;", "allow", "setExplicitContentState", "(ZJ)V", "clear", "(J)V", "dumpCookieStoreOnChanges", "Z", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;", "store", "Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;", "Companion", "CookieStoreTable", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CookieStore extends com.apple.android.music.storeapi.stores.BaseStore implements com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface {
    public static final long ANONYMOUS_DSID = -1;
    public static final com.apple.android.music.storeapi.stores.CookieStore.Companion Companion = null;
    private final java.lang.String TAG;
    private final boolean dumpCookieStoreOnChanges;
    private com.apple.android.music.storeapi.stores.CookieStore.CookieStoreTable store;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;", "", "<init>", "()V", "ANONYMOUS_DSID", "", "normalizeDsid", "dsid", "bucketMatches", "", "cookieDsid", "queryDsid", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public static final /* synthetic */ boolean access$bucketMatches(com.apple.android.music.storeapi.stores.CookieStore.Companion r0, long r1, long r3) {
                boolean r0 = r0.bucketMatches(r1, r3)
                return r0
        }

        public static final /* synthetic */ long access$normalizeDsid(com.apple.android.music.storeapi.stores.CookieStore.Companion r0, long r1) {
                long r0 = r0.normalizeDsid(r1)
                return r0
        }

        private final boolean bucketMatches(long r1, long r3) {
                r0 = this;
                long r1 = r0.normalizeDsid(r1)
                long r3 = r0.normalizeDsid(r3)
                int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r0 != 0) goto Le
                r0 = 1
                return r0
            Le:
                r0 = 0
                return r0
        }

        private final long normalizeDsid(long r3) {
                r2 = this;
                r0 = 0
                int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r2 != 0) goto L9
                r2 = -1
                return r2
            L9:
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;", "", "<init>", "()V", "cookies", "Ljava/util/ArrayList;", "Lcom/apple/android/music/storeapi/model/Cookie;", "Lkotlin/collections/ArrayList;", "getCookies", "()Ljava/util/ArrayList;", "setCookies", "(Ljava/util/ArrayList;)V", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CookieStoreTable {
        private java.util.ArrayList<com.apple.android.music.storeapi.model.Cookie> cookies;

        public CookieStoreTable() {
                r1 = this;
                r1.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.cookies = r0
                return
        }

        public final java.util.ArrayList<com.apple.android.music.storeapi.model.Cookie> getCookies() {
                r0 = this;
                java.util.ArrayList<com.apple.android.music.storeapi.model.Cookie> r0 = r0.cookies
                return r0
        }

        public final void setCookies(java.util.ArrayList<com.apple.android.music.storeapi.model.Cookie> r2) {
                r1 = this;
                java.lang.String r0 = "<set-?>"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.cookies = r2
                return
        }
    }

    static {
            com.apple.android.music.storeapi.stores.CookieStore$Companion r0 = new com.apple.android.music.storeapi.stores.CookieStore$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.stores.CookieStore.Companion = r0
            return
    }

    public CookieStore() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "CookieStore"
            r1.TAG = r0
            com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable r0 = new com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable
            r0.<init>()
            r1.store = r0
            r1.constructStore()
            r1.normalizeDomains()
            r1.clearExpiredCookies()
            return
    }

    public static /* synthetic */ boolean a(java.lang.String r0, long r1, com.apple.android.music.storeapi.model.Cookie r3) {
            boolean r0 = removeCookieByName$lambda$7$lambda$6(r0, r1, r3)
            return r0
    }

    public static /* synthetic */ boolean b(com.apple.android.music.storeapi.model.Cookie r0) {
            boolean r0 = clearExpiredCookies$lambda$26(r0)
            return r0
    }

    public static /* synthetic */ boolean c(com.apple.android.music.storeapi.model.Cookie r0, com.apple.android.music.storeapi.model.Cookie r1) {
            boolean r0 = setCookieFromHeaderValue$lambda$5$lambda$3(r0, r1)
            return r0
    }

    private static final boolean clear$lambda$27(long r3, com.apple.android.music.storeapi.model.Cookie r5) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.android.music.storeapi.stores.CookieStore$Companion r0 = com.apple.android.music.storeapi.stores.CookieStore.Companion
            long r1 = r5.getUserDsid()
            boolean r3 = com.apple.android.music.storeapi.stores.CookieStore.Companion.access$bucketMatches(r0, r1, r3)
            return r3
    }

    private final void clearExpiredCookies() {
            r3 = this;
            com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable r0 = r3.store
            java.util.ArrayList r0 = r0.getCookies()
            Cc.a r1 = new Cc.a
            r2 = 9
            r1.<init>(r2)
            boolean r0 = p042bi.s.K(r0, r1)
            if (r0 == 0) goto L16
            r3.save()
        L16:
            return
    }

    private static final boolean clearExpiredCookies$lambda$26(com.apple.android.music.storeapi.model.Cookie r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r1 = r1.expired()
            return r1
    }

    public static /* synthetic */ java.lang.CharSequence d(com.apple.android.music.storeapi.model.Cookie r0) {
            java.lang.CharSequence r0 = getCookieForHttpHeader$lambda$15$lambda$14(r0)
            return r0
    }

    private final void dumpCookieStore() {
            r1 = this;
            boolean r0 = r1.dumpCookieStoreOnChanges
            if (r0 != 0) goto L5
            goto L1f
        L5:
            com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable r1 = r1.store
            java.util.ArrayList r1 = r1.getCookies()
            java.util.Iterator r1 = r1.iterator()
        Lf:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r1.next()
            com.apple.android.music.storeapi.model.Cookie r0 = (com.apple.android.music.storeapi.model.Cookie) r0
            java.lang.String.valueOf(r0)
            goto Lf
        L1f:
            return
    }

    public static /* synthetic */ boolean e(long r0, com.apple.android.music.storeapi.model.Cookie r2) {
            boolean r0 = clear$lambda$27(r0, r2)
            return r0
    }

    public static /* synthetic */ boolean f(com.apple.android.music.storeapi.model.Cookie r0, com.apple.android.music.storeapi.model.Cookie r1) {
            boolean r0 = setCookieFromHeaderValue$lambda$5$lambda$2(r0, r1)
            return r0
    }

    private static final java.lang.CharSequence getCookieForHttpHeader$lambda$15$lambda$14(com.apple.android.music.storeapi.model.Cookie r2) {
            java.lang.String r0 = "cookie"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = r2.getName()
            java.lang.String r2 = r2.getValue()
            java.lang.String r1 = "="
            java.lang.String r2 = J3.C1334e.a(r0, r1, r2)
            return r2
    }

    private final void normalizeDomains() {
            r9 = this;
            com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable r0 = r9.store     // Catch: java.lang.Exception -> Lf7
            java.util.ArrayList r0 = r0.getCookies()     // Catch: java.lang.Exception -> Lf7
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Exception -> Lf7
        La:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Exception -> Lf7
            if (r1 == 0) goto L24
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Exception -> Lf7
            com.apple.android.music.storeapi.model.Cookie r1 = (com.apple.android.music.storeapi.model.Cookie) r1     // Catch: java.lang.Exception -> Lf7
            com.apple.android.music.storeapi.model.Cookie$Companion r2 = com.apple.android.music.storeapi.model.Cookie.Companion     // Catch: java.lang.Exception -> Lf7
            java.lang.String r3 = r1.getDomain()     // Catch: java.lang.Exception -> Lf7
            java.lang.String r2 = r2.normalizeDomain(r3)     // Catch: java.lang.Exception -> Lf7
            r1.setDomain(r2)     // Catch: java.lang.Exception -> Lf7
            goto La
        L24:
            com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable r0 = r9.store     // Catch: java.lang.Exception -> Lf7
            java.util.ArrayList r0 = r0.getCookies()     // Catch: java.lang.Exception -> Lf7
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap     // Catch: java.lang.Exception -> Lf7
            r1.<init>()     // Catch: java.lang.Exception -> Lf7
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Exception -> Lf7
        L33:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Exception -> Lf7
            if (r2 == 0) goto L70
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Exception -> Lf7
            r3 = r2
            com.apple.android.music.storeapi.model.Cookie r3 = (com.apple.android.music.storeapi.model.Cookie) r3     // Catch: java.lang.Exception -> Lf7
            java.lang.String r4 = r3.getDomain()     // Catch: java.lang.Exception -> Lf7
            java.lang.String r5 = r3.getName()     // Catch: java.lang.Exception -> Lf7
            java.lang.String r6 = r3.getPath()     // Catch: java.lang.Exception -> Lf7
            long r7 = r3.getUserDsid()     // Catch: java.lang.Exception -> Lf7
            java.lang.Long r3 = java.lang.Long.valueOf(r7)     // Catch: java.lang.Exception -> Lf7
            java.lang.Object[] r3 = new java.lang.Object[]{r4, r5, r6, r3}     // Catch: java.lang.Exception -> Lf7
            java.util.List r3 = p042bi.o.t(r3)     // Catch: java.lang.Exception -> Lf7
            java.lang.Object r4 = r1.get(r3)     // Catch: java.lang.Exception -> Lf7
            if (r4 != 0) goto L6a
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Exception -> Lf7
            r4.<init>()     // Catch: java.lang.Exception -> Lf7
            r1.put(r3, r4)     // Catch: java.lang.Exception -> Lf7
        L6a:
            java.util.List r4 = (java.util.List) r4     // Catch: java.lang.Exception -> Lf7
            r4.add(r2)     // Catch: java.lang.Exception -> Lf7
            goto L33
        L70:
            java.util.Collection r0 = r1.values()     // Catch: java.lang.Exception -> Lf7
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Exception -> Lf7
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Exception -> Lf7
            r2.<init>()     // Catch: java.lang.Exception -> Lf7
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Exception -> Lf7
        L7f:
            boolean r3 = r0.hasNext()     // Catch: java.lang.Exception -> Lf7
            if (r3 == 0) goto L95
            java.lang.Object r3 = r0.next()     // Catch: java.lang.Exception -> Lf7
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Exception -> Lf7
            java.util.List r3 = p042bi.v.W(r3)     // Catch: java.lang.Exception -> Lf7
            java.lang.Iterable r3 = (java.lang.Iterable) r3     // Catch: java.lang.Exception -> Lf7
            p042bi.s.D(r3, r2)     // Catch: java.lang.Exception -> Lf7
            goto L7f
        L95:
            java.util.Iterator r0 = r2.iterator()     // Catch: java.lang.Exception -> Lf7
        L99:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Exception -> Lf7
            if (r2 == 0) goto Lb5
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Exception -> Lf7
            com.apple.android.music.storeapi.model.Cookie r2 = (com.apple.android.music.storeapi.model.Cookie) r2     // Catch: java.lang.Exception -> Lf7
            r2.getName()     // Catch: java.lang.Exception -> Lf7
            r2.getDomain()     // Catch: java.lang.Exception -> Lf7
            r2.getPath()     // Catch: java.lang.Exception -> Lf7
            r2.getUserDsid()     // Catch: java.lang.Exception -> Lf7
            r2.getExpiration()     // Catch: java.lang.Exception -> Lf7
            goto L99
        Lb5:
            com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable r0 = r9.store     // Catch: java.lang.Exception -> Lf7
            java.util.Collection r1 = r1.values()     // Catch: java.lang.Exception -> Lf7
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Exception -> Lf7
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Exception -> Lf7
            r3 = 10
            int r3 = p042bi.p.A(r1, r3)     // Catch: java.lang.Exception -> Lf7
            r2.<init>(r3)     // Catch: java.lang.Exception -> Lf7
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Exception -> Lf7
        Lcc:
            boolean r3 = r1.hasNext()     // Catch: java.lang.Exception -> Lf7
            if (r3 == 0) goto Le2
            java.lang.Object r3 = r1.next()     // Catch: java.lang.Exception -> Lf7
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Exception -> Lf7
            java.lang.Object r3 = p042bi.v.l0(r3)     // Catch: java.lang.Exception -> Lf7
            com.apple.android.music.storeapi.model.Cookie r3 = (com.apple.android.music.storeapi.model.Cookie) r3     // Catch: java.lang.Exception -> Lf7
            r2.add(r3)     // Catch: java.lang.Exception -> Lf7
            goto Lcc
        Le2:
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Exception -> Lf7
            r1.<init>(r2)     // Catch: java.lang.Exception -> Lf7
            r0.setCookies(r1)     // Catch: java.lang.Exception -> Lf7
            r9.save()     // Catch: java.lang.Exception -> Lf7
            com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable r0 = r9.store     // Catch: java.lang.Exception -> Lf7
            java.util.ArrayList r0 = r0.getCookies()     // Catch: java.lang.Exception -> Lf7
            r0.size()     // Catch: java.lang.Exception -> Lf7
            return
        Lf7:
            r9.dumpCookieStore()
            return
    }

    private static final boolean removeCookieByName$lambda$7$lambda$6(java.lang.String r2, long r3, com.apple.android.music.storeapi.model.Cookie r5) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = r5.getName()
            boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
            if (r2 == 0) goto L1d
            com.apple.android.music.storeapi.stores.CookieStore$Companion r2 = com.apple.android.music.storeapi.stores.CookieStore.Companion
            long r0 = r5.getUserDsid()
            boolean r2 = com.apple.android.music.storeapi.stores.CookieStore.Companion.access$bucketMatches(r2, r0, r3)
            if (r2 == 0) goto L1d
            r2 = 1
            return r2
        L1d:
            r2 = 0
            return r2
    }

    private static final boolean setCookieFromHeaderValue$lambda$5$lambda$2(com.apple.android.music.storeapi.model.Cookie r5, com.apple.android.music.storeapi.model.Cookie r6) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r6, r0)
            com.apple.android.music.storeapi.stores.CookieStore$Companion r0 = com.apple.android.music.storeapi.stores.CookieStore.Companion
            long r1 = r6.getUserDsid()
            long r3 = r5.getUserDsid()
            boolean r0 = com.apple.android.music.storeapi.stores.CookieStore.Companion.access$bucketMatches(r0, r1, r3)
            if (r0 == 0) goto L41
            java.lang.String r0 = r6.getDomain()
            java.lang.String r1 = r5.getDomain()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L41
            java.lang.String r0 = r6.getName()
            java.lang.String r1 = r5.getName()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L41
            java.lang.String r6 = r6.getPath()
            java.lang.String r5 = r5.getPath()
            boolean r5 = kotlin.jvm.internal.l.c(r6, r5)
            if (r5 == 0) goto L41
            r5 = 1
            return r5
        L41:
            r5 = 0
            return r5
    }

    private static final boolean setCookieFromHeaderValue$lambda$5$lambda$3(com.apple.android.music.storeapi.model.Cookie r5, com.apple.android.music.storeapi.model.Cookie r6) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r6, r0)
            com.apple.android.music.storeapi.stores.CookieStore$Companion r0 = com.apple.android.music.storeapi.stores.CookieStore.Companion
            long r1 = r6.getUserDsid()
            long r3 = r5.getUserDsid()
            boolean r0 = com.apple.android.music.storeapi.stores.CookieStore.Companion.access$bucketMatches(r0, r1, r3)
            if (r0 == 0) goto L68
            java.lang.String r0 = r6.getDomain()
            java.lang.String r1 = r5.getDomain()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L68
            java.lang.String r0 = r6.getName()
            java.lang.String r1 = r5.getName()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L68
            java.lang.String r6 = r6.getPath()
            java.lang.String r0 = r5.getPath()
            boolean r6 = kotlin.jvm.internal.l.c(r6, r0)
            if (r6 == 0) goto L68
            java.lang.String r6 = r5.getValue()
            java.lang.CharSequence r6 = Gj.A.k0(r6)
            java.lang.String r6 = r6.toString()
            int r6 = r6.length()
            if (r6 != 0) goto L52
            goto L66
        L52:
            java.lang.String r5 = r5.getValue()
            java.lang.CharSequence r5 = Gj.A.k0(r5)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "\"\""
            boolean r5 = kotlin.jvm.internal.l.c(r5, r6)
            if (r5 == 0) goto L68
        L66:
            r5 = 1
            return r5
        L68:
            r5 = 0
            return r5
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public synchronized java.util.List<com.apple.android.music.storeapi.model.Cookie> allCookiesForUser(long r8) {
            r7 = this;
            monitor-enter(r7)
            com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable r0 = r7.store     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
            java.util.ArrayList r0 = r0.getCookies()     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
            r1.<init>()     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
        L10:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
            if (r2 == 0) goto L37
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
            r3 = r2
            com.apple.android.music.storeapi.model.Cookie r3 = (com.apple.android.music.storeapi.model.Cookie) r3     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
            com.apple.android.music.storeapi.stores.CookieStore$Companion r4 = com.apple.android.music.storeapi.stores.CookieStore.Companion     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
            long r5 = r3.getUserDsid()     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
            boolean r4 = com.apple.android.music.storeapi.stores.CookieStore.Companion.access$bucketMatches(r4, r5, r8)     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
            if (r4 == 0) goto L10
            boolean r3 = r3.expired()     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
            if (r3 != 0) goto L10
            r1.add(r2)     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L35
            goto L10
        L33:
            r8 = move-exception
            goto L4b
        L35:
            r8 = move-exception
            goto L39
        L37:
            monitor-exit(r7)
            return r1
        L39:
            com.apple.android.music.storeapi.stores.migrators.StoreApiLogException r9 = new com.apple.android.music.storeapi.stores.migrators.StoreApiLogException     // Catch: java.lang.Throwable -> L33
            java.lang.String r0 = r8.getLocalizedMessage()     // Catch: java.lang.Throwable -> L33
            java.lang.String r1 = "getLocalizedMessage(...)"
            kotlin.jvm.internal.l.f(r0, r1)     // Catch: java.lang.Throwable -> L33
            r9.<init>(r0, r8)     // Catch: java.lang.Throwable -> L33
            com.apple.android.music.storeapi.stores.BaseStoreKt.reportThrowableToCrashlytics(r9)     // Catch: java.lang.Throwable -> L33
            throw r8     // Catch: java.lang.Throwable -> L33
        L4b:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L33
            throw r8
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public synchronized void clear() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable r0 = r1.store     // Catch: java.lang.Throwable -> Lf
            java.util.ArrayList r0 = r0.getCookies()     // Catch: java.lang.Throwable -> Lf
            r0.clear()     // Catch: java.lang.Throwable -> Lf
            r1.save()     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r1)
            return
        Lf:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public synchronized void clear(long r3) {
            r2 = this;
            monitor-enter(r2)
            com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable r0 = r2.store     // Catch: java.lang.Throwable -> L16
            java.util.ArrayList r0 = r0.getCookies()     // Catch: java.lang.Throwable -> L16
            com.apple.android.music.storeapi.stores.b r1 = new com.apple.android.music.storeapi.stores.b     // Catch: java.lang.Throwable -> L16
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L16
            boolean r3 = p042bi.s.K(r0, r1)     // Catch: java.lang.Throwable -> L16
            if (r3 == 0) goto L18
            r2.save()     // Catch: java.lang.Throwable -> L16
            goto L18
        L16:
            r3 = move-exception
            goto L1a
        L18:
            monitor-exit(r2)
            return
        L1a:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L16
            throw r3
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public void clearJsonPreferenceFile() {
            r3 = this;
            lb.a r3 = Oc.c.h()
            java.io.File r3 = r3.i()
            java.io.File r0 = new java.io.File
            java.lang.Class<com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable> r1 = com.apple.android.music.storeapi.stores.CookieStore.CookieStoreTable.class
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.d r1 = r2.b(r1)
            java.lang.String r1 = r1.i()
            if (r1 != 0) goto L1a
            java.lang.String r1 = "unknown"
        L1a:
            java.lang.String r2 = ".json"
            java.lang.String r1 = r1.concat(r2)
            r0.<init>(r3, r1)
            java.lang.Class<com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable> r3 = com.apple.android.music.storeapi.stores.CookieStore.CookieStoreTable.class
            monitor-enter(r3)
            r0.delete()     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r3)
            return
        L2b:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public boolean existsJsonPreferenceFile() {
            r3 = this;
            lb.a r3 = Oc.c.h()
            java.io.File r3 = r3.i()
            java.io.File r0 = new java.io.File
            java.lang.Class<com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable> r1 = com.apple.android.music.storeapi.stores.CookieStore.CookieStoreTable.class
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.d r1 = r2.b(r1)
            java.lang.String r1 = r1.i()
            if (r1 != 0) goto L1a
            java.lang.String r1 = "unknown"
        L1a:
            java.lang.String r2 = ".json"
            java.lang.String r1 = r1.concat(r2)
            r0.<init>(r3, r1)
            jb.n r3 = p203jb.n.f61073a
            r3.getClass()
            r0.getAbsolutePath()
            java.lang.Class<com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable> r3 = com.apple.android.music.storeapi.stores.CookieStore.CookieStoreTable.class
            monitor-enter(r3)
            boolean r0 = r0.exists()     // Catch: java.lang.Throwable -> L34
            monitor-exit(r3)
            return r0
        L34:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public synchronized com.apple.android.music.storeapi.model.Cookie findCookieByName(java.lang.String r7, long r8) {
            r6 = this;
            monitor-enter(r6)
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r7, r0)     // Catch: java.lang.Throwable -> L34
            com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable r0 = r6.store     // Catch: java.lang.Throwable -> L34
            java.util.ArrayList r0 = r0.getCookies()     // Catch: java.lang.Throwable -> L34
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L34
        L10:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L34
            if (r1 == 0) goto L36
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L34
            r2 = r1
            com.apple.android.music.storeapi.model.Cookie r2 = (com.apple.android.music.storeapi.model.Cookie) r2     // Catch: java.lang.Throwable -> L34
            com.apple.android.music.storeapi.stores.CookieStore$Companion r3 = com.apple.android.music.storeapi.stores.CookieStore.Companion     // Catch: java.lang.Throwable -> L34
            long r4 = r2.getUserDsid()     // Catch: java.lang.Throwable -> L34
            boolean r3 = com.apple.android.music.storeapi.stores.CookieStore.Companion.access$bucketMatches(r3, r4, r8)     // Catch: java.lang.Throwable -> L34
            if (r3 == 0) goto L10
            java.lang.String r2 = r2.getName()     // Catch: java.lang.Throwable -> L34
            boolean r2 = kotlin.jvm.internal.l.c(r2, r7)     // Catch: java.lang.Throwable -> L34
            if (r2 == 0) goto L10
            goto L37
        L34:
            r7 = move-exception
            goto L3b
        L36:
            r1 = 0
        L37:
            com.apple.android.music.storeapi.model.Cookie r1 = (com.apple.android.music.storeapi.model.Cookie) r1     // Catch: java.lang.Throwable -> L34
            monitor-exit(r6)
            return r1
        L3b:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L34
            throw r7
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public synchronized java.lang.String getCookieForHttpHeader(java.lang.String r7, long r8, p308oi.p<? super java.lang.String, ? super java.lang.String, java.lang.Boolean> r10) {
            r6 = this;
            monitor-enter(r6)
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r7, r0)     // Catch: java.lang.Throwable -> L22
            java.util.Objects.toString(r10)     // Catch: java.lang.Throwable -> L22 java.lang.Exception -> L25
            java.util.List r7 = r6.getCookieListForHttpHeader(r7, r8, r10)     // Catch: java.lang.Throwable -> L22 java.lang.Exception -> L25
            r0 = r7
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Throwable -> L22 java.lang.Exception -> L25
            java.lang.String r1 = "; "
            com.apple.android.music.player2.A0 r4 = new com.apple.android.music.player2.A0     // Catch: java.lang.Throwable -> L22 java.lang.Exception -> L25
            r7 = 1
            r4.<init>(r7)     // Catch: java.lang.Throwable -> L22 java.lang.Exception -> L25
            r5 = 30
            r2 = 0
            r3 = 0
            java.lang.String r7 = p042bi.v.j0(r0, r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L22 java.lang.Exception -> L25
            monitor-exit(r6)
            return r7
        L22:
            r0 = move-exception
            r7 = r0
            goto L39
        L25:
            r0 = move-exception
            r7 = r0
            com.apple.android.music.storeapi.stores.migrators.StoreApiLogException r8 = new com.apple.android.music.storeapi.stores.migrators.StoreApiLogException     // Catch: java.lang.Throwable -> L22
            java.lang.String r9 = r7.getLocalizedMessage()     // Catch: java.lang.Throwable -> L22
            java.lang.String r10 = "getLocalizedMessage(...)"
            kotlin.jvm.internal.l.f(r9, r10)     // Catch: java.lang.Throwable -> L22
            r8.<init>(r9, r7)     // Catch: java.lang.Throwable -> L22
            com.apple.android.music.storeapi.stores.BaseStoreKt.reportThrowableToCrashlytics(r8)     // Catch: java.lang.Throwable -> L22
            throw r7     // Catch: java.lang.Throwable -> L22
        L39:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L22
            throw r7
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public synchronized java.lang.String getCookieForUser(java.lang.String r3, long r4) {
            r2 = this;
            monitor-enter(r2)
            java.lang.String r4 = "name"
            kotlin.jvm.internal.l.g(r3, r4)     // Catch: java.lang.Throwable -> L30
            com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable r4 = r2.store     // Catch: java.lang.Throwable -> L30
            java.util.ArrayList r4 = r4.getCookies()     // Catch: java.lang.Throwable -> L30
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L30
            r5.<init>()     // Catch: java.lang.Throwable -> L30
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L30
        L15:
            boolean r0 = r4.hasNext()     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto L32
            java.lang.Object r0 = r4.next()     // Catch: java.lang.Throwable -> L30
            r1 = r0
            com.apple.android.music.storeapi.model.Cookie r1 = (com.apple.android.music.storeapi.model.Cookie) r1     // Catch: java.lang.Throwable -> L30
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L30
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)     // Catch: java.lang.Throwable -> L30
            if (r1 == 0) goto L15
            r5.add(r0)     // Catch: java.lang.Throwable -> L30
            goto L15
        L30:
            r3 = move-exception
            goto L48
        L32:
            boolean r3 = r5.isEmpty()     // Catch: java.lang.Throwable -> L30
            if (r3 == 0) goto L3b
            monitor-exit(r2)
            r2 = 0
            return r2
        L3b:
            r3 = 0
            java.lang.Object r3 = r5.get(r3)     // Catch: java.lang.Throwable -> L30
            com.apple.android.music.storeapi.model.Cookie r3 = (com.apple.android.music.storeapi.model.Cookie) r3     // Catch: java.lang.Throwable -> L30
            java.lang.String r3 = r3.getValue()     // Catch: java.lang.Throwable -> L30
            monitor-exit(r2)
            return r3
        L48:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L30
            throw r3
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public synchronized java.util.List<com.apple.android.music.storeapi.model.Cookie> getCookieListForHttpHeader(java.lang.String r21, long r22, p308oi.p<? super java.lang.String, ? super java.lang.String, java.lang.Boolean> r24) {
            r20 = this;
            r1 = r20
            r2 = r22
            r0 = r24
            monitor-enter(r20)
            java.lang.String r4 = "url"
            r5 = r21
            kotlin.jvm.internal.l.g(r5, r4)     // Catch: java.lang.Throwable -> L51
            java.util.Objects.toString(r0)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            android.net.Uri r4 = android.net.Uri.parse(r5)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            java.lang.String r5 = r4.getHost()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            java.lang.String r6 = r4.getPath()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            java.lang.String r4 = r4.getScheme()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            java.lang.String r7 = "https"
            r8 = 1
            boolean r4 = Gj.w.y(r4, r7, r8)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable r7 = r1.store     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            java.util.ArrayList r7 = r7.getCookies()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            r9.<init>()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
        L37:
            boolean r10 = r7.hasNext()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            if (r10 == 0) goto Lca
            java.lang.Object r10 = r7.next()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            r11 = r10
            com.apple.android.music.storeapi.model.Cookie r11 = (com.apple.android.music.storeapi.model.Cookie) r11     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            boolean r12 = r11.getSecure()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            if (r12 == 0) goto L57
            boolean r12 = r11.getSecure()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            if (r12 != r4) goto Lc2
            goto L57
        L51:
            r0 = move-exception
            goto L16d
        L54:
            r0 = move-exception
            goto L15b
        L57:
            com.apple.android.music.storeapi.stores.CookieStore$Companion r12 = com.apple.android.music.storeapi.stores.CookieStore.Companion     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            long r14 = r11.getUserDsid()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            boolean r14 = com.apple.android.music.storeapi.stores.CookieStore.Companion.access$bucketMatches(r12, r14, r2)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            if (r14 != 0) goto L71
            long r14 = r11.getUserDsid()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            long r14 = com.apple.android.music.storeapi.stores.CookieStore.Companion.access$normalizeDsid(r12, r14)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            r16 = -1
            int r12 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r12 != 0) goto Lc2
        L71:
            long r14 = r11.getExpiration()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            r16 = 0
            int r12 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r12 == 0) goto L8e
            long r14 = r11.getExpiration()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            long r16 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            r12 = 1000(0x3e8, float:1.401E-42)
            r18 = r14
            long r13 = (long) r12     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            long r16 = r16 / r13
            int r12 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r12 < 0) goto Lc2
        L8e:
            if (r5 == 0) goto L99
            java.lang.String r12 = r11.getDomain()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            boolean r12 = Gj.w.x(r5, r12, r8)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            goto L9a
        L99:
            r12 = 0
        L9a:
            if (r12 == 0) goto Lc2
            if (r6 == 0) goto La7
            java.lang.String r12 = r11.getPath()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            boolean r12 = Gj.w.E(r6, r12, r8)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            goto La8
        La7:
            r12 = 0
        La8:
            if (r12 == 0) goto Lc2
            if (r0 == 0) goto Lc0
            java.lang.String r12 = r11.getName()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            java.lang.String r11 = r11.getValue()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            java.lang.Object r11 = r0.invoke(r12, r11)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            if (r11 == 0) goto Lc2
        Lc0:
            r13 = r8
            goto Lc3
        Lc2:
            r13 = 0
        Lc3:
            if (r13 == 0) goto L37
            r9.add(r10)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            goto L37
        Lca:
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            r0.<init>()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            java.util.Iterator r4 = r9.iterator()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
        Ld3:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            if (r5 == 0) goto L105
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            r6 = r5
            com.apple.android.music.storeapi.model.Cookie r6 = (com.apple.android.music.storeapi.model.Cookie) r6     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            ai.u r7 = new ai.u     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            java.lang.String r8 = r6.getDomain()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            java.lang.String r9 = r6.getName()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            java.lang.String r6 = r6.getPath()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            r7.<init>(r8, r9, r6)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            java.lang.Object r6 = r0.get(r7)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            if (r6 != 0) goto Lff
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            r6.<init>()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            r0.put(r7, r6)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
        Lff:
            java.util.List r6 = (java.util.List) r6     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            r6.add(r5)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            goto Ld3
        L105:
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            int r5 = r0.size()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
        L116:
            boolean r5 = r0.hasNext()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            if (r5 == 0) goto L159
            java.lang.Object r5 = r0.next()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            java.lang.Object r5 = r5.getValue()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            java.util.List r5 = (java.util.List) r5     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            r6 = r5
            java.lang.Iterable r6 = (java.lang.Iterable) r6     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
        L12f:
            boolean r7 = r6.hasNext()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            if (r7 == 0) goto L149
            java.lang.Object r7 = r6.next()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            r8 = r7
            com.apple.android.music.storeapi.model.Cookie r8 = (com.apple.android.music.storeapi.model.Cookie) r8     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            com.apple.android.music.storeapi.stores.CookieStore$Companion r9 = com.apple.android.music.storeapi.stores.CookieStore.Companion     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            long r10 = r8.getUserDsid()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            boolean r8 = com.apple.android.music.storeapi.stores.CookieStore.Companion.access$bucketMatches(r9, r10, r2)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            if (r8 == 0) goto L12f
            goto L14a
        L149:
            r7 = 0
        L14a:
            com.apple.android.music.storeapi.model.Cookie r7 = (com.apple.android.music.storeapi.model.Cookie) r7     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            if (r7 != 0) goto L155
            java.lang.Object r5 = p042bi.v.b0(r5)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            r7 = r5
            com.apple.android.music.storeapi.model.Cookie r7 = (com.apple.android.music.storeapi.model.Cookie) r7     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
        L155:
            r4.add(r7)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L54
            goto L116
        L159:
            monitor-exit(r20)
            return r4
        L15b:
            com.apple.android.music.storeapi.stores.migrators.StoreApiLogException r2 = new com.apple.android.music.storeapi.stores.migrators.StoreApiLogException     // Catch: java.lang.Throwable -> L51
            java.lang.String r3 = r0.getLocalizedMessage()     // Catch: java.lang.Throwable -> L51
            java.lang.String r4 = "getLocalizedMessage(...)"
            kotlin.jvm.internal.l.f(r3, r4)     // Catch: java.lang.Throwable -> L51
            r2.<init>(r3, r0)     // Catch: java.lang.Throwable -> L51
            com.apple.android.music.storeapi.stores.BaseStoreKt.reportThrowableToCrashlytics(r2)     // Catch: java.lang.Throwable -> L51
            throw r0     // Catch: java.lang.Throwable -> L51
        L16d:
            monitor-exit(r20)     // Catch: java.lang.Throwable -> L51
            throw r0
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public boolean loadJsonPreferenceFile() {
            r9 = this;
            java.lang.String r0 = "Content: "
            java.lang.Class<com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable> r1 = com.apple.android.music.storeapi.stores.CookieStore.CookieStoreTable.class
            r2 = 0
            java.lang.Class[] r3 = new java.lang.Class[r2]
            java.lang.reflect.Constructor r1 = r1.getDeclaredConstructor(r3)
            java.lang.Object[] r3 = new java.lang.Object[r2]
            java.lang.Object r1 = r1.newInstance(r3)
            lb.a r3 = Oc.c.h()
            java.io.File r3 = r3.i()
            java.io.File r4 = new java.io.File
            java.lang.Class<com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable> r5 = com.apple.android.music.storeapi.stores.CookieStore.CookieStoreTable.class
            kotlin.jvm.internal.H r6 = kotlin.jvm.internal.G.f62970a
            vi.d r5 = r6.b(r5)
            java.lang.String r5 = r5.i()
            if (r5 != 0) goto L2b
            java.lang.String r5 = "unknown"
        L2b:
            java.lang.String r6 = ".json"
            java.lang.String r5 = r5.concat(r6)
            r4.<init>(r3, r5)
            jb.n r3 = p203jb.n.f61073a
            r3.getClass()
            r4.getAbsolutePath()
            java.lang.Class<com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable> r3 = com.apple.android.music.storeapi.stores.CookieStore.CookieStoreTable.class
            monitor-enter(r3)
            boolean r5 = r4.exists()     // Catch: java.lang.Throwable -> L4b
            r6 = 1
            if (r5 != 0) goto L4d
            r4.getAbsolutePath()     // Catch: java.lang.Throwable -> L4b
            monitor-exit(r3)
            goto L72
        L4b:
            r9 = move-exception
            goto Lae
        L4d:
            java.nio.charset.Charset r5 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> La0
            java.lang.String r7 = "UTF_8"
            kotlin.jvm.internal.l.f(r5, r7)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> La0
            java.lang.String r5 = li.d.j(r4, r5)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> La0
            int r7 = r5.length()     // Catch: java.lang.Throwable -> L4b
            if (r7 != 0) goto L63
            r4.getAbsolutePath()     // Catch: java.lang.Throwable -> L4b
            monitor-exit(r3)
            goto L72
        L63:
            com.google.gson.Gson r7 = p203jb.n.c()     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L7a
            java.lang.Class<com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable> r8 = com.apple.android.music.storeapi.stores.CookieStore.CookieStoreTable.class
            java.lang.Object r0 = r7.fromJson(r5, r8)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L7a
            if (r0 != 0) goto L70
            goto L71
        L70:
            r1 = r0
        L71:
            monitor-exit(r3)
        L72:
            com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable r1 = (com.apple.android.music.storeapi.stores.CookieStore.CookieStoreTable) r1
            if (r1 == 0) goto L79
            r9.store = r1
            return r6
        L79:
            return r2
        L7a:
            r9 = move-exception
            jb.n r1 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> L4b
            java.lang.String r2 = "Failed to parse JSON"
            r1.getClass()     // Catch: java.lang.Throwable -> L4b
            p203jb.n.d(r2, r9, r4, r6, r5)     // Catch: java.lang.Throwable -> L4b
            java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L4b
            java.lang.String r0 = r0.concat(r5)     // Catch: java.lang.Throwable -> L4b
            r1.<init>(r0, r9)     // Catch: java.lang.Throwable -> L4b
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()     // Catch: java.lang.Throwable -> L4b
            r0.recordException(r1)     // Catch: java.lang.Throwable -> L4b
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()     // Catch: java.lang.Throwable -> L4b
            r0.sendUnsentReports()     // Catch: java.lang.Throwable -> L4b
            E.a.e(r4)     // Catch: java.lang.Throwable -> L4b
            throw r9     // Catch: java.lang.Throwable -> L4b
        La0:
            r9 = move-exception
            jb.n r0 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> L4b
            java.lang.String r1 = "Failed to read preferences file"
            r2 = 24
            p203jb.n.e(r0, r1, r9, r4, r2)     // Catch: java.lang.Throwable -> L4b
            E.a.e(r4)     // Catch: java.lang.Throwable -> L4b
            throw r9     // Catch: java.lang.Throwable -> L4b
        Lae:
            monitor-exit(r3)
            throw r9
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public synchronized void removeCookieByName(java.lang.String r3, long r4) {
            r2 = this;
            monitor-enter(r2)
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r3, r0)     // Catch: java.lang.Throwable -> L1b
            com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable r0 = r2.store     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L1d
            java.util.ArrayList r0 = r0.getCookies()     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L1d
            com.apple.android.music.storeapi.stores.c r1 = new com.apple.android.music.storeapi.stores.c     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L1d
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L1d
            boolean r3 = p042bi.s.K(r0, r1)     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L1d
            if (r3 == 0) goto L1f
            r2.save()     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L1d
            goto L1f
        L1b:
            r3 = move-exception
            goto L35
        L1d:
            r3 = move-exception
            goto L23
        L1f:
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L1d
            monitor-exit(r2)
            return
        L23:
            com.apple.android.music.storeapi.stores.migrators.StoreApiLogException r4 = new com.apple.android.music.storeapi.stores.migrators.StoreApiLogException     // Catch: java.lang.Throwable -> L1b
            java.lang.String r5 = r3.getLocalizedMessage()     // Catch: java.lang.Throwable -> L1b
            java.lang.String r0 = "getLocalizedMessage(...)"
            kotlin.jvm.internal.l.f(r5, r0)     // Catch: java.lang.Throwable -> L1b
            r4.<init>(r5, r3)     // Catch: java.lang.Throwable -> L1b
            com.apple.android.music.storeapi.stores.BaseStoreKt.reportThrowableToCrashlytics(r4)     // Catch: java.lang.Throwable -> L1b
            throw r3     // Catch: java.lang.Throwable -> L1b
        L35:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1b
            throw r3
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public void runMigration() {
            r3 = this;
            com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable r3 = r3.store     // Catch: java.lang.Exception -> L11
            com.apple.android.music.storeapi.stores.migrators.CookieStoreMigrator r0 = new com.apple.android.music.storeapi.stores.migrators.CookieStoreMigrator     // Catch: java.lang.Exception -> L11
            r0.<init>()     // Catch: java.lang.Exception -> L11
            java.util.ArrayList r0 = r0.convert()     // Catch: java.lang.Exception -> L11
            r3.setCookies(r0)     // Catch: java.lang.Exception -> L11
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L11
            return
        L11:
            r3 = move-exception
            com.apple.android.music.storeapi.stores.migrators.StoreApiLogException r0 = new com.apple.android.music.storeapi.stores.migrators.StoreApiLogException
            java.lang.String r1 = r3.getLocalizedMessage()
            java.lang.String r2 = "getLocalizedMessage(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r0.<init>(r1, r3)
            com.apple.android.music.storeapi.stores.BaseStoreKt.reportThrowableToCrashlytics(r0)
            throw r3
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public void saveJsonPreferenceFile() {
            r7 = this;
            com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable r7 = r7.store
            lb.a r0 = Oc.c.h()
            java.io.File r0 = r0.i()
            java.lang.Class<com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable> r1 = com.apple.android.music.storeapi.stores.CookieStore.CookieStoreTable.class
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.d r1 = r2.b(r1)
            java.lang.String r1 = r1.i()
            if (r1 != 0) goto L1a
            java.lang.String r1 = "unknown"
        L1a:
            java.lang.String r2 = ".json"
            java.lang.String r1 = r1.concat(r2)
            java.io.File r2 = new java.io.File
            r2.<init>(r0, r1)
            java.io.File r3 = new java.io.File
            java.lang.String r4 = ".tmp"
            java.lang.String r4 = A.c.d(r1, r4)
            r3.<init>(r0, r4)
            java.io.File r4 = new java.io.File
            java.lang.String r5 = ".bak"
            java.lang.String r1 = A.c.d(r1, r5)
            r4.<init>(r0, r1)
            jb.n r0 = p203jb.n.f61073a
            r0.getClass()
            r2.getAbsolutePath()
            java.lang.Class<com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable> r0 = com.apple.android.music.storeapi.stores.CookieStore.CookieStoreTable.class
            monitor-enter(r0)
            com.google.gson.Gson r1 = p203jb.n.c()     // Catch: java.lang.Throwable -> Laf
            java.lang.Class<com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable> r5 = com.apple.android.music.storeapi.stores.CookieStore.CookieStoreTable.class
            java.lang.String r7 = r1.toJson(r7, r5)     // Catch: java.lang.Throwable -> Laf
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> Lb8
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> Lb8
            kotlin.jvm.internal.l.d(r7)     // Catch: java.lang.Throwable -> Lb1
            java.nio.charset.Charset r5 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r6 = "UTF_8"
            kotlin.jvm.internal.l.f(r5, r6)     // Catch: java.lang.Throwable -> Lb1
            byte[] r7 = r7.getBytes(r5)     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r5 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r7, r5)     // Catch: java.lang.Throwable -> Lb1
            r1.write(r7)     // Catch: java.lang.Throwable -> Lb1
            java.io.FileDescriptor r7 = r1.getFD()     // Catch: java.lang.Throwable -> Lb1
            r7.sync()     // Catch: java.lang.Throwable -> Lb1
            kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lb1
            r1.close()     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> Lb8
            boolean r7 = r2.exists()     // Catch: java.lang.Throwable -> L87
            if (r7 == 0) goto L89
            p203jb.n.b(r2, r4)     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> L87
            goto L89
        L81:
            jb.n r7 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> L87
            r7.getClass()     // Catch: java.lang.Throwable -> L87
            goto L89
        L87:
            r7 = move-exception
            goto Lc6
        L89:
            jb.n r7 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L92
            r7.getClass()     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L92
            p203jb.n.a(r3, r2)     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L92
            goto L9f
        L92:
            r7 = move-exception
            jb.n r1 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> L87
            java.lang.String r2 = "Atomic move failed"
            r4 = 16
            p203jb.n.e(r1, r2, r7, r3, r4)     // Catch: java.lang.Throwable -> L87
            E.a.e(r3)     // Catch: java.lang.Throwable -> L87
        L9f:
            jb.n r7 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> Laf
            r7.getClass()     // Catch: java.lang.Throwable -> Laf
            java.nio.file.Path r7 = r3.toPath()     // Catch: java.lang.Throwable -> Laf
            java.nio.file.Files.deleteIfExists(r7)     // Catch: java.lang.Throwable -> Laf
            kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Laf
            monitor-exit(r0)
            return
        Laf:
            r7 = move-exception
            goto Ld3
        Lb1:
            r7 = move-exception
            throw r7     // Catch: java.lang.Throwable -> Lb3
        Lb3:
            r2 = move-exception
            Bd.c.g(r1, r7)     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> Lb8
            throw r2     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> Lb8
        Lb8:
            r7 = move-exception
            jb.n r1 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> L87
            java.lang.String r2 = "Failed to write temp file"
            r4 = 24
            p203jb.n.e(r1, r2, r7, r3, r4)     // Catch: java.lang.Throwable -> L87
            E.a.e(r3)     // Catch: java.lang.Throwable -> L87
            throw r7     // Catch: java.lang.Throwable -> L87
        Lc6:
            jb.n r1 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> Laf
            r1.getClass()     // Catch: java.lang.Throwable -> Laf
            java.nio.file.Path r1 = r3.toPath()     // Catch: java.lang.Throwable -> Laf
            java.nio.file.Files.deleteIfExists(r1)     // Catch: java.lang.Throwable -> Laf
            throw r7     // Catch: java.lang.Throwable -> Laf
        Ld3:
            monitor-exit(r0)
            throw r7
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public synchronized void setCookieFromHeaderValue(java.lang.String r7, long r8) {
            r6 = this;
            monitor-enter(r6)
            java.lang.String r0 = "cookieString"
            kotlin.jvm.internal.l.g(r7, r0)     // Catch: java.lang.Throwable -> L54
            com.apple.android.music.storeapi.stores.CookieStore$Companion r0 = com.apple.android.music.storeapi.stores.CookieStore.Companion     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            long r8 = com.apple.android.music.storeapi.stores.CookieStore.Companion.access$normalizeDsid(r0, r8)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            com.apple.android.music.storeapi.model.Cookie$Companion r0 = com.apple.android.music.storeapi.model.Cookie.Companion     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            java.util.List r7 = r0.fromCookieHeaderValue(r7, r8)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            java.util.Iterator r8 = r7.iterator()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            r9 = 0
        L17:
            r0 = r9
        L18:
            boolean r1 = r8.hasNext()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            if (r1 == 0) goto L58
            java.lang.Object r1 = r8.next()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            com.apple.android.music.storeapi.model.Cookie r1 = (com.apple.android.music.storeapi.model.Cookie) r1     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable r2 = r6.store     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            java.util.ArrayList r2 = r2.getCookies()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            Sb.F5 r3 = new Sb.F5     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            r4 = 10
            r3.<init>(r1, r4)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            boolean r2 = p042bi.s.K(r2, r3)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            r3 = 1
            if (r2 != 0) goto L3d
            if (r0 == 0) goto L3b
            goto L3d
        L3b:
            r0 = r9
            goto L3e
        L3d:
            r0 = r3
        L3e:
            com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable r2 = r6.store     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            java.util.ArrayList r2 = r2.getCookies()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            Z.k r4 = new Z.k     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            r5 = 7
            r4.<init>(r1, r5)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            boolean r1 = p042bi.s.K(r2, r4)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            if (r1 != 0) goto L52
            if (r0 == 0) goto L17
        L52:
            r0 = r3
            goto L18
        L54:
            r7 = move-exception
            goto Lc4
        L56:
            r7 = move-exception
            goto Lb2
        L58:
            java.lang.Iterable r7 = (java.lang.Iterable) r7     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            r8.<init>()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
        L63:
            boolean r9 = r7.hasNext()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            if (r9 == 0) goto L9a
            java.lang.Object r9 = r7.next()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            r1 = r9
            com.apple.android.music.storeapi.model.Cookie r1 = (com.apple.android.music.storeapi.model.Cookie) r1     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            java.lang.String r2 = r1.getValue()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            java.lang.CharSequence r2 = Gj.A.k0(r2)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            int r2 = r2.length()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            if (r2 <= 0) goto L63
            java.lang.String r1 = r1.getValue()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            java.lang.CharSequence r1 = Gj.A.k0(r1)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            java.lang.String r2 = "\"\""
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            if (r1 != 0) goto L63
            r8.add(r9)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            goto L63
        L9a:
            com.apple.android.music.storeapi.stores.CookieStore$CookieStoreTable r7 = r6.store     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            java.util.ArrayList r7 = r7.getCookies()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            r7.addAll(r8)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            if (r0 != 0) goto Lab
            int r7 = r8.size()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            if (r7 <= 0) goto Lae
        Lab:
            r6.save()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
        Lae:
            kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            monitor-exit(r6)
            return
        Lb2:
            com.apple.android.music.storeapi.stores.migrators.StoreApiLogException r8 = new com.apple.android.music.storeapi.stores.migrators.StoreApiLogException     // Catch: java.lang.Throwable -> L54
            java.lang.String r9 = r7.getLocalizedMessage()     // Catch: java.lang.Throwable -> L54
            java.lang.String r0 = "getLocalizedMessage(...)"
            kotlin.jvm.internal.l.f(r9, r0)     // Catch: java.lang.Throwable -> L54
            r8.<init>(r9, r7)     // Catch: java.lang.Throwable -> L54
            com.apple.android.music.storeapi.stores.BaseStoreKt.reportThrowableToCrashlytics(r8)     // Catch: java.lang.Throwable -> L54
            throw r7     // Catch: java.lang.Throwable -> L54
        Lc4:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L54
            throw r7
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public void setExplicitContentState(boolean r6, long r7) {
            r5 = this;
            java.lang.String r0 = "itre=1; path=/; domain=.itunes.apple.com"
            java.lang.String r1 = "itre=1; path=/; domain=.music.apple.com"
            java.lang.String r2 = "itre"
            r3 = 0
            int r3 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r3 > 0) goto Ld
            return
        Ld:
            if (r6 == 0) goto L16
            r5.setCookieFromHeaderValue(r0, r7)     // Catch: java.lang.Exception -> L1c
            r5.setCookieFromHeaderValue(r1, r7)     // Catch: java.lang.Exception -> L1c
            goto L19
        L16:
            r5.removeCookieByName(r2, r7)     // Catch: java.lang.Exception -> L1c
        L19:
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L1c
            return
        L1c:
            r5 = move-exception
            com.apple.android.music.storeapi.stores.migrators.StoreApiLogException r6 = new com.apple.android.music.storeapi.stores.migrators.StoreApiLogException
            java.lang.String r7 = r5.getLocalizedMessage()
            java.lang.String r8 = "getLocalizedMessage(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            r6.<init>(r7, r5)
            com.apple.android.music.storeapi.stores.BaseStoreKt.reportThrowableToCrashlytics(r6)
            throw r5
    }
}
