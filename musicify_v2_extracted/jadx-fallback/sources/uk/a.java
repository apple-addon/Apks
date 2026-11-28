package uk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends java.net.ProxySelector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final uk.a f77090a = null;

    static {
            uk.a r0 = new uk.a
            r0.<init>()
            uk.a.f77090a = r0
            return
    }

    @Override // java.net.ProxySelector
    public final void connectFailed(java.net.URI r1, java.net.SocketAddress r2, java.io.IOException r3) {
            r0 = this;
            return
    }

    @Override // java.net.ProxySelector
    public final java.util.List<java.net.Proxy> select(java.net.URI r1) {
            r0 = this;
            if (r1 == 0) goto L9
            java.net.Proxy r0 = java.net.Proxy.NO_PROXY
            java.util.List r0 = Bd.c.l(r0)
            return r0
        L9:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "uri must not be null"
            r0.<init>(r1)
            throw r0
    }
}
