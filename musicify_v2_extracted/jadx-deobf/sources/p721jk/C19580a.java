package p721jk;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.C19981l;
import p039Bh.C0404b;
import p118F9.C1357c;
import p118F9.C1363i;
import p150H.C1787a;
import p195J3.C2448C;
import p739kk.C19958b;

/* JADX INFO: renamed from: jk.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19580a {

    /* JADX INFO: renamed from: a */
    public final C19594o f62914a;

    /* JADX INFO: renamed from: b */
    public final SocketFactory f62915b;

    /* JADX INFO: renamed from: c */
    public final SSLSocketFactory f62916c;

    /* JADX INFO: renamed from: d */
    public final HostnameVerifier f62917d;

    /* JADX INFO: renamed from: e */
    public final C19586g f62918e;

    /* JADX INFO: renamed from: f */
    public final C19581b f62919f;

    /* JADX INFO: renamed from: g */
    public final Proxy f62920g;

    /* JADX INFO: renamed from: h */
    public final ProxySelector f62921h;

    /* JADX INFO: renamed from: i */
    public final C19600u f62922i;

    /* JADX INFO: renamed from: j */
    public final List<EnumC19605z> f62923j;

    /* JADX INFO: renamed from: k */
    public final List<C19590k> f62924k;

    public C19580a(String uriHost, int i10, C19594o dns, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, C19586g c19586g, C19581b proxyAuthenticator, Proxy proxy, List protocols, List connectionSpecs, ProxySelector proxySelector) {
        C19981l.m26525g(uriHost, "uriHost");
        C19981l.m26525g(dns, "dns");
        C19981l.m26525g(socketFactory, "socketFactory");
        C19981l.m26525g(proxyAuthenticator, "proxyAuthenticator");
        C19981l.m26525g(protocols, "protocols");
        C19981l.m26525g(connectionSpecs, "connectionSpecs");
        C19981l.m26525g(proxySelector, "proxySelector");
        this.f62914a = dns;
        this.f62915b = socketFactory;
        this.f62916c = sSLSocketFactory;
        this.f62917d = hostnameVerifier;
        this.f62918e = c19586g;
        this.f62919f = proxyAuthenticator;
        this.f62920g = proxy;
        this.f62921h = proxySelector;
        C19600u.a aVar = new C19600u.a();
        String str = sSLSocketFactory != null ? "https" : "http";
        if (str.equalsIgnoreCase("http")) {
            aVar.f63057a = "http";
        } else {
            if (!str.equalsIgnoreCase("https")) {
                throw new IllegalArgumentException("unexpected scheme: ".concat(str));
            }
            aVar.f63057a = "https";
        }
        String strM730k = C0404b.m730k(C19600u.b.m26053c(0, 0, uriHost, 7));
        if (strM730k == null) {
            throw new IllegalArgumentException("unexpected host: ".concat(uriHost));
        }
        aVar.f63060d = strM730k;
        if (1 > i10 || i10 >= 65536) {
            throw new IllegalArgumentException(C1357c.m2282a(i10, "unexpected port: ").toString());
        }
        aVar.f63061e = i10;
        this.f62922i = aVar.m26048b();
        this.f62923j = C19958b.m26482x(protocols);
        this.f62924k = C19958b.m26482x(connectionSpecs);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m25984a(C19580a that) {
        C19981l.m26525g(that, "that");
        return C19981l.m26521c(this.f62914a, that.f62914a) && C19981l.m26521c(this.f62919f, that.f62919f) && C19981l.m26521c(this.f62923j, that.f62923j) && C19981l.m26521c(this.f62924k, that.f62924k) && C19981l.m26521c(this.f62921h, that.f62921h) && C19981l.m26521c(this.f62920g, that.f62920g) && C19981l.m26521c(this.f62916c, that.f62916c) && C19981l.m26521c(this.f62917d, that.f62917d) && C19981l.m26521c(this.f62918e, that.f62918e) && this.f62922i.f63051e == that.f62922i.f63051e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C19580a)) {
            return false;
        }
        C19580a c19580a = (C19580a) obj;
        return C19981l.m26521c(this.f62922i, c19580a.f62922i) && m25984a(c19580a);
    }

    public final int hashCode() {
        return Objects.hashCode(this.f62918e) + ((Objects.hashCode(this.f62917d) + ((Objects.hashCode(this.f62916c) + ((Objects.hashCode(this.f62920g) + ((this.f62921h.hashCode() + C1363i.m2293d(C1363i.m2293d((this.f62919f.hashCode() + ((this.f62914a.hashCode() + C2448C.m3853a(527, 31, this.f62922i.f63055i)) * 31)) * 31, 31, this.f62923j), 31, this.f62924k)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Address{");
        C19600u c19600u = this.f62922i;
        sb2.append(c19600u.f63050d);
        sb2.append(':');
        sb2.append(c19600u.f63051e);
        sb2.append(", ");
        Proxy proxy = this.f62920g;
        if (proxy != null) {
            str = "proxy=" + proxy;
        } else {
            str = "proxySelector=" + this.f62921h;
        }
        return C1787a.m3020f(sb2, str, '}');
    }
}
