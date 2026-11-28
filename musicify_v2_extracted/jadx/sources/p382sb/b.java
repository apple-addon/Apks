package p382sb;

import Oc.c;
import com.apple.android.music.figarometrics.events.LoadUrlEvent;
import com.apple.android.music.metrics.f;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import java.util.Objects;
import jk.InterfaceC5166e;
import jk.j;
import jk.p;
import jk.s;
import jk.z;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p321pb.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f75561a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f75562b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f75563c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f75564d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f75565e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f75566f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f75567g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f75568h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f75569i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f75570j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f75571k = -1;
    public String l = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f75572m = "";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f75573n;

    public final a a() {
        return new a(this.l, this.f75572m, this.f75573n, this.f75562b, this.f75563c, this.f75564d, this.f75565e, this.f75566f, this.f75567g, this.f75568h, this.f75569i, this.f75570j, this.f75571k);
    }

    @Override // jk.p
    public final void callEnd(InterfaceC5166e call) {
        l.g(call, "call");
        if (this.f75571k == this.f75561a) {
            this.f75571k = System.currentTimeMillis();
        }
        f fVar = c.h().f64291c;
        if (fVar != null) {
            try {
                a aVarA = a();
                if (fVar.f45424q.get()) {
                    Objects.toString(aVarA);
                    LoadUrlEvent loadUrlEvent = new LoadUrlEvent(aVarA);
                    if (fVar.e(loadUrlEvent)) {
                        fVar.d(loadUrlEvent);
                    }
                }
                Unit unit = Unit.f62964a;
            } catch (Exception unused) {
            }
        }
    }

    @Override // jk.p
    public final void callFailed(InterfaceC5166e call, IOException ioe) {
        l.g(call, "call");
        l.g(ioe, "ioe");
        if (this.f75571k == this.f75561a) {
            this.f75571k = System.currentTimeMillis();
        }
        f fVar = c.h().f64291c;
        if (fVar != null) {
            try {
                a aVarA = a();
                ioe.getMessage();
                LoadUrlEvent loadUrlEvent = new LoadUrlEvent(aVarA);
                if (fVar.e(loadUrlEvent)) {
                    fVar.d(loadUrlEvent);
                }
                Unit unit = Unit.f62964a;
            } catch (Exception unused) {
            }
        }
    }

    @Override // jk.p
    public final void callStart(InterfaceC5166e call) {
        l.g(call, "call");
        this.f75562b = System.currentTimeMillis();
        this.l = call.u().f61278a.f61460i;
        this.f75572m = call.u().f61279b;
    }

    @Override // jk.p
    public final void connectEnd(InterfaceC5166e call, InetSocketAddress inetSocketAddress, Proxy proxy, z zVar) {
        l.g(call, "call");
        l.g(inetSocketAddress, "inetSocketAddress");
        l.g(proxy, "proxy");
        this.f75566f = System.currentTimeMillis();
    }

    @Override // jk.p
    public final void connectStart(InterfaceC5166e call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        l.g(call, "call");
        l.g(inetSocketAddress, "inetSocketAddress");
        l.g(proxy, "proxy");
        this.f75565e = System.currentTimeMillis();
    }

    @Override // jk.p
    public final void connectionAcquired(InterfaceC5166e call, j connection) {
        l.g(call, "call");
        l.g(connection, "connection");
        this.f75573n = this.f75565e == this.f75561a;
    }

    @Override // jk.p
    public final void dnsEnd(InterfaceC5166e call, String domainName, List<? extends InetAddress> inetAddressList) {
        l.g(call, "call");
        l.g(domainName, "domainName");
        l.g(inetAddressList, "inetAddressList");
        this.f75564d = System.currentTimeMillis();
    }

    @Override // jk.p
    public final void dnsStart(InterfaceC5166e call, String domainName) {
        l.g(call, "call");
        l.g(domainName, "domainName");
        this.f75563c = System.currentTimeMillis();
    }

    @Override // jk.p
    public final void requestBodyStart(InterfaceC5166e call) {
        l.g(call, "call");
        if (this.f75569i == this.f75561a) {
            this.f75569i = System.currentTimeMillis();
        }
    }

    @Override // jk.p
    public final void requestHeadersStart(InterfaceC5166e call) {
        l.g(call, "call");
        if (this.f75569i == this.f75561a) {
            this.f75569i = System.currentTimeMillis();
        }
    }

    @Override // jk.p
    public final void responseBodyEnd(InterfaceC5166e call, long j10) {
        l.g(call, "call");
        this.f75571k = System.currentTimeMillis();
    }

    @Override // jk.p
    public final void responseBodyStart(InterfaceC5166e call) {
        l.g(call, "call");
        if (this.f75570j == this.f75561a) {
            this.f75570j = System.currentTimeMillis();
        }
    }

    @Override // jk.p
    public final void responseHeadersStart(InterfaceC5166e call) {
        l.g(call, "call");
        if (this.f75570j == this.f75561a) {
            this.f75570j = System.currentTimeMillis();
        }
    }

    @Override // jk.p
    public final void secureConnectEnd(InterfaceC5166e call, s sVar) {
        l.g(call, "call");
        this.f75568h = System.currentTimeMillis();
    }

    @Override // jk.p
    public final void secureConnectStart(InterfaceC5166e call) {
        l.g(call, "call");
        this.f75567g = System.currentTimeMillis();
    }
}
