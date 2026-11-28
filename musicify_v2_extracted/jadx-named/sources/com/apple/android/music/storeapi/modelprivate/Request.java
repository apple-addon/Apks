package com.apple.android.music.storeapi.modelprivate;

import android.net.Uri;
import bi.C10055G;
import bi.C10077p;
import bi.C10083v;
import bi.C10086y;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010!\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0002MNB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010L\u001a\u00020 R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR&\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010(\"\u0004\b-\u0010*R\u001a\u0010.\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010(\"\u0004\b0\u0010*R\u001a\u00101\u001a\u000202X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001a\u00107\u001a\u000202X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00104\"\u0004\b9\u00106R\u001a\u0010:\u001a\u000202X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u00104\"\u0004\b<\u00106R\u001a\u0010=\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010(\"\u0004\b?\u0010*R&\u0010@\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\"\"\u0004\bB\u0010$R \u0010C\u001a\b\u0012\u0004\u0012\u00020 0DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001a\u0010I\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010(\"\u0004\bK\u0010*¨\u0006O"}, m26487d2 = {"Lcom/apple/android/music/storeapi/modelprivate/Request;", "", "builder", "Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;", "<init>", "(Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;)V", "uri", "Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "setUri", "(Landroid/net/Uri;)V", "headers", "Lcom/apple/android/music/storeapi/modelprivate/Headers;", "getHeaders", "()Lcom/apple/android/music/storeapi/modelprivate/Headers;", "setHeaders", "(Lcom/apple/android/music/storeapi/modelprivate/Headers;)V", TtmlNode.TAG_BODY, "", "getBody", "()[B", "setBody", "([B)V", "method", "Lcom/apple/android/music/storeapi/modelprivate/Request$Method;", "getMethod", "()Lcom/apple/android/music/storeapi/modelprivate/Request$Method;", "setMethod", "(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V", "params", "", "", "getParams", "()Ljava/util/Map;", "setParams", "(Ljava/util/Map;)V", "streamMode", "", "getStreamMode", "()Z", "setStreamMode", "(Z)V", "shouldCache", "getShouldCache", "setShouldCache", "enforceIdmsOidPinning", "getEnforceIdmsOidPinning", "setEnforceIdmsOidPinning", "readTimeout", "", "getReadTimeout", "()I", "setReadTimeout", "(I)V", "writeTimeout", "getWriteTimeout", "setWriteTimeout", "connectTimeout", "getConnectTimeout", "setConnectTimeout", "followRedirects", "getFollowRedirects", "setFollowRedirects", "tagger", "getTagger", "setTagger", "extraCookies", "", "getExtraCookies", "()Ljava/util/List;", "setExtraCookies", "(Ljava/util/List;)V", "includeDefaultCookies", "getIncludeDefaultCookies", "setIncludeDefaultCookies", "urlWithParams", "Method", "Builder", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class Request {
    private byte[] body;
    private int connectTimeout;
    private boolean enforceIdmsOidPinning;
    private List<String> extraCookies;
    private boolean followRedirects;
    private Headers headers;
    private boolean includeDefaultCookies;
    private Method method;
    private Map<String, String> params;
    private int readTimeout;
    private boolean shouldCache;
    private boolean streamMode;
    private Map<String, Object> tagger;
    private Uri uri;
    private int writeTimeout;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u00107\u001a\u0004\u0018\u00010\u0005J\u000e\u00108\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u00109\u001a\u00020:J\u0016\u0010;\u001a\u00020\u00002\u0006\u0010<\u001a\u00020\b2\u0006\u0010=\u001a\u00020\bJ\u001a\u0010>\u001a\u00020\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0?J\u0012\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007J\u000e\u0010A\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010B\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\b2\u0006\u0010D\u001a\u00020\bJ\u001c\u0010E\u001a\u00020\u00002\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010?J\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0?J\u000e\u0010F\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\rJ\u0017\u0010F\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0002\bGJ\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u0000J\u000e\u0010H\u001a\u00020\u00002\u0006\u0010I\u001a\u00020\u000fJ\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010J\u001a\u00020\u000fJ\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010K\u001a\u00020\u001bJ\u000e\u0010\"\u001a\u00020\u00002\u0006\u0010K\u001a\u00020\u001bJ\u000e\u0010%\u001a\u00020\u00002\u0006\u0010K\u001a\u00020\u001bJ\u000e\u0010&\u001a\u00020\u00002\u0006\u0010L\u001a\u00020\u000fJ\u0016\u0010)\u001a\u00020\u00002\u0006\u0010<\u001a\u00020\b2\u0006\u0010=\u001a\u00020\u0001J\u000e\u0010M\u001a\u00020\u00002\u0006\u0010N\u001a\u00020\bJ\u000e\u00104\u001a\u00020\u00002\u0006\u0010O\u001a\u00020\u000fJ\u000e\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u001a\u0010\u0017\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR\u001a\u0010#\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001fR\u001a\u0010&\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0011\"\u0004\b(\u0010\u0013R&\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R \u0010.\u001a\b\u0012\u0004\u0012\u00020\b0/X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u00104\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0011\"\u0004\b6\u0010\u0013¨\u0006S"}, m26487d2 = {"Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;", "", "<init>", "()V", "uri", "Landroid/net/Uri;", "headers", "", "", "method", "Lcom/apple/android/music/storeapi/modelprivate/Request$Method;", "params", TtmlNode.TAG_BODY, "", "streamMode", "", "getStreamMode", "()Z", "setStreamMode", "(Z)V", "shouldCache", "getShouldCache", "setShouldCache", "enforceIdmsOidPinning", "getEnforceIdmsOidPinning", "setEnforceIdmsOidPinning", "readTimeout", "", "getReadTimeout", "()I", "setReadTimeout", "(I)V", "writeTimeout", "getWriteTimeout", "setWriteTimeout", "connectTimeout", "getConnectTimeout", "setConnectTimeout", "followRedirects", "getFollowRedirects", "setFollowRedirects", "tagger", "getTagger", "()Ljava/util/Map;", "setTagger", "(Ljava/util/Map;)V", "extraCookies", "", "getExtraCookies", "()Ljava/util/List;", "setExtraCookies", "(Ljava/util/List;)V", "includeDefaultCookies", "getIncludeDefaultCookies", "setIncludeDefaultCookies", "getUri", "setUri", "build", "Lcom/apple/android/music/storeapi/modelprivate/Request;", "addHeader", "key", "value", "addHeaders", "", "getHeaders", "setMethod", "setParam", "paramName", "paramValue", "addParams", "setBody", "setBodyOptional", "enableCache", "cache", "enforce", "timeout", "follow", "setPerRequestCookie", "cookie", "include", "assignFrom", "", "requestBuilder", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Builder {
        private int connectTimeout;
        private boolean enforceIdmsOidPinning;
        private int readTimeout;
        private boolean shouldCache;
        private boolean streamMode;
        private Uri uri;
        private int writeTimeout;
        private final Map<String, String> headers = new LinkedHashMap();
        private Method method = Method.GET;
        private Map<String, String> params = new LinkedHashMap();
        private byte[] body = new byte[0];
        private boolean followRedirects = true;
        private Map<String, Object> tagger = new LinkedHashMap();
        private List<String> extraCookies = new ArrayList();
        private boolean includeDefaultCookies = true;

        public final Builder addHeader(String key, String value) {
            C19981l.m26525g(key, "key");
            C19981l.m26525g(value, "value");
            this.headers.put(key, value);
            return this;
        }

        public final Builder addHeaders(Map<String, String> headers) {
            C19981l.m26525g(headers, "headers");
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                addHeader(entry.getKey(), entry.getValue());
            }
            return this;
        }

        public final Builder addParams(Map<String, String> params) {
            if (params != null) {
                for (Map.Entry<String, String> entry : params.entrySet()) {
                    setParam(entry.getKey(), entry.getValue());
                }
            }
            return this;
        }

        public final void assignFrom(Builder requestBuilder) {
            C19981l.m26525g(requestBuilder, "requestBuilder");
            this.uri = requestBuilder.uri;
            this.method = requestBuilder.method;
            this.headers.clear();
            this.headers.putAll(requestBuilder.headers);
            this.params.clear();
            this.params.putAll(requestBuilder.params);
            this.body = requestBuilder.body;
            this.streamMode = requestBuilder.streamMode;
            this.shouldCache = requestBuilder.shouldCache;
            this.enforceIdmsOidPinning = requestBuilder.enforceIdmsOidPinning;
            this.readTimeout = requestBuilder.readTimeout;
            this.writeTimeout = requestBuilder.writeTimeout;
            this.connectTimeout = requestBuilder.connectTimeout;
            this.followRedirects = requestBuilder.followRedirects;
            this.tagger = requestBuilder.tagger;
            this.extraCookies = requestBuilder.extraCookies;
            this.includeDefaultCookies = requestBuilder.includeDefaultCookies;
        }

        /* JADX INFO: renamed from: body, reason: from getter */
        public final byte[] getBody() {
            return this.body;
        }

        public final Request build() {
            return new Request(this);
        }

        public final Builder enableCache(boolean cache) {
            this.shouldCache = cache;
            return this;
        }

        public final Builder enforceIdmsOidPinning(boolean enforce) {
            this.enforceIdmsOidPinning = enforce;
            return this;
        }

        public final Builder followRedirects(boolean follow) {
            this.followRedirects = follow;
            return this;
        }

        public final int getConnectTimeout() {
            return this.connectTimeout;
        }

        public final boolean getEnforceIdmsOidPinning() {
            return this.enforceIdmsOidPinning;
        }

        public final List<String> getExtraCookies() {
            return this.extraCookies;
        }

        public final boolean getFollowRedirects() {
            return this.followRedirects;
        }

        public final Map<String, String> getHeaders() {
            return this.headers;
        }

        public final boolean getIncludeDefaultCookies() {
            return this.includeDefaultCookies;
        }

        public final int getReadTimeout() {
            return this.readTimeout;
        }

        public final boolean getShouldCache() {
            return this.shouldCache;
        }

        public final boolean getStreamMode() {
            return this.streamMode;
        }

        public final Map<String, Object> getTagger() {
            return this.tagger;
        }

        public final Uri getUri() {
            return this.uri;
        }

        public final int getWriteTimeout() {
            return this.writeTimeout;
        }

        public final Builder includeDefaultCookies(boolean include) {
            this.includeDefaultCookies = include;
            return this;
        }

        /* JADX INFO: renamed from: method, reason: from getter */
        public final Method getMethod() {
            return this.method;
        }

        public final Map<String, String> params() {
            return this.params;
        }

        public final Builder setBody(byte[] body) {
            C19981l.m26525g(body, "body");
            this.body = body;
            return this;
        }

        public final Builder setBodyOptional(byte[] body) {
            if (body != null) {
                setBody(body);
            }
            return this;
        }

        /* JADX INFO: renamed from: setConnectTimeout, reason: collision with other method in class */
        public final void m32469setConnectTimeout(int i10) {
            this.connectTimeout = i10;
        }

        public final void setEnforceIdmsOidPinning(boolean z10) {
            this.enforceIdmsOidPinning = z10;
        }

        public final void setExtraCookies(List<String> list) {
            C19981l.m26525g(list, "<set-?>");
            this.extraCookies = list;
        }

        public final void setFollowRedirects(boolean z10) {
            this.followRedirects = z10;
        }

        public final void setIncludeDefaultCookies(boolean z10) {
            this.includeDefaultCookies = z10;
        }

        public final Builder setMethod(Method method) {
            C19981l.m26525g(method, "method");
            this.method = method;
            return this;
        }

        public final Builder setParam(String paramName, String paramValue) {
            C19981l.m26525g(paramName, "paramName");
            C19981l.m26525g(paramValue, "paramValue");
            this.params.put(paramName, paramValue);
            return this;
        }

        public final Builder setPerRequestCookie(String cookie) {
            C19981l.m26525g(cookie, "cookie");
            this.extraCookies.add(cookie);
            return this;
        }

        /* JADX INFO: renamed from: setReadTimeout, reason: collision with other method in class */
        public final void m32470setReadTimeout(int i10) {
            this.readTimeout = i10;
        }

        public final void setShouldCache(boolean z10) {
            this.shouldCache = z10;
        }

        public final void setStreamMode(boolean z10) {
            this.streamMode = z10;
        }

        public final void setTagger(Map<String, Object> map) {
            C19981l.m26525g(map, "<set-?>");
            this.tagger = map;
        }

        public final Builder setUri(Uri uri) {
            Map<? extends String, ? extends String> linkedHashMap;
            C19981l.m26525g(uri, "uri");
            Map<String, String> map = this.params;
            String encodedQuery = uri.getEncodedQuery();
            if (encodedQuery != null) {
                List listM2870a0 = C1708A.m2870a0(encodedQuery, new String[]{"&"}, 6);
                int iM14317n = C10055G.m14317n(C10077p.m14397A(listM2870a0, 10));
                if (iM14317n < 16) {
                    iM14317n = 16;
                }
                linkedHashMap = new LinkedHashMap<>(iM14317n);
                Iterator it = listM2870a0.iterator();
                while (it.hasNext()) {
                    List listM2870a1 = C1708A.m2870a0((String) it.next(), new String[]{"="}, 6);
                    Pair pair = new Pair((String) C10083v.m14446b0(listM2870a1), listM2870a1.size() > 1 ? (String) listM2870a1.get(1) : "");
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
            } else {
                linkedHashMap = C10086y.f36820a;
            }
            map.putAll(linkedHashMap);
            this.uri = uri.buildUpon().clearQuery().build();
            return this;
        }

        /* JADX INFO: renamed from: setWriteTimeout, reason: collision with other method in class */
        public final void m32471setWriteTimeout(int i10) {
            this.writeTimeout = i10;
        }

        public final Builder streamMode() {
            this.streamMode = true;
            return this;
        }

        public final Builder tagger(String key, Object value) {
            C19981l.m26525g(key, "key");
            C19981l.m26525g(value, "value");
            this.tagger.put(key, value);
            return this;
        }

        public final Builder setConnectTimeout(int timeout) {
            this.connectTimeout = timeout;
            return this;
        }

        public final Builder setReadTimeout(int timeout) {
            this.readTimeout = timeout;
            return this;
        }

        public final Builder setWriteTimeout(int timeout) {
            this.writeTimeout = timeout;
            return this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m26487d2 = {"Lcom/apple/android/music/storeapi/modelprivate/Request$Method;", "", "<init>", "(Ljava/lang/String;I)V", "GET", "POST", "Connect", "Delete", "Head", "Options", "Patch", "Put", "Trace", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum Method {
        GET,
        POST,
        Connect,
        Delete,
        Head,
        Options,
        Patch,
        Put,
        Trace;

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        public static InterfaceC18961a<Method> getEntries() {
            return $ENTRIES;
        }
    }

    public Request(Builder builder) {
        C19981l.m26525g(builder, "builder");
        this.headers = new Headers();
        this.body = new byte[0];
        this.method = Method.GET;
        this.params = new LinkedHashMap();
        this.followRedirects = true;
        this.tagger = new LinkedHashMap();
        this.extraCookies = new ArrayList();
        this.includeDefaultCookies = true;
        this.uri = builder.getUri();
        this.headers.putAllSingle(builder.getHeaders());
        this.method = builder.getMethod();
        this.params.putAll(builder.params());
        this.body = builder.getBody();
        this.streamMode = builder.getStreamMode();
        this.shouldCache = builder.getShouldCache();
        this.enforceIdmsOidPinning = builder.getEnforceIdmsOidPinning();
        this.readTimeout = builder.getReadTimeout();
        this.writeTimeout = builder.getWriteTimeout();
        this.connectTimeout = builder.getConnectTimeout();
        this.followRedirects = builder.getFollowRedirects();
        this.tagger = builder.getTagger();
        this.extraCookies = builder.getExtraCookies();
        this.includeDefaultCookies = builder.getIncludeDefaultCookies();
    }

    public final byte[] getBody() {
        return this.body;
    }

    public final int getConnectTimeout() {
        return this.connectTimeout;
    }

    public final boolean getEnforceIdmsOidPinning() {
        return this.enforceIdmsOidPinning;
    }

    public final List<String> getExtraCookies() {
        return this.extraCookies;
    }

    public final boolean getFollowRedirects() {
        return this.followRedirects;
    }

    public final Headers getHeaders() {
        return this.headers;
    }

    public final boolean getIncludeDefaultCookies() {
        return this.includeDefaultCookies;
    }

    public final Method getMethod() {
        return this.method;
    }

    public final Map<String, String> getParams() {
        return this.params;
    }

    public final int getReadTimeout() {
        return this.readTimeout;
    }

    public final boolean getShouldCache() {
        return this.shouldCache;
    }

    public final boolean getStreamMode() {
        return this.streamMode;
    }

    public final Map<String, Object> getTagger() {
        return this.tagger;
    }

    public final Uri getUri() {
        return this.uri;
    }

    public final int getWriteTimeout() {
        return this.writeTimeout;
    }

    public final void setBody(byte[] bArr) {
        C19981l.m26525g(bArr, "<set-?>");
        this.body = bArr;
    }

    public final void setConnectTimeout(int i10) {
        this.connectTimeout = i10;
    }

    public final void setEnforceIdmsOidPinning(boolean z10) {
        this.enforceIdmsOidPinning = z10;
    }

    public final void setExtraCookies(List<String> list) {
        C19981l.m26525g(list, "<set-?>");
        this.extraCookies = list;
    }

    public final void setFollowRedirects(boolean z10) {
        this.followRedirects = z10;
    }

    public final void setHeaders(Headers headers) {
        C19981l.m26525g(headers, "<set-?>");
        this.headers = headers;
    }

    public final void setIncludeDefaultCookies(boolean z10) {
        this.includeDefaultCookies = z10;
    }

    public final void setMethod(Method method) {
        C19981l.m26525g(method, "<set-?>");
        this.method = method;
    }

    public final void setParams(Map<String, String> map) {
        C19981l.m26525g(map, "<set-?>");
        this.params = map;
    }

    public final void setReadTimeout(int i10) {
        this.readTimeout = i10;
    }

    public final void setShouldCache(boolean z10) {
        this.shouldCache = z10;
    }

    public final void setStreamMode(boolean z10) {
        this.streamMode = z10;
    }

    public final void setTagger(Map<String, Object> map) {
        C19981l.m26525g(map, "<set-?>");
        this.tagger = map;
    }

    public final void setUri(Uri uri) {
        this.uri = uri;
    }

    public final void setWriteTimeout(int i10) {
        this.writeTimeout = i10;
    }

    public final String urlWithParams() {
        String strM14454j0 = C10083v.m14454j0(this.params.entrySet(), "&", null, null, null, 62);
        return this.uri + "?" + strM14454j0;
    }
}
