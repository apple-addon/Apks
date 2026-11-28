package ne;

import android.accounts.Account;
import android.content.AttributionSource;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.api.Scope;
import ge.C18722C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import je.C19512b;
import je.C19514d;
import je.C19516f;
import p102Ee.C1075g;
import p135G5.C1557m;
import p750le.C20385y;
import p750le.RunnableC20384x;

/* JADX INFO: renamed from: ne.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC20834b<T extends IInterface> {

    /* JADX INFO: renamed from: b0 */
    public static final C19514d[] f67592b0 = new C19514d[0];

    /* JADX INFO: renamed from: H */
    public ServiceConnectionC20826U f67593H;

    /* JADX INFO: renamed from: M */
    public final a f67595M;

    /* JADX INFO: renamed from: Q */
    public final b f67596Q;

    /* JADX INFO: renamed from: T */
    public final int f67597T;

    /* JADX INFO: renamed from: U */
    public final String f67598U;

    /* JADX INFO: renamed from: V */
    public volatile String f67599V;

    /* JADX INFO: renamed from: W */
    public volatile C1075g f67600W;

    /* JADX INFO: renamed from: b */
    public C20847h0 f67606b;

    /* JADX INFO: renamed from: c */
    public final Context f67607c;

    /* JADX INFO: renamed from: d */
    public final Looper f67608d;

    /* JADX INFO: renamed from: e */
    public final C20843f0 f67609e;

    /* JADX INFO: renamed from: f */
    public final C19516f f67610f;

    /* JADX INFO: renamed from: g */
    public final HandlerC20823Q f67611g;

    /* JADX INFO: renamed from: k */
    public InterfaceC20850j f67614k;

    /* JADX INFO: renamed from: l */
    public c f67615l;

    /* JADX INFO: renamed from: x */
    public IInterface f67616x;

    /* JADX INFO: renamed from: a */
    public volatile String f67604a = null;

    /* JADX INFO: renamed from: h */
    public final Object f67612h = new Object();

    /* JADX INFO: renamed from: j */
    public final Object f67613j = new Object();

    /* JADX INFO: renamed from: y */
    public final ArrayList f67617y = new ArrayList();

    /* JADX INFO: renamed from: L */
    public int f67594L = 1;

    /* JADX INFO: renamed from: X */
    public C19512b f67601X = null;

    /* JADX INFO: renamed from: Y */
    public boolean f67602Y = false;

    /* JADX INFO: renamed from: Z */
    public volatile C20830Y f67603Z = null;

    /* JADX INFO: renamed from: a0 */
    public final AtomicInteger f67605a0 = new AtomicInteger(0);

    /* JADX INFO: renamed from: ne.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: A */
        void mo7801A(int i10);

        /* JADX INFO: renamed from: a */
        void mo7802a(Bundle bundle);
    }

    /* JADX INFO: renamed from: ne.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: s */
        void mo7803s(C19512b c19512b);
    }

    /* JADX INFO: renamed from: ne.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo26800a(C19512b c19512b);
    }

    /* JADX INFO: renamed from: ne.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d implements c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC20834b f67618a;

        public d(AbstractC20834b abstractC20834b) {
            Objects.requireNonNull(abstractC20834b);
            this.f67618a = abstractC20834b;
        }

        @Override // ne.AbstractC20834b.c
        /* JADX INFO: renamed from: a */
        public final void mo26800a(C19512b c19512b) {
            boolean zM25882a0 = c19512b.m25882a0();
            AbstractC20834b abstractC20834b = this.f67618a;
            if (zM25882a0) {
                abstractC20834b.m27401h(null, abstractC20834b.mo27410y());
                return;
            }
            b bVar = abstractC20834b.f67596Q;
            if (bVar != null) {
                bVar.mo7803s(c19512b);
            }
        }
    }

    public AbstractC20834b(Context context, Looper looper, C20843f0 c20843f0, C19516f c19516f, int i10, a aVar, b bVar, String str) {
        C20856m.m27428i(context, "Context must not be null");
        this.f67607c = context;
        C20856m.m27428i(looper, "Looper must not be null");
        this.f67608d = looper;
        C20856m.m27428i(c20843f0, "Supervisor must not be null");
        this.f67609e = c20843f0;
        C20856m.m27428i(c19516f, "API availability must not be null");
        this.f67610f = c19516f;
        this.f67611g = new HandlerC20823Q(this, looper);
        this.f67597T = i10;
        this.f67595M = aVar;
        this.f67596Q = bVar;
        this.f67598U = str;
    }

    /* JADX INFO: renamed from: A */
    public abstract String mo1500A();

    /* JADX INFO: renamed from: B */
    public abstract String mo1501B();

    /* JADX INFO: renamed from: C */
    public boolean mo1795C() {
        return mo1504m() >= 211700000;
    }

    /* JADX INFO: renamed from: D */
    public void mo24844D(C19512b c19512b) {
        c19512b.getClass();
        System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: E */
    public void mo24845E(int i10, IBinder iBinder, Bundle bundle, int i11) {
        C20827V c20827v = new C20827V(this, i10, iBinder, bundle);
        HandlerC20823Q handlerC20823Q = this.f67611g;
        handlerC20823Q.sendMessage(handlerC20823Q.obtainMessage(1, i11, -1, c20827v));
    }

    /* JADX INFO: renamed from: F */
    public boolean mo1502F() {
        return this instanceof C18722C;
    }

    /* JADX INFO: renamed from: G */
    public final /* synthetic */ boolean m27394G(int i10, int i11, IInterface iInterface) {
        synchronized (this.f67612h) {
            try {
                if (this.f67594L != i10) {
                    return false;
                }
                m27395H(i11, iInterface);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m27395H(int i10, IInterface iInterface) {
        C20847h0 c20847h0;
        C20856m.m27421b((i10 == 4) == (iInterface != null));
        synchronized (this.f67612h) {
            try {
                this.f67594L = i10;
                this.f67616x = iInterface;
                Bundle bundle = null;
                if (i10 == 1) {
                    ServiceConnectionC20826U serviceConnectionC20826U = this.f67593H;
                    if (serviceConnectionC20826U != null) {
                        C20843f0 c20843f0 = this.f67609e;
                        String str = this.f67606b.f67678a;
                        C20856m.m27427h(str);
                        this.f67606b.getClass();
                        if (this.f67598U == null) {
                            this.f67607c.getClass();
                        }
                        boolean z10 = this.f67606b.f67679b;
                        c20843f0.getClass();
                        c20843f0.m27415c(new C20837c0(str, z10), serviceConnectionC20826U);
                        this.f67593H = null;
                    }
                } else if (i10 == 2 || i10 == 3) {
                    ServiceConnectionC20826U serviceConnectionC20826U2 = this.f67593H;
                    if (serviceConnectionC20826U2 != null && (c20847h0 = this.f67606b) != null) {
                        new StringBuilder(String.valueOf(c20847h0.f67678a).length() + 70 + "com.google.android.gms".length());
                        C20843f0 c20843f1 = this.f67609e;
                        String str2 = this.f67606b.f67678a;
                        C20856m.m27427h(str2);
                        this.f67606b.getClass();
                        if (this.f67598U == null) {
                            this.f67607c.getClass();
                        }
                        boolean z11 = this.f67606b.f67679b;
                        c20843f1.getClass();
                        c20843f1.m27415c(new C20837c0(str2, z11), serviceConnectionC20826U2);
                        this.f67605a0.incrementAndGet();
                    }
                    ServiceConnectionC20826U serviceConnectionC20826U3 = new ServiceConnectionC20826U(this, this.f67605a0.get());
                    this.f67593H = serviceConnectionC20826U3;
                    String strMo1501B = mo1501B();
                    boolean zMo1795C = mo1795C();
                    this.f67606b = new C20847h0(strMo1501B, zMo1795C);
                    if (zMo1795C && mo1504m() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.f67606b.f67678a)));
                    }
                    C20843f0 c20843f2 = this.f67609e;
                    String str3 = this.f67606b.f67678a;
                    C20856m.m27427h(str3);
                    this.f67606b.getClass();
                    String name = this.f67598U;
                    if (name == null) {
                        name = this.f67607c.getClass().getName();
                    }
                    C19512b c19512bM27414b = c20843f2.m27414b(new C20837c0(str3, this.f67606b.f67679b), serviceConnectionC20826U3, name, mo27409v());
                    if (!c19512bM27414b.m25882a0()) {
                        new StringBuilder(String.valueOf(this.f67606b.f67678a).length() + 34 + "com.google.android.gms".length());
                        int i11 = c19512bM27414b.f62730b;
                        if (i11 == -1) {
                            i11 = 16;
                        }
                        if (c19512bM27414b.f62731c != null) {
                            bundle = new Bundle();
                            bundle.putParcelable("pendingIntent", c19512bM27414b.f62731c);
                        }
                        int i12 = this.f67605a0.get();
                        C20828W c20828w = new C20828W(this, i11, bundle);
                        HandlerC20823Q handlerC20823Q = this.f67611g;
                        handlerC20823Q.sendMessage(handlerC20823Q.obtainMessage(7, i12, -1, c20828w));
                    }
                } else if (i10 == 4) {
                    C20856m.m27427h(iInterface);
                    System.currentTimeMillis();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m27396a(String str) {
        this.f67604a = str;
        mo5455j();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m27397b() {
        boolean z10;
        synchronized (this.f67612h) {
            int i10 = this.f67594L;
            z10 = true;
            if (i10 != 2 && i10 != 3) {
                z10 = false;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: c */
    public final String m27398c() {
        if (!m27402k() || this.f67606b == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
        return "com.google.android.gms";
    }

    /* JADX INFO: renamed from: d */
    public final void m27399d(C1557m c1557m) {
        ((C20385y) c1557m.f5089a).f66115r.f66046H.post(new RunnableC20384x(c1557m));
    }

    /* JADX INFO: renamed from: e */
    public final boolean m27400e() {
        return true;
    }

    /* JADX INFO: renamed from: g */
    public boolean mo1503g() {
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final void m27401h(InterfaceC20848i interfaceC20848i, Set<Scope> set) {
        AttributionSource attributionSource;
        Bundle bundleMo1506x = mo1506x();
        String attributionTag = (Build.VERSION.SDK_INT < 31 || this.f67600W == null || (attributionSource = (AttributionSource) this.f67600W.f3380a) == null || attributionSource.getAttributionTag() == null) ? this.f67599V : attributionSource.getAttributionTag();
        String str = attributionTag;
        int i10 = this.f67597T;
        int i11 = C19516f.f62743a;
        Scope[] scopeArr = C20842f.f67650L;
        Bundle bundle = new Bundle();
        C19514d[] c19514dArr = C20842f.f67651M;
        C20842f c20842f = new C20842f(6, i10, i11, null, null, scopeArr, bundle, null, c19514dArr, c19514dArr, true, 0, false, str);
        c20842f.f67656d = this.f67607c.getPackageName();
        c20842f.f67659g = bundleMo1506x;
        if (set != null) {
            c20842f.f67658f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (mo1503g()) {
            Account accountMo27408t = mo27408t();
            if (accountMo27408t == null) {
                accountMo27408t = new Account("<<default account>>", "com.google");
            }
            c20842f.f67660h = accountMo27408t;
            if (interfaceC20848i != null) {
                c20842f.f67657e = interfaceC20848i.asBinder();
            }
        }
        c20842f.f67661j = f67592b0;
        c20842f.f67662k = mo1796u();
        if (mo1502F()) {
            c20842f.f67665y = true;
        }
        try {
            try {
                synchronized (this.f67613j) {
                    try {
                        InterfaceC20850j interfaceC20850j = this.f67614k;
                        if (interfaceC20850j != null) {
                            interfaceC20850j.mo27389E1(new BinderC20825T(this, this.f67605a0.get()), c20842f);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (RemoteException | RuntimeException unused) {
                mo24845E(8, null, null, this.f67605a0.get());
            }
        } catch (DeadObjectException unused2) {
            int i12 = this.f67605a0.get();
            HandlerC20823Q handlerC20823Q = this.f67611g;
            handlerC20823Q.sendMessage(handlerC20823Q.obtainMessage(6, i12, 3));
        } catch (SecurityException e10) {
            throw e10;
        }
    }

    /* JADX INFO: renamed from: j */
    public void mo5455j() {
        this.f67605a0.incrementAndGet();
        ArrayList arrayList = this.f67617y;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    AbstractC20824S abstractC20824S = (AbstractC20824S) arrayList.get(i10);
                    synchronized (abstractC20824S) {
                        abstractC20824S.f67577a = null;
                    }
                }
                arrayList.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (this.f67613j) {
            this.f67614k = null;
        }
        m27395H(1, null);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m27402k() {
        boolean z10;
        synchronized (this.f67612h) {
            z10 = this.f67594L == 4;
        }
        return z10;
    }

    /* JADX INFO: renamed from: l */
    public final void m27403l(c cVar) {
        this.f67615l = cVar;
        m27395H(2, null);
    }

    /* JADX INFO: renamed from: m */
    public int mo1504m() {
        return C19516f.f62743a;
    }

    /* JADX INFO: renamed from: n */
    public final C19514d[] m27404n() {
        C20830Y c20830y = this.f67603Z;
        if (c20830y == null) {
            return null;
        }
        return c20830y.f67588b;
    }

    /* JADX INFO: renamed from: o */
    public final String m27405o() {
        return this.f67604a;
    }

    /* JADX INFO: renamed from: q */
    public final void m27406q() {
        int iM25890b = this.f67610f.m25890b(this.f67607c, mo1504m());
        if (iM25890b == 0) {
            m27403l(new d(this));
            return;
        }
        m27395H(1, null);
        this.f67615l = new d(this);
        int i10 = this.f67605a0.get();
        HandlerC20823Q handlerC20823Q = this.f67611g;
        handlerC20823Q.sendMessage(handlerC20823Q.obtainMessage(3, i10, iM25890b, null));
    }

    /* JADX INFO: renamed from: r */
    public final void m27407r() {
        if (!m27402k()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    /* JADX INFO: renamed from: s */
    public abstract T mo1505s(IBinder iBinder);

    /* JADX INFO: renamed from: t */
    public Account mo27408t() {
        return null;
    }

    /* JADX INFO: renamed from: u */
    public C19514d[] mo1796u() {
        return f67592b0;
    }

    /* JADX INFO: renamed from: v */
    public Executor mo27409v() {
        return null;
    }

    /* JADX INFO: renamed from: w */
    public Bundle mo24849w() {
        return null;
    }

    /* JADX INFO: renamed from: x */
    public Bundle mo1506x() {
        return new Bundle();
    }

    /* JADX INFO: renamed from: y */
    public Set<Scope> mo27410y() {
        return Collections.EMPTY_SET;
    }

    /* JADX INFO: renamed from: z */
    public final T m27411z() throws DeadObjectException {
        T t9;
        synchronized (this.f67612h) {
            try {
                if (this.f67594L == 5) {
                    throw new DeadObjectException();
                }
                m27407r();
                IInterface iInterface = this.f67616x;
                C20856m.m27428i(iInterface, "Client is connected but service is null");
                t9 = (T) iInterface;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t9;
    }
}
