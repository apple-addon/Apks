package com.apple.mediaservices.amskit.network;

import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0003\u0012\u0013\u0014J\b\u0010\u0002\u001a\u00020\u0003H&JJ\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0018\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\f0\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H¦@¢\u0006\u0002\u0010\u0011ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;", "", "shutdown", "", "submitRequest", "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$Response;", "urlString", "", "method", "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;", "headers", "", "Lkotlin/Pair;", TtmlNode.TAG_BODY, "", "msTimeout", "", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;Ljava/lang/Iterable;[BILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Response", "HTTPMethod", "AndroidNetworkProviderException", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface IAndroidNetworkProvider {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$AndroidNetworkProviderException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "", "metrics", "Lcom/apple/mediaservices/amskit/network/HTTPMetrics;", "<init>", "(Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/network/HTTPMetrics;)V", "getMetrics", "()Lcom/apple/mediaservices/amskit/network/HTTPMetrics;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class AndroidNetworkProviderException extends Exception {
        private final HTTPMetrics metrics;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AndroidNetworkProviderException(Throwable cause, HTTPMetrics metrics) {
            super(cause);
            C19981l.m26525g(cause, "cause");
            C19981l.m26525g(metrics, "metrics");
            this.metrics = metrics;
        }

        public final HTTPMetrics getMetrics() {
            return this.metrics;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;", "", "<init>", "(Ljava/lang/String;I)V", "Connect", "Delete", "Get", "Head", "Options", "Patch", "Post", "Put", "Trace", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum HTTPMethod {
        Connect,
        Delete,
        Get,
        Head,
        Options,
        Patch,
        Post,
        Put,
        Trace;

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        public static InterfaceC18961a<HTTPMethod> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0012\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R$\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$Response;", "", EmojiClass.COLUMN_EMOJI_STATUS, "", "headers", "", "Lkotlin/Pair;", "", TtmlNode.TAG_BODY, "", "metrics", "Lcom/apple/mediaservices/amskit/network/HTTPMetrics;", "<init>", "(ILjava/lang/Iterable;[BLcom/apple/mediaservices/amskit/network/HTTPMetrics;)V", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Response {
        public byte[] body;
        public Iterable<Pair<String, String>> headers;
        public final HTTPMetrics metrics;
        public int status;

        public Response(int i10, Iterable<Pair<String, String>> headers, byte[] body, HTTPMetrics metrics) {
            C19981l.m26525g(headers, "headers");
            C19981l.m26525g(body, "body");
            C19981l.m26525g(metrics, "metrics");
            this.status = i10;
            this.headers = headers;
            this.body = body;
            this.metrics = metrics;
        }
    }

    void shutdown();

    Object submitRequest(String str, HTTPMethod hTTPMethod, Iterable<Pair<String, String>> iterable, byte[] bArr, int i10, Continuation<? super Response> continuation) throws Exception;
}
