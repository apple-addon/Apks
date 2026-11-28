package p805ok;

import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.player.datasource.PlayerHttpDataSource;
import com.google.android.exoplayer2.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p134G4.C1516L;
import p234L0.C3408a;
import p721jk.AbstractC19577F;
import p721jk.C19572A;
import p721jk.C19575D;
import p721jk.C19578G;
import p721jk.C19580a;
import p721jk.C19586g;
import p721jk.C19600u;
import p721jk.C19604y;
import p721jk.InterfaceC19601v;
import p739kk.C19958b;
import p783nk.C20911c;
import p783nk.C20912d;
import p783nk.C20913e;
import p783nk.C20915g;
import p783nk.C20919k;
import p783nk.C20920l;
import p783nk.C20921m;
import p839qk.C22871a;

/* JADX INFO: renamed from: ok.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C21261h implements InterfaceC19601v {

    /* JADX INFO: renamed from: a */
    public final C19604y f69124a;

    public C21261h(C19604y client) {
        C19981l.m26525g(client, "client");
        this.f69124a = client;
    }

    /* JADX INFO: renamed from: d */
    public static int m28037d(C19575D c19575d, int i10) {
        String strM25973b = C19575D.m25973b("Retry-After", c19575d);
        if (strM25973b == null) {
            return i10;
        }
        Pattern patternCompile = Pattern.compile("\\d+");
        C19981l.m26524f(patternCompile, "compile(...)");
        if (!patternCompile.matcher(strM25973b).matches()) {
            return Log.LOG_LEVEL_OFF;
        }
        Integer numValueOf = Integer.valueOf(strM25973b);
        C19981l.m26524f(numValueOf, "valueOf(header)");
        return numValueOf.intValue();
    }

    @Override // p721jk.InterfaceC19601v
    /* JADX INFO: renamed from: a */
    public final C19575D mo26056a(C21259f c21259f) throws Throwable {
        boolean z10;
        boolean z11;
        C19575D c19575dMo26058b;
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        C19586g c19586g;
        C19572A c19572a = c21259f.f69116e;
        C20913e c20913e = c21259f.f69112a;
        List listM14466v0 = C10085x.f36819a;
        C19575D c19575d = null;
        int i10 = 0;
        C19572A request = c19572a;
        while (true) {
            boolean z12 = true;
            while (true) {
                c20913e.getClass();
                C19981l.m26525g(request, "request");
                if (c20913e.f67857k != null) {
                    throw new IllegalStateException("Check failed.");
                }
                synchronized (c20913e) {
                    if (c20913e.f67859x) {
                        throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                    }
                    if (c20913e.f67858l) {
                        throw new IllegalStateException("Check failed.");
                    }
                    Unit unit = Unit.f64582a;
                }
                if (z12) {
                    C20919k c20919k = c20913e.f67850c;
                    C19600u c19600u = request.f62867a;
                    boolean z13 = c19600u.f63056j;
                    C19604y c19604y = c20913e.f67848a;
                    if (z13) {
                        SSLSocketFactory sSLSocketFactory2 = c19604y.f63090Q;
                        if (sSLSocketFactory2 == null) {
                            throw new IllegalStateException("CLEARTEXT-only client");
                        }
                        HostnameVerifier hostnameVerifier2 = c19604y.f63094W;
                        z10 = true;
                        c19586g = c19604y.f63095X;
                        sSLSocketFactory = sSLSocketFactory2;
                        hostnameVerifier = hostnameVerifier2;
                    } else {
                        z10 = true;
                        sSLSocketFactory = null;
                        hostnameVerifier = null;
                        c19586g = null;
                    }
                    c20913e.f67855h = new C20912d(c20919k, new C19580a(c19600u.f63050d, c19600u.f63051e, c19604y.f63114x, c19604y.f63089M, sSLSocketFactory, hostnameVerifier, c19586g, c19604y.f63088L, c19604y.f63115y, c19604y.f63093V, c19604y.f63092U, c19604y.f63087H), c20913e, c20913e.f67851d);
                } else {
                    z10 = true;
                }
                try {
                    if (c20913e.f67845H) {
                        throw new IOException("Canceled");
                    }
                    try {
                        c19575dMo26058b = c21259f.mo26058b(request);
                    } catch (IOException e10) {
                        if (!m28039c(e10, c20913e, request, !(e10 instanceof C22871a))) {
                            Iterator it = listM14466v0.iterator();
                            while (it.hasNext()) {
                                C3408a.m5302g(e10, (Exception) it.next());
                            }
                            throw e10;
                        }
                        listM14466v0 = C10083v.m14466v0(e10, listM14466v0);
                        c20913e.m27479e(true);
                        z12 = false;
                    } catch (C20920l e11) {
                        if (!m28039c(e11.f67894b, c20913e, request, false)) {
                            IOException iOException = e11.f67893a;
                            C19981l.m26525g(iOException, "<this>");
                            Iterator it2 = listM14466v0.iterator();
                            while (it2.hasNext()) {
                                C3408a.m5302g(iOException, (Exception) it2.next());
                            }
                            throw iOException;
                        }
                        listM14466v0 = C10083v.m14466v0(e11.f67893a, listM14466v0);
                        c20913e.m27479e(true);
                        z12 = false;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z11 = true;
                }
                c20913e.m27479e(z11);
                throw th;
            }
            if (c19575d != null) {
                try {
                    C19575D.a aVarM25976h = c19575dMo26058b.m25976h();
                    C19575D.a aVarM25976h2 = c19575d.m25976h();
                    aVarM25976h2.f62901g = null;
                    C19575D c19575dM25978a = aVarM25976h2.m25978a();
                    if (c19575dM25978a.f62888g != null) {
                        throw new IllegalArgumentException("priorResponse.body != null");
                    }
                    aVarM25976h.f62904j = c19575dM25978a;
                    c19575dMo26058b = aVarM25976h.m25978a();
                } catch (Throwable th3) {
                    th = th3;
                    z11 = z10;
                }
            }
            c19575d = c19575dMo26058b;
            request = m28038b(c19575d, c20913e.f67857k);
            if (request == null) {
                c20913e.m27479e(false);
                return c19575d;
            }
            AbstractC19577F abstractC19577F = c19575d.f62888g;
            if (abstractC19577F != null) {
                C19958b.m26462d(abstractC19577F);
            }
            i10++;
            if (i10 > 20) {
                throw new ProtocolException("Too many follow-up requests: " + i10);
            }
            c20913e.m27479e(z10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0139  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:89:0x0102  */
    /* JADX WARN: Code duplicated, block: B:95:0x0113 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0115  */
    /* JADX WARN: Code duplicated, block: B:99:0x011c  */
    /* JADX INFO: renamed from: b */
    public final C19572A m28038b(C19575D c19575d, C20911c c20911c) throws IOException {
        C19604y c19604y;
        String strM25973b;
        C19572A c19572a;
        C19600u.a aVarM26044g;
        C19600u c19600uM26048b;
        C19572A.a aVarM25962b;
        boolean z10;
        C19575D c19575d2;
        C20915g c20915g;
        C19578G c19578g = (c20911c == null || (c20915g = c20911c.f67823f) == null) ? null : c20915g.f67866b;
        int i10 = c19575d.f62885d;
        String str = c19575d.f62882a.f62868b;
        if (i10 == 307 || i10 == 308) {
            c19604y = this.f69124a;
            if (c19604y.f63110h && (strM25973b = C19575D.m25973b(PlayerHttpDataSource.LOCATION_HEADER, c19575d)) != null) {
                c19572a = c19575d.f62882a;
                C19600u c19600u = c19572a.f62867a;
                c19600u.getClass();
                aVarM26044g = c19600u.m26044g(strM25973b);
                if (aVarM26044g != null) {
                    c19600uM26048b = aVarM26044g.m26048b();
                } else {
                    c19600uM26048b = null;
                }
                if (c19600uM26048b != null) {
                    if (!C19981l.m26521c(c19600uM26048b.f63047a, c19572a.f62867a.f63047a) || c19604y.f63111j) {
                        aVarM25962b = c19572a.m25962b();
                        if (C1516L.m2615d(str)) {
                            boolean zEquals = str.equals("PROPFIND");
                            int i11 = c19575d.f62885d;
                            z10 = !zEquals || i11 == 308 || i11 == 307;
                            if (!str.equals("PROPFIND") || i11 == 308 || i11 == 307) {
                                aVarM25962b.m25968f(str, z10 ? c19572a.f62870d : null);
                            } else {
                                aVarM25962b.m25968f("GET", null);
                            }
                            if (!z10) {
                                aVarM25962b.f62875c.m26034g("Transfer-Encoding");
                                aVarM25962b.f62875c.m26034g("Content-Length");
                                aVarM25962b.f62875c.m26034g("Content-Type");
                            }
                        }
                        if (!C19958b.m26459a(c19572a.f62867a, c19600uM26048b)) {
                            aVarM25962b.f62875c.m26034g("Authorization");
                        }
                        aVarM25962b.f62873a = c19600uM26048b;
                        return aVarM25962b.m25964b();
                    }
                }
            }
        } else {
            if (i10 == 401) {
                this.f69124a.f63109g.getClass();
                return null;
            }
            if (i10 != 421) {
                if (i10 == 503) {
                    C19575D c19575d3 = c19575d.f62891k;
                    if ((c19575d3 == null || c19575d3.f62885d != 503) && m28037d(c19575d, Log.LOG_LEVEL_OFF) == 0) {
                        return c19575d.f62882a;
                    }
                } else {
                    if (i10 == 407) {
                        C19981l.m26522d(c19578g);
                        if (c19578g.f62912b.type() != Proxy.Type.HTTP) {
                            throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                        }
                        this.f69124a.f63088L.getClass();
                        return null;
                    }
                    if (i10 != 408) {
                        switch (i10) {
                            case C13449BR.negativeOptionDrawable /* 300 */:
                            case C13449BR.networkBadgeUrl /* 301 */:
                            case C13449BR.networkBadgeVisible /* 302 */:
                            case C13449BR.nonProfileFollowButtonText /* 303 */:
                                c19604y = this.f69124a;
                                if (c19604y.f63110h) {
                                    c19572a = c19575d.f62882a;
                                    C19600u c19600u2 = c19572a.f62867a;
                                    c19600u2.getClass();
                                    aVarM26044g = c19600u2.m26044g(strM25973b);
                                    if (aVarM26044g != null) {
                                        c19600uM26048b = aVarM26044g.m26048b();
                                    } else {
                                        c19600uM26048b = null;
                                    }
                                    if (c19600uM26048b != null) {
                                        if (!C19981l.m26521c(c19600uM26048b.f63047a, c19572a.f62867a.f63047a)) {
                                            break;
                                        }
                                        aVarM25962b = c19572a.m25962b();
                                        if (C1516L.m2615d(str)) {
                                            boolean zEquals2 = str.equals("PROPFIND");
                                            int i12 = c19575d.f62885d;
                                            if (zEquals2) {
                                            }
                                            if (str.equals("PROPFIND")) {
                                                aVarM25962b.m25968f(str, z10 ? c19572a.f62870d : null);
                                            } else {
                                                aVarM25962b.m25968f(str, z10 ? c19572a.f62870d : null);
                                            }
                                            if (!z10) {
                                                aVarM25962b.f62875c.m26034g("Transfer-Encoding");
                                                aVarM25962b.f62875c.m26034g("Content-Length");
                                                aVarM25962b.f62875c.m26034g("Content-Type");
                                            }
                                        }
                                        if (!C19958b.m26459a(c19572a.f62867a, c19600uM26048b)) {
                                            aVarM25962b.f62875c.m26034g("Authorization");
                                        }
                                        aVarM25962b.f62873a = c19600uM26048b;
                                        return aVarM25962b.m25964b();
                                    }
                                }
                            default:
                                return null;
                        }
                    } else if (this.f69124a.f63108f && (((c19575d2 = c19575d.f62891k) == null || c19575d2.f62885d != 408) && m28037d(c19575d, 0) <= 0)) {
                        return c19575d.f62882a;
                    }
                }
            } else if (c20911c != null && !C19981l.m26521c(c20911c.f67820c.f67836b.f62922i.f63050d, c20911c.f67823f.f67866b.f62911a.f62922i.f63050d)) {
                C20915g c20915g2 = c20911c.f67823f;
                synchronized (c20915g2) {
                    c20915g2.f67875k = true;
                }
                return c19575d.f62882a;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0047  */
    /* JADX WARN: Code duplicated, block: B:36:0x004c  */
    /* JADX WARN: Code duplicated, block: B:38:0x004f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0064 A[ADDED_TO_REGION, DONT_GENERATE, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:51:0x0066 A[Catch: all -> 0x007c, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:47:0x0060, B:51:0x0066, B:55:0x0078), top: B:76:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0081  */
    /* JADX WARN: Code duplicated, block: B:63:0x0083  */
    /* JADX WARN: Code duplicated, block: B:64:0x0085  */
    /* JADX WARN: Code duplicated, block: B:66:0x0089  */
    /* JADX WARN: Code duplicated, block: B:69:0x0090  */
    /* JADX WARN: Code duplicated, block: B:75:0x009c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public final boolean m28039c(IOException iOException, C20913e c20913e, C19572A c19572a, boolean z10) {
        C20912d c20912d;
        int i10;
        boolean zM27499a;
        C19578G c19578g;
        C20921m.a aVar;
        C20921m c20921m;
        C20915g c20915g;
        if (!this.f69124a.f63108f || ((z10 && (iOException instanceof FileNotFoundException)) || (iOException instanceof ProtocolException))) {
            return false;
        }
        if (!(iOException instanceof InterruptedIOException)) {
            if (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
                return false;
            }
            c20912d = c20913e.f67855h;
            C19981l.m26522d(c20912d);
            i10 = c20912d.f67841g;
            if (i10 != 0) {
                if (c20912d.f67844j != null) {
                    zM27499a = true;
                } else {
                    c19578g = null;
                    if (i10 <= 1) {
                        synchronized (c20915g) {
                            if (c20915g.f67876l != 0) {
                                c19578g = c20915g.f67866b;
                            }
                        }
                    }
                    if (c19578g != null) {
                        c20912d.f67844j = c19578g;
                    } else {
                        aVar = c20912d.f67839e;
                        zM27499a = aVar != null ? c20921m.m27499a() : c20921m.m27499a();
                    }
                    zM27499a = true;
                }
            } else if (c20912d.f67844j != null) {
                zM27499a = true;
            } else {
                c19578g = null;
                if (i10 <= 1) {
                    synchronized (c20915g) {
                        if (c20915g.f67876l != 0) {
                            c19578g = c20915g.f67866b;
                        }
                    }
                }
                if (c19578g != null) {
                    c20912d.f67844j = c19578g;
                } else {
                    aVar = c20912d.f67839e;
                    if (aVar != null) {
                    }
                }
                zM27499a = true;
            }
            if (!zM27499a) {
                return true;
            }
        } else if ((iOException instanceof SocketTimeoutException) && !z10) {
            c20912d = c20913e.f67855h;
            C19981l.m26522d(c20912d);
            i10 = c20912d.f67841g;
            if (i10 != 0 && c20912d.f67842h == 0 && c20912d.f67843i == 0) {
                zM27499a = false;
            } else if (c20912d.f67844j != null) {
                zM27499a = true;
            } else {
                c19578g = null;
                if (i10 <= 1 && c20912d.f67842h <= 1 && c20912d.f67843i <= 0 && (c20915g = c20912d.f67837c.f67856j) != null) {
                    synchronized (c20915g) {
                        if (c20915g.f67876l != 0 && C19958b.m26459a(c20915g.f67866b.f62911a.f62922i, c20912d.f67836b.f62922i)) {
                            c19578g = c20915g.f67866b;
                        }
                    }
                }
                if (c19578g != null) {
                    c20912d.f67844j = c19578g;
                } else {
                    aVar = c20912d.f67839e;
                    if ((aVar != null || !aVar.m27500a()) && (c20921m = c20912d.f67840f) != null) {
                    }
                }
                zM27499a = true;
            }
            if (!zM27499a) {
                return true;
            }
        }
        return false;
    }
}
