package nk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jk.C5162a f66232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V0.m0 f66233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final jk.InterfaceC5166e f66234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final jk.p f66235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.List<? extends java.net.Proxy> f66236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f66237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.lang.Object f66238g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.ArrayList f66239h;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ArrayList f66240a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f66241b;

        public a(java.util.ArrayList r1) {
                r0 = this;
                r0.<init>()
                r0.f66240a = r1
                return
        }

        public final boolean a() {
                r1 = this;
                int r0 = r1.f66241b
                java.util.ArrayList r1 = r1.f66240a
                int r1 = r1.size()
                if (r0 >= r1) goto Lc
                r1 = 1
                return r1
            Lc:
                r1 = 0
                return r1
        }
    }

    public m(jk.C5162a r3, V0.m0 r4, jk.InterfaceC5166e r5, jk.p r6) {
            r2 = this;
            java.lang.String r0 = "routeDatabase"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "eventListener"
            kotlin.jvm.internal.l.g(r6, r0)
            r2.<init>()
            r2.f66232a = r3
            r2.f66233b = r4
            r2.f66234c = r5
            r2.f66235d = r6
            bi.x r4 = p042bi.x.f36258a
            r2.f66236e = r4
            r2.f66238g = r4
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r2.f66239h = r4
            jk.u r4 = r3.f61331i
            r6.proxySelectStart(r5, r4)
            java.net.Proxy r0 = r3.f61329g
            if (r0 == 0) goto L35
            java.util.List r3 = Bd.c.l(r0)
            goto L70
        L35:
            java.net.URI r0 = r4.i()
            java.lang.String r1 = r0.getHost()
            if (r1 != 0) goto L4a
            java.net.Proxy r3 = java.net.Proxy.NO_PROXY
            java.net.Proxy[] r3 = new java.net.Proxy[]{r3}
            java.util.List r3 = kk.b.l(r3)
            goto L70
        L4a:
            java.net.ProxySelector r3 = r3.f61330h
            java.util.List r3 = r3.select(r0)
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L66
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5c
            goto L66
        L5c:
            java.lang.String r0 = "proxiesOrNull"
            kotlin.jvm.internal.l.f(r3, r0)
            java.util.List r3 = kk.b.x(r3)
            goto L70
        L66:
            java.net.Proxy r3 = java.net.Proxy.NO_PROXY
            java.net.Proxy[] r3 = new java.net.Proxy[]{r3}
            java.util.List r3 = kk.b.l(r3)
        L70:
            r2.f66236e = r3
            r0 = 0
            r2.f66237f = r0
            r6.proxySelectEnd(r5, r4, r3)
            return
    }

    public final boolean a() {
            r2 = this;
            int r0 = r2.f66237f
            java.util.List<? extends java.net.Proxy> r1 = r2.f66236e
            int r1 = r1.size()
            if (r0 >= r1) goto Lb
            goto L13
        Lb:
            java.util.ArrayList r2 = r2.f66239h
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L15
        L13:
            r2 = 1
            return r2
        L15:
            r2 = 0
            return r2
    }
}
