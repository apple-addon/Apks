package com.apple.mediaservices.amskit.network;

import com.apple.mediaservices.amskit.bindings.AMSURL;
import com.apple.mediaservices.amskit.bindings.AMSURLKt;
import com.apple.mediaservices.amskit.bindings.CharSet;
import com.apple.mediaservices.amskit.bindings.DataBuffer;
import com.apple.mediaservices.amskit.bindings.HTTPRequestKt;
import com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap;
import com.apple.mediaservices.amskit.datastorage.AMSAny;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.net.URL;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p128Fj.InterfaceC1460i;
import p279N5.C3874b0;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 32\u00020\u0001:\u00013B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0013\u001a\u00020\u00122\u0018\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000f0\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u001b¢\u0006\u0004\b\u0019\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u00102\b\u0010\u001e\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u001f\u0010 J'\u0010!\u001a\u00020\u00122\u0018\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000f0\u000e¢\u0006\u0004\b!\u0010\u0014J\u0015\u0010$\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b&\u0010\bJ\u001b\u0010*\u001a\u00020\u00122\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'¢\u0006\u0004\b*\u0010+J\u0015\u0010.\u001a\u00020\u00122\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u00100\u001a\u0004\b1\u00102¨\u00064"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;", "", "Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;", "internal", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;)V", "Ljava/net/URL;", "url", "(Ljava/net/URL;)V", "Lcom/apple/mediaservices/amskit/network/HTTPRequest;", "request", "(Lcom/apple/mediaservices/amskit/network/HTTPRequest;)V", "build", "()Lcom/apple/mediaservices/amskit/network/HTTPRequest;", "LFj/i;", "Lkotlin/Pair;", "", "headers", "", "withAdditionalHeaders", "(LFj/i;)V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", TtmlNode.TAG_BODY, "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;", "encoding", "withBody", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAny;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;)V", "", "([B)V", "name", "value", "withHeader", "(Ljava/lang/String;Ljava/lang/String;)V", "withHeaders", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;", "method", "withMethod", "(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;)V", "withURL", "", "", "characters", "withURLAdditionalEncodedCharacters", "(Ljava/util/Set;)V", "", "useOnlyCacheData", "withUseOnlyCacheData", "(Z)V", "Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class HTTPRequestBuilder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final com.apple.mediaservices.amskit.bindings.HTTPRequestBuilder internal;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder$Companion;", "", "<init>", "()V", "Ljava/net/URL;", "url", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;", "", "block", "Lcom/apple/mediaservices/amskit/network/HTTPRequest;", "build", "(Ljava/net/URL;Loi/l;)Lcom/apple/mediaservices/amskit/network/HTTPRequest;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public static /* synthetic */ HTTPRequest build$default(Companion companion, URL url, InterfaceC21233l block, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                block = new InterfaceC21233l<HTTPRequestBuilder, Unit>() { // from class: com.apple.mediaservices.amskit.network.HTTPRequestBuilder$Companion$build$1
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(HTTPRequestBuilder hTTPRequestBuilder) {
                        C19981l.m26525g(hTTPRequestBuilder, "<this>");
                    }

                    @Override // p803oi.InterfaceC21233l
                    public /* bridge */ /* synthetic */ Unit invoke(HTTPRequestBuilder hTTPRequestBuilder) {
                        invoke2(hTTPRequestBuilder);
                        return Unit.f64582a;
                    }
                };
            }
            C19981l.m26525g(url, "url");
            C19981l.m26525g(block, "block");
            HTTPRequestBuilder hTTPRequestBuilder = new HTTPRequestBuilder(url);
            block.invoke(hTTPRequestBuilder);
            return hTTPRequestBuilder.build();
        }

        public final HTTPRequest build(URL url, InterfaceC21233l<? super HTTPRequestBuilder, Unit> block) {
            C19981l.m26525g(url, "url");
            C19981l.m26525g(block, "block");
            HTTPRequestBuilder hTTPRequestBuilder = new HTTPRequestBuilder(url);
            block.invoke(hTTPRequestBuilder);
            return hTTPRequestBuilder.build();
        }

        private Companion() {
        }
    }

    public HTTPRequestBuilder(com.apple.mediaservices.amskit.bindings.HTTPRequestBuilder internal) {
        C19981l.m26525g(internal, "internal");
        this.internal = internal;
    }

    public final HTTPRequest build() {
        return HTTPRequestKt.wrap(this.internal.buildSPtr());
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.HTTPRequestBuilder getInternal() {
        return this.internal;
    }

    public final void withAdditionalHeaders(InterfaceC1460i<Pair<String, String>> headers) {
        C19981l.m26525g(headers, "headers");
        IHTTPHeaderMap iHTTPHeaderMapFromSequence$AMSKit_fullRelease = IHTTPHeaderMap.INSTANCE.fromSequence$AMSKit_fullRelease(headers);
        try {
            this.internal.withAdditionalHeaders(iHTTPHeaderMapFromSequence$AMSKit_fullRelease);
            Unit unit = Unit.f64582a;
            C3874b0.m5957b(iHTTPHeaderMapFromSequence$AMSKit_fullRelease, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(iHTTPHeaderMapFromSequence$AMSKit_fullRelease, th2);
                throw th3;
            }
        }
    }

    public final void withBody(AMSAny body, EncodeHTTPRequestTask.Encoding encoding) {
        C19981l.m26525g(body, "body");
        C19981l.m26525g(encoding, "encoding");
        this.internal.withBody(body.getInternal(), encoding.getInternal().getValue());
    }

    public final void withHeader(String name, String value) {
        C19981l.m26525g(name, "name");
        this.internal.withHeader(name, value);
    }

    public final void withHeaders(InterfaceC1460i<Pair<String, String>> headers) {
        C19981l.m26525g(headers, "headers");
        IHTTPHeaderMap iHTTPHeaderMapFromSequence$AMSKit_fullRelease = IHTTPHeaderMap.INSTANCE.fromSequence$AMSKit_fullRelease(headers);
        try {
            this.internal.withHeaders(iHTTPHeaderMapFromSequence$AMSKit_fullRelease);
            Unit unit = Unit.f64582a;
            C3874b0.m5957b(iHTTPHeaderMapFromSequence$AMSKit_fullRelease, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(iHTTPHeaderMapFromSequence$AMSKit_fullRelease, th2);
                throw th3;
            }
        }
    }

    public final void withMethod(EncodeHTTPRequestTask.IHTTPMethod method) {
        C19981l.m26525g(method, "method");
        this.internal.withMethod(method.getValue());
    }

    public final void withURL(URL url) {
        C19981l.m26525g(url, "url");
        this.internal.withURL(AMSURLKt.toAMSURL(url));
    }

    public final void withURLAdditionalEncodedCharacters(Set<Byte> characters) throws Exception {
        C19981l.m26525g(characters, "characters");
        CharSet charSet = new CharSet();
        try {
            Iterator<Byte> it = characters.iterator();
            while (it.hasNext()) {
                charSet.insert(it.next().byteValue());
            }
            this.internal.withURLAdditionalEncodedCharacters(charSet);
            Unit unit = Unit.f64582a;
            charSet.close();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(charSet, th2);
                throw th3;
            }
        }
    }

    public final void withUseOnlyCacheData(boolean useOnlyCacheData) {
        this.internal.withUseOnlyCacheData(useOnlyCacheData);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HTTPRequestBuilder(URL url) {
        C19981l.m26525g(url, "url");
        AMSURL.Companion companion = AMSURL.INSTANCE;
        String string = url.toString();
        C19981l.m26524f(string, "toString(...)");
        AMSURL orThrow = companion.parse(string).toExpected().getOrThrow();
        C19981l.m26524f(orThrow, "getOrThrow(...)");
        this(new com.apple.mediaservices.amskit.bindings.HTTPRequestBuilder(orThrow));
    }

    public final void withBody(byte[] body) throws Exception {
        C19981l.m26525g(body, "body");
        DataBuffer dataBuffer = new DataBuffer(body);
        try {
            this.internal.withBody(dataBuffer);
            Unit unit = Unit.f64582a;
            dataBuffer.close();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(dataBuffer, th2);
                throw th3;
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HTTPRequestBuilder(HTTPRequest request) {
        this(new com.apple.mediaservices.amskit.bindings.HTTPRequestBuilder(request.getInternal()));
        C19981l.m26525g(request, "request");
    }
}
