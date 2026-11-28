package p721jk;

import java.net.InetSocketAddress;
import java.net.Proxy;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: jk.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19578G {

    /* JADX INFO: renamed from: a */
    public final C19580a f62911a;

    /* JADX INFO: renamed from: b */
    public final Proxy f62912b;

    /* JADX INFO: renamed from: c */
    public final InetSocketAddress f62913c;

    public C19578G(C19580a c19580a, Proxy proxy, InetSocketAddress socketAddress) {
        C19981l.m26525g(socketAddress, "socketAddress");
        this.f62911a = c19580a;
        this.f62912b = proxy;
        this.f62913c = socketAddress;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C19578G)) {
            return false;
        }
        C19578G c19578g = (C19578G) obj;
        return C19981l.m26521c(c19578g.f62911a, this.f62911a) && C19981l.m26521c(c19578g.f62912b, this.f62912b) && C19981l.m26521c(c19578g.f62913c, this.f62913c);
    }

    public final int hashCode() {
        return this.f62913c.hashCode() + ((this.f62912b.hashCode() + ((this.f62911a.hashCode() + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Route{" + this.f62913c + '}';
    }
}
