package com.apple.android.music.storeapi.modelprivate;

import Gj.A;
import Gj.B;
import Gj.C1150b;
import Pb.e;
import com.apple.mediaservices.amskit.AMSException;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p042bi.G;
import p042bi.n;
import p042bi.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0004\b\u0016\u0018\u0000 12\u00020\u0001:\u00011B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0005J\b\u0010*\u001a\u0004\u0018\u00010\u0007J\u0006\u0010+\u001a\u00020\u0007J\u0006\u0010,\u001a\u00020\u0013J\u0014\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001\u0018\u00010.J\u0006\u0010/\u001a\u00020\u001fJ\b\u00100\u001a\u00020\u0007H\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010$\u001a\u0004\u0018\u00010%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u00062"}, d2 = {"Lcom/apple/android/music/storeapi/modelprivate/Response;", "", "<init>", "()V", "response", "(Lcom/apple/android/music/storeapi/modelprivate/Response;)V", "requestUrl", "", "getRequestUrl", "()Ljava/lang/String;", "setRequestUrl", "(Ljava/lang/String;)V", TtmlNode.TAG_BODY, "", "getBody", "()[B", "setBody", "([B)V", "bodyStream", "Ljava/io/InputStream;", "getBodyStream", "()Ljava/io/InputStream;", "setBodyStream", "(Ljava/io/InputStream;)V", AMSException.ErrorStatusCode, "", "getStatusCode", "()I", "setStatusCode", "(I)V", "headers", "Lcom/apple/android/music/storeapi/modelprivate/Headers;", "getHeaders", "()Lcom/apple/android/music/storeapi/modelprivate/Headers;", "setHeaders", "(Lcom/apple/android/music/storeapi/modelprivate/Headers;)V", "error", "Lcom/apple/android/music/storeapi/modelprivate/Error;", "getError", "()Lcom/apple/android/music/storeapi/modelprivate/Error;", "setError", "(Lcom/apple/android/music/storeapi/modelprivate/Error;)V", "contentType", "bodyAsString", "bodyAsInputStream", "bodyAsMap", "", "headersIncludingBodyEmbedded", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class Response {
    private static final String FAILURE_TYPE = "failureType";
    private byte[] body;
    private InputStream bodyStream;
    private Error error;
    private Headers headers;
    private String requestUrl;
    private int statusCode;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "Response";
    private static final ByteArrayInputStream EmptyStream = new ByteArrayInputStream(new byte[0]);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0002R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/apple/android/music/storeapi/modelprivate/Response$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "FAILURE_TYPE", "EmptyStream", "Ljava/io/ByteArrayInputStream;", "getEmptyStream", "()Ljava/io/ByteArrayInputStream;", "isParseable", "", "contentType", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isParseable(String contentType) {
            if (contentType == null) {
                return false;
            }
            String lowerCase = A.k0(A.h0(contentType, ';')).toString().toLowerCase(Locale.ROOT);
            l.f(lowerCase, "toLowerCase(...)");
            Set setQ0 = n.q0(new String[]{AppleHeaderName.ContentTypeApplicationJson, AppleHeaderName.ContentTypePlist, AppleHeaderName.ContentTypeTextXml, AppleHeaderName.ContentTypeXml, AppleHeaderName.ContentTypePlainText});
            if ((setQ0 instanceof Collection) && setQ0.isEmpty()) {
                return false;
            }
            Iterator it = setQ0.iterator();
            while (it.hasNext()) {
                if (A.F(lowerCase, (String) it.next(), false)) {
                    return true;
                }
            }
            return false;
        }

        public final ByteArrayInputStream getEmptyStream() {
            return Response.EmptyStream;
        }

        private Companion() {
        }
    }

    public Response() {
        this.body = new byte[0];
        this.bodyStream = EmptyStream;
        this.headers = new Headers();
    }

    public final InputStream bodyAsInputStream() {
        return l.c(this.bodyStream, EmptyStream) ? new ByteArrayInputStream(this.body) : this.bodyStream;
    }

    public final Map<String, Object> bodyAsMap() {
        String strContentType = contentType();
        if (l.c(strContentType, AppleHeaderName.ContentTypeTextXml)) {
            return e.e(bodyAsInputStream());
        }
        if (!l.c(strContentType, AppleHeaderName.ContentTypeApplicationJson)) {
            return null;
        }
        InputStream responseBody = bodyAsInputStream();
        y yVar = y.f36259a;
        l.g(responseBody, "responseBody");
        try {
            Map map = (Map) new Gson().fromJson(new InputStreamReader(responseBody, C1150b.f5517b), new TypeToken<Map<String, ? extends Object>>() { // from class: com.apple.android.music.storeapi.utils.ExtensionsKt$jsonMapFromResponse$type$1
            }.getType());
            if (map == null) {
                return yVar;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(G.n(linkedHashMap.size()));
            for (Object obj : linkedHashMap.entrySet()) {
                Object key = ((Map.Entry) obj).getKey();
                Object value = ((Map.Entry) obj).getValue();
                l.d(value);
                linkedHashMap2.put(key, value);
            }
            return linkedHashMap2;
        } catch (Exception unused) {
            return yVar;
        }
    }

    public final String bodyAsString() {
        return new String(this.body, C1150b.f5517b);
    }

    public final String contentType() {
        return this.headers.get(AppleHeaderName.ContentType);
    }

    public final byte[] getBody() {
        return this.body;
    }

    public final InputStream getBodyStream() {
        return this.bodyStream;
    }

    public final Error getError() {
        return this.error;
    }

    public final Headers getHeaders() {
        return this.headers;
    }

    public final String getRequestUrl() {
        return this.requestUrl;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final Headers headersIncludingBodyEmbedded() {
        Headers headers = new Headers();
        if (INSTANCE.isParseable(this.headers.get(AppleHeaderName.ContentType))) {
            try {
                Map<String, Object> mapBodyAsMap = bodyAsMap();
                Object obj = mapBodyAsMap != null ? mapBodyAsMap.get("headers") : null;
                Map<String, String> map = obj instanceof Map ? (Map) obj : null;
                if (map != null) {
                    headers.putAllSingle(map);
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        for (Pair<? extends String, ? extends Object> pair : this.headers) {
            String strComponent1 = pair.component1();
            Object objComponent2 = pair.component2();
            if (objComponent2 instanceof String) {
                headers.set(strComponent1, objComponent2);
            }
        }
        return headers;
    }

    public final void setBody(byte[] bArr) {
        l.g(bArr, "<set-?>");
        this.body = bArr;
    }

    public final void setBodyStream(InputStream inputStream) {
        l.g(inputStream, "<set-?>");
        this.bodyStream = inputStream;
    }

    public final void setError(Error error) {
        this.error = error;
    }

    public final void setHeaders(Headers headers) {
        l.g(headers, "<set-?>");
        this.headers = headers;
    }

    public final void setRequestUrl(String str) {
        this.requestUrl = str;
    }

    public final void setStatusCode(int i10) {
        this.statusCode = i10;
    }

    public String toString() {
        return super.toString() + " StatusCode = " + this.statusCode + " body = \"" + B.q0(100, bodyAsString()) + "\"";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Response(Response response) {
        l.g(response, "response");
        this.body = new byte[0];
        this.bodyStream = EmptyStream;
        this.headers = new Headers();
        this.body = response.body;
        this.statusCode = response.statusCode;
        this.headers = response.headers;
        String strContentType = contentType();
        if (strContentType == null || !strContentType.equals(AppleHeaderName.ContentTypeTextXml)) {
            return;
        }
        Map<String, Object> mapE = e.e(new ByteArrayInputStream(response.body));
        if (mapE.isEmpty()) {
            return;
        }
        Object obj = mapE.get(FAILURE_TYPE);
        String str = null;
        Object[] objArr = 0;
        String str2 = obj instanceof String ? (String) obj : null;
        if (str2 != null) {
            this.error = new Error(str2, str, 2, objArr == true ? 1 : 0);
        }
    }
}
