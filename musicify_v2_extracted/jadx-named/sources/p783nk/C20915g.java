package p783nk;

import bi.C10083v;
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
import kotlin.jvm.internal.C19981l;
import mk.C20709b;
import mk.C20711d;
import p118F9.C1357c;
import p118F9.C1364j;
import p149Gj.C1728s;
import p234L0.C3408a;
import p438V0.C7005m0;
import p721jk.AbstractC19595p;
import p721jk.C19572A;
import p721jk.C19575D;
import p721jk.C19578G;
import p721jk.C19580a;
import p721jk.C19586g;
import p721jk.C19587h;
import p721jk.C19590k;
import p721jk.C19598s;
import p721jk.C19599t;
import p721jk.C19600u;
import p721jk.C19604y;
import p721jk.EnumC19605z;
import p721jk.InterfaceC19584e;
import p721jk.InterfaceC19589j;
import p739kk.C19958b;
import p805ok.C21259f;
import p805ok.InterfaceC21257d;
import p839qk.C22875e;
import p839qk.C22876f;
import p839qk.C22886p;
import p839qk.C22888r;
import p839qk.C22889s;
import p839qk.C22892v;
import p839qk.EnumC22872b;
import p919vk.C23863d;
import p939wk.C24727B;
import p939wk.C24728C;
import p939wk.C24729D;
import p939wk.C24742f;
import p939wk.C24745i;
import p939wk.C24758v;
import pk.C21672b;
import sk.C23242h;

