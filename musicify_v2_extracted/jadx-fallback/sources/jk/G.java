package jk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jk.C5162a f61320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.net.Proxy f61321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.net.InetSocketAddress f61322c;

    public G(jk.C5162a r2, java.net.Proxy r3, java.net.InetSocketAddress r4) {
            r1 = this;
            java.lang.String r0 = "socketAddress"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f61320a = r2
            r1.f61321b = r3
            r1.f61322c = r4
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof jk.G
            if (r0 == 0) goto L26
            jk.G r3 = (jk.G) r3
            jk.a r0 = r3.f61320a
            jk.a r1 = r2.f61320a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L26
            java.net.Proxy r0 = r3.f61321b
            java.net.Proxy r1 = r2.f61321b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L26
            java.net.InetSocketAddress r3 = r3.f61322c
            java.net.InetSocketAddress r2 = r2.f61322c
            boolean r2 = kotlin.jvm.internal.l.c(r3, r2)
            if (r2 == 0) goto L26
            r2 = 1
            return r2
        L26:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r2 = this;
            jk.a r0 = r2.f61320a
            int r0 = r0.hashCode()
            int r0 = r0 + 527
            int r0 = r0 * 31
            java.net.Proxy r1 = r2.f61321b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            java.net.InetSocketAddress r2 = r2.f61322c
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Route{"
            r0.<init>(r1)
            java.net.InetSocketAddress r2 = r2.f61322c
            r0.append(r2)
            r2 = 125(0x7d, float:1.75E-43)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
