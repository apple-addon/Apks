package com.apple.mediaservices.amskit.network;

import ai.C8535l;
import ai.InterfaceC8534k;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.bindings.AnyMapReferenceWrapper;
import com.apple.mediaservices.amskit.bindings.DangerousSharedMemoryApi;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap;
import com.apple.mediaservices.amskit.bindings.ToStringAdaptor;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.net.URL;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0658F;
import p064Ck.C0659G;
import p064Ck.C0673V;
import p093E5.C0999a;
import p128Fj.InterfaceC1460i;
import p212K.C2995b;
import p279N5.C3874b0;
import p388Sa.C5810o;
import p388Sa.C5811p;
import p388Sa.C5813r;
import p388Sa.C5814s;
import p558b0.C9581A;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\f0\t¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0014H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0019\u001a\u00020\u0018H\u0096\u0001¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020!8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R!\u0010,\u001a\b\u0012\u0004\u0012\u00020(0'8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b)\u0010#\u001a\u0004\b*\u0010+R\u0017\u0010.\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001b\u00106\u001a\u0002028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b3\u0010#\u001a\u0004\b4\u00105R\u001b\u0010;\u001a\u0002078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b8\u0010#\u001a\u0004\b9\u0010:R\u001b\u0010>\u001a\u00020<8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b=\u0010#\u001a\u0004\b>\u0010?R\u001b\u0010A\u001a\u00020<8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b@\u0010#\u001a\u0004\bA\u0010?R\u001b\u0010C\u001a\u00020<8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bB\u0010#\u001a\u0004\bC\u0010?R\u001b\u0010E\u001a\u00020<8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bD\u0010#\u001a\u0004\bE\u0010?R\u001b\u0010J\u001a\u00020F8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bG\u0010#\u001a\u0004\bH\u0010I¨\u0006K"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/HTTPResponse;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;", "native", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;)V", "", "key", "LFj/i;", "getHeader", "(Ljava/lang/String;)LFj/i;", "Lkotlin/Pair;", "getAllHeaders", "()LFj/i;", "Ljava/nio/ByteBuffer;", "getBodyAsByteBuffer", "()Ljava/nio/ByteBuffer;", "toString", "()Ljava/lang/String;", "Lcom/apple/mediaservices/amskit/AMSException;", "successfulStatusCodeOrError$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/AMSException;", "successfulStatusCodeOrError", "", "close", "()V", "Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;", "getNative$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;", "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;", "headers", "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;", "", "body$delegate", "Lai/k;", "getBody", "()[B", TtmlNode.TAG_BODY, "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "decodedObject$delegate", "getDecodedObject", "()Lcom/apple/mediaservices/amskit/bindings/Expected;", "decodedObject", "", "bodySize", "J", "getBodySize", "()J", "Ljava/net/URL;", "url$delegate", "getUrl", "()Ljava/net/URL;", "url", "", "statusCode$delegate", "getStatusCode", "()I", AMSException.ErrorStatusCode, "", "isStatusCodeRedirect$delegate", "isStatusCodeRedirect", "()Z", "isStatusCodeSuccessful$delegate", "isStatusCodeSuccessful", "isStatusCodeClientError$delegate", "isStatusCodeClientError", "isStatusCodeServerError$delegate", "isStatusCodeServerError", "Lcom/apple/mediaservices/amskit/network/HTTPMetrics;", "metrics$delegate", "getMetrics", "()Lcom/apple/mediaservices/amskit/network/HTTPMetrics;", "metrics", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class HTTPResponse implements AutoCloseable {

    /* JADX INFO: renamed from: body$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k body;
    private final long bodySize;

    /* JADX INFO: renamed from: decodedObject$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k decodedObject;
    private final IHTTPHeaderMap headers;

    /* JADX INFO: renamed from: isStatusCodeClientError$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k isStatusCodeClientError;

    /* JADX INFO: renamed from: isStatusCodeRedirect$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k isStatusCodeRedirect;

    /* JADX INFO: renamed from: isStatusCodeServerError$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k isStatusCodeServerError;

    /* JADX INFO: renamed from: isStatusCodeSuccessful$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k isStatusCodeSuccessful;

    /* JADX INFO: renamed from: metrics$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k metrics;
    private final com.apple.mediaservices.amskit.bindings.HTTPResponse native;

    /* JADX INFO: renamed from: statusCode$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k statusCode;

    /* JADX INFO: renamed from: url$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k url;

    public HTTPResponse(com.apple.mediaservices.amskit.bindings.HTTPResponse hTTPResponse) {
        C19981l.m26525g(hTTPResponse, "native");
        this.native = hTTPResponse;
        this.headers = hTTPResponse.getHeaders();
        this.body = C8535l.m11031b(new C2995b(this, 2));
        this.decodedObject = C8535l.m11031b(new C0658F(this, 4));
        this.bodySize = hTTPResponse.getBody().size();
        this.url = C8535l.m11031b(new C0659G(this, 7));
        this.statusCode = C8535l.m11031b(new C0999a(this, 8));
        this.isStatusCodeRedirect = C8535l.m11031b(new C5810o(this, 10));
        this.isStatusCodeSuccessful = C8535l.m11031b(new C5811p(this, 8));
        int i10 = 6;
        this.isStatusCodeClientError = C8535l.m11031b(new C0673V(this, i10));
        this.isStatusCodeServerError = C8535l.m11031b(new C5813r(this, i10));
        this.metrics = C8535l.m11031b(new C5814s(this, 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] body_delegate$lambda$0(HTTPResponse hTTPResponse) {
        return hTTPResponse.native.getBody().getData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Expected decodedObject_delegate$lambda$3(HTTPResponse hTTPResponse) {
        return ExpectedKt.map(hTTPResponse.native.getDecodedObject().toExpected(), new C9581A(3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AMSAnyMap decodedObject_delegate$lambda$3$lambda$2(AnyMapReferenceWrapper anyMapReferenceWrapper) throws Exception {
        try {
            AMSAnyMap aMSAnyMapCopy = anyMapReferenceWrapper.get().wrap().copy();
            anyMapReferenceWrapper.close();
            return aMSAnyMapCopy;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(anyMapReferenceWrapper, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isStatusCodeClientError_delegate$lambda$8(HTTPResponse hTTPResponse) {
        return hTTPResponse.native.getIsStatusCodeClientError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isStatusCodeRedirect_delegate$lambda$6(HTTPResponse hTTPResponse) {
        return hTTPResponse.native.getIsStatusCodeRedirect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isStatusCodeServerError_delegate$lambda$9(HTTPResponse hTTPResponse) {
        return hTTPResponse.native.getIsStatusCodeServerError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isStatusCodeSuccessful_delegate$lambda$7(HTTPResponse hTTPResponse) {
        return hTTPResponse.native.getIsStatusCodeSuccessful();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HTTPMetrics metrics_delegate$lambda$10(HTTPResponse hTTPResponse) {
        return HTTPMetrics.INSTANCE.fromNative$AMSKit_fullRelease(hTTPResponse.native.getMetrics());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int statusCode_delegate$lambda$5(HTTPResponse hTTPResponse) {
        return hTTPResponse.native.getStatusCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final URL url_delegate$lambda$4(HTTPResponse hTTPResponse) {
        return new URL(hTTPResponse.native.getURL());
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.native.close();
    }

    public final InterfaceC1460i<Pair<String, String>> getAllHeaders() {
        return this.headers.asSequence();
    }

    public final byte[] getBody() {
        return (byte[]) this.body.getValue();
    }

    @DangerousSharedMemoryApi
    public final ByteBuffer getBodyAsByteBuffer() {
        return this.native.getBody().getDataAsByteBuffer();
    }

    public final long getBodySize() {
        return this.bodySize;
    }

    public final Expected<AMSAnyMap> getDecodedObject() {
        return (Expected) this.decodedObject.getValue();
    }

    public final InterfaceC1460i<String> getHeader(String key) {
        C19981l.m26525g(key, "key");
        return this.headers.asSequence(key);
    }

    public final HTTPMetrics getMetrics() {
        return (HTTPMetrics) this.metrics.getValue();
    }

    /* JADX INFO: renamed from: getNative$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.HTTPResponse getNative() {
        return this.native;
    }

    public final int getStatusCode() {
        return ((Number) this.statusCode.getValue()).intValue();
    }

    public final URL getUrl() {
        return (URL) this.url.getValue();
    }

    public final boolean isStatusCodeClientError() {
        return ((Boolean) this.isStatusCodeClientError.getValue()).booleanValue();
    }

    public final boolean isStatusCodeRedirect() {
        return ((Boolean) this.isStatusCodeRedirect.getValue()).booleanValue();
    }

    public final boolean isStatusCodeServerError() {
        return ((Boolean) this.isStatusCodeServerError.getValue()).booleanValue();
    }

    public final boolean isStatusCodeSuccessful() {
        return ((Boolean) this.isStatusCodeSuccessful.getValue()).booleanValue();
    }

    public final AMSException successfulStatusCodeOrError$AMSKit_fullRelease() {
        if (isStatusCodeSuccessful()) {
            return null;
        }
        AMSException.ErrorCode errorCode = AMSException.ErrorCode.invalidResponse;
        AMSException.Category category = AMSException.Category.Network;
        String str = "response contained error status code " + getStatusCode();
        AMSAnyMapBuilder aMSAnyMapBuilder = new AMSAnyMapBuilder();
        aMSAnyMapBuilder.put(AMSException.HTTPResponseBody, getBody());
        Unit unit = Unit.f64582a;
        return new AMSException(errorCode, category, str, (String) null, (Throwable) null, aMSAnyMapBuilder.getData(), 24, (C19976g) null);
    }

    public String toString() {
        return ToStringAdaptor.toString(this.native);
    }
}
