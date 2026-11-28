package com.apple.mediaservices.amskit.network;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.net.URL;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p128Fj.InterfaceC1460i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0011\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0015\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R#\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u00170\u00168F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001f\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/HTTPRequest;", "", "Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;", "internal", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;)V", "Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;", "", "useOnlyCacheData", "Z", "getUseOnlyCacheData", "()Z", "Ljava/net/URL;", "getUrl", "()Ljava/net/URL;", "url", "", "getBody", "()[B", TtmlNode.TAG_BODY, "LFj/i;", "Lkotlin/Pair;", "", "getHeaders", "()LFj/i;", "headers", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;", "getMethod", "()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;", "method", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class HTTPRequest {
    private final com.apple.mediaservices.amskit.bindings.HTTPRequest internal;
    private final boolean useOnlyCacheData;

    public HTTPRequest(com.apple.mediaservices.amskit.bindings.HTTPRequest internal) {
        C19981l.m26525g(internal, "internal");
        this.internal = internal;
        this.useOnlyCacheData = internal.getUseOnlyCacheData();
    }

    public final byte[] getBody() {
        return this.internal.getBody().getData();
    }

    public final InterfaceC1460i<Pair<String, String>> getHeaders() {
        return this.internal.getHeaders().asSequence();
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.HTTPRequest getInternal() {
        return this.internal;
    }

    public final EncodeHTTPRequestTask.IHTTPMethod getMethod() {
        int method = this.internal.getMethod();
        for (EncodeHTTPRequestTask.IHTTPMethod iHTTPMethod : EncodeHTTPRequestTask.IHTTPMethod.getEntries()) {
            if (iHTTPMethod.getValue() == method) {
                return iHTTPMethod;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final URL getUrl() {
        return this.internal.getURL().toURL$AMSKit_fullRelease();
    }

    public final boolean getUseOnlyCacheData() {
        return this.useOnlyCacheData;
    }
}
