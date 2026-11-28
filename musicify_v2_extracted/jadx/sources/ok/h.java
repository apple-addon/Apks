package ok;

import G4.L;
import com.apple.android.music.playback.BR;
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
import jk.A;
import jk.C5162a;
import jk.C5168g;
import jk.D;
import jk.F;
import jk.G;
import jk.u;
import jk.v;
import jk.y;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import nk.k;
import nk.m;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f67446a;

    public h(y client) {
        l.g(client, "client");
        this.f67446a = client;
    }

    public static int d(D d10, int i10) {
        String strB = D.b("Retry-After", d10);
        if (strB == null) {
            return i10;
        }
        Pattern patternCompile = Pattern.compile("\\d+");
        l.f(patternCompile, "compile(...)");
        if (!patternCompile.matcher(strB).matches()) {
            return Log.LOG_LEVEL_OFF;
        }
        Integer numValueOf = Integer.valueOf(strB);
        l.f(numValueOf, "valueOf(header)");
        return numValueOf.intValue();
    }

    @Override // jk.v
    public final D a(f fVar) throws Throwable {
        boolean z10;
        boolean z11;
        D dB;
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        C5168g c5168g;
        A a10 = fVar.f67438e;
        nk.e eVar = fVar.f67434a;
        List listV0 = x.f36258a;
        D d10 = null;
        int i10 = 0;
        A request = a10;
        while (true) {
            boolean z12 = true;
            while (true) {
                eVar.getClass();
                l.g(request, "request");
                if (eVar.f66196k != null) {
                    throw new IllegalStateException("Check failed.");
                }
                synchronized (eVar) {
                    if (eVar.f66197x) {
                        throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                    }
                    if (eVar.l) {
                        throw new IllegalStateException("Check failed.");
                    }
                    Unit unit = Unit.f62964a;
                }
                if (z12) {
                    k kVar = eVar.f66189c;
                    u uVar = request.f61278a;
                    boolean z13 = uVar.f61461j;
                    y yVar = eVar.f66187a;
                    if (z13) {
                        SSLSocketFactory sSLSocketFactory2 = yVar.f61495Q;
                        if (sSLSocketFactory2 == null) {
                            throw new IllegalStateException("CLEARTEXT-only client");
                        }
                        HostnameVerifier hostnameVerifier2 = yVar.f61499W;
                        z10 = true;
                        c5168g = yVar.f61500X;
                        sSLSocketFactory = sSLSocketFactory2;
                        hostnameVerifier = hostnameVerifier2;
                    } else {
                        z10 = true;
                        sSLSocketFactory = null;
                        hostnameVerifier = null;
                        c5168g = null;
                    }
                    eVar.f66194h = new nk.d(kVar, new C5162a(uVar.f61455d, uVar.f61456e, yVar.f61518x, yVar.f61494M, sSLSocketFactory, hostnameVerifier, c5168g, yVar.f61493L, yVar.f61519y, yVar.f61498V, yVar.f61497U, yVar.f61492H), eVar, eVar.f66190d);
                } else {
                    z10 = true;
                }
                try {
                    if (eVar.f66184H) {
                        throw new IOException("Canceled");
                    }
                    try {
                        dB = fVar.b(request);
                    } catch (IOException e10) {
                        if (!c(e10, eVar, request, !(e10 instanceof qk.a))) {
                            Iterator it = listV0.iterator();
                            while (it.hasNext()) {
                                L0.a.g(e10, (Exception) it.next());
                            }
                            throw e10;
                        }
                        listV0 = p042bi.v.v0(e10, listV0);
                        eVar.e(true);
                        z12 = false;
                    } catch (nk.l e11) {
                        if (!c(e11.f66231b, eVar, request, false)) {
                            IOException iOException = e11.f66230a;
                            l.g(iOException, "<this>");
                            Iterator it2 = listV0.iterator();
                            while (it2.hasNext()) {
                                L0.a.g(iOException, (Exception) it2.next());
                            }
                            throw iOException;
                        }
                        listV0 = p042bi.v.v0(e11.f66230a, listV0);
                        eVar.e(true);
                        z12 = false;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z11 = true;
                }
                eVar.e(z11);
                throw th;
            }
            if (d10 != null) {
                try {
                    D.a aVarH = dB.h();
                    D.a aVarH2 = d10.h();
                    aVarH2.f61311g = null;
                    D dA = aVarH2.a();
                    if (dA.f61299g != null) {
                        throw new IllegalArgumentException("priorResponse.body != null");
                    }
                    aVarH.f61314j = dA;
                    dB = aVarH.a();
                } catch (Throwable th3) {
                    th = th3;
                    z11 = z10;
                }
            }
            d10 = dB;
            request = b(d10, eVar.f66196k);
            if (request == null) {
                eVar.e(false);
                return d10;
            }
            F f10 = d10.f61299g;
            if (f10 != null) {
                kk.b.d(f10);
            }
            i10++;
            if (i10 > 20) {
                throw new ProtocolException("Too many follow-up requests: " + i10);
            }
            eVar.e(z10);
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
    public final A b(D d10, nk.c cVar) throws IOException {
        y yVar;
        String strB;
        A a10;
        u.a aVarG;
        u uVarB;
        A.a aVarB;
        boolean z10;
        D d11;
        nk.g gVar;
        G g10 = (cVar == null || (gVar = cVar.f66162f) == null) ? null : gVar.f66204b;
        int i10 = d10.f61296d;
        String str = d10.f61293a.f61279b;
        if (i10 == 307 || i10 == 308) {
            yVar = this.f67446a;
            if (yVar.f61515h && (strB = D.b(PlayerHttpDataSource.LOCATION_HEADER, d10)) != null) {
                a10 = d10.f61293a;
                u uVar = a10.f61278a;
                uVar.getClass();
                aVarG = uVar.g(strB);
                if (aVarG != null) {
                    uVarB = aVarG.b();
                } else {
                    uVarB = null;
                }
                if (uVarB != null) {
                    if (!l.c(uVarB.f61452a, a10.f61278a.f61452a) || yVar.f61516j) {
                        aVarB = a10.b();
                        if (L.d(str)) {
                            boolean zEquals = str.equals("PROPFIND");
                            int i11 = d10.f61296d;
                            z10 = !zEquals || i11 == 308 || i11 == 307;
                            if (!str.equals("PROPFIND") || i11 == 308 || i11 == 307) {
                                aVarB.f(str, z10 ? a10.f61281d : null);
                            } else {
                                aVarB.f("GET", null);
                            }
                            if (!z10) {
                                aVarB.f61286c.g("Transfer-Encoding");
                                aVarB.f61286c.g("Content-Length");
                                aVarB.f61286c.g("Content-Type");
                            }
                        }
                        if (!kk.b.a(a10.f61278a, uVarB)) {
                            aVarB.f61286c.g("Authorization");
                        }
                        aVarB.f61284a = uVarB;
                        return aVarB.b();
                    }
                }
            }
        } else {
            if (i10 == 401) {
                this.f67446a.f61514g.getClass();
                return null;
            }
            if (i10 != 421) {
                if (i10 == 503) {
                    D d12 = d10.f61302k;
                    if ((d12 == null || d12.f61296d != 503) && d(d10, Log.LOG_LEVEL_OFF) == 0) {
                        return d10.f61293a;
                    }
                } else {
                    if (i10 == 407) {
                        l.d(g10);
                        if (g10.f61321b.type() != Proxy.Type.HTTP) {
                            throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                        }
                        this.f67446a.f61493L.getClass();
                        return null;
                    }
                    if (i10 != 408) {
                        switch (i10) {
                            case BR.negativeOptionDrawable /* 300 */:
                            case BR.networkBadgeUrl /* 301 */:
                            case BR.networkBadgeVisible /* 302 */:
                            case BR.nonProfileFollowButtonText /* 303 */:
                                yVar = this.f67446a;
                                if (yVar.f61515h) {
                                    a10 = d10.f61293a;
                                    u uVar2 = a10.f61278a;
                                    uVar2.getClass();
                                    aVarG = uVar2.g(strB);
                                    if (aVarG != null) {
                                        uVarB = aVarG.b();
                                    } else {
                                        uVarB = null;
                                    }
                                    if (uVarB != null) {
                                        if (!l.c(uVarB.f61452a, a10.f61278a.f61452a)) {
                                            break;
                                        }
                                        aVarB = a10.b();
                                        if (L.d(str)) {
                                            boolean zEquals2 = str.equals("PROPFIND");
                                            int i12 = d10.f61296d;
                                            if (zEquals2) {
                                            }
                                            if (str.equals("PROPFIND")) {
                                                aVarB.f(str, z10 ? a10.f61281d : null);
                                            } else {
                                                aVarB.f(str, z10 ? a10.f61281d : null);
                                            }
                                            if (!z10) {
                                                aVarB.f61286c.g("Transfer-Encoding");
                                                aVarB.f61286c.g("Content-Length");
                                                aVarB.f61286c.g("Content-Type");
                                            }
                                        }
                                        if (!kk.b.a(a10.f61278a, uVarB)) {
                                            aVarB.f61286c.g("Authorization");
                                        }
                                        aVarB.f61284a = uVarB;
                                        return aVarB.b();
                                    }
                                }
                            default:
                                return null;
                        }
                    } else if (this.f67446a.f61513f && (((d11 = d10.f61302k) == null || d11.f61296d != 408) && d(d10, 0) <= 0)) {
                        return d10.f61293a;
                    }
                }
            } else if (cVar != null && !l.c(cVar.f66159c.f66175b.f61331i.f61455d, cVar.f66162f.f66204b.f61320a.f61331i.f61455d)) {
                nk.g gVar2 = cVar.f66162f;
                synchronized (gVar2) {
                    gVar2.f66213k = true;
                }
                return d10.f61293a;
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
    public final boolean c(IOException iOException, nk.e eVar, A a10, boolean z10) {
        nk.d dVar;
        int i10;
        boolean zA;
        G g10;
        m.a aVar;
        m mVar;
        nk.g gVar;
        if (!this.f67446a.f61513f || ((z10 && (iOException instanceof FileNotFoundException)) || (iOException instanceof ProtocolException))) {
            return false;
        }
        if (!(iOException instanceof InterruptedIOException)) {
            if (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
                return false;
            }
            dVar = eVar.f66194h;
            l.d(dVar);
            i10 = dVar.f66180g;
            if (i10 != 0) {
                if (dVar.f66183j != null) {
                    zA = true;
                } else {
                    g10 = null;
                    if (i10 <= 1) {
                        synchronized (gVar) {
                            if (gVar.l != 0) {
                                g10 = gVar.f66204b;
                            }
                        }
                    }
                    if (g10 != null) {
                        dVar.f66183j = g10;
                    } else {
                        aVar = dVar.f66178e;
                        zA = aVar != null ? mVar.a() : mVar.a();
                    }
                    zA = true;
                }
            } else if (dVar.f66183j != null) {
                zA = true;
            } else {
                g10 = null;
                if (i10 <= 1) {
                    synchronized (gVar) {
                        if (gVar.l != 0) {
                            g10 = gVar.f66204b;
                        }
                    }
                }
                if (g10 != null) {
                    dVar.f66183j = g10;
                } else {
                    aVar = dVar.f66178e;
                    if (aVar != null) {
                    }
                }
                zA = true;
            }
            if (!zA) {
                return true;
            }
        } else if ((iOException instanceof SocketTimeoutException) && !z10) {
            dVar = eVar.f66194h;
            l.d(dVar);
            i10 = dVar.f66180g;
            if (i10 != 0 && dVar.f66181h == 0 && dVar.f66182i == 0) {
                zA = false;
            } else if (dVar.f66183j != null) {
                zA = true;
            } else {
                g10 = null;
                if (i10 <= 1 && dVar.f66181h <= 1 && dVar.f66182i <= 0 && (gVar = dVar.f66176c.f66195j) != null) {
                    synchronized (gVar) {
                        if (gVar.l != 0 && kk.b.a(gVar.f66204b.f61320a.f61331i, dVar.f66175b.f61331i)) {
                            g10 = gVar.f66204b;
                        }
                    }
                }
                if (g10 != null) {
                    dVar.f66183j = g10;
                } else {
                    aVar = dVar.f66178e;
                    if ((aVar != null || !aVar.a()) && (mVar = dVar.f66179f) != null) {
                    }
                }
                zA = true;
            }
            if (!zA) {
                return true;
            }
        }
        return false;
    }
}
