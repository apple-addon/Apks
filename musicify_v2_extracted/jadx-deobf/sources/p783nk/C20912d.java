package p783nk;

import bi.C10075n;
import bi.C10080s;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p438V0.C7005m0;
import p721jk.AbstractC19595p;
import p721jk.C19578G;
import p721jk.C19580a;
import p721jk.C19600u;
import p721jk.InterfaceC19584e;
import p739kk.C19958b;
import p839qk.C22871a;
import p839qk.C22893w;
import p839qk.EnumC22872b;

/* JADX INFO: renamed from: nk.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20912d {

    /* JADX INFO: renamed from: a */
    public final C20919k f67835a;

    /* JADX INFO: renamed from: b */
    public final C19580a f67836b;

    /* JADX INFO: renamed from: c */
    public final C20913e f67837c;

    /* JADX INFO: renamed from: d */
    public final AbstractC19595p f67838d;

    /* JADX INFO: renamed from: e */
    public C20921m.a f67839e;

    /* JADX INFO: renamed from: f */
    public C20921m f67840f;

    /* JADX INFO: renamed from: g */
    public int f67841g;

    /* JADX INFO: renamed from: h */
    public int f67842h;

    /* JADX INFO: renamed from: i */
    public int f67843i;

    /* JADX INFO: renamed from: j */
    public C19578G f67844j;

    public C20912d(C20919k connectionPool, C19580a c19580a, C20913e call, AbstractC19595p eventListener) {
        C19981l.m26525g(connectionPool, "connectionPool");
        C19981l.m26525g(call, "call");
        C19981l.m26525g(eventListener, "eventListener");
        this.f67835a = connectionPool;
        this.f67836b = c19580a;
        this.f67837c = call;
        this.f67838d = eventListener;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0276  */
    /* JADX WARN: Code duplicated, block: B:124:0x028d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0299  */
    /* JADX WARN: Code duplicated, block: B:127:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:129:0x02af  */
    /* JADX WARN: Code duplicated, block: B:138:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:139:0x0315  */
    /* JADX WARN: Code duplicated, block: B:188:0x0316 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x02e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x0387 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x0250 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x037f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x0379 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    /* JADX WARN: Code duplicated, block: B:37:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00db  */
    /* JADX WARN: Code duplicated, block: B:57:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:74:0x0158  */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Object, java.util.List] */
    /* JADX INFO: renamed from: a */
    public final C20915g m27473a(int i10, int i11, int i12, boolean z10, boolean z11) throws IOException {
        C19578G c19578g;
        C20921m.a aVar;
        C20921m c20921m;
        ArrayList arrayList;
        C20921m.a aVar2;
        boolean z12;
        C19580a c19580a;
        Proxy proxy;
        String hostName;
        int port;
        List<InetAddress> listM568l;
        boolean zContains;
        C20915g c20915g;
        C7005m0 c7005m0;
        C19578G route;
        Socket socketM27483i;
        while (!this.f67837c.f67845H) {
            C20915g c20915g2 = this.f67837c.f67856j;
            if (c20915g2 != null) {
                synchronized (c20915g2) {
                    try {
                        socketM27483i = (c20915g2.f67874j || !m27474b(c20915g2.f67866b.f62911a.f62922i)) ? this.f67837c.m27483i() : null;
                        Unit unit = Unit.f64582a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (this.f67837c.f67856j == null) {
                    if (socketM27483i != null) {
                        C19958b.m26463e(socketM27483i);
                    }
                    this.f67838d.connectionReleased(this.f67837c, c20915g2);
                    this.f67841g = 0;
                    this.f67842h = 0;
                    this.f67843i = 0;
                    if (this.f67835a.m27497a(this.f67836b, this.f67837c, null, false)) {
                        c20915g2 = this.f67837c.f67856j;
                        C19981l.m26522d(c20915g2);
                        this.f67838d.connectionAcquired(this.f67837c, c20915g2);
                    } else {
                        c19578g = this.f67844j;
                        try {
                            if (c19578g != null) {
                                this.f67844j = null;
                            } else {
                                aVar = this.f67839e;
                                if (aVar == null && aVar.m27500a()) {
                                    C20921m.a aVar3 = this.f67839e;
                                    C19981l.m26522d(aVar3);
                                    if (!aVar3.m27500a()) {
                                        throw new NoSuchElementException();
                                    }
                                    int i13 = aVar3.f67904b;
                                    aVar3.f67904b = i13 + 1;
                                    c19578g = (C19578G) aVar3.f67903a.get(i13);
                                } else {
                                    c20921m = this.f67840f;
                                    if (c20921m == null) {
                                        C19580a c19580a2 = this.f67836b;
                                        C20913e c20913e = this.f67837c;
                                        c20921m = new C20921m(c19580a2, c20913e.f67848a.f63107e0, c20913e, this.f67838d);
                                        this.f67840f = c20921m;
                                    }
                                    if (c20921m.m27499a()) {
                                        throw new NoSuchElementException();
                                    }
                                    arrayList = new ArrayList();
                                    while (c20921m.f67900f < c20921m.f67899e.size()) {
                                        if (c20921m.f67900f < c20921m.f67899e.size()) {
                                            z12 = true;
                                        } else {
                                            z12 = false;
                                        }
                                        c19580a = c20921m.f67895a;
                                        if (z12) {
                                            throw new SocketException("No route to " + c19580a.f62922i.f63050d + "; exhausted proxy configurations: " + c20921m.f67899e);
                                        }
                                        List<? extends Proxy> list = c20921m.f67899e;
                                        int i14 = c20921m.f67900f;
                                        c20921m.f67900f = i14 + 1;
                                        proxy = list.get(i14);
                                        ArrayList arrayList2 = new ArrayList();
                                        c20921m.f67901g = arrayList2;
                                        if (proxy.type() != Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                                            C19600u c19600u = c19580a.f62922i;
                                            hostName = c19600u.f63050d;
                                            port = c19600u.f63051e;
                                        } else {
                                            SocketAddress proxyAddress = proxy.address();
                                            if (!(proxyAddress instanceof InetSocketAddress)) {
                                                throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + proxyAddress.getClass()).toString());
                                            }
                                            C19981l.m26524f(proxyAddress, "proxyAddress");
                                            InetSocketAddress inetSocketAddress = (InetSocketAddress) proxyAddress;
                                            C19981l.m26525g(inetSocketAddress, "<this>");
                                            InetAddress address = inetSocketAddress.getAddress();
                                            if (address == null) {
                                                hostName = inetSocketAddress.getHostName();
                                                C19981l.m26524f(hostName, "hostName");
                                            } else {
                                                hostName = address.getHostAddress();
                                                C19981l.m26524f(hostName, "address.hostAddress");
                                            }
                                            port = inetSocketAddress.getPort();
                                        }
                                        if (1 <= port || port >= 65536) {
                                            throw new SocketException("No route to " + hostName + ':' + port + "; port is out of range");
                                        }
                                        if (proxy.type() == Proxy.Type.SOCKS) {
                                            arrayList2.add(InetSocketAddress.createUnresolved(hostName, port));
                                        } else {
                                            byte[] bArr = C19958b.f64575a;
                                            C19981l.m26525g(hostName, "<this>");
                                            if (C19958b.f64580f.m2938e(hostName)) {
                                                listM568l = C0354c.m568l(InetAddress.getByName(hostName));
                                            } else {
                                                AbstractC19595p abstractC19595p = c20921m.f67898d;
                                                InterfaceC19584e interfaceC19584e = c20921m.f67897c;
                                                abstractC19595p.dnsStart(interfaceC19584e, hostName);
                                                c19580a.f62914a.getClass();
                                                try {
                                                    InetAddress[] allByName = InetAddress.getAllByName(hostName);
                                                    C19981l.m26524f(allByName, "getAllByName(hostname)");
                                                    List<InetAddress> listM14379m0 = C10075n.m14379m0(allByName);
                                                    if (listM14379m0.isEmpty()) {
                                                        throw new UnknownHostException(c19580a.f62914a + " returned no addresses for " + hostName);
                                                    }
                                                    abstractC19595p.dnsEnd(interfaceC19584e, hostName, listM14379m0);
                                                    listM568l = listM14379m0;
                                                } catch (NullPointerException e10) {
                                                    UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(hostName));
                                                    unknownHostException.initCause(e10);
                                                    throw unknownHostException;
                                                }
                                            }
                                            Iterator<InetAddress> it = listM568l.iterator();
                                            while (it.hasNext()) {
                                                arrayList2.add(new InetSocketAddress(it.next(), port));
                                            }
                                        }
                                        Iterator it2 = c20921m.f67901g.iterator();
                                        while (it2.hasNext()) {
                                            C19578G c19578g2 = new C19578G(c20921m.f67895a, proxy, (InetSocketAddress) it2.next());
                                            C7005m0 c7005m1 = c20921m.f67896b;
                                            synchronized (c7005m1) {
                                                zContains = ((LinkedHashSet) c7005m1.f23593a).contains(c19578g2);
                                            }
                                            if (zContains) {
                                                c20921m.f67902h.add(c19578g2);
                                            } else {
                                                arrayList.add(c19578g2);
                                            }
                                        }
                                        if (!arrayList.isEmpty()) {
                                            break;
                                        }
                                    }
                                    if (arrayList.isEmpty()) {
                                        C10080s.m14400D(c20921m.f67902h, arrayList);
                                        c20921m.f67902h.clear();
                                    }
                                    aVar2 = new C20921m.a(arrayList);
                                    this.f67839e = aVar2;
                                    if (!this.f67837c.f67845H) {
                                        throw new IOException("Canceled");
                                    }
                                    if (this.f67835a.m27497a(this.f67836b, this.f67837c, arrayList, false)) {
                                        c20915g2 = this.f67837c.f67856j;
                                        C19981l.m26522d(c20915g2);
                                        this.f67838d.connectionAcquired(this.f67837c, c20915g2);
                                    } else {
                                        if (aVar2.m27500a()) {
                                            throw new NoSuchElementException();
                                        }
                                        int i15 = aVar2.f67904b;
                                        aVar2.f67904b = i15 + 1;
                                        c19578g = (C19578G) arrayList.get(i15);
                                        c20915g = new C20915g(this.f67835a, c19578g);
                                        this.f67837c.f67847M = c20915g;
                                        c20915g.m27488c(i10, i11, i12, z10, this.f67837c, this.f67838d);
                                        this.f67837c.f67847M = null;
                                        c7005m0 = this.f67837c.f67848a.f63107e0;
                                        route = c20915g.f67866b;
                                        synchronized (c7005m0) {
                                            C19981l.m26525g(route, "route");
                                            ((LinkedHashSet) c7005m0.f23593a).remove(route);
                                        }
                                        if (this.f67835a.m27497a(this.f67836b, this.f67837c, arrayList, true)) {
                                            c20915g2 = this.f67837c.f67856j;
                                            C19981l.m26522d(c20915g2);
                                            this.f67844j = c19578g;
                                            Socket socket = c20915g.f67868d;
                                            C19981l.m26522d(socket);
                                            C19958b.m26463e(socket);
                                            this.f67838d.connectionAcquired(this.f67837c, c20915g2);
                                        } else {
                                            synchronized (c20915g) {
                                                C20919k c20919k = this.f67835a;
                                                c20919k.getClass();
                                                byte[] bArr2 = C19958b.f64575a;
                                                c20919k.f67892e.add(c20915g);
                                                c20919k.f67890c.m27270c(c20919k.f67891d, 0L);
                                                this.f67837c.m27476a(c20915g);
                                                Unit unit2 = Unit.f64582a;
                                            }
                                            this.f67838d.connectionAcquired(this.f67837c, c20915g);
                                            c20915g2 = c20915g;
                                        }
                                    }
                                }
                            }
                            c20915g.m27488c(i10, i11, i12, z10, this.f67837c, this.f67838d);
                            this.f67837c.f67847M = null;
                            c7005m0 = this.f67837c.f67848a.f63107e0;
                            route = c20915g.f67866b;
                            synchronized (c7005m0) {
                                C19981l.m26525g(route, "route");
                                ((LinkedHashSet) c7005m0.f23593a).remove(route);
                                if (this.f67835a.m27497a(this.f67836b, this.f67837c, arrayList, true)) {
                                    c20915g2 = this.f67837c.f67856j;
                                    C19981l.m26522d(c20915g2);
                                    this.f67844j = c19578g;
                                    Socket socket2 = c20915g.f67868d;
                                    C19981l.m26522d(socket2);
                                    C19958b.m26463e(socket2);
                                    this.f67838d.connectionAcquired(this.f67837c, c20915g2);
                                } else {
                                    synchronized (c20915g) {
                                        C20919k c20919k2 = this.f67835a;
                                        c20919k2.getClass();
                                        byte[] bArr3 = C19958b.f64575a;
                                        c20919k2.f67892e.add(c20915g);
                                        c20919k2.f67890c.m27270c(c20919k2.f67891d, 0L);
                                        this.f67837c.m27476a(c20915g);
                                        Unit unit3 = Unit.f64582a;
                                        this.f67838d.connectionAcquired(this.f67837c, c20915g);
                                        c20915g2 = c20915g;
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            this.f67837c.f67847M = null;
                            throw th3;
                        }
                        arrayList = null;
                        c20915g = new C20915g(this.f67835a, c19578g);
                        this.f67837c.f67847M = c20915g;
                    }
                } else if (socketM27483i != null) {
                    throw new IllegalStateException("Check failed.");
                }
            } else {
                this.f67841g = 0;
                this.f67842h = 0;
                this.f67843i = 0;
                if (this.f67835a.m27497a(this.f67836b, this.f67837c, null, false)) {
                    c20915g2 = this.f67837c.f67856j;
                    C19981l.m26522d(c20915g2);
                    this.f67838d.connectionAcquired(this.f67837c, c20915g2);
                } else {
                    c19578g = this.f67844j;
                    if (c19578g != null) {
                        this.f67844j = null;
                    } else {
                        aVar = this.f67839e;
                        if (aVar == null) {
                        }
                        c20921m = this.f67840f;
                        if (c20921m == null) {
                            C19580a c19580a3 = this.f67836b;
                            C20913e c20913e2 = this.f67837c;
                            c20921m = new C20921m(c19580a3, c20913e2.f67848a.f63107e0, c20913e2, this.f67838d);
                            this.f67840f = c20921m;
                        }
                        if (c20921m.m27499a()) {
                            throw new NoSuchElementException();
                        }
                        arrayList = new ArrayList();
                        while (c20921m.f67900f < c20921m.f67899e.size()) {
                            if (c20921m.f67900f < c20921m.f67899e.size()) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            c19580a = c20921m.f67895a;
                            if (z12) {
                                throw new SocketException("No route to " + c19580a.f62922i.f63050d + "; exhausted proxy configurations: " + c20921m.f67899e);
                            }
                            List<? extends Proxy> list2 = c20921m.f67899e;
                            int i16 = c20921m.f67900f;
                            c20921m.f67900f = i16 + 1;
                            proxy = list2.get(i16);
                            ArrayList arrayList3 = new ArrayList();
                            c20921m.f67901g = arrayList3;
                            if (proxy.type() != Proxy.Type.DIRECT) {
                                C19600u c19600u2 = c19580a.f62922i;
                                hostName = c19600u2.f63050d;
                                port = c19600u2.f63051e;
                            } else {
                                C19600u c19600u3 = c19580a.f62922i;
                                hostName = c19600u3.f63050d;
                                port = c19600u3.f63051e;
                            }
                            if (1 <= port) {
                            }
                            throw new SocketException("No route to " + hostName + ':' + port + "; port is out of range");
                        }
                        if (arrayList.isEmpty()) {
                            C10080s.m14400D(c20921m.f67902h, arrayList);
                            c20921m.f67902h.clear();
                        }
                        aVar2 = new C20921m.a(arrayList);
                        this.f67839e = aVar2;
                        if (!this.f67837c.f67845H) {
                            throw new IOException("Canceled");
                        }
                        if (this.f67835a.m27497a(this.f67836b, this.f67837c, arrayList, false)) {
                            c20915g2 = this.f67837c.f67856j;
                            C19981l.m26522d(c20915g2);
                            this.f67838d.connectionAcquired(this.f67837c, c20915g2);
                        } else {
                            if (aVar2.m27500a()) {
                                throw new NoSuchElementException();
                            }
                            int i17 = aVar2.f67904b;
                            aVar2.f67904b = i17 + 1;
                            c19578g = (C19578G) arrayList.get(i17);
                            c20915g = new C20915g(this.f67835a, c19578g);
                            this.f67837c.f67847M = c20915g;
                            c20915g.m27488c(i10, i11, i12, z10, this.f67837c, this.f67838d);
                            this.f67837c.f67847M = null;
                            c7005m0 = this.f67837c.f67848a.f63107e0;
                            route = c20915g.f67866b;
                            synchronized (c7005m0) {
                                C19981l.m26525g(route, "route");
                                ((LinkedHashSet) c7005m0.f23593a).remove(route);
                                if (this.f67835a.m27497a(this.f67836b, this.f67837c, arrayList, true)) {
                                    c20915g2 = this.f67837c.f67856j;
                                    C19981l.m26522d(c20915g2);
                                    this.f67844j = c19578g;
                                    Socket socket3 = c20915g.f67868d;
                                    C19981l.m26522d(socket3);
                                    C19958b.m26463e(socket3);
                                    this.f67838d.connectionAcquired(this.f67837c, c20915g2);
                                } else {
                                    synchronized (c20915g) {
                                        C20919k c20919k3 = this.f67835a;
                                        c20919k3.getClass();
                                        byte[] bArr4 = C19958b.f64575a;
                                        c20919k3.f67892e.add(c20915g);
                                        c20919k3.f67890c.m27270c(c20919k3.f67891d, 0L);
                                        this.f67837c.m27476a(c20915g);
                                        Unit unit4 = Unit.f64582a;
                                        this.f67838d.connectionAcquired(this.f67837c, c20915g);
                                        c20915g2 = c20915g;
                                    }
                                }
                            }
                        }
                    }
                    arrayList = null;
                    c20915g = new C20915g(this.f67835a, c19578g);
                    this.f67837c.f67847M = c20915g;
                    c20915g.m27488c(i10, i11, i12, z10, this.f67837c, this.f67838d);
                    this.f67837c.f67847M = null;
                    c7005m0 = this.f67837c.f67848a.f63107e0;
                    route = c20915g.f67866b;
                    synchronized (c7005m0) {
                        C19981l.m26525g(route, "route");
                        ((LinkedHashSet) c7005m0.f23593a).remove(route);
                        if (this.f67835a.m27497a(this.f67836b, this.f67837c, arrayList, true)) {
                            c20915g2 = this.f67837c.f67856j;
                            C19981l.m26522d(c20915g2);
                            this.f67844j = c19578g;
                            Socket socket4 = c20915g.f67868d;
                            C19981l.m26522d(socket4);
                            C19958b.m26463e(socket4);
                            this.f67838d.connectionAcquired(this.f67837c, c20915g2);
                        } else {
                            synchronized (c20915g) {
                                C20919k c20919k4 = this.f67835a;
                                c20919k4.getClass();
                                byte[] bArr5 = C19958b.f64575a;
                                c20919k4.f67892e.add(c20915g);
                                c20919k4.f67890c.m27270c(c20919k4.f67891d, 0L);
                                this.f67837c.m27476a(c20915g);
                                Unit unit5 = Unit.f64582a;
                                this.f67838d.connectionAcquired(this.f67837c, c20915g);
                                c20915g2 = c20915g;
                            }
                        }
                    }
                }
            }
            if (c20915g2.m27493i(z11)) {
                return c20915g2;
            }
            c20915g2.m27495k();
            if (this.f67844j == null) {
                C20921m.a aVar4 = this.f67839e;
                if (aVar4 != null ? aVar4.m27500a() : true) {
                    continue;
                } else {
                    C20921m c20921m2 = this.f67840f;
                    if (!(c20921m2 != null ? c20921m2.m27499a() : true)) {
                        throw new IOException("exhausted all routes");
                    }
                }
            }
        }
        throw new IOException("Canceled");
    }

    /* JADX INFO: renamed from: b */
    public final boolean m27474b(C19600u url) {
        C19981l.m26525g(url, "url");
        C19600u c19600u = this.f67836b.f62922i;
        return url.f63051e == c19600u.f63051e && C19981l.m26521c(url.f63050d, c19600u.f63050d);
    }

    /* JADX INFO: renamed from: c */
    public final void m27475c(IOException e10) {
        C19981l.m26525g(e10, "e");
        this.f67844j = null;
        if ((e10 instanceof C22893w) && ((C22893w) e10).f76366a == EnumC22872b.REFUSED_STREAM) {
            this.f67841g++;
        } else if (e10 instanceof C22871a) {
            this.f67842h++;
        } else {
            this.f67843i++;
        }
    }
}
