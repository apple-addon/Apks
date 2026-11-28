package Re;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C4609h0;
import com.google.android.gms.internal.measurement.C4674q2;
import com.google.android.gms.internal.measurement.C4680r2;
import com.google.android.gms.internal.measurement.C4720x0;
import com.google.android.gms.internal.measurement.C4722x2;
import java.util.concurrent.atomic.AtomicInteger;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class R0 implements InterfaceC1997w1 {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static volatile R0 f17571j0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final p384se.a f17572H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final F2 f17573L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final I1 f17574M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final C1995w f17575Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final C1998w2 f17576T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final String f17577U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public C1907e0 f17578V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public K2 f17579W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public A f17580X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public C1892b0 f17581Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public C2013z2 f17582Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f17583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17585b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Boolean f17586b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17587c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f17588c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f17589d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public volatile Boolean f17590d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f17591e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public volatile boolean f17592e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1906e f17593f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f17594f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C1931j f17595g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f17596g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C2001x0 f17597h;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final long f17599i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C1947m0 f17600j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final O0 f17601k;
    public final B3 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final o4 f17602x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final C1912f0 f17603y;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f17584a0 = false;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final AtomicInteger f17598h0 = new AtomicInteger(0);

    public R0(G1 g10) {
        Context context;
        boolean z10 = false;
        Context context2 = g10.f17273a;
        C1906e c1906e = new C1906e();
        this.f17593f = c1906e;
        C4609h0.f53765a = c1906e;
        this.f17583a = context2;
        this.f17585b = g10.f17274b;
        this.f17587c = g10.f17275c;
        this.f17589d = g10.f17276d;
        this.f17591e = g10.f17280h;
        this.f17590d0 = g10.f17277e;
        this.f17577U = g10.f17282j;
        this.f17592e0 = true;
        if (com.google.android.gms.internal.measurement.C2.f53412h == null && context2 != null) {
            Object obj = com.google.android.gms.internal.measurement.C2.f53411g;
            synchronized (obj) {
                try {
                    if (com.google.android.gms.internal.measurement.C2.f53412h == null) {
                        synchronized (obj) {
                            try {
                                C4680r2 c4680r2 = com.google.android.gms.internal.measurement.C2.f53412h;
                                Context applicationContext = context2.getApplicationContext();
                                applicationContext = applicationContext == null ? context2 : applicationContext;
                                if (c4680r2 == null || c4680r2.f53871a != applicationContext) {
                                    if (c4680r2 != null) {
                                        C4674q2.c();
                                        com.google.android.gms.internal.measurement.N2.a();
                                        synchronized (C4722x2.class) {
                                            try {
                                                C4722x2 c4722x2 = C4722x2.f53925d;
                                                if (c4722x2 != null && (context = c4722x2.f53926a) != null && c4722x2.f53927b != null && c4722x2.f53928c) {
                                                    context.getContentResolver().unregisterContentObserver(C4722x2.f53925d.f53927b);
                                                }
                                                C4722x2.f53925d = null;
                                            } catch (Throwable th2) {
                                                throw th2;
                                            }
                                        }
                                    }
                                    com.google.android.gms.internal.measurement.E2 e10 = new com.google.android.gms.internal.measurement.E2();
                                    e10.f53428a = applicationContext;
                                    com.google.android.gms.internal.measurement.C2.f53412h = new C4680r2(applicationContext, Tf.s.a(e10));
                                    com.google.android.gms.internal.measurement.C2.f53414j.incrementAndGet();
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        this.f17572H = p384se.a.f75675a;
        Long l = g10.f17281i;
        this.f17599i0 = l != null ? l.longValue() : System.currentTimeMillis();
        C1931j c1931j = new C1931j(this);
        c1931j.f17898d = new com.apple.android.music.library3.Q0();
        this.f17595g = c1931j;
        C2001x0 c2001x0 = new C2001x0(this);
        c2001x0.i();
        this.f17597h = c2001x0;
        C1947m0 c1947m0 = new C1947m0(this);
        c1947m0.i();
        this.f17600j = c1947m0;
        o4 o4Var = new o4(this);
        o4Var.i();
        this.f17602x = o4Var;
        this.f17603y = new C1912f0(new Ee.g(this));
        this.f17575Q = new C1995w(this);
        F2 f10 = new F2(this);
        f10.o();
        this.f17573L = f10;
        I1 i10 = new I1(this);
        i10.o();
        this.f17574M = i10;
        B3 b10 = new B3(this);
        b10.o();
        this.l = b10;
        C1998w2 c1998w2 = new C1998w2(this);
        c1998w2.i();
        this.f17576T = c1998w2;
        O0 o10 = new O0(this);
        o10.i();
        this.f17601k = o10;
        C4720x0 c4720x0 = g10.f17279g;
        if (c4720x0 != null && c4720x0.f53918b != 0) {
            z10 = true;
        }
        if (context2.getApplicationContext() instanceof Application) {
            e(i10);
            R0 r10 = i10.f18141a;
            if (r10.f17583a.getApplicationContext() instanceof Application) {
                Application application = (Application) r10.f17583a.getApplicationContext();
                if (i10.f17425c == null) {
                    i10.f17425c = new C1973r2(i10);
                }
                if (!z10) {
                    application.unregisterActivityLifecycleCallbacks(i10.f17425c);
                    application.registerActivityLifecycleCallbacks(i10.f17425c);
                    i10.j().f17987H.b("Registered activity lifecycle callback");
                }
            }
        } else {
            h(c1947m0);
            c1947m0.f17994j.b("Application context is not an Application");
        }
        o10.r(new T0(this, g10, 0));
    }

    public static R0 c(Context context, C4720x0 c4720x0, Long l) {
        Bundle bundle;
        if (c4720x0 != null && (c4720x0.f53921e == null || c4720x0.f53922f == null)) {
            c4720x0 = new C4720x0(c4720x0.f53917a, c4720x0.f53918b, c4720x0.f53919c, c4720x0.f53920d, null, null, c4720x0.f53923g, null);
        }
        C5538m.h(context);
        C5538m.h(context.getApplicationContext());
        if (f17571j0 == null) {
            synchronized (R0.class) {
                try {
                    if (f17571j0 == null) {
                        f17571j0 = new R0(new G1(context, c4720x0, l));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else if (c4720x0 != null && (bundle = c4720x0.f53923g) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            C5538m.h(f17571j0);
            f17571j0.f17590d0 = Boolean.valueOf(c4720x0.f53923g.getBoolean("dataCollectionDefaultEnabled"));
        }
        C5538m.h(f17571j0);
        return f17571j0;
    }

    public static void d(O o10) {
        if (o10 == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    public static void e(AbstractC1932j0 abstractC1932j0) {
        if (abstractC1932j0 == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!abstractC1932j0.f17900b) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(abstractC1932j0.getClass())));
        }
    }

    public static void g(C1987u1 c1987u1) {
        if (c1987u1 == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    public static void h(AbstractC2002x1 abstractC2002x1) {
        if (abstractC2002x1 == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!abstractC2002x1.f18207b) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(abstractC2002x1.getClass())));
        }
    }

    @Override // Re.InterfaceC1997w1
    public final Context a() {
        return this.f17583a;
    }

    @Override // Re.InterfaceC1997w1
    public final p384se.a b() {
        return this.f17572H;
    }

    @Override // Re.InterfaceC1997w1
    public final C1906e f() {
        return this.f17593f;
    }

    public final boolean i() {
        return m() == 0;
    }

    @Override // Re.InterfaceC1997w1
    public final C1947m0 j() {
        C1947m0 c1947m0 = this.f17600j;
        h(c1947m0);
        return c1947m0;
    }

    @Override // Re.InterfaceC1997w1
    public final O0 k() {
        O0 o10 = this.f17601k;
        h(o10);
        return o10;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0034  */
    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    /* JADX WARN: Code duplicated, block: B:28:0x007f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0096  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a6  */
    public final boolean l() {
        o4 o4Var;
        boolean z10;
        boolean z11;
        String strQ;
        C1892b0 c1892b0O;
        C1892b0 c1892b0O2;
        if (!this.f17584a0) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
        O0 o10 = this.f17601k;
        h(o10);
        o10.g();
        Boolean bool = this.f17586b0;
        p384se.a aVar = this.f17572H;
        if (bool == null || this.f17588c0 == 0) {
            aVar.getClass();
            this.f17588c0 = SystemClock.elapsedRealtime();
            o4Var = this.f17602x;
            g(o4Var);
            z10 = true;
            if (o4Var.l0("android.permission.INTERNET") || !o4Var.l0("android.permission.ACCESS_NETWORK_STATE")) {
                z11 = false;
            } else {
                Context context = this.f17583a;
                if (p423ue.c.a(context).c() || this.f17595g.u() || (o4.R(context) && o4.e0(context))) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
            this.f17586b0 = Boolean.valueOf(z11);
            if (z11) {
                strQ = o().q();
                c1892b0O = o();
                c1892b0O.n();
                if (!o4Var.U(strQ, c1892b0O.f17711H)) {
                    c1892b0O2 = o();
                    c1892b0O2.n();
                    if (TextUtils.isEmpty(c1892b0O2.f17711H)) {
                        z10 = false;
                    }
                }
                this.f17586b0 = Boolean.valueOf(z10);
            }
        } else if (!bool.booleanValue()) {
            aVar.getClass();
            if (Math.abs(SystemClock.elapsedRealtime() - this.f17588c0) > 1000) {
                aVar.getClass();
                this.f17588c0 = SystemClock.elapsedRealtime();
                o4Var = this.f17602x;
                g(o4Var);
                z10 = true;
                if (o4Var.l0("android.permission.INTERNET")) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                this.f17586b0 = Boolean.valueOf(z11);
                if (z11) {
                    strQ = o().q();
                    c1892b0O = o();
                    c1892b0O.n();
                    if (!o4Var.U(strQ, c1892b0O.f17711H)) {
                        c1892b0O2 = o();
                        c1892b0O2.n();
                        if (TextUtils.isEmpty(c1892b0O2.f17711H)) {
                            z10 = false;
                        }
                    }
                    this.f17586b0 = Boolean.valueOf(z10);
                }
            }
        }
        return this.f17586b0.booleanValue();
    }

    public final int m() {
        O0 o10 = this.f17601k;
        h(o10);
        o10.g();
        Boolean boolQ = this.f17595g.q("firebase_analytics_collection_deactivated");
        if (boolQ != null && boolQ.booleanValue()) {
            return 1;
        }
        O0 o11 = this.f17601k;
        h(o11);
        o11.g();
        if (!this.f17592e0) {
            return 8;
        }
        C2001x0 c2001x0 = this.f17597h;
        g(c2001x0);
        c2001x0.g();
        Boolean boolValueOf = c2001x0.q().contains("measurement_enabled") ? Boolean.valueOf(c2001x0.q().getBoolean("measurement_enabled", true)) : null;
        if (boolValueOf != null) {
            return boolValueOf.booleanValue() ? 0 : 3;
        }
        Boolean boolQ2 = this.f17595g.q("firebase_analytics_collection_enabled");
        if (boolQ2 != null) {
            return boolQ2.booleanValue() ? 0 : 4;
        }
        return (this.f17590d0 == null || this.f17590d0.booleanValue()) ? 0 : 7;
    }

    public final A n() {
        h(this.f17580X);
        return this.f17580X;
    }

    public final C1892b0 o() {
        e(this.f17581Y);
        return this.f17581Y;
    }

    public final C1907e0 p() {
        e(this.f17578V);
        return this.f17578V;
    }

    public final C1912f0 q() {
        return this.f17603y;
    }

    public final C2013z2 r() {
        d(this.f17582Z);
        return this.f17582Z;
    }

    public final K2 s() {
        e(this.f17579W);
        return this.f17579W;
    }

    public final void t() {
        g(this.f17602x);
    }
}
