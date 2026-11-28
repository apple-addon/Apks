package nk;

import V0.m0;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.google.android.exoplayer2.util.Log;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import jk.A;
import jk.C5162a;
import jk.C5168g;
import jk.C5169h;
import jk.D;
import jk.G;
import jk.InterfaceC5166e;
import jk.p;
import jk.s;
import jk.t;
import jk.u;
import jk.y;
import jk.z;
import qk.r;
import qk.v;
import wk.B;
import wk.C;
import wk.C6716f;
import wk.C6719i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends qk.f.b implements jk.j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G f66204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Socket f66205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Socket f66206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public s f66207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public z f66208f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public qk.f f66209g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C f66210h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public B f66211i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f66212j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f66213k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f66214m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f66215n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f66216o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList f66217p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f66218q;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f66219a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Proxy.Type.HTTP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f66219a = iArr;
        }
    }

    public g(k connectionPool, G route) {
        kotlin.jvm.internal.l.g(connectionPool, "connectionPool");
        kotlin.jvm.internal.l.g(route, "route");
        this.f66204b = route;
        this.f66216o = 1;
        this.f66217p = new ArrayList();
        this.f66218q = Long.MAX_VALUE;
    }

    public static void d(y client, G failedRoute, IOException failure) {
        kotlin.jvm.internal.l.g(client, "client");
        kotlin.jvm.internal.l.g(failedRoute, "failedRoute");
        kotlin.jvm.internal.l.g(failure, "failure");
        if (failedRoute.f61321b.type() != Proxy.Type.DIRECT) {
            C5162a c5162a = failedRoute.f61320a;
            c5162a.f61330h.connectFailed(c5162a.f61331i.i(), failedRoute.f61321b.address(), failure);
        }
        m0 m0Var = client.f61512e0;
        synchronized (m0Var) {
            ((LinkedHashSet) m0Var.f23292a).add(failedRoute);
        }
    }

    @Override // qk.f.b
    public final synchronized void a(qk.f connection, v settings) {
        kotlin.jvm.internal.l.g(connection, "connection");
        kotlin.jvm.internal.l.g(settings, "settings");
        this.f66216o = (settings.f74646a & 16) != 0 ? settings.f74647b[4] : Log.LOG_LEVEL_OFF;
    }

    @Override // qk.f.b
    public final void b(r rVar) throws IOException {
        rVar.c(qk.b.REFUSED_STREAM, null);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:101:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:62:0x0109  */
    /* JADX WARN: Code duplicated, block: B:63:0x010f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0118  */
    /* JADX WARN: Code duplicated, block: B:67:0x011e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0122  */
    /* JADX WARN: Code duplicated, block: B:71:0x0126  */
    /* JADX WARN: Code duplicated, block: B:77:0x0136  */
    /* JADX WARN: Code duplicated, block: B:79:0x013a A[LOOP:0: B:18:0x006c->B:79:0x013a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:95:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0140 A[SYNTHETIC] */
    public final void c(int i10, int i11, int i12, boolean z10, InterfaceC5166e interfaceC5166e, p pVar) throws Throwable {
        IOException iOException;
        Socket socket;
        Socket socket2;
        InterfaceC5166e call = interfaceC5166e;
        p eventListener = pVar;
        kotlin.jvm.internal.l.g(call, "call");
        kotlin.jvm.internal.l.g(eventListener, "eventListener");
        if (this.f66208f != null) {
            throw new IllegalStateException("already connected");
        }
        List<jk.k> list = this.f66204b.f61320a.f61333k;
        b bVar = new b(list);
        C5162a c5162a = this.f66204b.f61320a;
        if (c5162a.f61325c == null) {
            if (!list.contains(jk.k.f61403f)) {
                throw new l(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.f66204b.f61320a.f61331i.f61455d;
            sk.h hVar = sk.h.f75819a;
            if (!sk.h.f75819a.f(str)) {
                throw new l(new UnknownServiceException(F9.j.c("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (c5162a.f61332j.contains(z.H2_PRIOR_KNOWLEDGE)) {
            throw new l(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        l lVar = null;
        while (true) {
            try {
                G g10 = this.f66204b;
                try {
                    try {
                        if (g10.f61320a.f61325c != null && g10.f61321b.type() == Proxy.Type.HTTP) {
                            p pVar2 = eventListener;
                            InterfaceC5166e interfaceC5166e2 = call;
                            try {
                                f(i10, i11, i12, interfaceC5166e2, pVar2);
                                call = interfaceC5166e2;
                                eventListener = pVar2;
                                if (this.f66205c != null) {
                                    break;
                                } else {
                                    break;
                                }
                            } catch (IOException e10) {
                                e = e10;
                                call = interfaceC5166e2;
                                eventListener = pVar2;
                                iOException = e;
                                socket = this.f66206d;
                                if (socket != null) {
                                    kk.b.e(socket);
                                }
                                socket2 = this.f66205c;
                                if (socket2 != null) {
                                    kk.b.e(socket2);
                                }
                                this.f66206d = null;
                                this.f66205c = null;
                                this.f66210h = null;
                                this.f66211i = null;
                                this.f66207e = null;
                                this.f66208f = null;
                                this.f66209g = null;
                                this.f66216o = 1;
                                G g11 = this.f66204b;
                                eventListener.connectFailed(call, g11.f61322c, g11.f61321b, null, iOException);
                                if (lVar == null) {
                                    lVar = new l(iOException);
                                } else {
                                    L0.a.g(lVar.f66230a, iOException);
                                    lVar.f66231b = iOException;
                                }
                                if (z10) {
                                    throw lVar;
                                }
                                bVar.f66156d = true;
                                if (bVar.f66155c) {
                                    throw lVar;
                                }
                                if (!(iOException instanceof ProtocolException)) {
                                    throw lVar;
                                }
                                if (!(iOException instanceof InterruptedIOException)) {
                                    throw lVar;
                                }
                                if (!(iOException instanceof SSLHandshakeException)) {
                                }
                                if (!(iOException instanceof SSLPeerUnverifiedException)) {
                                    throw lVar;
                                }
                                if (iOException instanceof SSLException) {
                                    throw lVar;
                                }
                                call = interfaceC5166e;
                                eventListener = pVar;
                            }
                        } else {
                            e(i10, i11, call, eventListener);
                        }
                        g(bVar, call, eventListener);
                        G g12 = this.f66204b;
                        eventListener.connectEnd(call, g12.f61322c, g12.f61321b, this.f66208f);
                        break;
                    } catch (IOException e11) {
                        e = e11;
                    }
                } catch (IOException e12) {
                    e = e12;
                    iOException = e;
                    socket = this.f66206d;
                    if (socket != null) {
                        kk.b.e(socket);
                    }
                    socket2 = this.f66205c;
                    if (socket2 != null) {
                        kk.b.e(socket2);
                    }
                    this.f66206d = null;
                    this.f66205c = null;
                    this.f66210h = null;
                    this.f66211i = null;
                    this.f66207e = null;
                    this.f66208f = null;
                    this.f66209g = null;
                    this.f66216o = 1;
                    G g13 = this.f66204b;
                    eventListener.connectFailed(call, g13.f61322c, g13.f61321b, null, iOException);
                    if (lVar == null) {
                        lVar = new l(iOException);
                    } else {
                        L0.a.g(lVar.f66230a, iOException);
                        lVar.f66231b = iOException;
                    }
                    if (z10) {
                        throw lVar;
                    }
                    bVar.f66156d = true;
                    if (bVar.f66155c) {
                        throw lVar;
                    }
                    if (!(iOException instanceof ProtocolException)) {
                        throw lVar;
                    }
                    if (!(iOException instanceof InterruptedIOException)) {
                        throw lVar;
                    }
                    if (!(iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) {
                        throw lVar;
                    }
                    if (!(iOException instanceof SSLPeerUnverifiedException)) {
                        throw lVar;
                    }
                    if (iOException instanceof SSLException) {
                        throw lVar;
                    }
                    call = interfaceC5166e;
                    eventListener = pVar;
                }
            } catch (IOException e13) {
                e = e13;
            }
            call = interfaceC5166e;
            eventListener = pVar;
        }
        G g14 = this.f66204b;
        if (g14.f61320a.f61325c != null && g14.f61321b.type() == Proxy.Type.HTTP && this.f66205c == null) {
            throw new l(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        this.f66218q = System.nanoTime();
    }

    public final void e(int i10, int i11, InterfaceC5166e interfaceC5166e, p pVar) throws IOException {
        Socket socketCreateSocket;
        G g10 = this.f66204b;
        Proxy proxy = g10.f61321b;
        C5162a c5162a = g10.f61320a;
        Proxy.Type type = proxy.type();
        int i12 = type == null ? -1 : a.f66219a[type.ordinal()];
        if (i12 == 1 || i12 == 2) {
            socketCreateSocket = c5162a.f61324b.createSocket();
            kotlin.jvm.internal.l.d(socketCreateSocket);
        } else {
            socketCreateSocket = new Socket(proxy);
        }
        this.f66205c = socketCreateSocket;
        pVar.connectStart(interfaceC5166e, this.f66204b.f61322c, proxy);
        socketCreateSocket.setSoTimeout(i11);
        try {
            sk.h hVar = sk.h.f75819a;
            sk.h hVar2 = sk.h.f75819a;
            InetSocketAddress address = this.f66204b.f61322c;
            hVar2.getClass();
            kotlin.jvm.internal.l.g(address, "address");
            socketCreateSocket.connect(address, i10);
            try {
                this.f66210h = wk.v.b(wk.v.e(socketCreateSocket));
                this.f66211i = wk.v.a(wk.v.d(socketCreateSocket));
            } catch (NullPointerException e10) {
                if (kotlin.jvm.internal.l.c(e10.getMessage(), "throw with null exception")) {
                    throw new IOException(e10);
                }
            }
        } catch (ConnectException e11) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f66204b.f61322c);
            connectException.initCause(e11);
            throw connectException;
        }
    }

    public final void f(int i10, int i11, int i12, InterfaceC5166e interfaceC5166e, p pVar) throws IOException {
        A.a aVar = new A.a();
        G g10 = this.f66204b;
        u url = g10.f61320a.f61331i;
        kotlin.jvm.internal.l.g(url, "url");
        aVar.f61284a = url;
        aVar.f("CONNECT", null);
        C5162a c5162a = g10.f61320a;
        aVar.d("Host", kk.b.w(c5162a.f61331i, true));
        aVar.d("Proxy-Connection", "Keep-Alive");
        aVar.d(AppleHeaderName.UserAgent, "okhttp/4.12.0");
        A aB = aVar.b();
        D.a aVar2 = new D.a();
        aVar2.f61305a = aB;
        z protocol = z.HTTP_1_1;
        kotlin.jvm.internal.l.g(protocol, "protocol");
        aVar2.f61306b = protocol;
        aVar2.f61307c = 407;
        aVar2.f61308d = "Preemptive Authenticate";
        aVar2.f61311g = kk.b.f62959c;
        aVar2.f61315k = -1L;
        aVar2.l = -1L;
        t.a aVar3 = aVar2.f61310f;
        aVar3.getClass();
        t.b.a("Proxy-Authenticate");
        t.b.b("OkHttp-Preemptive", "Proxy-Authenticate");
        aVar3.g("Proxy-Authenticate");
        aVar3.c("Proxy-Authenticate", "OkHttp-Preemptive");
        aVar2.a();
        c5162a.f61328f.getClass();
        e(i10, i11, interfaceC5166e, pVar);
        String str = "CONNECT " + kk.b.w(aB.f61278a, true) + " HTTP/1.1";
        C c10 = this.f66210h;
        kotlin.jvm.internal.l.d(c10);
        B b10 = this.f66211i;
        kotlin.jvm.internal.l.d(b10);
        pk.b bVar = new pk.b(null, this, c10, b10);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c10.f82376a.q().g(i11);
        b10.f82373a.q().g(i12);
        bVar.k(aB.f61280c, str);
        bVar.a();
        D.a aVarF = bVar.f(false);
        kotlin.jvm.internal.l.d(aVarF);
        aVarF.f61305a = aB;
        D dA = aVarF.a();
        long jK = kk.b.k(dA);
        if (jK != -1) {
            pk.b.d dVarJ = bVar.j(jK);
            kk.b.u(dVarJ, Log.LOG_LEVEL_OFF);
            dVarJ.close();
        }
        int i13 = dA.f61296d;
        if (i13 != 200) {
            if (i13 != 407) {
                throw new IOException(F9.c.a(i13, "Unexpected response code for CONNECT: "));
            }
            c5162a.f61328f.getClass();
            throw new IOException("Failed to authenticate with proxy");
        }
        if (!c10.f82377b.h() || !b10.f82374b.h()) {
            throw new IOException("TLS tunnel buffered too many bytes!");
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void g(b bVar, InterfaceC5166e interfaceC5166e, p pVar) throws Throwable {
        z zVarA;
        C5162a c5162a = this.f66204b.f61320a;
        if (c5162a.f61325c == null) {
            List<z> list = c5162a.f61332j;
            z zVar = z.H2_PRIOR_KNOWLEDGE;
            if (!list.contains(zVar)) {
                this.f66206d = this.f66205c;
                this.f66208f = z.HTTP_1_1;
                return;
            } else {
                this.f66206d = this.f66205c;
                this.f66208f = zVar;
                l();
                return;
            }
        }
        pVar.secureConnectStart(interfaceC5166e);
        C5162a c5162a2 = this.f66204b.f61320a;
        SSLSocketFactory sSLSocketFactory = c5162a2.f61325c;
        SSLSocket sSLSocket = null;
        String strE = null;
        try {
            kotlin.jvm.internal.l.d(sSLSocketFactory);
            Socket socket = this.f66205c;
            u uVar = c5162a2.f61331i;
            Socket socketCreateSocket = sSLSocketFactory.createSocket(socket, uVar.f61455d, uVar.f61456e, true);
            kotlin.jvm.internal.l.e(socketCreateSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                jk.k kVarA = bVar.a(sSLSocket2);
                if (kVarA.f61405b) {
                    sk.h hVar = sk.h.f75819a;
                    sk.h.f75819a.d(sSLSocket2, c5162a2.f61331i.f61455d, c5162a2.f61332j);
                }
                sSLSocket2.startHandshake();
                SSLSession sslSocketSession = sSLSocket2.getSession();
                kotlin.jvm.internal.l.f(sslSocketSession, "sslSocketSession");
                s sVarA = s.a.a(sslSocketSession);
                HostnameVerifier hostnameVerifier = c5162a2.f61326d;
                kotlin.jvm.internal.l.d(hostnameVerifier);
                if (hostnameVerifier.verify(c5162a2.f61331i.f61455d, sslSocketSession)) {
                    C5168g c5168g = c5162a2.f61327e;
                    kotlin.jvm.internal.l.d(c5168g);
                    this.f66207e = new s(sVarA.f61443a, sVarA.f61444b, sVarA.f61445c, new h(c5168g, sVarA, c5162a2));
                    c5168g.a(c5162a2.f61331i.f61455d, new i(this));
                    if (kVarA.f61405b) {
                        sk.h hVar2 = sk.h.f75819a;
                        strE = sk.h.f75819a.e(sSLSocket2);
                    }
                    this.f66206d = sSLSocket2;
                    this.f66210h = wk.v.b(wk.v.e(sSLSocket2));
                    this.f66211i = wk.v.a(wk.v.d(sSLSocket2));
                    if (strE != null) {
                        z.Companion.getClass();
                        zVarA = z.a.a(strE);
                    } else {
                        zVarA = z.HTTP_1_1;
                    }
                    this.f66208f = zVarA;
                    sk.h hVar3 = sk.h.f75819a;
                    sk.h.f75819a.a(sSLSocket2);
                    pVar.secureConnectEnd(interfaceC5166e, this.f66207e);
                    if (this.f66208f == z.HTTP_2) {
                        l();
                        return;
                    }
                    return;
                }
                List<Certificate> listA = sVarA.a();
                if (listA.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + c5162a2.f61331i.f61455d + " not verified (no certificates)");
                }
                Certificate certificate = listA.get(0);
                kotlin.jvm.internal.l.e(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                X509Certificate x509Certificate = (X509Certificate) certificate;
                StringBuilder sb2 = new StringBuilder("\n              |Hostname ");
                sb2.append(c5162a2.f61331i.f61455d);
                sb2.append(" not verified:\n              |    certificate: ");
                C5168g c5168g2 = C5168g.f61377c;
                StringBuilder sb3 = new StringBuilder("sha256/");
                C6719i c6719i = C6719i.f82416d;
                byte[] encoded = x509Certificate.getPublicKey().getEncoded();
                kotlin.jvm.internal.l.f(encoded, "publicKey.encoded");
                sb3.append(C6719i.a.d(encoded).g("SHA-256").a());
                sb2.append(sb3.toString());
                sb2.append("\n              |    DN: ");
                sb2.append(x509Certificate.getSubjectDN().getName());
                sb2.append("\n              |    subjectAltNames: ");
                sb2.append(p042bi.v.u0(vk.d.a(x509Certificate, 2), vk.d.a(x509Certificate, 7)));
                sb2.append("\n              ");
                throw new SSLPeerUnverifiedException(Gj.s.m(sb2.toString()));
            } catch (Throwable th2) {
                th = th2;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    sk.h hVar4 = sk.h.f75819a;
                    sk.h.f75819a.a(sSLSocket);
                }
                if (sSLSocket != null) {
                    kk.b.e(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final boolean h(C5162a c5162a, ArrayList arrayList) {
        s sVar;
        byte[] bArr = kk.b.f62957a;
        if (this.f66217p.size() < this.f66216o && !this.f66212j) {
            G g10 = this.f66204b;
            if (g10.f61320a.a(c5162a)) {
                u uVar = c5162a.f61331i;
                String str = uVar.f61455d;
                C5162a c5162a2 = g10.f61320a;
                if (kotlin.jvm.internal.l.c(str, c5162a2.f61331i.f61455d)) {
                    return true;
                }
                if (this.f66209g != null && arrayList != null && !arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        G g11 = (G) it.next();
                        Proxy.Type type = g11.f61321b.type();
                        Proxy.Type type2 = Proxy.Type.DIRECT;
                        if (type == type2 && g10.f61321b.type() == type2) {
                            if (kotlin.jvm.internal.l.c(g10.f61322c, g11.f61322c)) {
                                if (c5162a.f61326d != vk.d.f77934a) {
                                    break;
                                }
                                byte[] bArr2 = kk.b.f62957a;
                                u uVar2 = c5162a2.f61331i;
                                if (uVar.f61456e != uVar2.f61456e) {
                                    break;
                                }
                                String str2 = uVar2.f61455d;
                                String hostname = uVar.f61455d;
                                if (!kotlin.jvm.internal.l.c(hostname, str2)) {
                                    if (!this.f66213k && (sVar = this.f66207e) != null) {
                                        List<Certificate> listA = sVar.a();
                                        if (!listA.isEmpty()) {
                                            Certificate certificate = listA.get(0);
                                            kotlin.jvm.internal.l.e(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                                            if (!vk.d.c(hostname, (X509Certificate) certificate)) {
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    } else {
                                        break;
                                        break;
                                    }
                                }
                                try {
                                    C5168g c5168g = c5162a.f61327e;
                                    kotlin.jvm.internal.l.d(c5168g);
                                    s sVar2 = this.f66207e;
                                    kotlin.jvm.internal.l.d(sVar2);
                                    List<Certificate> peerCertificates = sVar2.a();
                                    kotlin.jvm.internal.l.g(hostname, "hostname");
                                    kotlin.jvm.internal.l.g(peerCertificates, "peerCertificates");
                                    c5168g.a(hostname, new C5169h(c5168g, peerCertificates, hostname));
                                    return true;
                                } catch (SSLPeerUnverifiedException unused) {
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean i(boolean z10) {
        long j10;
        byte[] bArr = kk.b.f62957a;
        long jNanoTime = System.nanoTime();
        Socket socket = this.f66205c;
        kotlin.jvm.internal.l.d(socket);
        Socket socket2 = this.f66206d;
        kotlin.jvm.internal.l.d(socket2);
        C c10 = this.f66210h;
        kotlin.jvm.internal.l.d(c10);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        qk.f fVar = this.f66209g;
        if (fVar != null) {
            synchronized (fVar) {
                if (fVar.f74546f) {
                    return false;
                }
                return fVar.f74529H >= fVar.f74552y || jNanoTime < fVar.f74530L;
            }
        }
        synchronized (this) {
            j10 = jNanoTime - this.f66218q;
        }
        if (j10 < 10000000000L || !z10) {
            return true;
        }
        try {
            int soTimeout = socket2.getSoTimeout();
            try {
                socket2.setSoTimeout(1);
                return !c10.a();
            } finally {
                socket2.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public final ok.d j(y client, ok.f fVar) throws SocketException {
        kotlin.jvm.internal.l.g(client, "client");
        Socket socket = this.f66206d;
        kotlin.jvm.internal.l.d(socket);
        C c10 = this.f66210h;
        kotlin.jvm.internal.l.d(c10);
        B b10 = this.f66211i;
        kotlin.jvm.internal.l.d(b10);
        qk.f fVar2 = this.f66209g;
        if (fVar2 != null) {
            return new qk.p(client, this, fVar, fVar2);
        }
        int i10 = fVar.f67440g;
        socket.setSoTimeout(i10);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c10.f82376a.q().g(i10);
        b10.f82373a.q().g(fVar.f67441h);
        return new pk.b(client, this, c10, b10);
    }

    public final synchronized void k() {
        this.f66212j = true;
    }

    public final void l() throws IOException {
        int i10;
        Socket socket = this.f66206d;
        kotlin.jvm.internal.l.d(socket);
        C c10 = this.f66210h;
        kotlin.jvm.internal.l.d(c10);
        B b10 = this.f66211i;
        kotlin.jvm.internal.l.d(b10);
        socket.setSoTimeout(0);
        mk.d dVar = mk.d.f65635h;
        qk.f.a aVar = new qk.f.a(dVar);
        String peerName = this.f66204b.f61320a.f61331i.f61455d;
        kotlin.jvm.internal.l.g(peerName, "peerName");
        aVar.f74554b = socket;
        String str = kk.b.f62963g + ' ' + peerName;
        kotlin.jvm.internal.l.g(str, "<set-?>");
        aVar.f74555c = str;
        aVar.f74556d = c10;
        aVar.f74557e = b10;
        aVar.f74558f = this;
        qk.f fVar = new qk.f(aVar);
        this.f66209g = fVar;
        v vVar = qk.f.f74528b0;
        this.f66216o = (vVar.f74646a & 16) != 0 ? vVar.f74647b[4] : Log.LOG_LEVEL_OFF;
        qk.s sVar = fVar.f74538Y;
        synchronized (sVar) {
            try {
                if (sVar.f74637d) {
                    throw new IOException("closed");
                }
                Logger logger = qk.s.f74633f;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(kk.b.i(">> CONNECTION " + qk.e.f74524b.o(), new Object[0]));
                }
                sVar.f74634a.X(qk.e.f74524b);
                sVar.f74634a.flush();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        qk.s sVar2 = fVar.f74538Y;
        v settings = fVar.f74531M;
        synchronized (sVar2) {
            try {
                kotlin.jvm.internal.l.g(settings, "settings");
                if (sVar2.f74637d) {
                    throw new IOException("closed");
                }
                sVar2.c(0, Integer.bitCount(settings.f74646a) * 6, 4, 0);
                int i11 = 0;
                while (i11 < 10) {
                    boolean z10 = true;
                    if (((1 << i11) & settings.f74646a) == 0) {
                        z10 = false;
                    }
                    if (z10) {
                        if (i11 != 4) {
                            i10 = i11 != 7 ? i11 : 4;
                        } else {
                            i10 = 3;
                        }
                        B b11 = sVar2.f74634a;
                        if (b11.f82375c) {
                            throw new IllegalStateException("closed");
                        }
                        C6716f c6716f = b11.f82374b;
                        wk.D dS = c6716f.S(2);
                        int i12 = dS.f82382c;
                        byte[] bArr = dS.f82380a;
                        bArr[i12] = (byte) ((i10 >>> 8) & 255);
                        bArr[i12 + 1] = (byte) (i10 & 255);
                        dS.f82382c = i12 + 2;
                        c6716f.f82414b += 2;
                        b11.a();
                        sVar2.f74634a.b(settings.f74647b[i11]);
                    }
                    i11++;
                }
                sVar2.f74634a.flush();
            } catch (Throwable th3) {
                throw th3;
            }
        }
        int iA = fVar.f74531M.a();
        if (iA != 65535) {
            fVar.f74538Y.l(0, iA - 65535);
        }
        dVar.e().c(new mk.b(fVar.f74543c, fVar.f74539Z), 0L);
    }

    public final String toString() {
        Object obj;
        StringBuilder sb2 = new StringBuilder("Connection{");
        G g10 = this.f66204b;
        sb2.append(g10.f61320a.f61331i.f61455d);
        sb2.append(':');
        sb2.append(g10.f61320a.f61331i.f61456e);
        sb2.append(", proxy=");
        sb2.append(g10.f61321b);
        sb2.append(" hostAddress=");
        sb2.append(g10.f61322c);
        sb2.append(" cipherSuite=");
        s sVar = this.f66207e;
        if (sVar == null || (obj = sVar.f61444b) == null) {
            obj = "none";
        }
        sb2.append(obj);
        sb2.append(" protocol=");
        sb2.append(this.f66208f);
        sb2.append('}');
        return sb2.toString();
    }
}
