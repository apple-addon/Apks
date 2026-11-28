package p283ne;

import Ee.g;
import G5.m;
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
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p146ge.C;
import p206je.C5155b;
import p206je.C5157d;
import p206je.C5159f;
import p245le.C5419y;
import p245le.RunnableC5418x;

/* JADX INFO: renamed from: ne.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5527b<T extends IInterface> {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final C5157d[] f65936b0 = new C5157d[0];

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public U f65937H;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final a f65939M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final InterfaceC0779b f65940Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final int f65941T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final String f65942U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public volatile String f65943V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public volatile g f65944W;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h0 f65950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f65951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Looper f65952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f0 f65953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C5159f f65954f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Q f65955g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public InterfaceC5535j f65958k;
    public c l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public IInterface f65959x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile String f65948a = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f65956h = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f65957j = new Object();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ArrayList f65960y = new ArrayList();

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f65938L = 1;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public C5155b f65945X = null;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f65946Y = false;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public volatile Y f65947Z = null;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final AtomicInteger f65949a0 = new AtomicInteger(0);

    /* JADX INFO: renamed from: ne.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void A(int i10);

        void a(Bundle bundle);
    }

    /* JADX INFO: renamed from: ne.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0779b {
        void s(C5155b c5155b);
    }

    /* JADX INFO: renamed from: ne.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        void a(C5155b c5155b);
    }

    /* JADX INFO: renamed from: ne.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AbstractC5527b f65961a;

        public d(AbstractC5527b abstractC5527b) {
            Objects.requireNonNull(abstractC5527b);
            this.f65961a = abstractC5527b;
        }

        @Override // p283ne.AbstractC5527b.c
        public final void a(C5155b c5155b) {
            boolean zA0 = c5155b.a0();
            AbstractC5527b abstractC5527b = this.f65961a;
            if (zA0) {
                abstractC5527b.h(null, abstractC5527b.y());
                return;
            }
            InterfaceC0779b interfaceC0779b = abstractC5527b.f65940Q;
            if (interfaceC0779b != null) {
                interfaceC0779b.s(c5155b);
            }
        }
    }

    public AbstractC5527b(Context context, Looper looper, f0 f0Var, C5159f c5159f, int i10, a aVar, InterfaceC0779b interfaceC0779b, String str) {
        C5538m.i(context, "Context must not be null");
        this.f65951c = context;
        C5538m.i(looper, "Looper must not be null");
        this.f65952d = looper;
        C5538m.i(f0Var, "Supervisor must not be null");
        this.f65953e = f0Var;
        C5538m.i(c5159f, "API availability must not be null");
        this.f65954f = c5159f;
        this.f65955g = new Q(this, looper);
        this.f65941T = i10;
        this.f65939M = aVar;
        this.f65940Q = interfaceC0779b;
        this.f65942U = str;
    }

    public abstract String A();

    public abstract String B();

    public boolean C() {
        return m() >= 211700000;
    }

    public void D(C5155b c5155b) {
        c5155b.getClass();
        System.currentTimeMillis();
    }

    public void E(int i10, IBinder iBinder, Bundle bundle, int i11) {
        V v9 = new V(this, i10, iBinder, bundle);
        Q q2 = this.f65955g;
        q2.sendMessage(q2.obtainMessage(1, i11, -1, v9));
    }

    public boolean F() {
        return this instanceof C;
    }

    public final /* synthetic */ boolean G(int i10, int i11, IInterface iInterface) {
        synchronized (this.f65956h) {
            try {
                if (this.f65938L != i10) {
                    return false;
                }
                H(i11, iInterface);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void H(int i10, IInterface iInterface) {
        h0 h0Var;
        C5538m.b((i10 == 4) == (iInterface != null));
        synchronized (this.f65956h) {
            try {
                this.f65938L = i10;
                this.f65959x = iInterface;
                Bundle bundle = null;
                if (i10 == 1) {
                    U u9 = this.f65937H;
                    if (u9 != null) {
                        f0 f0Var = this.f65953e;
                        String str = this.f65950b.f66020a;
                        C5538m.h(str);
                        this.f65950b.getClass();
                        if (this.f65942U == null) {
                            this.f65951c.getClass();
                        }
                        boolean z10 = this.f65950b.f66021b;
                        f0Var.getClass();
                        f0Var.c(new c0(str, z10), u9);
                        this.f65937H = null;
                    }
                } else if (i10 == 2 || i10 == 3) {
                    U u10 = this.f65937H;
                    if (u10 != null && (h0Var = this.f65950b) != null) {
                        new StringBuilder(String.valueOf(h0Var.f66020a).length() + 70 + "com.google.android.gms".length());
                        f0 f0Var2 = this.f65953e;
                        String str2 = this.f65950b.f66020a;
                        C5538m.h(str2);
                        this.f65950b.getClass();
                        if (this.f65942U == null) {
                            this.f65951c.getClass();
                        }
                        boolean z11 = this.f65950b.f66021b;
                        f0Var2.getClass();
                        f0Var2.c(new c0(str2, z11), u10);
                        this.f65949a0.incrementAndGet();
                    }
                    U u11 = new U(this, this.f65949a0.get());
                    this.f65937H = u11;
                    String strB = B();
                    boolean zC = C();
                    this.f65950b = new h0(strB, zC);
                    if (zC && m() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.f65950b.f66020a)));
                    }
                    f0 f0Var3 = this.f65953e;
                    String str3 = this.f65950b.f66020a;
                    C5538m.h(str3);
                    this.f65950b.getClass();
                    String name = this.f65942U;
                    if (name == null) {
                        name = this.f65951c.getClass().getName();
                    }
                    C5155b c5155bB = f0Var3.b(new c0(str3, this.f65950b.f66021b), u11, name, v());
                    if (!c5155bB.a0()) {
                        new StringBuilder(String.valueOf(this.f65950b.f66020a).length() + 34 + "com.google.android.gms".length());
                        int i11 = c5155bB.f61141b;
                        if (i11 == -1) {
                            i11 = 16;
                        }
                        if (c5155bB.f61142c != null) {
                            bundle = new Bundle();
                            bundle.putParcelable("pendingIntent", c5155bB.f61142c);
                        }
                        int i12 = this.f65949a0.get();
                        W w = new W(this, i11, bundle);
                        Q q2 = this.f65955g;
                        q2.sendMessage(q2.obtainMessage(7, i12, -1, w));
                    }
                } else if (i10 == 4) {
                    C5538m.h(iInterface);
                    System.currentTimeMillis();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void a(String str) {
        this.f65948a = str;
        j();
    }

    public final boolean b() {
        boolean z10;
        synchronized (this.f65956h) {
            int i10 = this.f65938L;
            z10 = true;
            if (i10 != 2 && i10 != 3) {
                z10 = false;
            }
        }
        return z10;
    }

    public final String c() {
        if (!k() || this.f65950b == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
        return "com.google.android.gms";
    }

    public final void d(m mVar) {
        ((C5419y) mVar.f5051a).f64470r.f64403H.post(new RunnableC5418x(mVar));
    }

    public final boolean e() {
        return true;
    }

    public boolean g() {
        return false;
    }

    public final void h(InterfaceC5534i interfaceC5534i, Set<Scope> set) {
        AttributionSource attributionSource;
        Bundle bundleX = x();
        String attributionTag = (Build.VERSION.SDK_INT < 31 || this.f65944W == null || (attributionSource = (AttributionSource) this.f65944W.f3373a) == null || attributionSource.getAttributionTag() == null) ? this.f65943V : attributionSource.getAttributionTag();
        String str = attributionTag;
        int i10 = this.f65941T;
        int i11 = C5159f.f61154a;
        Scope[] scopeArr = C5531f.f65993L;
        Bundle bundle = new Bundle();
        C5157d[] c5157dArr = C5531f.f65994M;
        C5531f c5531f = new C5531f(6, i10, i11, null, null, scopeArr, bundle, null, c5157dArr, c5157dArr, true, 0, false, str);
        c5531f.f65999d = this.f65951c.getPackageName();
        c5531f.f66002g = bundleX;
        if (set != null) {
            c5531f.f66001f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (g()) {
            Account accountT = t();
            if (accountT == null) {
                accountT = new Account("<<default account>>", "com.google");
            }
            c5531f.f66003h = accountT;
            if (interfaceC5534i != null) {
                c5531f.f66000e = interfaceC5534i.asBinder();
            }
        }
        c5531f.f66004j = f65936b0;
        c5531f.f66005k = u();
        if (F()) {
            c5531f.f66007y = true;
        }
        try {
            try {
                synchronized (this.f65957j) {
                    try {
                        InterfaceC5535j interfaceC5535j = this.f65958k;
                        if (interfaceC5535j != null) {
                            interfaceC5535j.E1(new T(this, this.f65949a0.get()), c5531f);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (RemoteException | RuntimeException unused) {
                E(8, null, null, this.f65949a0.get());
            }
        } catch (DeadObjectException unused2) {
            int i12 = this.f65949a0.get();
            Q q2 = this.f65955g;
            q2.sendMessage(q2.obtainMessage(6, i12, 3));
        } catch (SecurityException e10) {
            throw e10;
        }
    }

    public void j() {
        this.f65949a0.incrementAndGet();
        ArrayList arrayList = this.f65960y;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    S s10 = (S) arrayList.get(i10);
                    synchronized (s10) {
                        s10.f65921a = null;
                    }
                }
                arrayList.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (this.f65957j) {
            this.f65958k = null;
        }
        H(1, null);
    }

    public final boolean k() {
        boolean z10;
        synchronized (this.f65956h) {
            z10 = this.f65938L == 4;
        }
        return z10;
    }

    public final void l(c cVar) {
        this.l = cVar;
        H(2, null);
    }

    public int m() {
        return C5159f.f61154a;
    }

    public final C5157d[] n() {
        Y y10 = this.f65947Z;
        if (y10 == null) {
            return null;
        }
        return y10.f65932b;
    }

    public final String o() {
        return this.f65948a;
    }

    public final void q() {
        int iB = this.f65954f.b(this.f65951c, m());
        if (iB == 0) {
            l(new d(this));
            return;
        }
        H(1, null);
        this.l = new d(this);
        int i10 = this.f65949a0.get();
        Q q2 = this.f65955g;
        q2.sendMessage(q2.obtainMessage(3, i10, iB, null));
    }

    public final void r() {
        if (!k()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    public abstract T s(IBinder iBinder);

    public Account t() {
        return null;
    }

    public C5157d[] u() {
        return f65936b0;
    }

    public Executor v() {
        return null;
    }

    public Bundle w() {
        return null;
    }

    public Bundle x() {
        return new Bundle();
    }

    public Set<Scope> y() {
        return Collections.EMPTY_SET;
    }

    public final T z() throws DeadObjectException {
        T t9;
        synchronized (this.f65956h) {
            try {
                if (this.f65938L == 5) {
                    throw new DeadObjectException();
                }
                r();
                IInterface iInterface = this.f65959x;
                C5538m.i(iInterface, "Client is connected but service is null");
                t9 = (T) iInterface;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t9;
    }
}
