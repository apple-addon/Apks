package nk;

import V0.m0;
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
import jk.C5162a;
import jk.G;
import jk.InterfaceC5166e;
import jk.p;
import jk.u;
import kotlin.Unit;
import p042bi.n;
import p042bi.s;
import qk.w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f66174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C5162a f66175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f66176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f66177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m.a f66178e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public m f66179f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f66180g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f66181h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f66182i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public G f66183j;

    public d(k connectionPool, C5162a c5162a, e call, p eventListener) {
        kotlin.jvm.internal.l.g(connectionPool, "connectionPool");
        kotlin.jvm.internal.l.g(call, "call");
        kotlin.jvm.internal.l.g(eventListener, "eventListener");
        this.f66174a = connectionPool;
        this.f66175b = c5162a;
        this.f66176c = call;
        this.f66177d = eventListener;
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
    public final g a(int i10, int i11, int i12, boolean z10, boolean z11) throws IOException {
        G g10;
        m.a aVar;
        m mVar;
        ArrayList arrayList;
        m.a aVar2;
        boolean z12;
        C5162a c5162a;
        Proxy proxy;
        String hostName;
        int port;
        List<InetAddress> listL;
        boolean zContains;
        g gVar;
        m0 m0Var;
        G route;
        Socket socketI;
        while (!this.f66176c.f66184H) {
            g gVar2 = this.f66176c.f66195j;
            if (gVar2 != null) {
                synchronized (gVar2) {
                    try {
                        socketI = (gVar2.f66212j || !b(gVar2.f66204b.f61320a.f61331i)) ? this.f66176c.i() : null;
                        Unit unit = Unit.f62964a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (this.f66176c.f66195j == null) {
                    if (socketI != null) {
                        kk.b.e(socketI);
                    }
                    this.f66177d.connectionReleased(this.f66176c, gVar2);
                    this.f66180g = 0;
                    this.f66181h = 0;
                    this.f66182i = 0;
                    if (this.f66174a.a(this.f66175b, this.f66176c, null, false)) {
                        gVar2 = this.f66176c.f66195j;
                        kotlin.jvm.internal.l.d(gVar2);
                        this.f66177d.connectionAcquired(this.f66176c, gVar2);
                    } else {
                        g10 = this.f66183j;
                        try {
                            if (g10 != null) {
                                this.f66183j = null;
                            } else {
                                aVar = this.f66178e;
                                if (aVar == null && aVar.a()) {
                                    m.a aVar3 = this.f66178e;
                                    kotlin.jvm.internal.l.d(aVar3);
                                    if (!aVar3.a()) {
                                        throw new NoSuchElementException();
                                    }
                                    int i13 = aVar3.f66241b;
                                    aVar3.f66241b = i13 + 1;
                                    g10 = (G) aVar3.f66240a.get(i13);
                                } else {
                                    mVar = this.f66179f;
                                    if (mVar == null) {
                                        C5162a c5162a2 = this.f66175b;
                                        e eVar = this.f66176c;
                                        mVar = new m(c5162a2, eVar.f66187a.f61512e0, eVar, this.f66177d);
                                        this.f66179f = mVar;
                                    }
                                    if (mVar.a()) {
                                        throw new NoSuchElementException();
                                    }
                                    arrayList = new ArrayList();
                                    while (mVar.f66237f < mVar.f66236e.size()) {
                                        if (mVar.f66237f < mVar.f66236e.size()) {
                                            z12 = true;
                                        } else {
                                            z12 = false;
                                        }
                                        c5162a = mVar.f66232a;
                                        if (z12) {
                                            throw new SocketException("No route to " + c5162a.f61331i.f61455d + "; exhausted proxy configurations: " + mVar.f66236e);
                                        }
                                        List<? extends Proxy> list = mVar.f66236e;
                                        int i14 = mVar.f66237f;
                                        mVar.f66237f = i14 + 1;
                                        proxy = list.get(i14);
                                        ArrayList arrayList2 = new ArrayList();
                                        mVar.f66238g = arrayList2;
                                        if (proxy.type() != Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                                            u uVar = c5162a.f61331i;
                                            hostName = uVar.f61455d;
                                            port = uVar.f61456e;
                                        } else {
                                            SocketAddress proxyAddress = proxy.address();
                                            if (!(proxyAddress instanceof InetSocketAddress)) {
                                                throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + proxyAddress.getClass()).toString());
                                            }
                                            kotlin.jvm.internal.l.f(proxyAddress, "proxyAddress");
                                            InetSocketAddress inetSocketAddress = (InetSocketAddress) proxyAddress;
                                            kotlin.jvm.internal.l.g(inetSocketAddress, "<this>");
                                            InetAddress address = inetSocketAddress.getAddress();
                                            if (address == null) {
                                                hostName = inetSocketAddress.getHostName();
                                                kotlin.jvm.internal.l.f(hostName, "hostName");
                                            } else {
                                                hostName = address.getHostAddress();
                                                kotlin.jvm.internal.l.f(hostName, "address.hostAddress");
                                            }
                                            port = inetSocketAddress.getPort();
                                        }
                                        if (1 <= port || port >= 65536) {
                                            throw new SocketException("No route to " + hostName + ':' + port + "; port is out of range");
                                        }
                                        if (proxy.type() == Proxy.Type.SOCKS) {
                                            arrayList2.add(InetSocketAddress.createUnresolved(hostName, port));
                                        } else {
                                            byte[] bArr = kk.b.f62957a;
                                            kotlin.jvm.internal.l.g(hostName, "<this>");
                                            if (kk.b.f62962f.e(hostName)) {
                                                listL = Bd.c.l(InetAddress.getByName(hostName));
                                            } else {
                                                p pVar = mVar.f66235d;
                                                InterfaceC5166e interfaceC5166e = mVar.f66234c;
                                                pVar.dnsStart(interfaceC5166e, hostName);
                                                c5162a.f61323a.getClass();
                                                try {
                                                    InetAddress[] allByName = InetAddress.getAllByName(hostName);
                                                    kotlin.jvm.internal.l.f(allByName, "getAllByName(hostname)");
                                                    List<InetAddress> listM0 = n.m0(allByName);
                                                    if (listM0.isEmpty()) {
                                                        throw new UnknownHostException(c5162a.f61323a + " returned no addresses for " + hostName);
                                                    }
                                                    pVar.dnsEnd(interfaceC5166e, hostName, listM0);
                                                    listL = listM0;
                                                } catch (NullPointerException e10) {
                                                    UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(hostName));
                                                    unknownHostException.initCause(e10);
                                                    throw unknownHostException;
                                                }
                                            }
                                            Iterator<InetAddress> it = listL.iterator();
                                            while (it.hasNext()) {
                                                arrayList2.add(new InetSocketAddress(it.next(), port));
                                            }
                                        }
                                        Iterator it2 = mVar.f66238g.iterator();
                                        while (it2.hasNext()) {
                                            G g11 = new G(mVar.f66232a, proxy, (InetSocketAddress) it2.next());
                                            m0 m0Var2 = mVar.f66233b;
                                            synchronized (m0Var2) {
                                                zContains = ((LinkedHashSet) m0Var2.f23292a).contains(g11);
                                            }
                                            if (zContains) {
                                                mVar.f66239h.add(g11);
                                            } else {
                                                arrayList.add(g11);
                                            }
                                        }
                                        if (!arrayList.isEmpty()) {
                                            break;
                                        }
                                    }
                                    if (arrayList.isEmpty()) {
                                        s.D(mVar.f66239h, arrayList);
                                        mVar.f66239h.clear();
                                    }
                                    aVar2 = new m.a(arrayList);
                                    this.f66178e = aVar2;
                                    if (!this.f66176c.f66184H) {
                                        throw new IOException("Canceled");
                                    }
                                    if (this.f66174a.a(this.f66175b, this.f66176c, arrayList, false)) {
                                        gVar2 = this.f66176c.f66195j;
                                        kotlin.jvm.internal.l.d(gVar2);
                                        this.f66177d.connectionAcquired(this.f66176c, gVar2);
                                    } else {
                                        if (aVar2.a()) {
                                            throw new NoSuchElementException();
                                        }
                                        int i15 = aVar2.f66241b;
                                        aVar2.f66241b = i15 + 1;
                                        g10 = (G) arrayList.get(i15);
                                        gVar = new g(this.f66174a, g10);
                                        this.f66176c.f66186M = gVar;
                                        gVar.c(i10, i11, i12, z10, this.f66176c, this.f66177d);
                                        this.f66176c.f66186M = null;
                                        m0Var = this.f66176c.f66187a.f61512e0;
                                        route = gVar.f66204b;
                                        synchronized (m0Var) {
                                            kotlin.jvm.internal.l.g(route, "route");
                                            ((LinkedHashSet) m0Var.f23292a).remove(route);
                                        }
                                        if (this.f66174a.a(this.f66175b, this.f66176c, arrayList, true)) {
                                            gVar2 = this.f66176c.f66195j;
                                            kotlin.jvm.internal.l.d(gVar2);
                                            this.f66183j = g10;
                                            Socket socket = gVar.f66206d;
                                            kotlin.jvm.internal.l.d(socket);
                                            kk.b.e(socket);
                                            this.f66177d.connectionAcquired(this.f66176c, gVar2);
                                        } else {
                                            synchronized (gVar) {
                                                k kVar = this.f66174a;
                                                kVar.getClass();
                                                byte[] bArr2 = kk.b.f62957a;
                                                kVar.f66229e.add(gVar);
                                                kVar.f66227c.c(kVar.f66228d, 0L);
                                                this.f66176c.a(gVar);
                                                Unit unit2 = Unit.f62964a;
                                            }
                                            this.f66177d.connectionAcquired(this.f66176c, gVar);
                                            gVar2 = gVar;
                                        }
                                    }
                                }
                            }
                            gVar.c(i10, i11, i12, z10, this.f66176c, this.f66177d);
                            this.f66176c.f66186M = null;
                            m0Var = this.f66176c.f66187a.f61512e0;
                            route = gVar.f66204b;
                            synchronized (m0Var) {
                                kotlin.jvm.internal.l.g(route, "route");
                                ((LinkedHashSet) m0Var.f23292a).remove(route);
                                if (this.f66174a.a(this.f66175b, this.f66176c, arrayList, true)) {
                                    gVar2 = this.f66176c.f66195j;
                                    kotlin.jvm.internal.l.d(gVar2);
                                    this.f66183j = g10;
                                    Socket socket2 = gVar.f66206d;
                                    kotlin.jvm.internal.l.d(socket2);
                                    kk.b.e(socket2);
                                    this.f66177d.connectionAcquired(this.f66176c, gVar2);
                                } else {
                                    synchronized (gVar) {
                                        k kVar2 = this.f66174a;
                                        kVar2.getClass();
                                        byte[] bArr3 = kk.b.f62957a;
                                        kVar2.f66229e.add(gVar);
                                        kVar2.f66227c.c(kVar2.f66228d, 0L);
                                        this.f66176c.a(gVar);
                                        Unit unit3 = Unit.f62964a;
                                        this.f66177d.connectionAcquired(this.f66176c, gVar);
                                        gVar2 = gVar;
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            this.f66176c.f66186M = null;
                            throw th3;
                        }
                        arrayList = null;
                        gVar = new g(this.f66174a, g10);
                        this.f66176c.f66186M = gVar;
                    }
                } else if (socketI != null) {
                    throw new IllegalStateException("Check failed.");
                }
            } else {
                this.f66180g = 0;
                this.f66181h = 0;
                this.f66182i = 0;
                if (this.f66174a.a(this.f66175b, this.f66176c, null, false)) {
                    gVar2 = this.f66176c.f66195j;
                    kotlin.jvm.internal.l.d(gVar2);
                    this.f66177d.connectionAcquired(this.f66176c, gVar2);
                } else {
                    g10 = this.f66183j;
                    if (g10 != null) {
                        this.f66183j = null;
                    } else {
                        aVar = this.f66178e;
                        if (aVar == null) {
                        }
                        mVar = this.f66179f;
                        if (mVar == null) {
                            C5162a c5162a3 = this.f66175b;
                            e eVar2 = this.f66176c;
                            mVar = new m(c5162a3, eVar2.f66187a.f61512e0, eVar2, this.f66177d);
                            this.f66179f = mVar;
                        }
                        if (mVar.a()) {
                            throw new NoSuchElementException();
                        }
                        arrayList = new ArrayList();
                        while (mVar.f66237f < mVar.f66236e.size()) {
                            if (mVar.f66237f < mVar.f66236e.size()) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            c5162a = mVar.f66232a;
                            if (z12) {
                                throw new SocketException("No route to " + c5162a.f61331i.f61455d + "; exhausted proxy configurations: " + mVar.f66236e);
                            }
                            List<? extends Proxy> list2 = mVar.f66236e;
                            int i16 = mVar.f66237f;
                            mVar.f66237f = i16 + 1;
                            proxy = list2.get(i16);
                            ArrayList arrayList3 = new ArrayList();
                            mVar.f66238g = arrayList3;
                            if (proxy.type() != Proxy.Type.DIRECT) {
                                u uVar2 = c5162a.f61331i;
                                hostName = uVar2.f61455d;
                                port = uVar2.f61456e;
                            } else {
                                u uVar3 = c5162a.f61331i;
                                hostName = uVar3.f61455d;
                                port = uVar3.f61456e;
                            }
                            if (1 <= port) {
                            }
                            throw new SocketException("No route to " + hostName + ':' + port + "; port is out of range");
                        }
                        if (arrayList.isEmpty()) {
                            s.D(mVar.f66239h, arrayList);
                            mVar.f66239h.clear();
                        }
                        aVar2 = new m.a(arrayList);
                        this.f66178e = aVar2;
                        if (!this.f66176c.f66184H) {
                            throw new IOException("Canceled");
                        }
                        if (this.f66174a.a(this.f66175b, this.f66176c, arrayList, false)) {
                            gVar2 = this.f66176c.f66195j;
                            kotlin.jvm.internal.l.d(gVar2);
                            this.f66177d.connectionAcquired(this.f66176c, gVar2);
                        } else {
                            if (aVar2.a()) {
                                throw new NoSuchElementException();
                            }
                            int i17 = aVar2.f66241b;
                            aVar2.f66241b = i17 + 1;
                            g10 = (G) arrayList.get(i17);
                            gVar = new g(this.f66174a, g10);
                            this.f66176c.f66186M = gVar;
                            gVar.c(i10, i11, i12, z10, this.f66176c, this.f66177d);
                            this.f66176c.f66186M = null;
                            m0Var = this.f66176c.f66187a.f61512e0;
                            route = gVar.f66204b;
                            synchronized (m0Var) {
                                kotlin.jvm.internal.l.g(route, "route");
                                ((LinkedHashSet) m0Var.f23292a).remove(route);
                                if (this.f66174a.a(this.f66175b, this.f66176c, arrayList, true)) {
                                    gVar2 = this.f66176c.f66195j;
                                    kotlin.jvm.internal.l.d(gVar2);
                                    this.f66183j = g10;
                                    Socket socket3 = gVar.f66206d;
                                    kotlin.jvm.internal.l.d(socket3);
                                    kk.b.e(socket3);
                                    this.f66177d.connectionAcquired(this.f66176c, gVar2);
                                } else {
                                    synchronized (gVar) {
                                        k kVar3 = this.f66174a;
                                        kVar3.getClass();
                                        byte[] bArr4 = kk.b.f62957a;
                                        kVar3.f66229e.add(gVar);
                                        kVar3.f66227c.c(kVar3.f66228d, 0L);
                                        this.f66176c.a(gVar);
                                        Unit unit4 = Unit.f62964a;
                                        this.f66177d.connectionAcquired(this.f66176c, gVar);
                                        gVar2 = gVar;
                                    }
                                }
                            }
                        }
                    }
                    arrayList = null;
                    gVar = new g(this.f66174a, g10);
                    this.f66176c.f66186M = gVar;
                    gVar.c(i10, i11, i12, z10, this.f66176c, this.f66177d);
                    this.f66176c.f66186M = null;
                    m0Var = this.f66176c.f66187a.f61512e0;
                    route = gVar.f66204b;
                    synchronized (m0Var) {
                        kotlin.jvm.internal.l.g(route, "route");
                        ((LinkedHashSet) m0Var.f23292a).remove(route);
                        if (this.f66174a.a(this.f66175b, this.f66176c, arrayList, true)) {
                            gVar2 = this.f66176c.f66195j;
                            kotlin.jvm.internal.l.d(gVar2);
                            this.f66183j = g10;
                            Socket socket4 = gVar.f66206d;
                            kotlin.jvm.internal.l.d(socket4);
                            kk.b.e(socket4);
                            this.f66177d.connectionAcquired(this.f66176c, gVar2);
                        } else {
                            synchronized (gVar) {
                                k kVar4 = this.f66174a;
                                kVar4.getClass();
                                byte[] bArr5 = kk.b.f62957a;
                                kVar4.f66229e.add(gVar);
                                kVar4.f66227c.c(kVar4.f66228d, 0L);
                                this.f66176c.a(gVar);
                                Unit unit5 = Unit.f62964a;
                                this.f66177d.connectionAcquired(this.f66176c, gVar);
                                gVar2 = gVar;
                            }
                        }
                    }
                }
            }
            if (gVar2.i(z11)) {
                return gVar2;
            }
            gVar2.k();
            if (this.f66183j == null) {
                m.a aVar4 = this.f66178e;
                if (aVar4 != null ? aVar4.a() : true) {
                    continue;
                } else {
                    m mVar2 = this.f66179f;
                    if (!(mVar2 != null ? mVar2.a() : true)) {
                        throw new IOException("exhausted all routes");
                    }
                }
            }
        }
        throw new IOException("Canceled");
    }

    public final boolean b(u url) {
        kotlin.jvm.internal.l.g(url, "url");
        u uVar = this.f66175b.f61331i;
        return url.f61456e == uVar.f61456e && kotlin.jvm.internal.l.c(url.f61455d, uVar.f61455d);
    }

    public final void c(IOException e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        this.f66183j = null;
        if ((e10 instanceof w) && ((w) e10).f74648a == qk.b.REFUSED_STREAM) {
            this.f66180g++;
        } else if (e10 instanceof qk.a) {
            this.f66181h++;
        } else {
            this.f66182i++;
        }
    }
}
