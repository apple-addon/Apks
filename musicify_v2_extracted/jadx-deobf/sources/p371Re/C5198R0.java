package p371Re;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.apple.android.music.library3.C12947Q0;
import com.google.android.gms.internal.measurement.AbstractC16947C2;
import com.google.android.gms.internal.measurement.C16961E2;
import com.google.android.gms.internal.measurement.C17024N2;
import com.google.android.gms.internal.measurement.C17167h0;
import com.google.android.gms.internal.measurement.C17232q2;
import com.google.android.gms.internal.measurement.C17239r2;
import com.google.android.gms.internal.measurement.C17279x0;
import com.google.android.gms.internal.measurement.C17281x2;
import java.util.concurrent.atomic.AtomicInteger;
import ne.C20856m;
import p102Ee.C1075g;
import p413Tf.C6477s;
import p899ue.C23514c;
import se.C23187a;

/* JADX INFO: renamed from: Re.R0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5198R0 implements InterfaceC5376w1 {

    /* JADX INFO: renamed from: j0 */
    public static volatile C5198R0 f17799j0;

    /* JADX INFO: renamed from: H */
    public final C23187a f17800H;

    /* JADX INFO: renamed from: L */
    public final C5141F2 f17801L;

    /* JADX INFO: renamed from: M */
    public final C5155I1 f17802M;

    /* JADX INFO: renamed from: Q */
    public final C5374w f17803Q;

    /* JADX INFO: renamed from: T */
    public final C5377w2 f17804T;

    /* JADX INFO: renamed from: U */
    public final String f17805U;

    /* JADX INFO: renamed from: V */
    public C5267e0 f17806V;

    /* JADX INFO: renamed from: W */
    public C5166K2 f17807W;

    /* JADX INFO: renamed from: X */
    public C5113A f17808X;

    /* JADX INFO: renamed from: Y */
    public C5249b0 f17809Y;

    /* JADX INFO: renamed from: Z */
    public C5393z2 f17810Z;

    /* JADX INFO: renamed from: a */
    public final Context f17811a;

    /* JADX INFO: renamed from: b */
    public final String f17813b;

    /* JADX INFO: renamed from: b0 */
    public Boolean f17814b0;

    /* JADX INFO: renamed from: c */
    public final String f17815c;

    /* JADX INFO: renamed from: c0 */
    public long f17816c0;

    /* JADX INFO: renamed from: d */
    public final String f17817d;

    /* JADX INFO: renamed from: d0 */
    public volatile Boolean f17818d0;

    /* JADX INFO: renamed from: e */
    public final boolean f17819e;

    /* JADX INFO: renamed from: e0 */
    public volatile boolean f17820e0;

    /* JADX INFO: renamed from: f */
    public final C5266e f17821f;

    /* JADX INFO: renamed from: f0 */
    public int f17822f0;

    /* JADX INFO: renamed from: g */
    public final C5296j f17823g;

    /* JADX INFO: renamed from: g0 */
    public int f17824g0;

    /* JADX INFO: renamed from: h */
    public final C5381x0 f17825h;

    /* JADX INFO: renamed from: i0 */
    public final long f17827i0;

    /* JADX INFO: renamed from: j */
    public final C5315m0 f17828j;

    /* JADX INFO: renamed from: k */
    public final C5184O0 f17829k;

    /* JADX INFO: renamed from: l */
    public final C5122B3 f17830l;

    /* JADX INFO: renamed from: x */
    public final C5331o4 f17831x;

    /* JADX INFO: renamed from: y */
    public final C5273f0 f17832y;

    /* JADX INFO: renamed from: a0 */
    public boolean f17812a0 = false;

    /* JADX INFO: renamed from: h0 */
    public final AtomicInteger f17826h0 = new AtomicInteger(0);

    public C5198R0(C5145G1 c5145g1) {
        Context context;
        boolean z10 = false;
        Context context2 = c5145g1.f17494a;
        C5266e c5266e = new C5266e();
        this.f17821f = c5266e;
        C17167h0.f55209a = c5266e;
        this.f17811a = context2;
        this.f17813b = c5145g1.f17495b;
        this.f17815c = c5145g1.f17496c;
        this.f17817d = c5145g1.f17497d;
        this.f17819e = c5145g1.f17501h;
        this.f17818d0 = c5145g1.f17498e;
        this.f17805U = c5145g1.f17503j;
        this.f17820e0 = true;
        if (AbstractC16947C2.f54853h == null && context2 != null) {
            Object obj = AbstractC16947C2.f54852g;
            synchronized (obj) {
                try {
                    if (AbstractC16947C2.f54853h == null) {
                        synchronized (obj) {
                            try {
                                C17239r2 c17239r2 = AbstractC16947C2.f54853h;
                                Context applicationContext = context2.getApplicationContext();
                                applicationContext = applicationContext == null ? context2 : applicationContext;
                                if (c17239r2 == null || c17239r2.f55316a != applicationContext) {
                                    if (c17239r2 != null) {
                                        C17232q2.m21644c();
                                        C17024N2.m21011a();
                                        synchronized (C17281x2.class) {
                                            try {
                                                C17281x2 c17281x2 = C17281x2.f55370d;
                                                if (c17281x2 != null && (context = c17281x2.f55371a) != null && c17281x2.f55372b != null && c17281x2.f55373c) {
                                                    context.getContentResolver().unregisterContentObserver(C17281x2.f55370d.f55372b);
                                                }
                                                C17281x2.f55370d = null;
                                            } catch (Throwable th2) {
                                                throw th2;
                                            }
                                        }
                                    }
                                    C16961E2 c16961e2 = new C16961E2();
                                    c16961e2.f54869a = applicationContext;
                                    AbstractC16947C2.f54853h = new C17239r2(applicationContext, C6477s.m8705a(c16961e2));
                                    AbstractC16947C2.f54855j.incrementAndGet();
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
        this.f17800H = C23187a.f77409a;
        Long l = c5145g1.f17502i;
        this.f17827i0 = l != null ? l.longValue() : System.currentTimeMillis();
        C5296j c5296j = new C5296j(this);
        c5296j.f18130d = new C12947Q0();
        this.f17823g = c5296j;
        C5381x0 c5381x0 = new C5381x0(this);
        c5381x0.m7993i();
        this.f17825h = c5381x0;
        C5315m0 c5315m0 = new C5315m0(this);
        c5315m0.m7993i();
        this.f17828j = c5315m0;
        C5331o4 c5331o4 = new C5331o4(this);
        c5331o4.m7993i();
        this.f17831x = c5331o4;
        this.f17832y = new C5273f0(new C1075g(this));
        this.f17803Q = new C5374w(this);
        C5141F2 c5141f2 = new C5141F2(this);
        c5141f2.m7750o();
        this.f17801L = c5141f2;
        C5155I1 c5155i1 = new C5155I1(this);
        c5155i1.m7750o();
        this.f17802M = c5155i1;
        C5122B3 c5122b3 = new C5122B3(this);
        c5122b3.m7750o();
        this.f17830l = c5122b3;
        C5377w2 c5377w2 = new C5377w2(this);
        c5377w2.m7993i();
        this.f17804T = c5377w2;
        C5184O0 c5184o0 = new C5184O0(this);
        c5184o0.m7993i();
        this.f17829k = c5184o0;
        C17279x0 c17279x0 = c5145g1.f17500g;
        if (c17279x0 != null && c17279x0.f55363b != 0) {
            z10 = true;
        }
        if (context2.getApplicationContext() instanceof Application) {
            m7582e(c5155i1);
            C5198R0 c5198r0 = c5155i1.f18376a;
            if (c5198r0.f17811a.getApplicationContext() instanceof Application) {
                Application application = (Application) c5198r0.f17811a.getApplicationContext();
                if (c5155i1.f17648c == null) {
                    c5155i1.f17648c = new C5347r2(c5155i1);
                }
                if (!z10) {
                    application.unregisterActivityLifecycleCallbacks(c5155i1.f17648c);
                    application.registerActivityLifecycleCallbacks(c5155i1.f17648c);
                    c5155i1.mo7589j().f18220H.m7868b("Registered activity lifecycle callback");
                }
            }
        } else {
            m7584h(c5315m0);
            c5315m0.f18227j.m7868b("Application context is not an Application");
        }
        c5184o0.m7526r(new RunnableC5208T0(this, c5145g1, 0));
    }

    /* JADX INFO: renamed from: c */
    public static C5198R0 m7580c(Context context, C17279x0 c17279x0, Long l) {
        Bundle bundle;
        if (c17279x0 != null && (c17279x0.f55366e == null || c17279x0.f55367f == null)) {
            c17279x0 = new C17279x0(c17279x0.f55362a, c17279x0.f55363b, c17279x0.f55364c, c17279x0.f55365d, null, null, c17279x0.f55368g, null);
        }
        C20856m.m27427h(context);
        C20856m.m27427h(context.getApplicationContext());
        if (f17799j0 == null) {
            synchronized (C5198R0.class) {
                try {
                    if (f17799j0 == null) {
                        f17799j0 = new C5198R0(new C5145G1(context, c17279x0, l));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else if (c17279x0 != null && (bundle = c17279x0.f55368g) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            C20856m.m27427h(f17799j0);
            f17799j0.f17818d0 = Boolean.valueOf(c17279x0.f55368g.getBoolean("dataCollectionDefaultEnabled"));
        }
        C20856m.m27427h(f17799j0);
        return f17799j0;
    }

    /* JADX INFO: renamed from: d */
    public static void m7581d(C5183O c5183o) {
        if (c5183o == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m7582e(AbstractC5297j0 abstractC5297j0) {
        if (abstractC5297j0 == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!abstractC5297j0.f18132b) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(abstractC5297j0.getClass())));
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m7583g(C5364u1 c5364u1) {
        if (c5364u1 == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m7584h(AbstractC5382x1 abstractC5382x1) {
        if (abstractC5382x1 == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!abstractC5382x1.f18443b) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(abstractC5382x1.getClass())));
        }
    }

    @Override // p371Re.InterfaceC5376w1
    /* JADX INFO: renamed from: a */
    public final Context mo7585a() {
        return this.f17811a;
    }

    @Override // p371Re.InterfaceC5376w1
    /* JADX INFO: renamed from: b */
    public final C23187a mo7586b() {
        return this.f17800H;
    }

    @Override // p371Re.InterfaceC5376w1
    /* JADX INFO: renamed from: f */
    public final C5266e mo7587f() {
        return this.f17821f;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m7588i() {
        return m7592m() == 0;
    }

    @Override // p371Re.InterfaceC5376w1
    /* JADX INFO: renamed from: j */
    public final C5315m0 mo7589j() {
        C5315m0 c5315m0 = this.f17828j;
        m7584h(c5315m0);
        return c5315m0;
    }

    @Override // p371Re.InterfaceC5376w1
    /* JADX INFO: renamed from: k */
    public final C5184O0 mo7590k() {
        C5184O0 c5184o0 = this.f17829k;
        m7584h(c5184o0);
        return c5184o0;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0034  */
    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    /* JADX WARN: Code duplicated, block: B:28:0x007f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0096  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a6  */
    /* JADX INFO: renamed from: l */
    public final boolean m7591l() {
        C5331o4 c5331o4;
        boolean z10;
        boolean z11;
        String strM7643q;
        C5249b0 c5249b0M7594o;
        C5249b0 c5249b0M7594o2;
        if (!this.f17812a0) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
        C5184O0 c5184o0 = this.f17829k;
        m7584h(c5184o0);
        c5184o0.mo7517g();
        Boolean bool = this.f17814b0;
        C23187a c23187a = this.f17800H;
        if (bool == null || this.f17816c0 == 0) {
            c23187a.getClass();
            this.f17816c0 = SystemClock.elapsedRealtime();
            c5331o4 = this.f17831x;
            m7583g(c5331o4);
            z10 = true;
            if (c5331o4.m7917l0("android.permission.INTERNET") || !c5331o4.m7917l0("android.permission.ACCESS_NETWORK_STATE")) {
                z11 = false;
            } else {
                Context context = this.f17811a;
                if (C23514c.m29838a(context).m29837c() || this.f17823g.m7748u() || (C5331o4.m7873R(context) && C5331o4.m7881e0(context))) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
            this.f17814b0 = Boolean.valueOf(z11);
            if (z11) {
                strM7643q = m7594o().m7643q();
                c5249b0M7594o = m7594o();
                c5249b0M7594o.m7749n();
                if (!c5331o4.m7907U(strM7643q, c5249b0M7594o.f17940H)) {
                    c5249b0M7594o2 = m7594o();
                    c5249b0M7594o2.m7749n();
                    if (TextUtils.isEmpty(c5249b0M7594o2.f17940H)) {
                        z10 = false;
                    }
                }
                this.f17814b0 = Boolean.valueOf(z10);
            }
        } else if (!bool.booleanValue()) {
            c23187a.getClass();
            if (Math.abs(SystemClock.elapsedRealtime() - this.f17816c0) > 1000) {
                c23187a.getClass();
                this.f17816c0 = SystemClock.elapsedRealtime();
                c5331o4 = this.f17831x;
                m7583g(c5331o4);
                z10 = true;
                if (c5331o4.m7917l0("android.permission.INTERNET")) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                this.f17814b0 = Boolean.valueOf(z11);
                if (z11) {
                    strM7643q = m7594o().m7643q();
                    c5249b0M7594o = m7594o();
                    c5249b0M7594o.m7749n();
                    if (!c5331o4.m7907U(strM7643q, c5249b0M7594o.f17940H)) {
                        c5249b0M7594o2 = m7594o();
                        c5249b0M7594o2.m7749n();
                        if (TextUtils.isEmpty(c5249b0M7594o2.f17940H)) {
                            z10 = false;
                        }
                    }
                    this.f17814b0 = Boolean.valueOf(z10);
                }
            }
        }
        return this.f17814b0.booleanValue();
    }

    /* JADX INFO: renamed from: m */
    public final int m7592m() {
        C5184O0 c5184o0 = this.f17829k;
        m7584h(c5184o0);
        c5184o0.mo7517g();
        Boolean boolM7744q = this.f17823g.m7744q("firebase_analytics_collection_deactivated");
        if (boolM7744q != null && boolM7744q.booleanValue()) {
            return 1;
        }
        C5184O0 c5184o1 = this.f17829k;
        m7584h(c5184o1);
        c5184o1.mo7517g();
        if (!this.f17820e0) {
            return 8;
        }
        C5381x0 c5381x0 = this.f17825h;
        m7583g(c5381x0);
        c5381x0.mo7517g();
        Boolean boolValueOf = c5381x0.m7989q().contains("measurement_enabled") ? Boolean.valueOf(c5381x0.m7989q().getBoolean("measurement_enabled", true)) : null;
        if (boolValueOf != null) {
            return boolValueOf.booleanValue() ? 0 : 3;
        }
        Boolean boolM7744q2 = this.f17823g.m7744q("firebase_analytics_collection_enabled");
        if (boolM7744q2 != null) {
            return boolM7744q2.booleanValue() ? 0 : 4;
        }
        return (this.f17818d0 == null || this.f17818d0.booleanValue()) ? 0 : 7;
    }

    /* JADX INFO: renamed from: n */
    public final C5113A m7593n() {
        m7584h(this.f17808X);
        return this.f17808X;
    }

    /* JADX INFO: renamed from: o */
    public final C5249b0 m7594o() {
        m7582e(this.f17809Y);
        return this.f17809Y;
    }

    /* JADX INFO: renamed from: p */
    public final C5267e0 m7595p() {
        m7582e(this.f17806V);
        return this.f17806V;
    }

    /* JADX INFO: renamed from: q */
    public final C5273f0 m7596q() {
        return this.f17832y;
    }

    /* JADX INFO: renamed from: r */
    public final C5393z2 m7597r() {
        m7581d(this.f17810Z);
        return this.f17810Z;
    }

    /* JADX INFO: renamed from: s */
    public final C5166K2 m7598s() {
        m7582e(this.f17807W);
        return this.f17807W;
    }

    /* JADX INFO: renamed from: t */
    public final void m7599t() {
        m7583g(this.f17831x);
    }
}
