package jk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@kotlin.Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\b&\u0018\u0000 M2\u00020\u0001:\u0001NB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010\bJ!\u0010\"\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J1\u0010&\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J9\u0010*\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010.\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u001f\u00100\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b0\u0010/J\u0017\u00101\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b1\u0010\bJ\u001f\u00104\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b6\u0010\bJ\u001f\u00109\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b9\u0010:J\u001f\u0010;\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b=\u0010\bJ\u001f\u0010@\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\bB\u0010\bJ\u001f\u0010C\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\bC\u0010:J\u001f\u0010D\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\bD\u0010<J\u0017\u0010E\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\bE\u0010\bJ\u001f\u0010F\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\bF\u0010<J\u0017\u0010G\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\bG\u0010\bJ\u001f\u0010H\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\bH\u0010AJ\u001f\u0010I\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\bI\u0010AJ\u0017\u0010J\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\bJ\u0010\bJ\u001f\u0010L\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010K\u001a\u00020>H\u0016¢\u0006\u0004\bL\u0010A¨\u0006O"}, d2 = {"Ljk/p;", "", "<init>", "()V", "Ljk/e;", "call", "", "callStart", "(Ljk/e;)V", "Ljk/u;", "url", "proxySelectStart", "(Ljk/e;Ljk/u;)V", "", "Ljava/net/Proxy;", "proxies", "proxySelectEnd", "(Ljk/e;Ljk/u;Ljava/util/List;)V", "", "domainName", "dnsStart", "(Ljk/e;Ljava/lang/String;)V", "Ljava/net/InetAddress;", "inetAddressList", "dnsEnd", "(Ljk/e;Ljava/lang/String;Ljava/util/List;)V", "Ljava/net/InetSocketAddress;", "inetSocketAddress", "proxy", "connectStart", "(Ljk/e;Ljava/net/InetSocketAddress;Ljava/net/Proxy;)V", "secureConnectStart", "Ljk/s;", "handshake", "secureConnectEnd", "(Ljk/e;Ljk/s;)V", "Ljk/z;", "protocol", "connectEnd", "(Ljk/e;Ljava/net/InetSocketAddress;Ljava/net/Proxy;Ljk/z;)V", "Ljava/io/IOException;", "ioe", "connectFailed", "(Ljk/e;Ljava/net/InetSocketAddress;Ljava/net/Proxy;Ljk/z;Ljava/io/IOException;)V", "Ljk/j;", "connection", "connectionAcquired", "(Ljk/e;Ljk/j;)V", "connectionReleased", "requestHeadersStart", "Ljk/A;", "request", "requestHeadersEnd", "(Ljk/e;Ljk/A;)V", "requestBodyStart", "", "byteCount", "requestBodyEnd", "(Ljk/e;J)V", "requestFailed", "(Ljk/e;Ljava/io/IOException;)V", "responseHeadersStart", "Ljk/D;", "response", "responseHeadersEnd", "(Ljk/e;Ljk/D;)V", "responseBodyStart", "responseBodyEnd", "responseFailed", "callEnd", "callFailed", "canceled", "satisfactionFailure", "cacheHit", "cacheMiss", "cachedResponse", "cacheConditionalHit", "Companion", "b", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class p {
    public static final jk.p.b Companion = null;
    public static final jk.p NONE = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends jk.p {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    static {
            jk.p$b r0 = new jk.p$b
            r0.<init>()
            jk.p.Companion = r0
            jk.p$a r0 = new jk.p$a
            r0.<init>()
            jk.p.NONE = r0
            return
    }

    public p() {
            r0 = this;
            r0.<init>()
            return
    }

    public void cacheConditionalHit(jk.InterfaceC5166e r1, jk.D r2) {
            r0 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "cachedResponse"
            kotlin.jvm.internal.l.g(r2, r0)
            return
    }

    public void cacheHit(jk.InterfaceC5166e r1, jk.D r2) {
            r0 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "response"
            kotlin.jvm.internal.l.g(r2, r0)
            return
    }

    public void cacheMiss(jk.InterfaceC5166e r1) {
            r0 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public void callEnd(jk.InterfaceC5166e r1) {
            r0 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public void callFailed(jk.InterfaceC5166e r1, java.io.IOException r2) {
            r0 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "ioe"
            kotlin.jvm.internal.l.g(r2, r0)
            return
    }

    public void callStart(jk.InterfaceC5166e r1) {
            r0 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public void canceled(jk.InterfaceC5166e r1) {
            r0 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public void connectEnd(jk.InterfaceC5166e r1, java.net.InetSocketAddress r2, java.net.Proxy r3, jk.z r4) {
            r0 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "inetSocketAddress"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "proxy"
            kotlin.jvm.internal.l.g(r3, r0)
            return
    }

    public void connectFailed(jk.InterfaceC5166e r1, java.net.InetSocketAddress r2, java.net.Proxy r3, jk.z r4, java.io.IOException r5) {
            r0 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "inetSocketAddress"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "proxy"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "ioe"
            kotlin.jvm.internal.l.g(r5, r0)
            return
    }

    public void connectStart(jk.InterfaceC5166e r1, java.net.InetSocketAddress r2, java.net.Proxy r3) {
            r0 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "inetSocketAddress"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "proxy"
            kotlin.jvm.internal.l.g(r3, r0)
            return
    }

    public void connectionAcquired(jk.InterfaceC5166e r1, jk.j r2) {
            r0 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r2, r0)
            return
    }

    public void connectionReleased(jk.InterfaceC5166e r1, jk.j r2) {
            r0 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r2, r0)
            return
    }

    public void dnsEnd(jk.InterfaceC5166e r1, java.lang.String r2, java.util.List<java.net.InetAddress> r3) {
            r0 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "domainName"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "inetAddressList"
            kotlin.jvm.internal.l.g(r3, r0)
            return
    }

    public void dnsStart(jk.InterfaceC5166e r1, java.lang.String r2) {
            r0 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "domainName"
            kotlin.jvm.internal.l.g(r2, r0)
            return
    }

    public void proxySelectEnd(jk.InterfaceC5166e r1, jk.u r2, java.util.List<java.net.Proxy> r3) {
            r0 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "proxies"
            kotlin.jvm.internal.l.g(r3, r0)
            return
    }

    public void proxySelectStart(jk.InterfaceC5166e r1, jk.u r2) {
            r0 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r2, r0)
            return
    }

    public void requestBodyEnd(jk.InterfaceC5166e r1, long r2) {
            r0 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public void requestBodyStart(jk.InterfaceC5166e r1) {
            r0 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public void requestFailed(jk.InterfaceC5166e r1, java.io.IOException r2) {
            r0 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "ioe"
            kotlin.jvm.internal.l.g(r2, r0)
            return
    }

    public void requestHeadersEnd(jk.InterfaceC5166e r1, jk.A r2) {
            r0 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "request"
            kotlin.jvm.internal.l.g(r2, r0)
            return
    }

    public void requestHeadersStart(jk.InterfaceC5166e r1) {
            r0 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public void responseBodyEnd(jk.InterfaceC5166e r1, long r2) {
            r0 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public void responseBodyStart(jk.InterfaceC5166e r1) {
            r0 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public void responseFailed(jk.InterfaceC5166e r1, java.io.IOException r2) {
            r0 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "ioe"
            kotlin.jvm.internal.l.g(r2, r0)
            return
    }

    public void responseHeadersEnd(jk.InterfaceC5166e r1, jk.D r2) {
            r0 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "response"
            kotlin.jvm.internal.l.g(r2, r0)
            return
    }

    public void responseHeadersStart(jk.InterfaceC5166e r1) {
            r0 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public void satisfactionFailure(jk.InterfaceC5166e r1, jk.D r2) {
            r0 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "response"
            kotlin.jvm.internal.l.g(r2, r0)
            return
    }

    public void secureConnectEnd(jk.InterfaceC5166e r1, jk.s r2) {
            r0 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public void secureConnectStart(jk.InterfaceC5166e r1) {
            r0 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }
}
