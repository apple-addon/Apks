package com.apple.android.music.storeapi.stores;

import ai.C8544u;
import android.net.Uri;
import bi.C10076o;
import bi.C10077p;
import bi.C10080s;
import bi.C10083v;
import com.apple.android.music.playback.model.PlaybackSource;
import com.apple.android.music.player2.C13908A0;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.storeapi.model.Cookie;
import com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface;
import com.apple.android.music.storeapi.stores.migrators.CookieStoreMigrator;
import com.apple.android.music.storeapi.stores.migrators.StoreApiLogException;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import li.C20405d;
import p000A.C0002c;
import p035Bd.C0354c;
import p056Cc.C0620a;
import p087E.C0911a;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p195J3.C2495e;
import p306Oc.C4446c;
import p389Sb.C5863F5;
import p517Z.C8037k;
import p713jb.C19489n;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 42\u00020\u00012\u00020\u0002:\u000245B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u001f\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0015JA\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u001a\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001f\u0010 J;\u0010!\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u001a\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t\u0018\u00010\u0019H\u0016¢\u0006\u0004\b!\u0010\"J\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b#\u0010$J!\u0010%\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010*\u001a\u00020\u0005H\u0016¢\u0006\u0004\b*\u0010\u0004R\u0014\u0010,\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u0010-R\u001c\u0010/\u001a\n .*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u00066"}, m26487d2 = {"Lcom/apple/android/music/storeapi/stores/CookieStore;", "Lcom/apple/android/music/storeapi/stores/BaseStore;", "Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;", "<init>", "()V", "", "dumpCookieStore", "normalizeDomains", "clearExpiredCookies", "", "existsJsonPreferenceFile", "()Z", "loadJsonPreferenceFile", "saveJsonPreferenceFile", "clearJsonPreferenceFile", "runMigration", "", "cookieString", "", AccountProperties.DSID, "setCookieFromHeaderValue", "(Ljava/lang/String;J)V", "name", "removeCookieByName", "url", "Lkotlin/Function2;", "cookieFilter", "", "Lcom/apple/android/music/storeapi/model/Cookie;", "getCookieListForHttpHeader", "(Ljava/lang/String;JLoi/p;)Ljava/util/List;", "findCookieByName", "(Ljava/lang/String;J)Lcom/apple/android/music/storeapi/model/Cookie;", "getCookieForHttpHeader", "(Ljava/lang/String;JLoi/p;)Ljava/lang/String;", "allCookiesForUser", "(J)Ljava/util/List;", "getCookieForUser", "(Ljava/lang/String;J)Ljava/lang/String;", "allow", "setExplicitContentState", "(ZJ)V", "clear", "(J)V", "dumpCookieStoreOnChanges", "Z", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;", "store", "Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;", "Companion", "CookieStoreTable", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CookieStore extends BaseStore implements CookieStoreInterface {
    public static final long ANONYMOUS_DSID = -1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean dumpCookieStoreOnChanges;
    private final String TAG = "CookieStore";
    private CookieStoreTable store = new CookieStoreTable();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, m26487d2 = {"Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;", "", "<init>", "()V", "ANONYMOUS_DSID", "", "normalizeDsid", AccountProperties.DSID, "bucketMatches", "", "cookieDsid", "queryDsid", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean bucketMatches(long cookieDsid, long queryDsid) {
            return normalizeDsid(cookieDsid) == normalizeDsid(queryDsid);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long normalizeDsid(long dsid) {
            if (dsid == 0) {
                return -1L;
            }
            return dsid;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, m26487d2 = {"Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;", "", "<init>", "()V", AccountProperties.Cookies, "Ljava/util/ArrayList;", "Lcom/apple/android/music/storeapi/model/Cookie;", "Lkotlin/collections/ArrayList;", "getCookies", "()Ljava/util/ArrayList;", "setCookies", "(Ljava/util/ArrayList;)V", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class CookieStoreTable {
        private ArrayList<Cookie> cookies = new ArrayList<>();

        public final ArrayList<Cookie> getCookies() {
            return this.cookies;
        }

        public final void setCookies(ArrayList<Cookie> arrayList) {
            C19981l.m26525g(arrayList, "<set-?>");
            this.cookies = arrayList;
        }
    }

    public CookieStore() {
        constructStore();
        normalizeDomains();
        clearExpiredCookies();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean clear$lambda$27(long j10, Cookie it) {
        C19981l.m26525g(it, "it");
        return INSTANCE.bucketMatches(it.getUserDsid(), j10);
    }

    private final void clearExpiredCookies() {
        if (C10080s.m14407K(this.store.getCookies(), new C0620a(9))) {
            save();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean clearExpiredCookies$lambda$26(Cookie it) {
        C19981l.m26525g(it, "it");
        return it.expired();
    }

    private final void dumpCookieStore() {
        if (this.dumpCookieStoreOnChanges) {
            Iterator<T> it = this.store.getCookies().iterator();
            while (it.hasNext()) {
                String.valueOf((Cookie) it.next());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getCookieForHttpHeader$lambda$15$lambda$14(Cookie cookie) {
        C19981l.m26525g(cookie, "cookie");
        return C2495e.m3980a(cookie.getName(), "=", cookie.getValue());
    }

    private final void normalizeDomains() {
        try {
            for (Cookie cookie : this.store.getCookies()) {
                cookie.setDomain(Cookie.INSTANCE.normalizeDomain(cookie.getDomain()));
            }
            ArrayList<Cookie> cookies = this.store.getCookies();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : cookies) {
                Cookie cookie2 = (Cookie) obj;
                List listM14390t = C10076o.m14390t(cookie2.getDomain(), cookie2.getName(), cookie2.getPath(), Long.valueOf(cookie2.getUserDsid()));
                Object arrayList = linkedHashMap.get(listM14390t);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(listM14390t, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            Collection collectionValues = linkedHashMap.values();
            ArrayList<Cookie> arrayList2 = new ArrayList();
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                C10080s.m14400D(C10083v.m14441W((List) it.next()), arrayList2);
            }
            for (Cookie cookie3 : arrayList2) {
                cookie3.getName();
                cookie3.getDomain();
                cookie3.getPath();
                cookie3.getUserDsid();
                cookie3.getExpiration();
            }
            CookieStoreTable cookieStoreTable = this.store;
            Collection collectionValues2 = linkedHashMap.values();
            ArrayList arrayList3 = new ArrayList(C10077p.m14397A(collectionValues2, 10));
            Iterator it2 = collectionValues2.iterator();
            while (it2.hasNext()) {
                arrayList3.add((Cookie) C10083v.m14456l0((List) it2.next()));
            }
            cookieStoreTable.setCookies(new ArrayList<>(arrayList3));
            save();
            this.store.getCookies().size();
        } catch (Exception unused) {
            dumpCookieStore();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeCookieByName$lambda$7$lambda$6(String str, long j10, Cookie it) {
        C19981l.m26525g(it, "it");
        return C19981l.m26521c(it.getName(), str) && INSTANCE.bucketMatches(it.getUserDsid(), j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setCookieFromHeaderValue$lambda$5$lambda$2(Cookie cookie, Cookie it) {
        C19981l.m26525g(it, "it");
        return INSTANCE.bucketMatches(it.getUserDsid(), cookie.getUserDsid()) && C19981l.m26521c(it.getDomain(), cookie.getDomain()) && C19981l.m26521c(it.getName(), cookie.getName()) && C19981l.m26521c(it.getPath(), cookie.getPath());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setCookieFromHeaderValue$lambda$5$lambda$3(Cookie cookie, Cookie it) {
        C19981l.m26525g(it, "it");
        if (INSTANCE.bucketMatches(it.getUserDsid(), cookie.getUserDsid()) && C19981l.m26521c(it.getDomain(), cookie.getDomain()) && C19981l.m26521c(it.getName(), cookie.getName()) && C19981l.m26521c(it.getPath(), cookie.getPath())) {
            return C1708A.m2880k0(cookie.getValue()).toString().length() == 0 || C19981l.m26521c(C1708A.m2880k0(cookie.getValue()).toString(), "\"\"");
        }
        return false;
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public synchronized List<Cookie> allCookiesForUser(long dsid) {
        ArrayList arrayList;
        try {
            ArrayList<Cookie> cookies = this.store.getCookies();
            arrayList = new ArrayList();
            for (Object obj : cookies) {
                Cookie cookie = (Cookie) obj;
                if (INSTANCE.bucketMatches(cookie.getUserDsid(), dsid) && !cookie.expired()) {
                    arrayList.add(obj);
                }
            }
        } catch (Exception e10) {
            String localizedMessage = e10.getLocalizedMessage();
            C19981l.m26524f(localizedMessage, "getLocalizedMessage(...)");
            BaseStoreKt.reportThrowableToCrashlytics(new StoreApiLogException(localizedMessage, e10));
            throw e10;
        }
        return arrayList;
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public synchronized void clear(final long dsid) {
        if (C10080s.m14407K(this.store.getCookies(), new InterfaceC21233l() { // from class: com.apple.android.music.storeapi.stores.b
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CookieStore.clear$lambda$27(dsid, (Cookie) obj));
            }
        })) {
            save();
        }
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public void clearJsonPreferenceFile() {
        File fileM26784i = C4446c.m6770h().m26784i();
        String strMo26515i = C19965G.f64588a.mo26494b(CookieStoreTable.class).mo26515i();
        if (strMo26515i == null) {
            strMo26515i = PlaybackSource.UNKNOWN;
        }
        File file = new File(fileM26784i, strMo26515i.concat(".json"));
        synchronized (CookieStoreTable.class) {
            file.delete();
        }
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public boolean existsJsonPreferenceFile() {
        boolean zExists;
        File fileM26784i = C4446c.m6770h().m26784i();
        String strMo26515i = C19965G.f64588a.mo26494b(CookieStoreTable.class).mo26515i();
        if (strMo26515i == null) {
            strMo26515i = PlaybackSource.UNKNOWN;
        }
        File file = new File(fileM26784i, strMo26515i.concat(".json"));
        C19489n.f62662a.getClass();
        file.getAbsolutePath();
        synchronized (CookieStoreTable.class) {
            zExists = file.exists();
        }
        return zExists;
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public synchronized Cookie findCookieByName(String name, long dsid) {
        Object next;
        try {
            C19981l.m26525g(name, "name");
            Iterator<T> it = this.store.getCookies().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Cookie cookie = (Cookie) next;
                if (INSTANCE.bucketMatches(cookie.getUserDsid(), dsid) && C19981l.m26521c(cookie.getName(), name)) {
                    break;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (Cookie) next;
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public synchronized String getCookieForHttpHeader(String url, long dsid, InterfaceC21237p<? super String, ? super String, Boolean> cookieFilter) {
        C19981l.m26525g(url, "url");
        try {
            Objects.toString(cookieFilter);
        } catch (Exception e10) {
            String localizedMessage = e10.getLocalizedMessage();
            C19981l.m26524f(localizedMessage, "getLocalizedMessage(...)");
            BaseStoreKt.reportThrowableToCrashlytics(new StoreApiLogException(localizedMessage, e10));
            throw e10;
        }
        return C10083v.m14454j0(getCookieListForHttpHeader(url, dsid, cookieFilter), "; ", null, null, new C13908A0(1), 30);
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public synchronized String getCookieForUser(String name, long dsid) {
        try {
            C19981l.m26525g(name, "name");
            ArrayList<Cookie> cookies = this.store.getCookies();
            ArrayList arrayList = new ArrayList();
            for (Object obj : cookies) {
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

    /* JADX WARN: Code duplicated, block: B:37:0x00c2  */
    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public synchronized List<Cookie> getCookieListForHttpHeader(String url, long dsid, InterfaceC21237p<? super String, ? super String, Boolean> cookieFilter) {
        ArrayList arrayList;
        Object next;
        boolean z10;
        try {
            C19981l.m26525g(url, "url");
            try {
                Objects.toString(cookieFilter);
                Uri uri = Uri.parse(url);
                String host = uri.getHost();
                String path = uri.getPath();
                boolean zM2980y = C1732w.m2980y(uri.getScheme(), "https", true);
                ArrayList<Cookie> cookies = this.store.getCookies();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : cookies) {
                    Cookie cookie = (Cookie) obj;
                    if (!cookie.getSecure() || cookie.getSecure() == zM2980y) {
                        Companion companion = INSTANCE;
                        if ((!companion.bucketMatches(cookie.getUserDsid(), dsid) && companion.normalizeDsid(cookie.getUserDsid()) != -1) || (cookie.getExpiration() != 0 && cookie.getExpiration() < System.currentTimeMillis() / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE))) {
                            z10 = false;
                        } else if (!(host != null ? C1732w.m2979x(host, cookie.getDomain(), true) : false)) {
                            z10 = false;
                        } else if ((path != null ? C1732w.m2973E(path, cookie.getPath(), true) : false) && (cookieFilter == null || cookieFilter.invoke(cookie.getName(), cookie.getValue()).booleanValue())) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        arrayList2.add(obj);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj2 : arrayList2) {
                    Cookie cookie2 = (Cookie) obj2;
                    C8544u c8544u = new C8544u(cookie2.getDomain(), cookie2.getName(), cookie2.getPath());
                    Object arrayList3 = linkedHashMap.get(c8544u);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        linkedHashMap.put(c8544u, arrayList3);
                    }
                    ((List) arrayList3).add(obj2);
                }
                arrayList = new ArrayList(linkedHashMap.size());
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    List list = (List) ((Map.Entry) it.next()).getValue();
                    Iterator it2 = list.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!INSTANCE.bucketMatches(((Cookie) next).getUserDsid(), dsid));
                    Cookie cookie3 = (Cookie) next;
                    if (cookie3 == null) {
                        cookie3 = (Cookie) C10083v.m14446b0(list);
                    }
                    arrayList.add(cookie3);
                }
            } catch (Exception e10) {
                String localizedMessage = e10.getLocalizedMessage();
                C19981l.m26524f(localizedMessage, "getLocalizedMessage(...)");
                BaseStoreKt.reportThrowableToCrashlytics(new StoreApiLogException(localizedMessage, e10));
                throw e10;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public boolean loadJsonPreferenceFile() throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance = CookieStoreTable.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        File fileM26784i = C4446c.m6770h().m26784i();
        String strMo26515i = C19965G.f64588a.mo26494b(CookieStoreTable.class).mo26515i();
        if (strMo26515i == null) {
            strMo26515i = PlaybackSource.UNKNOWN;
        }
        File file = new File(fileM26784i, strMo26515i.concat(".json"));
        C19489n.f62662a.getClass();
        file.getAbsolutePath();
        synchronized (CookieStoreTable.class) {
            try {
                if (file.exists()) {
                    try {
                        Charset UTF_8 = StandardCharsets.UTF_8;
                        C19981l.m26524f(UTF_8, "UTF_8");
                        String strM26884j = C20405d.m26884j(file, UTF_8);
                        if (strM26884j.length() == 0) {
                            file.getAbsolutePath();
                        } else {
                            try {
                                Object objFromJson = C19489n.m25845c().fromJson(strM26884j, (Class<Object>) CookieStoreTable.class);
                                if (objFromJson != null) {
                                    objNewInstance = objFromJson;
                                }
                            } catch (Exception e10) {
                                C19489n.f62662a.getClass();
                                C19489n.m25846d("Failed to parse JSON", e10, file, true, strM26884j);
                                FirebaseCrashlytics.getInstance().recordException(new RuntimeException("Content: ".concat(strM26884j), e10));
                                FirebaseCrashlytics.getInstance().sendUnsentReports();
                                C0911a.m1573e(file);
                                throw e10;
                            }
                        }
                    } catch (Exception e11) {
                        C19489n.m25847e(C19489n.f62662a, "Failed to read preferences file", e11, file, 24);
                        C0911a.m1573e(file);
                        throw e11;
                    }
                } else {
                    file.getAbsolutePath();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        CookieStoreTable cookieStoreTable = (CookieStoreTable) objNewInstance;
        if (cookieStoreTable == null) {
            return false;
        }
        this.store = cookieStoreTable;
        return true;
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public synchronized void removeCookieByName(final String name, final long dsid) {
        try {
            C19981l.m26525g(name, "name");
            try {
                if (C10080s.m14407K(this.store.getCookies(), new InterfaceC21233l() { // from class: com.apple.android.music.storeapi.stores.c
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(CookieStore.removeCookieByName$lambda$7$lambda$6(name, dsid, (Cookie) obj));
                    }
                })) {
                    save();
                }
                Unit unit = Unit.f64582a;
            } catch (Exception e10) {
                String localizedMessage = e10.getLocalizedMessage();
                C19981l.m26524f(localizedMessage, "getLocalizedMessage(...)");
                BaseStoreKt.reportThrowableToCrashlytics(new StoreApiLogException(localizedMessage, e10));
                throw e10;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public void runMigration() throws Exception {
        try {
            this.store.setCookies(new CookieStoreMigrator().convert());
            Unit unit = Unit.f64582a;
        } catch (Exception e10) {
            String localizedMessage = e10.getLocalizedMessage();
            C19981l.m26524f(localizedMessage, "getLocalizedMessage(...)");
            BaseStoreKt.reportThrowableToCrashlytics(new StoreApiLogException(localizedMessage, e10));
            throw e10;
        }
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public void saveJsonPreferenceFile() {
        CookieStoreTable cookieStoreTable = this.store;
        File fileM26784i = C4446c.m6770h().m26784i();
        String strMo26515i = C19965G.f64588a.mo26494b(CookieStoreTable.class).mo26515i();
        if (strMo26515i == null) {
            strMo26515i = PlaybackSource.UNKNOWN;
        }
        String strConcat = strMo26515i.concat(".json");
        File file = new File(fileM26784i, strConcat);
        File file2 = new File(fileM26784i, C0002c.m10d(strConcat, ".tmp"));
        File file3 = new File(fileM26784i, C0002c.m10d(strConcat, ".bak"));
        C19489n.f62662a.getClass();
        file.getAbsolutePath();
        synchronized (CookieStoreTable.class) {
            String json = C19489n.m25845c().toJson(cookieStoreTable, CookieStoreTable.class);
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        C19981l.m26522d(json);
                        Charset UTF_8 = StandardCharsets.UTF_8;
                        C19981l.m26524f(UTF_8, "UTF_8");
                        byte[] bytes = json.getBytes(UTF_8);
                        C19981l.m26524f(bytes, "getBytes(...)");
                        fileOutputStream.write(bytes);
                        fileOutputStream.getFD().sync();
                        Unit unit = Unit.f64582a;
                        fileOutputStream.close();
                        if (file.exists()) {
                            try {
                                C19489n.m25844b(file, file3);
                            } catch (Exception unused) {
                                C19489n.f62662a.getClass();
                            }
                            try {
                                C19489n.f62662a.getClass();
                                C19489n.m25843a(file2, file);
                            } catch (Exception e10) {
                                C19489n.m25847e(C19489n.f62662a, "Atomic move failed", e10, file2, 16);
                                C0911a.m1573e(file2);
                            }
                            C19489n.f62662a.getClass();
                            Files.deleteIfExists(file2.toPath());
                            Unit unit2 = Unit.f64582a;
                        } else {
                            C19489n.f62662a.getClass();
                            C19489n.m25843a(file2, file);
                            C19489n.f62662a.getClass();
                            Files.deleteIfExists(file2.toPath());
                            Unit unit3 = Unit.f64582a;
                        }
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            C0354c.m563g(fileOutputStream, th2);
                            throw th3;
                        }
                    }
                } catch (Exception e11) {
                    C19489n.m25847e(C19489n.f62662a, "Failed to write temp file", e11, file2, 24);
                    C0911a.m1573e(file2);
                    throw e11;
                }
            } catch (Throwable th4) {
                C19489n.f62662a.getClass();
                Files.deleteIfExists(file2.toPath());
                throw th4;
            }
            throw th;
        }
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public synchronized void setCookieFromHeaderValue(String cookieString, long dsid) {
        boolean z10;
        try {
            C19981l.m26525g(cookieString, "cookieString");
            try {
                List<Cookie> listFromCookieHeaderValue = Cookie.INSTANCE.fromCookieHeaderValue(cookieString, INSTANCE.normalizeDsid(dsid));
                Iterator<Cookie> it = listFromCookieHeaderValue.iterator();
                loop0: while (true) {
                    while (true) {
                        if (!it.hasNext()) {
                            break loop0;
                        }
                        Cookie next = it.next();
                        z10 = C10080s.m14407K(this.store.getCookies(), new C8037k(next, 7)) || (C10080s.m14407K(this.store.getCookies(), new C5863F5(next, 10)) || z10);
                    }
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : listFromCookieHeaderValue) {
                    Cookie cookie = (Cookie) obj;
                    if (C1708A.m2880k0(cookie.getValue()).toString().length() > 0 && !C19981l.m26521c(C1708A.m2880k0(cookie.getValue()).toString(), "\"\"")) {
                        arrayList.add(obj);
                    }
                }
                this.store.getCookies().addAll(arrayList);
                if (z10 || arrayList.size() > 0) {
                    save();
                }
                Unit unit = Unit.f64582a;
            } catch (Exception e10) {
                String localizedMessage = e10.getLocalizedMessage();
                C19981l.m26524f(localizedMessage, "getLocalizedMessage(...)");
                BaseStoreKt.reportThrowableToCrashlytics(new StoreApiLogException(localizedMessage, e10));
                throw e10;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public void setExplicitContentState(boolean allow, long dsid) throws Exception {
        if (dsid <= 0) {
            return;
        }
        try {
            if (allow) {
                setCookieFromHeaderValue("itre=1; path=/; domain=.itunes.apple.com", dsid);
                setCookieFromHeaderValue("itre=1; path=/; domain=.music.apple.com", dsid);
            } else {
                removeCookieByName("itre", dsid);
            }
            Unit unit = Unit.f64582a;
        } catch (Exception e10) {
            String localizedMessage = e10.getLocalizedMessage();
            C19981l.m26524f(localizedMessage, "getLocalizedMessage(...)");
            BaseStoreKt.reportThrowableToCrashlytics(new StoreApiLogException(localizedMessage, e10));
            throw e10;
        }
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface
    public synchronized void clear() {
        this.store.getCookies().clear();
        save();
    }
}