/* JADX INFO: renamed from: nk.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20915g extends C22876f.b implements InterfaceC19589j {

    /* JADX INFO: renamed from: b */
    public final C19578G f67866b;

    /* JADX INFO: renamed from: c */
    public Socket f67867c;

    /* JADX INFO: renamed from: d */
    public Socket f67868d;

    /* JADX INFO: renamed from: e */
    public C19598s f67869e;

    /* JADX INFO: renamed from: f */
    public EnumC19605z f67870f;

    /* JADX INFO: renamed from: g */
    public C22876f f67871g;

    /* JADX INFO: renamed from: h */
    public C24728C f67872h;

    /* JADX INFO: renamed from: i */
    public C24727B f67873i;

    /* JADX INFO: renamed from: j */
    public boolean f67874j;

    /* JADX INFO: renamed from: k */
    public boolean f67875k;

    /* JADX INFO: renamed from: l */
    public int f67876l;

    /* JADX INFO: renamed from: m */
    public int f67877m;

    /* JADX INFO: renamed from: n */
    public int f67878n;

    /* JADX INFO: renamed from: o */
    public int f67879o;

    /* JADX INFO: renamed from: p */
    public final ArrayList f67880p;

    /* JADX INFO: renamed from: q */
    public long f67881q;

    /* JADX INFO: renamed from: nk.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f67882a;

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
            f67882a = iArr;
        }
    }

    public C20915g(C20919k connectionPool, C19578G route) {
        C19981l.m26525g(connectionPool, "connectionPool");
        C19981l.m26525g(route, "route");
        this.f67866b = route;
        this.f67879o = 1;
        this.f67880p = new ArrayList();
        this.f67881q = Long.MAX_VALUE;
    }

    /* JADX INFO: renamed from: d */
    public static void m27485d(C19604y client, C19578G failedRoute, IOException failure) {
        C19981l.m26525g(client, "client");
        C19981l.m26525g(failedRoute, "failedRoute");
        C19981l.m26525g(failure, "failure");
        if (failedRoute.f62912b.type() != Proxy.Type.DIRECT) {
            C19580a c19580a = failedRoute.f62911a;
            c19580a.f62921h.connectFailed(c19580a.f62922i.m26046i(), failedRoute.f62912b.address(), failure);
        }
        C7005m0 c7005m0 = client.f63107e0;
        synchronized (c7005m0) {
            ((LinkedHashSet) c7005m0.f23593a).add(failedRoute);
        }
    }

    @Override // p839qk.C22876f.b
    /* JADX INFO: renamed from: a */
    public final synchronized void mo27486a(C22876f connection, C22892v settings) {
        C19981l.m26525g(connection, "connection");
        C19981l.m26525g(settings, "settings");
        this.f67879o = (settings.f76364a & 16) != 0 ? settings.f76365b[4] : Log.LOG_LEVEL_OFF;
    }

    @Override // p839qk.C22876f.b
    /* JADX INFO: renamed from: b */
    public final void mo27487b(C22888r c22888r) throws IOException {
        c22888r.m29201c(EnumC22872b.REFUSED_STREAM, null);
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
    /* JADX INFO: renamed from: c */
    public final void m27488c(int i10, int i11, int i12, boolean z10, InterfaceC19584e interfaceC19584e, AbstractC19595p abstractC19595p) throws Throwable {
        IOException iOException;
        Socket socket;
        Socket socket2;
        InterfaceC19584e call = interfaceC19584e;
        AbstractC19595p eventListener = abstractC19595p;
        C19981l.m26525g(call, "call");
        C19981l.m26525g(eventListener, "eventListener");
        if (this.f67870f != null) {
            throw new IllegalStateException("already connected");
        }
        List<C19590k> list = this.f67866b.f62911a.f62924k;
        C20910b c20910b = new C20910b(list);
        C19580a c19580a = this.f67866b.f62911a;
        if (c19580a.f62916c == null) {
            if (!list.contains(C19590k.f62997f)) {
                throw new C20920l(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.f67866b.f62911a.f62922i.f63050d;
            C23242h c23242h = C23242h.f77556a;
            if (!C23242h.f77556a.mo29537f(str)) {
                throw new C20920l(new UnknownServiceException(C1364j.m2297c("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (c19580a.f62923j.contains(EnumC19605z.H2_PRIOR_KNOWLEDGE)) {
            throw new C20920l(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        C20920l c20920l = null;
        while (true) {
            try {
                C19578G c19578g = this.f67866b;
                try {
                    try {
                        if (c19578g.f62911a.f62916c != null && c19578g.f62912b.type() == Proxy.Type.HTTP) {
                            AbstractC19595p abstractC19595p2 = eventListener;
                            InterfaceC19584e interfaceC19584e2 = call;
                            try {
                                m27490f(i10, i11, i12, interfaceC19584e2, abstractC19595p2);
                                call = interfaceC19584e2;
                                eventListener = abstractC19595p2;
                                if (this.f67867c != null) {
                                    break;
                                } else {
                                    break;
                                }
                            } catch (IOException e10) {
                                e = e10;
                                call = interfaceC19584e2;
                                eventListener = abstractC19595p2;
                                iOException = e;
                                socket = this.f67868d;
                                if (socket != null) {
                                    C19958b.m26463e(socket);
                                }
                                socket2 = this.f67867c;
                                if (socket2 != null) {
                                    C19958b.m26463e(socket2);
                                }
                                this.f67868d = null;
                                this.f67867c = null;
                                this.f67872h = null;
                                this.f67873i = null;
                                this.f67869e = null;
                                this.f67870f = null;
                                this.f67871g = null;
                                this.f67879o = 1;
                                C19578G c19578g2 = this.f67866b;
                                eventListener.connectFailed(call, c19578g2.f62913c, c19578g2.f62912b, null, iOException);
                                if (c20920l == null) {
                                    c20920l = new C20920l(iOException);
                                } else {
                                    C3408a.m5302g(c20920l.f67893a, iOException);
                                    c20920l.f67894b = iOException;
                                }
                                if (z10) {
                                    throw c20920l;
                                }
                                c20910b.f67817d = true;
                                if (c20910b.f67816c) {
                                    throw c20920l;
                                }
                                if (!(iOException instanceof ProtocolException)) {
                                    throw c20920l;
                                }
                                if (!(iOException instanceof InterruptedIOException)) {
                                    throw c20920l;
                                }
                                if (!(iOException instanceof SSLHandshakeException)) {
                                }
                                if (!(iOException instanceof SSLPeerUnverifiedException)) {
                                    throw c20920l;
                                }
                                if (iOException instanceof SSLException) {
                                    throw c20920l;
                                }
                                call = interfaceC19584e;
                                eventListener = abstractC19595p;
                            }
                        } else {
                            m27489e(i10, i11, call, eventListener);
                        }
                        m27491g(c20910b, call, eventListener);
                        C19578G c19578g3 = this.f67866b;
                        eventListener.connectEnd(call, c19578g3.f62913c, c19578g3.f62912b, this.f67870f);
                        break;
                    } catch (IOException e11) {
                        e = e11;
                    }
                } catch (IOException e12) {
                    e = e12;
                    iOException = e;
                    socket = this.f67868d;
                    if (socket != null) {
                        C19958b.m26463e(socket);
                    }
                    socket2 = this.f67867c;
                    if (socket2 != null) {
                        C19958b.m26463e(socket2);
                    }
                    this.f67868d = null;
                    this.f67867c = null;
                    this.f67872h = null;
                    this.f67873i = null;
                    this.f67869e = null;
                    this.f67870f = null;
                    this.f67871g = null;
                    this.f67879o = 1;
                    C19578G c19578g4 = this.f67866b;
                    eventListener.connectFailed(call, c19578g4.f62913c, c19578g4.f62912b, null, iOException);
                    if (c20920l == null) {
                        c20920l = new C20920l(iOException);
                    } else {
                        C3408a.m5302g(c20920l.f67893a, iOException);
                        c20920l.f67894b = iOException;
                    }
                    if (z10) {
                        throw c20920l;
                    }
                    c20910b.f67817d = true;
                    if (c20910b.f67816c) {
                        throw c20920l;
                    }
                    if (!(iOException instanceof ProtocolException)) {
                        throw c20920l;
                    }
                    if (!(iOException instanceof InterruptedIOException)) {
                        throw c20920l;
                    }
                    if (!(iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) {
                        throw c20920l;
                    }
                    if (!(iOException instanceof SSLPeerUnverifiedException)) {
                        throw c20920l;
                    }
                    if (iOException instanceof SSLException) {
                        throw c20920l;
                    }
                    call = interfaceC19584e;
                    eventListener = abstractC19595p;
                }
            } catch (IOException e13) {
                e = e13;
            }
            call = interfaceC19584e;
            eventListener = abstractC19595p;
        }
        C19578G c19578g5 = this.f67866b;
        if (c19578g5.f62911a.f62916c != null && c19578g5.f62912b.type() == Proxy.Type.HTTP && this.f67867c == null) {
            throw new C20920l(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        this.f67881q = System.nanoTime();
    }

    /* JADX INFO: renamed from: e */
    public final void m27489e(int i10, int i11, InterfaceC19584e interfaceC19584e, AbstractC19595p abstractC19595p) throws IOException {
        Socket socketCreateSocket;
        C19578G c19578g = this.f67866b;
        Proxy proxy = c19578g.f62912b;
        C19580a c19580a = c19578g.f62911a;
        Proxy.Type type = proxy.type();
        int i12 = type == null ? -1 : a.f67882a[type.ordinal()];
        if (i12 == 1 || i12 == 2) {
            socketCreateSocket = c19580a.f62915b.createSocket();
            C19981l.m26522d(socketCreateSocket);
        } else {
            socketCreateSocket = new Socket(proxy);
        }
        this.f67867c = socketCreateSocket;
        abstractC19595p.connectStart(interfaceC19584e, this.f67866b.f62913c, proxy);
        socketCreateSocket.setSoTimeout(i11);
        try {
            C23242h c23242h = C23242h.f77556a;
            C23242h c23242h2 = C23242h.f77556a;
            InetSocketAddress address = this.f67866b.f62913c;
            c23242h2.getClass();
            C19981l.m26525g(address, "address");
            socketCreateSocket.connect(address, i10);
            try {
                this.f67872h = C24758v.m30835b(C24758v.m30838e(socketCreateSocket));
                this.f67873i = C24758v.m30834a(C24758v.m30837d(socketCreateSocket));
            } catch (NullPointerException e10) {
                if (C19981l.m26521c(e10.getMessage(), "throw with null exception")) {
                    throw new IOException(e10);
                }
            }
        } catch (ConnectException e11) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f67866b.f62913c);
            connectException.initCause(e11);
            throw connectException;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m27490f(int i10, int i11, int i12, InterfaceC19584e interfaceC19584e, AbstractC19595p abstractC19595p) throws IOException {
        C19572A.a aVar = new C19572A.a();
        C19578G c19578g = this.f67866b;
        C19600u url = c19578g.f62911a.f62922i;
        C19981l.m26525g(url, "url");
        aVar.f62873a = url;
        aVar.m25968f("CONNECT", null);
        C19580a c19580a = c19578g.f62911a;
        aVar.m25966d("Host", C19958b.m26481w(c19580a.f62922i, true));
        aVar.m25966d("Proxy-Connection", "Keep-Alive");
        aVar.m25966d(AppleHeaderName.UserAgent, "okhttp/4.12.0");
        C19572A c19572aM25964b = aVar.m25964b();
        C19575D.a aVar2 = new C19575D.a();
        aVar2.f62895a = c19572aM25964b;
        EnumC19605z protocol = EnumC19605z.HTTP_1_1;
        C19981l.m26525g(protocol, "protocol");
        aVar2.f62896b = protocol;
        aVar2.f62897c = 407;
        aVar2.f62898d = "Preemptive Authenticate";
        aVar2.f62901g = C19958b.f64577c;
        aVar2.f62905k = -1L;
        aVar2.f62906l = -1L;
        C19599t.a aVar3 = aVar2.f62900f;
        aVar3.getClass();
        C19599t.b.m26035a("Proxy-Authenticate");
        C19599t.b.m26036b("OkHttp-Preemptive", "Proxy-Authenticate");
        aVar3.m26034g("Proxy-Authenticate");
        aVar3.m26030c("Proxy-Authenticate", "OkHttp-Preemptive");
        aVar2.m25978a();
        c19580a.f62919f.getClass();
        m27489e(i10, i11, interfaceC19584e, abstractC19595p);
        String str = "CONNECT " + C19958b.m26481w(c19572aM25964b.f62867a, true) + " HTTP/1.1";
        C24728C c24728c = this.f67872h;
        C19981l.m26522d(c24728c);
        C24727B c24727b = this.f67873i;
        C19981l.m26522d(c24727b);
        C21672b c21672b = new C21672b(null, this, c24728c, c24727b);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c24728c.f84220a.mo26910q().mo30777g(i11);
        c24727b.f84217a.mo28326q().mo30777g(i12);
        c21672b.m28324k(c19572aM25964b.f62869c, str);
        c21672b.mo28026a();
        C19575D.a aVarMo28031f = c21672b.mo28031f(false);
        C19981l.m26522d(aVarMo28031f);
        aVarMo28031f.f62895a = c19572aM25964b;
        C19575D c19575dM25978a = aVarMo28031f.m25978a();
        long jM26469k = C19958b.m26469k(c19575dM25978a);
        if (jM26469k != -1) {
            C21672b.d dVarM28323j = c21672b.m28323j(jM26469k);
            C19958b.m26479u(dVarM28323j, Log.LOG_LEVEL_OFF);
            dVarM28323j.close();
        }
        int i13 = c19575dM25978a.f62885d;
        if (i13 != 200) {
            if (i13 != 407) {
                throw new IOException(C1357c.m2282a(i13, "Unexpected response code for CONNECT: "));
            }
            c19580a.f62919f.getClass();
            throw new IOException("Failed to authenticate with proxy");
        }
        if (!c24728c.f84221b.m30796h() || !c24727b.f84218b.m30796h()) {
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
    /* JADX INFO: renamed from: g */
    public final void m27491g(C20910b c20910b, InterfaceC19584e interfaceC19584e, AbstractC19595p abstractC19595p) throws Throwable {
        EnumC19605z enumC19605zM26070a;
        C19580a c19580a = this.f67866b.f62911a;
        if (c19580a.f62916c == null) {
            List<EnumC19605z> list = c19580a.f62923j;
            EnumC19605z enumC19605z = EnumC19605z.H2_PRIOR_KNOWLEDGE;
            if (!list.contains(enumC19605z)) {
                this.f67868d = this.f67867c;
                this.f67870f = EnumC19605z.HTTP_1_1;
                return;
            } else {
                this.f67868d = this.f67867c;
                this.f67870f = enumC19605z;
                m27496l();
                return;
            }
        }
        abstractC19595p.secureConnectStart(interfaceC19584e);
        C19580a c19580a2 = this.f67866b.f62911a;
        SSLSocketFactory sSLSocketFactory = c19580a2.f62916c;
        SSLSocket sSLSocket = null;
        String strMo29536e = null;
        try {
            C19981l.m26522d(sSLSocketFactory);
            Socket socket = this.f67867c;
            C19600u c19600u = c19580a2.f62922i;
            Socket socketCreateSocket = sSLSocketFactory.createSocket(socket, c19600u.f63050d, c19600u.f63051e, true);
            C19981l.m26523e(socketCreateSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                C19590k c19590kM27466a = c20910b.m27466a(sSLSocket2);
                if (c19590kM27466a.f62999b) {
                    C23242h c23242h = C23242h.f77556a;
                    C23242h.f77556a.mo29535d(sSLSocket2, c19580a2.f62922i.f63050d, c19580a2.f62923j);
                }
                sSLSocket2.startHandshake();
                SSLSession sslSocketSession = sSLSocket2.getSession();
                C19981l.m26524f(sslSocketSession, "sslSocketSession");
                C19598s c19598sM26021a = C19598s.a.m26021a(sslSocketSession);
                HostnameVerifier hostnameVerifier = c19580a2.f62917d;
                C19981l.m26522d(hostnameVerifier);
                if (hostnameVerifier.verify(c19580a2.f62922i.f63050d, sslSocketSession)) {
                    C19586g c19586g = c19580a2.f62918e;
                    C19981l.m26522d(c19586g);
                    this.f67869e = new C19598s(c19598sM26021a.f63038a, c19598sM26021a.f63039b, c19598sM26021a.f63040c, new C20916h(c19586g, c19598sM26021a, c19580a2));
                    c19586g.m25999a(c19580a2.f62922i.f63050d, new C20917i(this));
                    if (c19590kM27466a.f62999b) {
                        C23242h c23242h2 = C23242h.f77556a;
                        strMo29536e = C23242h.f77556a.mo29536e(sSLSocket2);
                    }
                    this.f67868d = sSLSocket2;
                    this.f67872h = C24758v.m30835b(C24758v.m30838e(sSLSocket2));
                    this.f67873i = C24758v.m30834a(C24758v.m30837d(sSLSocket2));
                    if (strMo29536e != null) {
                        EnumC19605z.Companion.getClass();
                        enumC19605zM26070a = EnumC19605z.a.m26070a(strMo29536e);
                    } else {
                        enumC19605zM26070a = EnumC19605z.HTTP_1_1;
                    }
                    this.f67870f = enumC19605zM26070a;
                    C23242h c23242h3 = C23242h.f77556a;
                    C23242h.f77556a.mo29542a(sSLSocket2);
                    abstractC19595p.secureConnectEnd(interfaceC19584e, this.f67869e);
                    if (this.f67870f == EnumC19605z.HTTP_2) {
                        m27496l();
                        return;
                    }
                    return;
                }
                List<Certificate> listM26020a = c19598sM26021a.m26020a();
                if (listM26020a.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + c19580a2.f62922i.f63050d + " not verified (no certificates)");
                }
                Certificate certificate = listM26020a.get(0);
                C19981l.m26523e(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                X509Certificate x509Certificate = (X509Certificate) certificate;
                StringBuilder sb2 = new StringBuilder("\n              |Hostname ");
                sb2.append(c19580a2.f62922i.f63050d);
                sb2.append(" not verified:\n              |    certificate: ");
                C19586g c19586g2 = C19586g.f62970c;
                StringBuilder sb3 = new StringBuilder("sha256/");
                C24745i c24745i = C24745i.f84261d;
                byte[] encoded = x509Certificate.getPublicKey().getEncoded();
                C19981l.m26524f(encoded, "publicKey.encoded");
                sb3.append(C24745i.a.m30821d(encoded).mo30759g("SHA-256").mo30758a());
                sb2.append(sb3.toString());
                sb2.append("\n              |    DN: ");
                sb2.append(x509Certificate.getSubjectDN().getName());
                sb2.append("\n              |    subjectAltNames: ");
                sb2.append(C10083v.m14465u0(C23863d.m30256a(x509Certificate, 2), C23863d.m30256a(x509Certificate, 7)));
                sb2.append("\n              ");
                throw new SSLPeerUnverifiedException(C1728s.m2963m(sb2.toString()));
            } catch (Throwable th2) {
                th = th2;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    C23242h c23242h4 = C23242h.f77556a;
                    C23242h.f77556a.mo29542a(sSLSocket);
                }
                if (sSLSocket != null) {
                    C19958b.m26463e(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m27492h(C19580a c19580a, ArrayList arrayList) {
        C19598s c19598s;
        byte[] bArr = C19958b.f64575a;
        if (this.f67880p.size() < this.f67879o && !this.f67874j) {
            C19578G c19578g = this.f67866b;
            if (c19578g.f62911a.m25984a(c19580a)) {
                C19600u c19600u = c19580a.f62922i;
                String str = c19600u.f63050d;
                C19580a c19580a2 = c19578g.f62911a;
                if (C19981l.m26521c(str, c19580a2.f62922i.f63050d)) {
                    return true;
                }
                if (this.f67871g != null && arrayList != null && !arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C19578G c19578g2 = (C19578G) it.next();
                        Proxy.Type type = c19578g2.f62912b.type();
                        Proxy.Type type2 = Proxy.Type.DIRECT;
                        if (type == type2 && c19578g.f62912b.type() == type2) {
                            if (C19981l.m26521c(c19578g.f62913c, c19578g2.f62913c)) {
                                if (c19580a.f62917d != C23863d.f79699a) {
                                    break;
                                }
                                byte[] bArr2 = C19958b.f64575a;
                                C19600u c19600u2 = c19580a2.f62922i;
                                if (c19600u.f63051e != c19600u2.f63051e) {
                                    break;
                                }
                                String str2 = c19600u2.f63050d;
                                String hostname = c19600u.f63050d;
                                if (!C19981l.m26521c(hostname, str2)) {
                                    if (!this.f67875k && (c19598s = this.f67869e) != null) {
                                        List<Certificate> listM26020a = c19598s.m26020a();
                                        if (!listM26020a.isEmpty()) {
                                            Certificate certificate = listM26020a.get(0);
                                            C19981l.m26523e(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                                            if (!C23863d.m30258c(hostname, (X509Certificate) certificate)) {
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
                                    C19586g c19586g = c19580a.f62918e;
                                    C19981l.m26522d(c19586g);
                                    C19598s c19598s2 = this.f67869e;
                                    C19981l.m26522d(c19598s2);
                                    List<Certificate> peerCertificates = c19598s2.m26020a();
                                    C19981l.m26525g(hostname, "hostname");
                                    C19981l.m26525g(peerCertificates, "peerCertificates");
                                    c19586g.m25999a(hostname, new C19587h(c19586g, peerCertificates, hostname));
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

    /* JADX INFO: renamed from: i */
    public final boolean m27493i(boolean z10) {
        long j10;
        byte[] bArr = C19958b.f64575a;
        long jNanoTime = System.nanoTime();
        Socket socket = this.f67867c;
        C19981l.m26522d(socket);
        Socket socket2 = this.f67868d;
        C19981l.m26522d(socket2);
        C24728C c24728c = this.f67872h;
        C19981l.m26522d(c24728c);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        C22876f c22876f = this.f67871g;
        if (c22876f != null) {
            synchronized (c22876f) {
                if (c22876f.f76262f) {
                    return false;
                }
                return c22876f.f76245H >= c22876f.f76269y || jNanoTime < c22876f.f76246L;
            }
        }
        synchronized (this) {
            j10 = jNanoTime - this.f67881q;
        }
        if (j10 < 10000000000L || !z10) {
            return true;
        }
        try {
            int soTimeout = socket2.getSoTimeout();
            try {
                socket2.setSoTimeout(1);
                return !c24728c.m30731a();
            } finally {
                socket2.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    /* JADX INFO: renamed from: j */
    public final InterfaceC21257d m27494j(C19604y client, C21259f c21259f) throws SocketException {
        C19981l.m26525g(client, "client");
        Socket socket = this.f67868d;
        C19981l.m26522d(socket);
        C24728C c24728c = this.f67872h;
        C19981l.m26522d(c24728c);
        C24727B c24727b = this.f67873i;
        C19981l.m26522d(c24727b);
        C22876f c22876f = this.f67871g;
        if (c22876f != null) {
            return new C22886p(client, this, c21259f, c22876f);
        }
        int i10 = c21259f.f69118g;
        socket.setSoTimeout(i10);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c24728c.f84220a.mo26910q().mo30777g(i10);
        c24727b.f84217a.mo28326q().mo30777g(c21259f.f69119h);
        return new C21672b(client, this, c24728c, c24727b);
    }

    /* JADX INFO: renamed from: k */
    public final synchronized void m27495k() {
        this.f67874j = true;
    }

    /* JADX INFO: renamed from: l */
    public final void m27496l() throws IOException {
        int i10;
        Socket socket = this.f67868d;
        C19981l.m26522d(socket);
        C24728C c24728c = this.f67872h;
        C19981l.m26522d(c24728c);
        C24727B c24727b = this.f67873i;
        C19981l.m26522d(c24727b);
        socket.setSoTimeout(0);
        C20711d c20711d = C20711d.f67291h;
        C22876f.a aVar = new C22876f.a(c20711d);
        String peerName = this.f67866b.f62911a.f62922i.f63050d;
        C19981l.m26525g(peerName, "peerName");
        aVar.f76271b = socket;
        String str = C19958b.f64581g + ' ' + peerName;
        C19981l.m26525g(str, "<set-?>");
        aVar.f76272c = str;
        aVar.f76273d = c24728c;
        aVar.f76274e = c24727b;
        aVar.f76275f = this;
        C22876f c22876f = new C22876f(aVar);
        this.f67871g = c22876f;
        C22892v c22892v = C22876f.f76244b0;
        this.f67879o = (c22892v.f76364a & 16) != 0 ? c22892v.f76365b[4] : Log.LOG_LEVEL_OFF;
        C22889s c22889s = c22876f.f76254Y;
        synchronized (c22889s) {
            try {
                if (c22889s.f76355d) {
                    throw new IOException("closed");
                }
                Logger logger = C22889s.f76351f;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(C19958b.m26467i(">> CONNECTION " + C22875e.f76240b.mo30761o(), new Object[0]));
                }
                c22889s.f76352a.mo30722X(C22875e.f76240b);
                c22889s.f76352a.flush();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C22889s c22889s2 = c22876f.f76254Y;
        C22892v settings = c22876f.f76247M;
        synchronized (c22889s2) {
            try {
                C19981l.m26525g(settings, "settings");
                if (c22889s2.f76355d) {
                    throw new IOException("closed");
                }
                c22889s2.m29214c(0, Integer.bitCount(settings.f76364a) * 6, 4, 0);
                int i11 = 0;
                while (i11 < 10) {
                    boolean z10 = true;
                    if (((1 << i11) & settings.f76364a) == 0) {
                        z10 = false;
                    }
                    if (z10) {
                        if (i11 != 4) {
                            i10 = i11 != 7 ? i11 : 4;
                        } else {
                            i10 = 3;
                        }
                        C24727B c24727b2 = c22889s2.f76352a;
                        if (c24727b2.f84219c) {
                            throw new IllegalStateException("closed");
                        }
                        C24742f c24742f = c24727b2.f84218b;
                        C24729D c24729dM30789S = c24742f.m30789S(2);
                        int i12 = c24729dM30789S.f84226c;
                        byte[] bArr = c24729dM30789S.f84224a;
                        bArr[i12] = (byte) ((i10 >>> 8) & 255);
                        bArr[i12 + 1] = (byte) (i10 & 255);
                        c24729dM30789S.f84226c = i12 + 2;
                        c24742f.f84259b += 2;
                        c24727b2.m30724a();
                        c22889s2.f76352a.m30725b(settings.f76365b[i11]);
                    }
                    i11++;
                }
                c22889s2.f76352a.flush();
            } catch (Throwable th3) {
                throw th3;
            }
        }
        int iM29220a = c22876f.f76247M.m29220a();
        if (iM29220a != 65535) {
            c22876f.f76254Y.m29219l(0, iM29220a - 65535);
        }
        c20711d.m27277e().m27270c(new C20709b(c22876f.f76259c, c22876f.f76255Z), 0L);
    }

    public final String toString() {
        Object obj;
        StringBuilder sb2 = new StringBuilder("Connection{");
        C19578G c19578g = this.f67866b;
        sb2.append(c19578g.f62911a.f62922i.f63050d);
        sb2.append(':');
        sb2.append(c19578g.f62911a.f62922i.f63051e);
        sb2.append(", proxy=");
        sb2.append(c19578g.f62912b);
        sb2.append(" hostAddress=");
        sb2.append(c19578g.f62913c);
        sb2.append(" cipherSuite=");
        C19598s c19598s = this.f67869e;
        if (c19598s == null || (obj = c19598s.f63039b) == null) {
            obj = "none";
        }
        sb2.append(obj);
        sb2.append(" protocol=");
        sb2.append(this.f67870f);
        sb2.append('}');
        return sb2.toString();
    }
}
