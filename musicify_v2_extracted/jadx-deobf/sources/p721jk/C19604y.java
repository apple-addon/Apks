package p721jk;

import bi.C10080s;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.C19981l;
import p170I.C2124k1;
import p196J4.C2626R2;
import p438V0.C7005m0;
import p739kk.C19958b;
import p783nk.C20913e;
import p919vk.AbstractC23862c;
import p919vk.C23863d;
import sk.C23242h;
import uk.C23608a;

/* JADX INFO: renamed from: jk.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19604y implements Cloneable, InterfaceC19584e.a {

    /* JADX INFO: renamed from: f0 */
    public static final List<EnumC19605z> f63085f0 = C19958b.m26470l(EnumC19605z.HTTP_2, EnumC19605z.HTTP_1_1);

    /* JADX INFO: renamed from: g0 */
    public static final List<C19590k> f63086g0 = C19958b.m26470l(C19590k.f62996e, C19590k.f62997f);

    /* JADX INFO: renamed from: H */
    public final ProxySelector f63087H;

    /* JADX INFO: renamed from: L */
    public final C19581b f63088L;

    /* JADX INFO: renamed from: M */
    public final SocketFactory f63089M;

    /* JADX INFO: renamed from: Q */
    public final SSLSocketFactory f63090Q;

    /* JADX INFO: renamed from: T */
    public final X509TrustManager f63091T;

    /* JADX INFO: renamed from: U */
    public final List<C19590k> f63092U;

    /* JADX INFO: renamed from: V */
    public final List<EnumC19605z> f63093V;

    /* JADX INFO: renamed from: W */
    public final HostnameVerifier f63094W;

    /* JADX INFO: renamed from: X */
    public final C19586g f63095X;

    /* JADX INFO: renamed from: Y */
    public final AbstractC23862c f63096Y;

    /* JADX INFO: renamed from: Z */
    public final int f63097Z;

    /* JADX INFO: renamed from: a */
    public final C19593n f63098a;

    /* JADX INFO: renamed from: a0 */
    public final int f63099a0;

    /* JADX INFO: renamed from: b */
    public final C2124k1 f63100b;

    /* JADX INFO: renamed from: b0 */
    public final int f63101b0;

    /* JADX INFO: renamed from: c */
    public final List<InterfaceC19601v> f63102c;

    /* JADX INFO: renamed from: c0 */
    public final int f63103c0;

    /* JADX INFO: renamed from: d */
    public final List<InterfaceC19601v> f63104d;

    /* JADX INFO: renamed from: d0 */
    public final long f63105d0;

    /* JADX INFO: renamed from: e */
    public final C2626R2 f63106e;

    /* JADX INFO: renamed from: e0 */
    public final C7005m0 f63107e0;

    /* JADX INFO: renamed from: f */
    public final boolean f63108f;

    /* JADX INFO: renamed from: g */
    public final C19581b f63109g;

    /* JADX INFO: renamed from: h */
    public final boolean f63110h;

    /* JADX INFO: renamed from: j */
    public final boolean f63111j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC19592m f63112k;

    /* JADX INFO: renamed from: l */
    public final C19582c f63113l;

    /* JADX INFO: renamed from: x */
    public final C19594o f63114x;

    /* JADX INFO: renamed from: y */
    public final Proxy f63115y;

    /* JADX INFO: renamed from: jk.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: A */
        public int f63116A;

        /* JADX INFO: renamed from: B */
        public long f63117B;

        /* JADX INFO: renamed from: C */
        public C7005m0 f63118C;

        /* JADX INFO: renamed from: a */
        public C19593n f63119a = new C19593n();

        /* JADX INFO: renamed from: b */
        public C2124k1 f63120b = new C2124k1(5, TimeUnit.MINUTES);

        /* JADX INFO: renamed from: c */
        public final ArrayList f63121c = new ArrayList();

        /* JADX INFO: renamed from: d */
        public final ArrayList f63122d = new ArrayList();

        /* JADX INFO: renamed from: e */
        public C2626R2 f63123e;

        /* JADX INFO: renamed from: f */
        public boolean f63124f;

        /* JADX INFO: renamed from: g */
        public C19581b f63125g;

        /* JADX INFO: renamed from: h */
        public boolean f63126h;

        /* JADX INFO: renamed from: i */
        public boolean f63127i;

        /* JADX INFO: renamed from: j */
        public InterfaceC19592m f63128j;

        /* JADX INFO: renamed from: k */
        public C19582c f63129k;

        /* JADX INFO: renamed from: l */
        public C19594o f63130l;

        /* JADX INFO: renamed from: m */
        public Proxy f63131m;

        /* JADX INFO: renamed from: n */
        public ProxySelector f63132n;

        /* JADX INFO: renamed from: o */
        public C19581b f63133o;

        /* JADX INFO: renamed from: p */
        public SocketFactory f63134p;

        /* JADX INFO: renamed from: q */
        public SSLSocketFactory f63135q;

        /* JADX INFO: renamed from: r */
        public X509TrustManager f63136r;

        /* JADX INFO: renamed from: s */
        public List<C19590k> f63137s;

        /* JADX INFO: renamed from: t */
        public List<? extends EnumC19605z> f63138t;

        /* JADX INFO: renamed from: u */
        public HostnameVerifier f63139u;

        /* JADX INFO: renamed from: v */
        public C19586g f63140v;

        /* JADX INFO: renamed from: w */
        public AbstractC23862c f63141w;

        /* JADX INFO: renamed from: x */
        public int f63142x;

        /* JADX INFO: renamed from: y */
        public int f63143y;

        /* JADX INFO: renamed from: z */
        public int f63144z;

        public a() {
            AbstractC19595p abstractC19595p = AbstractC19595p.NONE;
            C19981l.m26525g(abstractC19595p, "<this>");
            this.f63123e = new C2626R2(abstractC19595p);
            this.f63124f = true;
            C19581b c19581b = C19581b.f62925a;
            this.f63125g = c19581b;
            this.f63126h = true;
            this.f63127i = true;
            this.f63128j = InterfaceC19592m.f63026F;
            this.f63130l = C19594o.f63031a;
            this.f63133o = c19581b;
            SocketFactory socketFactory = SocketFactory.getDefault();
            C19981l.m26524f(socketFactory, "getDefault()");
            this.f63134p = socketFactory;
            this.f63137s = C19604y.f63086g0;
            this.f63138t = C19604y.f63085f0;
            this.f63139u = C23863d.f79699a;
            this.f63140v = C19586g.f62970c;
            this.f63143y = 10000;
            this.f63144z = 10000;
            this.f63116A = 10000;
            this.f63117B = 1024L;
        }

        /* JADX INFO: renamed from: a */
        public final void m26066a(long j10, TimeUnit unit) {
            C19981l.m26525g(unit, "unit");
            this.f63143y = C19958b.m26460b("timeout", j10, unit);
        }

        /* JADX INFO: renamed from: b */
        public final void m26067b(long j10, TimeUnit unit) {
            C19981l.m26525g(unit, "unit");
            this.f63144z = C19958b.m26460b("timeout", j10, unit);
        }

        /* JADX INFO: renamed from: c */
        public final void m26068c(long j10, TimeUnit unit) {
            C19981l.m26525g(unit, "unit");
            this.f63116A = C19958b.m26460b("timeout", j10, unit);
        }
    }

    public C19604y(a aVar) {
        ProxySelector proxySelector;
        this.f63098a = aVar.f63119a;
        this.f63100b = aVar.f63120b;
        this.f63102c = C19958b.m26482x(aVar.f63121c);
        this.f63104d = C19958b.m26482x(aVar.f63122d);
        this.f63106e = aVar.f63123e;
        this.f63108f = aVar.f63124f;
        this.f63109g = aVar.f63125g;
        this.f63110h = aVar.f63126h;
        this.f63111j = aVar.f63127i;
        this.f63112k = aVar.f63128j;
        this.f63113l = aVar.f63129k;
        this.f63114x = aVar.f63130l;
        Proxy proxy = aVar.f63131m;
        this.f63115y = proxy;
        if (proxy != null) {
            proxySelector = C23608a.f78846a;
        } else {
            proxySelector = aVar.f63132n;
            proxySelector = proxySelector == null ? ProxySelector.getDefault() : proxySelector;
            if (proxySelector == null) {
                proxySelector = C23608a.f78846a;
            }
        }
        this.f63087H = proxySelector;
        this.f63088L = aVar.f63133o;
        this.f63089M = aVar.f63134p;
        List<C19590k> list = aVar.f63137s;
        this.f63092U = list;
        this.f63093V = aVar.f63138t;
        this.f63094W = aVar.f63139u;
        this.f63097Z = aVar.f63142x;
        this.f63099a0 = aVar.f63143y;
        this.f63101b0 = aVar.f63144z;
        this.f63103c0 = aVar.f63116A;
        this.f63105d0 = aVar.f63117B;
        C7005m0 c7005m0 = aVar.f63118C;
        if (c7005m0 == null) {
            c7005m0 = new C7005m0();
            c7005m0.f23593a = new LinkedHashSet();
        }
        this.f63107e0 = c7005m0;
        List<C19590k> list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    this.f63090Q = null;
                    this.f63096Y = null;
                    this.f63091T = null;
                    this.f63095X = C19586g.f62970c;
                    break;
                }
                if (((C19590k) it.next()).f62998a) {
                    SSLSocketFactory sSLSocketFactory = aVar.f63135q;
                    if (sSLSocketFactory == null) {
                        C23242h c23242h = C23242h.f77556a;
                        X509TrustManager x509TrustManagerMo29539j = C23242h.f77556a.mo29539j();
                        this.f63091T = x509TrustManagerMo29539j;
                        this.f63090Q = C23242h.f77556a.mo29540i(x509TrustManagerMo29539j);
                        AbstractC23862c abstractC23862cMo29534b = C23242h.f77556a.mo29534b(x509TrustManagerMo29539j);
                        this.f63096Y = abstractC23862cMo29534b;
                        C19586g c19586g = aVar.f63140v;
                        c19586g.getClass();
                        this.f63095X = C19981l.m26521c(c19586g.f62972b, abstractC23862cMo29534b) ? c19586g : new C19586g(c19586g.f62971a, abstractC23862cMo29534b);
                        break;
                    }
                    this.f63090Q = sSLSocketFactory;
                    AbstractC23862c abstractC23862c = aVar.f63141w;
                    C19981l.m26522d(abstractC23862c);
                    this.f63096Y = abstractC23862c;
                    X509TrustManager x509TrustManager = aVar.f63136r;
                    C19981l.m26522d(x509TrustManager);
                    this.f63091T = x509TrustManager;
                    C19586g c19586g2 = aVar.f63140v;
                    c19586g2.getClass();
                    this.f63095X = C19981l.m26521c(c19586g2.f62972b, abstractC23862c) ? c19586g2 : new C19586g(c19586g2.f62971a, abstractC23862c);
                    break;
                }
            }
        } else {
            this.f63090Q = null;
            this.f63096Y = null;
            this.f63091T = null;
            this.f63095X = C19586g.f62970c;
            break;
        }
        List<InterfaceC19601v> list3 = this.f63102c;
        C19981l.m26523e(list3, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (list3.contains(null)) {
            throw new IllegalStateException(("Null interceptor: " + list3).toString());
        }
        List<InterfaceC19601v> list4 = this.f63104d;
        C19981l.m26523e(list4, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (list4.contains(null)) {
            throw new IllegalStateException(("Null network interceptor: " + list4).toString());
        }
        List<C19590k> list5 = this.f63092U;
        boolean z10 = list5 instanceof Collection;
        X509TrustManager x509TrustManager2 = this.f63091T;
        AbstractC23862c abstractC23862c2 = this.f63096Y;
        SSLSocketFactory sSLSocketFactory2 = this.f63090Q;
        if (!z10 || !list5.isEmpty()) {
            Iterator<T> it2 = list5.iterator();
            while (it2.hasNext()) {
                if (((C19590k) it2.next()).f62998a) {
                    if (sSLSocketFactory2 == null) {
                        throw new IllegalStateException("sslSocketFactory == null");
                    }
                    if (abstractC23862c2 == null) {
                        throw new IllegalStateException("certificateChainCleaner == null");
                    }
                    if (x509TrustManager2 == null) {
                        throw new IllegalStateException("x509TrustManager == null");
                    }
                    return;
                }
            }
        }
        if (sSLSocketFactory2 != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (abstractC23862c2 != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (x509TrustManager2 != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (!C19981l.m26521c(this.f63095X, C19586g.f62970c)) {
            throw new IllegalStateException("Check failed.");
        }
    }

    @Override // p721jk.InterfaceC19584e.a
    /* JADX INFO: renamed from: a */
    public final C20913e mo25998a(C19572A request) {
        C19981l.m26525g(request, "request");
        return new C20913e(this, request);
    }

    /* JADX INFO: renamed from: b */
    public final a m26065b() {
        a aVar = new a();
        aVar.f63119a = this.f63098a;
        aVar.f63120b = this.f63100b;
        C10080s.m14400D(this.f63102c, aVar.f63121c);
        C10080s.m14400D(this.f63104d, aVar.f63122d);
        aVar.f63123e = this.f63106e;
        aVar.f63124f = this.f63108f;
        aVar.f63125g = this.f63109g;
        aVar.f63126h = this.f63110h;
        aVar.f63127i = this.f63111j;
        aVar.f63128j = this.f63112k;
        aVar.f63129k = this.f63113l;
        aVar.f63130l = this.f63114x;
        aVar.f63131m = this.f63115y;
        aVar.f63132n = this.f63087H;
        aVar.f63133o = this.f63088L;
        aVar.f63134p = this.f63089M;
        aVar.f63135q = this.f63090Q;
        aVar.f63136r = this.f63091T;
        aVar.f63137s = this.f63092U;
        aVar.f63138t = this.f63093V;
        aVar.f63139u = this.f63094W;
        aVar.f63140v = this.f63095X;
        aVar.f63141w = this.f63096Y;
        aVar.f63142x = this.f63097Z;
        aVar.f63143y = this.f63099a0;
        aVar.f63144z = this.f63101b0;
        aVar.f63116A = this.f63103c0;
        aVar.f63117B = this.f63105d0;
        aVar.f63118C = this.f63107e0;
        return aVar;
    }

    public final Object clone() {
        return super.clone();
    }

    public C19604y() {
        this(new a());
    }
}
