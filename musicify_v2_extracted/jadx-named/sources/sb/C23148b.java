package sb;

import com.apple.android.music.figarometrics.events.LoadUrlEvent;
import com.apple.android.music.metrics.C13335f;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p306Oc.C4446c;
import p721jk.AbstractC19595p;
import p721jk.C19598s;
import p721jk.EnumC19605z;
import p721jk.InterfaceC19584e;
import p721jk.InterfaceC19589j;
import p816pb.C21569a;

/* JADX INFO: renamed from: sb.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23148b extends AbstractC19595p {

    /* JADX INFO: renamed from: a */
    public final long f77294a = -1;

    /* JADX INFO: renamed from: b */
    public long f77295b = -1;

    /* JADX INFO: renamed from: c */
    public long f77296c = -1;

    /* JADX INFO: renamed from: d */
    public long f77297d = -1;

    /* JADX INFO: renamed from: e */
    public long f77298e = -1;

    /* JADX INFO: renamed from: f */
    public long f77299f = -1;

    /* JADX INFO: renamed from: g */
    public long f77300g = -1;

    /* JADX INFO: renamed from: h */
    public long f77301h = -1;

    /* JADX INFO: renamed from: i */
    public long f77302i = -1;

    /* JADX INFO: renamed from: j */
    public long f77303j = -1;

    /* JADX INFO: renamed from: k */
    public long f77304k = -1;

    /* JADX INFO: renamed from: l */
    public String f77305l = "";

    /* JADX INFO: renamed from: m */
    public String f77306m = "";

    /* JADX INFO: renamed from: n */
    public boolean f77307n;

    /* JADX INFO: renamed from: a */
    public final C21569a m29468a() {
        return new C21569a(this.f77305l, this.f77306m, this.f77307n, this.f77295b, this.f77296c, this.f77297d, this.f77298e, this.f77299f, this.f77300g, this.f77301h, this.f77302i, this.f77303j, this.f77304k);
    }

    @Override // p721jk.AbstractC19595p
    public final void callEnd(InterfaceC19584e call) {
        C19981l.m26525g(call, "call");
        if (this.f77304k == this.f77294a) {
            this.f77304k = System.currentTimeMillis();
        }
        C13335f c13335f = C4446c.m6770h().f65932c;
        if (c13335f != null) {
            try {
                C21569a c21569aM29468a = m29468a();
                if (c13335f.f46666q.get()) {
                    Objects.toString(c21569aM29468a);
                    LoadUrlEvent loadUrlEvent = new LoadUrlEvent(c21569aM29468a);
                    if (c13335f.mo6047e(loadUrlEvent)) {
                        c13335f.m6046d(loadUrlEvent);
                    }
                }
                Unit unit = Unit.f64582a;
            } catch (Exception unused) {
            }
        }
    }

    @Override // p721jk.AbstractC19595p
    public final void callFailed(InterfaceC19584e call, IOException ioe) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(ioe, "ioe");
        if (this.f77304k == this.f77294a) {
            this.f77304k = System.currentTimeMillis();
        }
        C13335f c13335f = C4446c.m6770h().f65932c;
        if (c13335f != null) {
            try {
                C21569a c21569aM29468a = m29468a();
                ioe.getMessage();
                LoadUrlEvent loadUrlEvent = new LoadUrlEvent(c21569aM29468a);
                if (c13335f.mo6047e(loadUrlEvent)) {
                    c13335f.m6046d(loadUrlEvent);
                }
                Unit unit = Unit.f64582a;
            } catch (Exception unused) {
            }
        }
    }

    @Override // p721jk.AbstractC19595p
    public final void callStart(InterfaceC19584e call) {
        C19981l.m26525g(call, "call");
        this.f77295b = System.currentTimeMillis();
        this.f77305l = call.mo25996u().f62867a.f63055i;
        this.f77306m = call.mo25996u().f62868b;
    }

    @Override // p721jk.AbstractC19595p
    public final void connectEnd(InterfaceC19584e call, InetSocketAddress inetSocketAddress, Proxy proxy, EnumC19605z enumC19605z) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(inetSocketAddress, "inetSocketAddress");
        C19981l.m26525g(proxy, "proxy");
        this.f77299f = System.currentTimeMillis();
    }

    @Override // p721jk.AbstractC19595p
    public final void connectStart(InterfaceC19584e call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(inetSocketAddress, "inetSocketAddress");
        C19981l.m26525g(proxy, "proxy");
        this.f77298e = System.currentTimeMillis();
    }

    @Override // p721jk.AbstractC19595p
    public final void connectionAcquired(InterfaceC19584e call, InterfaceC19589j connection) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(connection, "connection");
        this.f77307n = this.f77298e == this.f77294a;
    }

    @Override // p721jk.AbstractC19595p
    public final void dnsEnd(InterfaceC19584e call, String domainName, List<? extends InetAddress> inetAddressList) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(domainName, "domainName");
        C19981l.m26525g(inetAddressList, "inetAddressList");
        this.f77297d = System.currentTimeMillis();
    }

    @Override // p721jk.AbstractC19595p
    public final void dnsStart(InterfaceC19584e call, String domainName) {
        C19981l.m26525g(call, "call");
        C19981l.m26525g(domainName, "domainName");
        this.f77296c = System.currentTimeMillis();
    }

    @Override // p721jk.AbstractC19595p
    public final void requestBodyStart(InterfaceC19584e call) {
        C19981l.m26525g(call, "call");
        if (this.f77302i == this.f77294a) {
            this.f77302i = System.currentTimeMillis();
        }
    }

    @Override // p721jk.AbstractC19595p
    public final void requestHeadersStart(InterfaceC19584e call) {
        C19981l.m26525g(call, "call");
        if (this.f77302i == this.f77294a) {
            this.f77302i = System.currentTimeMillis();
        }
    }

    @Override // p721jk.AbstractC19595p
    public final void responseBodyEnd(InterfaceC19584e call, long j10) {
        C19981l.m26525g(call, "call");
        this.f77304k = System.currentTimeMillis();
    }

    @Override // p721jk.AbstractC19595p
    public final void responseBodyStart(InterfaceC19584e call) {
        C19981l.m26525g(call, "call");
        if (this.f77303j == this.f77294a) {
            this.f77303j = System.currentTimeMillis();
        }
    }

    @Override // p721jk.AbstractC19595p
    public final void responseHeadersStart(InterfaceC19584e call) {
        C19981l.m26525g(call, "call");
        if (this.f77303j == this.f77294a) {
            this.f77303j = System.currentTimeMillis();
        }
    }

    @Override // p721jk.AbstractC19595p
    public final void secureConnectEnd(InterfaceC19584e call, C19598s c19598s) {
        C19981l.m26525g(call, "call");
        this.f77301h = System.currentTimeMillis();
    }

    @Override // p721jk.AbstractC19595p
    public final void secureConnectStart(InterfaceC19584e call) {
        C19981l.m26525g(call, "call");
        this.f77300g = System.currentTimeMillis();
    }
}
