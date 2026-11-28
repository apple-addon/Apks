package com.apple.android.music.storeapi.model;

import Gj.A;
import J3.B;
import android.net.Uri;
import com.apple.android.music.storeapi.modelprivate.BagKey;
import com.apple.android.music.storeapi.modelprivate.Headers;
import com.google.android.gms.internal.measurement.C4609h0;
import com.google.gson.Gson;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p042bi.n;
import p042bi.v;
import p042bi.y;
import p169hi.a;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001?B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0007H\u0002JA\u0010!\u001a\u0004\u0018\u0001H\"\"\u0004\b\u0000\u0010\"2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010$\u001a\u0004\u0018\u0001H\"2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030&H\u0002¢\u0006\u0002\u0010'J!\u0010!\u001a\u0002H\"\"\u0004\b\u0000\u0010\"2\u0006\u0010$\u001a\u0002H\"2\u0006\u0010(\u001a\u00020\u0003¢\u0006\u0002\u0010)J'\u0010!\u001a\u0002H\"\"\u0004\b\u0000\u0010\"2\u0006\u0010$\u001a\u0002H\"2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030&¢\u0006\u0002\u0010*J\u0010\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020\u0003J'\u0010.\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010$\u001a\u00020\u00032\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030&H\u0007¢\u0006\u0002\u0010/J!\u00100\u001a\u0002012\u0006\u0010$\u001a\u0002012\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030&¢\u0006\u0002\u00102J\u0010\u00103\u001a\u0004\u0018\u00010\u00032\u0006\u0010-\u001a\u00020\u0003J\u0016\u00104\u001a\u0002012\u0006\u0010-\u001a\u00020\u00032\u0006\u0010$\u001a\u000201J\u000e\u00105\u001a\u0002062\u0006\u0010-\u001a\u00020\u0003J&\u00107\u001a\u000e\u0012\u0004\u0012\u0002H\"\u0012\u0004\u0012\u0002H80\u0007\"\u0004\b\u0000\u0010\"\"\u0004\b\u0001\u001082\u0006\u0010-\u001a\u00020\u0003J\u0006\u00109\u001a\u000206J\u000e\u0010:\u001a\u0002062\u0006\u0010;\u001a\u00020<J\u0006\u0010=\u001a\u00020\u0000J\b\u0010>\u001a\u00020\u0003H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u001a\u0010\u0017\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u0005R\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006@"}, d2 = {"Lcom/apple/android/music/storeapi/model/Bag;", "", "json", "", "<init>", "(Ljava/lang/String;)V", "rawModel", "", "source", "Lcom/apple/android/music/storeapi/model/Bag$Source;", "getSource", "()Lcom/apple/android/music/storeapi/model/Bag$Source;", "setSource", "(Lcom/apple/android/music/storeapi/model/Bag$Source;)V", "maxAge", "", "getMaxAge", "()J", "setMaxAge", "(J)V", "accountIdentifier", "getAccountIdentifier", "setAccountIdentifier", "storeFrontIdentifier", "getStoreFrontIdentifier", "()Ljava/lang/String;", "setStoreFrontIdentifier", "varyHeaders", "Lcom/apple/android/music/storeapi/modelprivate/Headers;", "getVaryHeaders", "()Lcom/apple/android/music/storeapi/modelprivate/Headers;", "setVaryHeaders", "(Lcom/apple/android/music/storeapi/modelprivate/Headers;)V", "valueFromPath", "T", "model", "defaultValue", "keys", "", "(Ljava/util/Map;Ljava/lang/Object;[Ljava/lang/String;)Ljava/lang/Object;", "path", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;", "(Ljava/lang/Object;[Ljava/lang/String;)Ljava/lang/Object;", "uriFromPath", "Landroid/net/Uri;", "key", "urlFromPath", "(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;", "intFromPath", "", "(I[Ljava/lang/String;)I", "urlFromKey", "intFromKey", "containsKey", "", "dictionaryValueForKey", "U", "expired", "equals", "other", "Lcom/apple/android/music/storeapi/modelprivate/BagKey;", "clone", "toString", "Source", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Bag {
    private long accountIdentifier;
    private String json;
    private long maxAge;
    private Map<String, ? extends Object> rawModel;
    private Source source;
    private String storeFrontIdentifier;
    private Headers varyHeaders;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/storeapi/model/Bag$Source;", "", "<init>", "(Ljava/lang/String;I)V", "Empty", "Network", "Cache", "NetworkInFlight", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Source {
        Empty,
        Network,
        Cache,
        NetworkInFlight;

        private static final /* synthetic */ a $ENTRIES = C4609h0.e(values());

        public static a<Source> getEntries() {
            return $ENTRIES;
        }
    }

    public Bag(String json) {
        l.g(json, "json");
        this.source = Source.Empty;
        this.storeFrontIdentifier = "";
        this.varyHeaders = new Headers();
        this.json = json;
    }

    private final Map<String, Object> rawModel() {
        if (this.rawModel == null) {
            this.rawModel = (Map) new Gson().fromJson(this.json, (Type) Map.class);
        }
        Map<String, ? extends Object> map = this.rawModel;
        l.d(map);
        return map;
    }

    public static /* synthetic */ String urlFromPath$default(Bag bag, String str, String[] strArr, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        return bag.urlFromPath(str, strArr);
    }

    private final <T> T valueFromPath(Map<String, ? extends Object> model, T defaultValue, String[] keys) {
        String str = (String) n.Q(keys);
        if (!model.containsKey(str)) {
            return defaultValue;
        }
        if (keys.length == 1) {
            return (T) model.get(str);
        }
        if (model.get(str) instanceof ArrayList) {
            Object obj = model.get(str);
            l.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            return (T) v.b0((List) obj);
        }
        Object obj2 = model.get(str);
        l.e(obj2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
        return (T) valueFromPath((Map) obj2, defaultValue, (String[]) C5335f0.n(keys, 1, keys.length));
    }

    public final Bag clone() {
        String str = this.json;
        if (str == null) {
            str = "";
        }
        Bag bag = new Bag(str);
        bag.maxAge = this.maxAge;
        bag.varyHeaders = this.varyHeaders;
        bag.source = this.source;
        bag.json = this.json;
        bag.storeFrontIdentifier = this.storeFrontIdentifier;
        bag.accountIdentifier = this.accountIdentifier;
        bag.rawModel = this.rawModel;
        return bag;
    }

    public final boolean containsKey(String key) {
        l.g(key, "key");
        return rawModel().containsKey(key);
    }

    public final <T, U> Map<T, U> dictionaryValueForKey(String key) {
        l.g(key, "key");
        Object obj = rawModel().get(key);
        Map<T, U> map = obj instanceof Map ? (Map) obj : null;
        return map == null ? y.f36259a : map;
    }

    public final boolean equals(BagKey other) {
        l.g(other, "other");
        return l.c(BagKey.INSTANCE.fromBag(this), other);
    }

    public final boolean expired() {
        return System.currentTimeMillis() > this.maxAge;
    }

    public final long getAccountIdentifier() {
        return this.accountIdentifier;
    }

    public final long getMaxAge() {
        return this.maxAge;
    }

    public final Source getSource() {
        return this.source;
    }

    public final String getStoreFrontIdentifier() {
        return this.storeFrontIdentifier;
    }

    public final Headers getVaryHeaders() {
        return this.varyHeaders;
    }

    public final int intFromKey(String key, int defaultValue) {
        l.g(key, "key");
        return intFromPath(defaultValue, new String[]{key});
    }

    public final int intFromPath(int defaultValue, String[] keys) {
        l.g(keys, "keys");
        return ((Number) valueFromPath(Integer.valueOf(defaultValue), keys)).intValue();
    }

    public final void setAccountIdentifier(long j10) {
        this.accountIdentifier = j10;
    }

    public final void setMaxAge(long j10) {
        this.maxAge = j10;
    }

    public final void setSource(Source source) {
        l.g(source, "<set-?>");
        this.source = source;
    }

    public final void setStoreFrontIdentifier(String str) {
        l.g(str, "<set-?>");
        this.storeFrontIdentifier = str;
    }

    public final void setVaryHeaders(Headers headers) {
        l.g(headers, "<set-?>");
        this.varyHeaders = headers;
    }

    public String toString() {
        Object objL0 = v.l0(A.a0(super.toString(), new String[]{"@"}, 6));
        Source source = this.source;
        long j10 = this.accountIdentifier;
        String str = this.storeFrontIdentifier;
        long j11 = this.maxAge;
        Headers headers = this.varyHeaders;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(objL0);
        sb2.append(" source=");
        sb2.append(source);
        sb2.append(" dsid=");
        sb2.append(j10);
        sb2.append(" sf=");
        sb2.append(str);
        B.c(sb2, " maxAge=", j11, " varryHeaders=");
        sb2.append(headers);
        return sb2.toString();
    }

    public final Uri uriFromPath(String key) {
        Uri uri;
        l.g(key, "key");
        String str = (String) valueFromPath((Object) null, key);
        try {
            uri = Uri.parse(str != null ? BagConfigKt.replaceCookie(str) : null);
        } catch (Exception unused) {
            uri = null;
        }
        if (uri == null) {
            return null;
        }
        return uri;
    }

    public final String urlFromKey(String key) {
        l.g(key, "key");
        String str = (String) valueFromPath(rawModel(), null, new String[]{key});
        if (str != null) {
            return BagConfigKt.replaceCookie(str);
        }
        return null;
    }

    public final String urlFromPath(String[] keys) {
        l.g(keys, "keys");
        return urlFromPath$default(this, null, keys, 1, null);
    }

    public final String urlFromPath(String defaultValue, String[] keys) {
        l.g(defaultValue, "defaultValue");
        l.g(keys, "keys");
        return BagConfigKt.replaceCookie((String) valueFromPath(defaultValue, keys));
    }

    public final <T> T valueFromPath(T defaultValue, String path) {
        l.g(path, "path");
        T t9 = (T) valueFromPath(rawModel(), defaultValue, (String[]) A.a0(path, new String[]{"/"}, 6).toArray(new String[0]));
        return t9 == null ? defaultValue : t9;
    }

    public final <T> T valueFromPath(T defaultValue, String[] keys) {
        l.g(keys, "keys");
        T t9 = (T) valueFromPath(rawModel(), defaultValue, keys);
        return t9 == null ? defaultValue : t9;
    }
}
