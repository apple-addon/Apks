package nk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final nk.k f66174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jk.C5162a f66175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final nk.e f66176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final jk.p f66177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public nk.m.a f66178e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public nk.m f66179f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f66180g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f66181h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f66182i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public jk.G f66183j;

    public d(nk.k r2, jk.C5162a r3, nk.e r4, jk.p r5) {
            r1 = this;
            java.lang.String r0 = "connectionPool"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "eventListener"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.f66174a = r2
            r1.f66175b = r3
            r1.f66176c = r4
            r1.f66177d = r5
            return
    }

    public final nk.g a(int r15, int r16, int r17, boolean r18, boolean r19) throws java.io.IOException {
            r14 = this;
            r0 = 1
        L1:
            nk.e r1 = r14.f66176c
            boolean r1 = r1.f66184H
            if (r1 != 0) goto L38d
            nk.e r1 = r14.f66176c
            nk.g r1 = r1.f66195j
            r2 = 0
            if (r1 == 0) goto L51
            monitor-enter(r1)
            boolean r3 = r1.f66212j     // Catch: java.lang.Throwable -> L22
            if (r3 != 0) goto L25
            jk.G r3 = r1.f66204b     // Catch: java.lang.Throwable -> L22
            jk.a r3 = r3.f61320a     // Catch: java.lang.Throwable -> L22
            jk.u r3 = r3.f61331i     // Catch: java.lang.Throwable -> L22
            boolean r3 = r14.b(r3)     // Catch: java.lang.Throwable -> L22
            if (r3 != 0) goto L20
            goto L25
        L20:
            r3 = r2
            goto L2b
        L22:
            r0 = move-exception
            r14 = r0
            goto L4f
        L25:
            nk.e r3 = r14.f66176c     // Catch: java.lang.Throwable -> L22
            java.net.Socket r3 = r3.i()     // Catch: java.lang.Throwable -> L22
        L2b:
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L22
            monitor-exit(r1)
            nk.e r4 = r14.f66176c
            nk.g r4 = r4.f66195j
            if (r4 == 0) goto L42
            if (r3 != 0) goto L3a
        L36:
            r2 = r19
            goto L33b
        L3a:
            java.lang.String r14 = "Check failed."
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r14)
            throw r0
        L42:
            if (r3 == 0) goto L47
            kk.b.e(r3)
        L47:
            jk.p r3 = r14.f66177d
            nk.e r4 = r14.f66176c
            r3.connectionReleased(r4, r1)
            goto L51
        L4f:
            monitor-exit(r1)
            throw r14
        L51:
            r1 = 0
            r14.f66180g = r1
            r14.f66181h = r1
            r14.f66182i = r1
            nk.k r3 = r14.f66174a
            jk.a r4 = r14.f66175b
            nk.e r5 = r14.f66176c
            boolean r3 = r3.a(r4, r5, r2, r1)
            if (r3 == 0) goto L73
            nk.e r1 = r14.f66176c
            nk.g r1 = r1.f66195j
            kotlin.jvm.internal.l.d(r1)
            jk.p r2 = r14.f66177d
            nk.e r3 = r14.f66176c
            r2.connectionAcquired(r3, r1)
            goto L36
        L73:
            jk.G r3 = r14.f66183j
            if (r3 == 0) goto L7c
            r14.f66183j = r2
        L79:
            r4 = r2
            goto L2bc
        L7c:
            nk.m$a r3 = r14.f66178e
            if (r3 == 0) goto La7
            boolean r3 = r3.a()
            if (r3 == 0) goto La7
            nk.m$a r1 = r14.f66178e
            kotlin.jvm.internal.l.d(r1)
            boolean r3 = r1.a()
            if (r3 == 0) goto La1
            int r3 = r1.f66241b
            int r4 = r3 + 1
            r1.f66241b = r4
            java.util.ArrayList r1 = r1.f66240a
            java.lang.Object r1 = r1.get(r3)
            r3 = r1
            jk.G r3 = (jk.G) r3
            goto L79
        La1:
            java.util.NoSuchElementException r14 = new java.util.NoSuchElementException
            r14.<init>()
            throw r14
        La7:
            nk.m r3 = r14.f66179f
            if (r3 != 0) goto Lbc
            nk.m r3 = new nk.m
            jk.a r4 = r14.f66175b
            nk.e r5 = r14.f66176c
            jk.y r6 = r5.f66187a
            V0.m0 r6 = r6.f61512e0
            jk.p r7 = r14.f66177d
            r3.<init>(r4, r6, r5, r7)
            r14.f66179f = r3
        Lbc:
            boolean r4 = r3.a()
            if (r4 == 0) goto L387
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        Lc7:
            int r5 = r3.f66237f
            java.util.List<? extends java.net.Proxy> r6 = r3.f66236e
            int r6 = r6.size()
            if (r5 >= r6) goto L270
            int r5 = r3.f66237f
            java.util.List<? extends java.net.Proxy> r6 = r3.f66236e
            int r6 = r6.size()
            if (r5 >= r6) goto Ldd
            r5 = r0
            goto Lde
        Ldd:
            r5 = r1
        Lde:
            jk.a r6 = r3.f66232a
            java.lang.String r7 = "No route to "
            if (r5 == 0) goto L250
            java.util.List<? extends java.net.Proxy> r5 = r3.f66236e
            int r8 = r3.f66237f
            int r9 = r8 + 1
            r3.f66237f = r9
            java.lang.Object r5 = r5.get(r8)
            java.net.Proxy r5 = (java.net.Proxy) r5
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r3.f66238g = r8
            java.net.Proxy$Type r9 = r5.type()
            java.net.Proxy$Type r10 = java.net.Proxy.Type.DIRECT
            if (r9 == r10) goto L158
            java.net.Proxy$Type r9 = r5.type()
            java.net.Proxy$Type r10 = java.net.Proxy.Type.SOCKS
            if (r9 != r10) goto L10a
            goto L158
        L10a:
            java.net.SocketAddress r9 = r5.address()
            boolean r10 = r9 instanceof java.net.InetSocketAddress
            if (r10 == 0) goto L13c
            java.lang.String r10 = "proxyAddress"
            kotlin.jvm.internal.l.f(r9, r10)
            java.net.InetSocketAddress r9 = (java.net.InetSocketAddress) r9
            java.lang.String r10 = "<this>"
            kotlin.jvm.internal.l.g(r9, r10)
            java.net.InetAddress r10 = r9.getAddress()
            if (r10 != 0) goto L12e
            java.lang.String r10 = r9.getHostName()
            java.lang.String r11 = "hostName"
            kotlin.jvm.internal.l.f(r10, r11)
            goto L137
        L12e:
            java.lang.String r10 = r10.getHostAddress()
            java.lang.String r11 = "address.hostAddress"
            kotlin.jvm.internal.l.f(r10, r11)
        L137:
            int r9 = r9.getPort()
            goto L15e
        L13c:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r0 = "Proxy.address() is not an InetSocketAddress: "
            r14.<init>(r0)
            java.lang.Class r0 = r9.getClass()
            r14.append(r0)
            java.lang.String r14 = r14.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r14 = r14.toString()
            r0.<init>(r14)
            throw r0
        L158:
            jk.u r9 = r6.f61331i
            java.lang.String r10 = r9.f61455d
            int r9 = r9.f61456e
        L15e:
            if (r0 > r9) goto L231
            r11 = 65536(0x10000, float:9.1835E-41)
            if (r9 >= r11) goto L231
            java.net.Proxy$Type r7 = r5.type()
            java.net.Proxy$Type r11 = java.net.Proxy.Type.SOCKS
            if (r7 != r11) goto L174
            java.net.InetSocketAddress r6 = java.net.InetSocketAddress.createUnresolved(r10, r9)
            r8.add(r6)
            goto L1c8
        L174:
            byte[] r7 = kk.b.f62957a
            java.lang.String r7 = "<this>"
            kotlin.jvm.internal.l.g(r10, r7)
            Gj.n r7 = kk.b.f62962f
            boolean r7 = r7.e(r10)
            if (r7 == 0) goto L18c
            java.net.InetAddress r6 = java.net.InetAddress.getByName(r10)
            java.util.List r6 = Bd.c.l(r6)
            goto L1af
        L18c:
            jk.p r7 = r3.f66235d
            jk.e r11 = r3.f66234c
            r7.dnsStart(r11, r10)
            jk.o r12 = r6.f61323a
            r12.getClass()
            java.net.InetAddress[] r12 = java.net.InetAddress.getAllByName(r10)     // Catch: java.lang.NullPointerException -> L220
            java.lang.String r13 = "getAllByName(hostname)"
            kotlin.jvm.internal.l.f(r12, r13)     // Catch: java.lang.NullPointerException -> L220
            java.util.List r12 = p042bi.n.m0(r12)     // Catch: java.lang.NullPointerException -> L220
            boolean r13 = r12.isEmpty()
            if (r13 != 0) goto L204
            r7.dnsEnd(r11, r10, r12)
            r6 = r12
        L1af:
            java.util.Iterator r6 = r6.iterator()
        L1b3:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L1c8
            java.lang.Object r7 = r6.next()
            java.net.InetAddress r7 = (java.net.InetAddress) r7
            java.net.InetSocketAddress r10 = new java.net.InetSocketAddress
            r10.<init>(r7, r9)
            r8.add(r10)
            goto L1b3
        L1c8:
            java.lang.Object r6 = r3.f66238g
            java.util.Iterator r6 = r6.iterator()
        L1ce:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L1fd
            java.lang.Object r7 = r6.next()
            java.net.InetSocketAddress r7 = (java.net.InetSocketAddress) r7
            jk.G r8 = new jk.G
            jk.a r9 = r3.f66232a
            r8.<init>(r9, r5, r7)
            V0.m0 r7 = r3.f66233b
            monitor-enter(r7)
            java.lang.Object r9 = r7.f23292a     // Catch: java.lang.Throwable -> L1f9
            java.util.LinkedHashSet r9 = (java.util.LinkedHashSet) r9     // Catch: java.lang.Throwable -> L1f9
            boolean r9 = r9.contains(r8)     // Catch: java.lang.Throwable -> L1f9
            monitor-exit(r7)
            if (r9 == 0) goto L1f5
            java.util.ArrayList r7 = r3.f66239h
            r7.add(r8)
            goto L1ce
        L1f5:
            r4.add(r8)
            goto L1ce
        L1f9:
            r0 = move-exception
            r14 = r0
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L1f9
            throw r14
        L1fd:
            boolean r5 = r4.isEmpty()
            if (r5 != 0) goto Lc7
            goto L270
        L204:
            java.net.UnknownHostException r14 = new java.net.UnknownHostException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            jk.o r1 = r6.f61323a
            r0.append(r1)
            java.lang.String r1 = " returned no addresses for "
            r0.append(r1)
            r0.append(r10)
            java.lang.String r0 = r0.toString()
            r14.<init>(r0)
            throw r14
        L220:
            r0 = move-exception
            r14 = r0
            java.net.UnknownHostException r0 = new java.net.UnknownHostException
            java.lang.String r1 = "Broken system behaviour for dns lookup of "
            java.lang.String r1 = r1.concat(r10)
            r0.<init>(r1)
            r0.initCause(r14)
            throw r0
        L231:
            java.net.SocketException r14 = new java.net.SocketException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r7)
            r0.append(r10)
            r1 = 58
            r0.append(r1)
            r0.append(r9)
            java.lang.String r1 = "; port is out of range"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r14.<init>(r0)
            throw r14
        L250:
            java.net.SocketException r14 = new java.net.SocketException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r7)
            jk.u r1 = r6.f61331i
            java.lang.String r1 = r1.f61455d
            r0.append(r1)
            java.lang.String r1 = "; exhausted proxy configurations: "
            r0.append(r1)
            java.util.List<? extends java.net.Proxy> r1 = r3.f66236e
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r14.<init>(r0)
            throw r14
        L270:
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto L280
            java.util.ArrayList r5 = r3.f66239h
            p042bi.s.D(r5, r4)
            java.util.ArrayList r3 = r3.f66239h
            r3.clear()
        L280:
            nk.m$a r3 = new nk.m$a
            r3.<init>(r4)
            r14.f66178e = r3
            nk.e r5 = r14.f66176c
            boolean r5 = r5.f66184H
            if (r5 != 0) goto L37f
            nk.k r5 = r14.f66174a
            jk.a r6 = r14.f66175b
            nk.e r7 = r14.f66176c
            boolean r1 = r5.a(r6, r7, r4, r1)
            if (r1 == 0) goto L2a9
            nk.e r1 = r14.f66176c
            nk.g r1 = r1.f66195j
            kotlin.jvm.internal.l.d(r1)
            jk.p r2 = r14.f66177d
            nk.e r3 = r14.f66176c
            r2.connectionAcquired(r3, r1)
            goto L36
        L2a9:
            boolean r1 = r3.a()
            if (r1 == 0) goto L379
            int r1 = r3.f66241b
            int r5 = r1 + 1
            r3.f66241b = r5
            java.lang.Object r1 = r4.get(r1)
            r3 = r1
            jk.G r3 = (jk.G) r3
        L2bc:
            nk.g r5 = new nk.g
            nk.k r1 = r14.f66174a
            r5.<init>(r1, r3)
            nk.e r1 = r14.f66176c
            r1.f66186M = r5
            nk.e r10 = r14.f66176c     // Catch: java.lang.Throwable -> L373
            jk.p r11 = r14.f66177d     // Catch: java.lang.Throwable -> L373
            r6 = r15
            r7 = r16
            r8 = r17
            r9 = r18
            r5.c(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L373
            nk.e r1 = r14.f66176c
            r1.f66186M = r2
            nk.e r1 = r14.f66176c
            jk.y r1 = r1.f66187a
            V0.m0 r1 = r1.f61512e0
            jk.G r2 = r5.f66204b
            monitor-enter(r1)
            java.lang.String r6 = "route"
            kotlin.jvm.internal.l.g(r2, r6)     // Catch: java.lang.Throwable -> L36f
            java.lang.Object r6 = r1.f23292a     // Catch: java.lang.Throwable -> L36f
            java.util.LinkedHashSet r6 = (java.util.LinkedHashSet) r6     // Catch: java.lang.Throwable -> L36f
            r6.remove(r2)     // Catch: java.lang.Throwable -> L36f
            monitor-exit(r1)
            nk.k r1 = r14.f66174a
            jk.a r2 = r14.f66175b
            nk.e r6 = r14.f66176c
            boolean r1 = r1.a(r2, r6, r4, r0)
            if (r1 == 0) goto L315
            nk.e r1 = r14.f66176c
            nk.g r1 = r1.f66195j
            kotlin.jvm.internal.l.d(r1)
            r14.f66183j = r3
            java.net.Socket r2 = r5.f66206d
            kotlin.jvm.internal.l.d(r2)
            kk.b.e(r2)
            jk.p r2 = r14.f66177d
            nk.e r3 = r14.f66176c
            r2.connectionAcquired(r3, r1)
            goto L36
        L315:
            monitor-enter(r5)
            nk.k r1 = r14.f66174a     // Catch: java.lang.Throwable -> L36b
            r1.getClass()     // Catch: java.lang.Throwable -> L36b
            byte[] r2 = kk.b.f62957a     // Catch: java.lang.Throwable -> L36b
            java.util.concurrent.ConcurrentLinkedQueue<nk.g> r2 = r1.f66229e     // Catch: java.lang.Throwable -> L36b
            r2.add(r5)     // Catch: java.lang.Throwable -> L36b
            mk.c r2 = r1.f66227c     // Catch: java.lang.Throwable -> L36b
            nk.j r1 = r1.f66228d     // Catch: java.lang.Throwable -> L36b
            mk.c.d(r2, r1)     // Catch: java.lang.Throwable -> L36b
            nk.e r1 = r14.f66176c     // Catch: java.lang.Throwable -> L36b
            r1.a(r5)     // Catch: java.lang.Throwable -> L36b
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L36b
            monitor-exit(r5)
            jk.p r1 = r14.f66177d
            nk.e r2 = r14.f66176c
            r1.connectionAcquired(r2, r5)
            r2 = r19
            r1 = r5
        L33b:
            boolean r3 = r1.i(r2)
            if (r3 == 0) goto L342
            return r1
        L342:
            r1.k()
            jk.G r1 = r14.f66183j
            if (r1 != 0) goto L1
            nk.m$a r1 = r14.f66178e
            if (r1 == 0) goto L352
            boolean r1 = r1.a()
            goto L353
        L352:
            r1 = r0
        L353:
            if (r1 != 0) goto L1
            nk.m r1 = r14.f66179f
            if (r1 == 0) goto L35e
            boolean r1 = r1.a()
            goto L35f
        L35e:
            r1 = r0
        L35f:
            if (r1 == 0) goto L363
            goto L1
        L363:
            java.io.IOException r14 = new java.io.IOException
            java.lang.String r0 = "exhausted all routes"
            r14.<init>(r0)
            throw r14
        L36b:
            r0 = move-exception
            r14 = r0
            monitor-exit(r5)
            throw r14
        L36f:
            r0 = move-exception
            r14 = r0
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L36f
            throw r14
        L373:
            r0 = move-exception
            nk.e r14 = r14.f66176c
            r14.f66186M = r2
            throw r0
        L379:
            java.util.NoSuchElementException r14 = new java.util.NoSuchElementException
            r14.<init>()
            throw r14
        L37f:
            java.io.IOException r14 = new java.io.IOException
            java.lang.String r0 = "Canceled"
            r14.<init>(r0)
            throw r14
        L387:
            java.util.NoSuchElementException r14 = new java.util.NoSuchElementException
            r14.<init>()
            throw r14
        L38d:
            java.io.IOException r14 = new java.io.IOException
            java.lang.String r0 = "Canceled"
            r14.<init>(r0)
            throw r14
    }

    public final boolean b(jk.u r3) {
            r2 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r3, r0)
            jk.a r2 = r2.f66175b
            jk.u r2 = r2.f61331i
            int r0 = r2.f61456e
            int r1 = r3.f61456e
            if (r1 != r0) goto L1b
            java.lang.String r3 = r3.f61455d
            java.lang.String r2 = r2.f61455d
            boolean r2 = kotlin.jvm.internal.l.c(r3, r2)
            if (r2 == 0) goto L1b
            r2 = 1
            return r2
        L1b:
            r2 = 0
            return r2
    }

    public final void c(java.io.IOException r3) {
            r2 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 0
            r2.f66183j = r0
            boolean r0 = r3 instanceof qk.w
            if (r0 == 0) goto L1c
            r0 = r3
            qk.w r0 = (qk.w) r0
            qk.b r0 = r0.f74648a
            qk.b r1 = qk.b.REFUSED_STREAM
            if (r0 != r1) goto L1c
            int r3 = r2.f66180g
            int r3 = r3 + 1
            r2.f66180g = r3
            return
        L1c:
            boolean r3 = r3 instanceof qk.a
            if (r3 == 0) goto L27
            int r3 = r2.f66181h
            int r3 = r3 + 1
            r2.f66181h = r3
            return
        L27:
            int r3 = r2.f66182i
            int r3 = r3 + 1
            r2.f66182i = r3
            return
    }
}
