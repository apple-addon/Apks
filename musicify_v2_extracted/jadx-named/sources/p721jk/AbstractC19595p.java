package p721jk;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: jk.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m26486d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\b&\u0018\u0000 M2\u00020\u0001:\u0001NB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010\bJ!\u0010\"\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J1\u0010&\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J9\u0010*\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010.\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u001f\u00100\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b0\u0010/J\u0017\u00101\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b1\u0010\bJ\u001f\u00104\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b6\u0010\bJ\u001f\u00109\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b9\u0010:J\u001f\u0010;\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b=\u0010\bJ\u001f\u0010@\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\bB\u0010\bJ\u001f\u0010C\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\bC\u0010:J\u001f\u0010D\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\bD\u0010<J\u0017\u0010E\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\bE\u0010\bJ\u001f\u0010F\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\bF\u0010<J\u0017\u0010G\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\bG\u0010\bJ\u001f\u0010H\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\bH\u0010AJ\u001f\u0010I\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\bI\u0010AJ\u0017\u0010J\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\bJ\u0010\bJ\u001f\u0010L\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010K\u001a\u00020>H\u0016¢\u0006\u0004\bL\u0010A¨\u0006O"}, m26487d2 = {"Ljk/p;", "", "<init>", "()V", "Ljk/e;", "call", "", "callStart", "(Ljk/e;)V", "Ljk/u;", "url", "proxySelectStart", "(Ljk/e;Ljk/u;)V", "", "Ljava/net/Proxy;", "proxies", "proxySelectEnd", "(Ljk/e;Ljk/u;Ljava/util/List;)V", "", "domainName", "dnsStart", "(Ljk/e;Ljava/lang/String;)V", "Ljava/net/InetAddress;", "inetAddressList", "dnsEnd", "(Ljk/e;Ljava/lang/String;Ljava/util/List;)V", "Ljava/net/InetSocketAddress;", "inetSocketAddress", "proxy", "connectStart", "(Ljk/e;Ljava/net/InetSocketAddress;Ljava/net/Proxy;)V", "secureConnectStart", "Ljk/s;", "handshake", "secureConnectEnd", "(Ljk/e;Ljk/s;)V", "Ljk/z;", "protocol", "connectEnd", "(Ljk/e;Ljava/net/InetSocketAddress;Ljava/net/Proxy;Ljk/z;)V", "Ljava/io/IOException;", "ioe", "connectFailed", "(Ljk/e;Ljava/net/InetSocketAddress;Ljava/net/Proxy;Ljk/z;Ljava/io/IOException;)V", "Ljk/j;", "connection", "connectionAcquired", "(Ljk/e;Ljk/j;)V", "connectionReleased", "requestHeadersStart", "Ljk/A;", "request", "requestHeadersEnd", "(Ljk/e;Ljk/A;)V", "requestBodyStart", "", "byteCount", "requestBodyEnd", "(Ljk/e;J)V", "requestFailed", "(Ljk/e;Ljava/io/IOException;)V", "responseHeadersStart", "Ljk/D;", "response", "responseHeadersEnd", "(Ljk/e;Ljk/D;)V", "responseBodyStart", "responseBodyEnd", "responseFailed", "callEnd", "callFailed", "canceled", "satisfactionFailure", "cacheHit", "cacheMiss", "cachedResponse", "cacheConditionalHit", "Companion", "b", "okhttp"}, m26488k = 1, m26489mv = {1, 8, 0}, m26491xi = 48)
public abstract class AbstractC19595p {
    public static final AbstractC19595p NONE = new a();

    /* JADX INFO: renamed from: jk.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19595p {
    }

    public void cacheConditionalHit(InterfaceC19584e call, C19575D cachedResponse) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(cachedResponse, "cachedResponse");
    }

    public void cacheHit(InterfaceC19584e call, C19575D response) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(response, "response");
    }

    public void cacheMiss(InterfaceC19584e call) {
        C19981l.m26525g(call, "call");
    }

    public void callEnd(InterfaceC19584e call) {
        C19981l.m26525g(call, "call");
    }

    public void callFailed(InterfaceC19584e call, IOException ioe) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(ioe, "ioe");
    }

    public void callStart(InterfaceC19584e call) {
        C19981l.m26525g(call, "call");
    }

    public void canceled(InterfaceC19584e call) {
        C19981l.m26525g(call, "call");
    }

    public void connectEnd(InterfaceC19584e call, InetSocketAddress inetSocketAddress, Proxy proxy, EnumC19605z protocol) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(inetSocketAddress, "inetSocketAddress");
        C19981l.m26525g(proxy, "proxy");
    }

    public void connectFailed(InterfaceC19584e call, InetSocketAddress inetSocketAddress, Proxy proxy, EnumC19605z protocol, IOException ioe) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(inetSocketAddress, "inetSocketAddress");
        C19981l.m26525g(proxy, "proxy");
        C19981l.m26525g(ioe, "ioe");
    }

    public void connectStart(InterfaceC19584e call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(inetSocketAddress, "inetSocketAddress");
        C19981l.m26525g(proxy, "proxy");
    }

    public void connectionAcquired(InterfaceC19584e call, InterfaceC19589j connection) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(connection, "connection");
    }

    public void connectionReleased(InterfaceC19584e call, InterfaceC19589j connection) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(connection, "connection");
    }

    public void dnsEnd(InterfaceC19584e call, String domainName, List<InetAddress> inetAddressList) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(domainName, "domainName");
        C19981l.m26525g(inetAddressList, "inetAddressList");
    }

    public void dnsStart(InterfaceC19584e call, String domainName) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(domainName, "domainName");
    }

    public void proxySelectEnd(InterfaceC19584e call, C19600u url, List<Proxy> proxies) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(url, "url");
        C19981l.m26525g(proxies, "proxies");
    }

    public void proxySelectStart(InterfaceC19584e call, C19600u url) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(url, "url");
    }

    public void requestBodyEnd(InterfaceC19584e call, long byteCount) {
        C19981l.m26525g(call, "call");
    }

    public void requestBodyStart(InterfaceC19584e call) {
        C19981l.m26525g(call, "call");
    }

    public void requestFailed(InterfaceC19584e call, IOException ioe) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(ioe, "ioe");
    }

    public void requestHeadersEnd(InterfaceC19584e call, C19572A request) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(request, "request");
    }

    public void requestHeadersStart(InterfaceC19584e call) {
        C19981l.m26525g(call, "call");
    }

    public void responseBodyEnd(InterfaceC19584e call, long byteCount) {
        C19981l.m26525g(call, "call");
    }

    public void responseBodyStart(InterfaceC19584e call) {
        C19981l.m26525g(call, "call");
    }

    public void responseFailed(InterfaceC19584e call, IOException ioe) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(ioe, "ioe");
    }

    public void responseHeadersEnd(InterfaceC19584e call, C19575D response) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(response, "response");
    }

    public void responseHeadersStart(InterfaceC19584e call) {
        C19981l.m26525g(call, "call");
    }

    public void satisfactionFailure(InterfaceC19584e call, C19575D response) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(response, "response");
    }

    public void secureConnectEnd(InterfaceC19584e call, C19598s handshake) {
        C19981l.m26525g(call, "call");
    }

    public void secureConnectStart(InterfaceC19584e call) {
        C19981l.m26525g(call, "call");
    }
}
