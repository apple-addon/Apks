package jk;

import H.C1151a;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: renamed from: jk.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5162a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f61323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SocketFactory f61324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SSLSocketFactory f61325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HostnameVerifier f61326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C5168g f61327e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C5163b f61328f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Proxy f61329g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ProxySelector f61330h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final u f61331i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List<z> f61332j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List<k> f61333k;

    public C5162a(String uriHost, int i10, o dns, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, C5168g c5168g, C5163b proxyAuthenticator, Proxy proxy, List protocols, List connectionSpecs, ProxySelector proxySelector) {
        kotlin.jvm.internal.l.g(uriHost, "uriHost");
        kotlin.jvm.internal.l.g(dns, "dns");
        kotlin.jvm.internal.l.g(socketFactory, "socketFactory");
        kotlin.jvm.internal.l.g(proxyAuthenticator, "proxyAuthenticator");
        kotlin.jvm.internal.l.g(protocols, "protocols");
        kotlin.jvm.internal.l.g(connectionSpecs, "connectionSpecs");
        kotlin.jvm.internal.l.g(proxySelector, "proxySelector");
        this.f61323a = dns;
        this.f61324b = socketFactory;
        this.f61325c = sSLSocketFactory;
        this.f61326d = hostnameVerifier;
        this.f61327e = c5168g;
        this.f61328f = proxyAuthenticator;
        this.f61329g = proxy;
        this.f61330h = proxySelector;
        u.a aVar = new u.a();
        String str = sSLSocketFactory != null ? "https" : "http";
        if (str.equalsIgnoreCase("http")) {
            aVar.f61462a = "http";
        } else {
            if (!str.equalsIgnoreCase("https")) {
                throw new IllegalArgumentException("unexpected scheme: ".concat(str));
            }
            aVar.f61462a = "https";
        }
        String strK = Bh.b.k(u.b.c(0, 0, uriHost, 7));
        if (strK == null) {
            throw new IllegalArgumentException("unexpected host: ".concat(uriHost));
        }
        aVar.f61465d = strK;
        if (1 > i10 || i10 >= 65536) {
            throw new IllegalArgumentException(F9.c.a(i10, "unexpected port: ").toString());
        }
        aVar.f61466e = i10;
        this.f61331i = aVar.b();
        this.f61332j = kk.b.x(protocols);
        this.f61333k = kk.b.x(connectionSpecs);
    }

    public final boolean a(C5162a that) {
        kotlin.jvm.internal.l.g(that, "that");
        return kotlin.jvm.internal.l.c(this.f61323a, that.f61323a) && kotlin.jvm.internal.l.c(this.f61328f, that.f61328f) && kotlin.jvm.internal.l.c(this.f61332j, that.f61332j) && kotlin.jvm.internal.l.c(this.f61333k, that.f61333k) && kotlin.jvm.internal.l.c(this.f61330h, that.f61330h) && kotlin.jvm.internal.l.c(this.f61329g, that.f61329g) && kotlin.jvm.internal.l.c(this.f61325c, that.f61325c) && kotlin.jvm.internal.l.c(this.f61326d, that.f61326d) && kotlin.jvm.internal.l.c(this.f61327e, that.f61327e) && this.f61331i.f61456e == that.f61331i.f61456e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C5162a)) {
            return false;
        }
        C5162a c5162a = (C5162a) obj;
        return kotlin.jvm.internal.l.c(this.f61331i, c5162a.f61331i) && a(c5162a);
    }

    public final int hashCode() {
        return Objects.hashCode(this.f61327e) + ((Objects.hashCode(this.f61326d) + ((Objects.hashCode(this.f61325c) + ((Objects.hashCode(this.f61329g) + ((this.f61330h.hashCode() + F9.i.d(F9.i.d((this.f61328f.hashCode() + ((this.f61323a.hashCode() + J3.C.a(527, 31, this.f61331i.f61460i)) * 31)) * 31, 31, this.f61332j), 31, this.f61333k)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Address{");
        u uVar = this.f61331i;
        sb2.append(uVar.f61455d);
        sb2.append(':');
        sb2.append(uVar.f61456e);
        sb2.append(", ");
        Proxy proxy = this.f61329g;
        if (proxy != null) {
            str = "proxy=" + proxy;
        } else {
            str = "proxySelector=" + this.f61330h;
        }
        return C1151a.f(sb2, str, '}');
    }
}
