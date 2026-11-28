package jk;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C5162a f61320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Proxy f61321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InetSocketAddress f61322c;

    public G(C5162a c5162a, Proxy proxy, InetSocketAddress socketAddress) {
        kotlin.jvm.internal.l.g(socketAddress, "socketAddress");
        this.f61320a = c5162a;
        this.f61321b = proxy;
        this.f61322c = socketAddress;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof G)) {
            return false;
        }
        G g10 = (G) obj;
        return kotlin.jvm.internal.l.c(g10.f61320a, this.f61320a) && kotlin.jvm.internal.l.c(g10.f61321b, this.f61321b) && kotlin.jvm.internal.l.c(g10.f61322c, this.f61322c);
    }

    public final int hashCode() {
        return this.f61322c.hashCode() + ((this.f61321b.hashCode() + ((this.f61320a.hashCode() + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Route{" + this.f61322c + '}';
    }
}
