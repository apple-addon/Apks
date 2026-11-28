package p377s6;

import Bi.e;
import F9.g;
import Gj.C1149a;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.android.billingclient.api.b;
import com.android.billingclient.api.d;
import com.android.billingclient.api.i;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import com.google.android.gms.internal.play_billing.A2;
import com.google.android.gms.internal.play_billing.AbstractBinderC4756e;
import com.google.android.gms.internal.play_billing.AbstractC4827w;
import com.google.android.gms.internal.play_billing.B2;
import com.google.android.gms.internal.play_billing.C;
import com.google.android.gms.internal.play_billing.C4752d;
import com.google.android.gms.internal.play_billing.C4815t;
import com.google.android.gms.internal.play_billing.C4818t2;
import com.google.android.gms.internal.play_billing.C4822u2;
import com.google.android.gms.internal.play_billing.C4830w2;
import com.google.android.gms.internal.play_billing.C4834x2;
import com.google.android.gms.internal.play_billing.C4838y2;
import com.google.android.gms.internal.play_billing.D2;
import com.google.android.gms.internal.play_billing.InterfaceC4760f;
import com.google.android.gms.internal.play_billing.W2;
import com.google.android.gms.internal.play_billing.X2;
import com.google.android.gms.internal.play_billing.e3;
import com.google.android.gms.internal.play_billing.f3;
import com.google.android.gms.internal.play_billing.i3;
import com.google.android.gms.internal.play_billing.j3;
import com.google.android.gms.internal.play_billing.k3;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC6260d f75235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4815t f75236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C4815t f75237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f75238d;

    public D(b bVar, InterfaceC6260d interfaceC6260d) {
        Objects.requireNonNull(bVar);
        this.f75238d = bVar;
        AbstractC4827w abstractC4827w = bVar.f37632H;
        this.f75236b = new C4815t(abstractC4827w);
        this.f75237c = new C4815t(abstractC4827w);
        this.f75235a = interfaceC6260d;
    }

    public final Long a(boolean z10) {
        try {
            if (z10) {
                synchronized (this.f75238d.f37633a) {
                    try {
                        C4815t c4815t = this.f75236b;
                        if (!c4815t.f54168b) {
                            return null;
                        }
                        long jA = c4815t.f54167a.a();
                        if (!c4815t.f54168b) {
                            throw new IllegalStateException("This stopwatch is already stopped.");
                        }
                        c4815t.f54168b = false;
                        long j10 = (jA - c4815t.f54170d) + c4815t.f54169c;
                        c4815t.f54169c = j10;
                        return Long.valueOf(TimeUnit.MILLISECONDS.convert(j10, TimeUnit.NANOSECONDS));
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            synchronized (this.f75238d.f37633a) {
                try {
                    C4815t c4815t2 = this.f75237c;
                    if (!c4815t2.f54168b) {
                        return null;
                    }
                    long jA2 = c4815t2.f54167a.a();
                    if (!c4815t2.f54168b) {
                        throw new IllegalStateException("This stopwatch is already stopped.");
                    }
                    c4815t2.f54168b = false;
                    long j11 = (jA2 - c4815t2.f54170d) + c4815t2.f54169c;
                    c4815t2.f54169c = j11;
                    return Long.valueOf(TimeUnit.MILLISECONDS.convert(j11, TimeUnit.NANOSECONDS));
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        } catch (Throwable unused) {
            C.h("BillingClient");
            return null;
        }
        C.h("BillingClient");
        return null;
    }

    public final void b(d dVar, A2 a10, String str, boolean z10, int i10) {
        try {
            C4838y2 c4838y2U = B2.u();
            c4838y2U.h(dVar.f37672a);
            String str2 = dVar.f37674c;
            c4838y2U.e();
            B2.w((B2) c4838y2U.f54127b, str2);
            c4838y2U.g(a10);
            c4838y2U.e();
            B2.x((B2) c4838y2U.f54127b, i10);
            if (str != null) {
                c4838y2U.e();
                B2.v((B2) c4838y2U.f54127b, str);
            }
            Long lA = a(z10);
            b bVar = this.f75238d;
            if (!z10) {
                e3 e3VarT = f3.t();
                e3VarT.e();
                f3.u((f3) e3VarT.f54127b, (B2) c4838y2U.b());
                if (lA != null) {
                    long jLongValue = lA.longValue();
                    e3VarT.e();
                    f3.v((f3) e3VarT.f54127b, jLongValue);
                }
                bVar.f37640h.h((f3) e3VarT.b());
                return;
            }
            j3 j3VarT = k3.t();
            j3VarT.g(false);
            j3VarT.h();
            j3VarT.e();
            k3.x((k3) j3VarT.f54127b, i10);
            if (lA != null) {
                long jLongValue2 = lA.longValue();
                j3VarT.e();
                k3.w((k3) j3VarT.f54127b, jLongValue2);
            }
            C4818t2 c4818t2W = C4822u2.w();
            c4818t2W.g(c4838y2U);
            c4818t2W.i(6);
            c4818t2W.h(j3VarT);
            bVar.B((C4822u2) c4818t2W.b());
        } catch (Throwable unused) {
            C.h("BillingClient");
        }
    }

    public final void c(int i10, boolean z10) {
        try {
            Long lA = a(z10);
            b bVar = this.f75238d;
            if (!z10) {
                e3 e3VarT = f3.t();
                C4838y2 c4838y2U = B2.u();
                c4838y2U.h(0);
                c4838y2U.e();
                B2.x((B2) c4838y2U.f54127b, i10);
                e3VarT.e();
                f3.u((f3) e3VarT.f54127b, (B2) c4838y2U.b());
                if (lA != null) {
                    long jLongValue = lA.longValue();
                    e3VarT.e();
                    f3.v((f3) e3VarT.f54127b, jLongValue);
                }
                bVar.f37640h.h((f3) e3VarT.b());
                return;
            }
            C4830w2 c4830w2U = C4834x2.u();
            c4830w2U.e();
            C4834x2.t((C4834x2) c4830w2U.f54127b, 6);
            j3 j3VarT = k3.t();
            j3VarT.g(false);
            j3VarT.h();
            j3VarT.e();
            k3.x((k3) j3VarT.f54127b, i10);
            if (lA != null) {
                long jLongValue2 = lA.longValue();
                j3VarT.e();
                k3.w((k3) j3VarT.f54127b, jLongValue2);
            }
            c4830w2U.e();
            C4834x2.z((C4834x2) c4830w2U.f54127b, (k3) j3VarT.b());
            bVar.C((C4834x2) c4830w2U.b());
        } catch (Throwable unused) {
            C.h("BillingClient");
        }
    }

    public final void d(d dVar) {
        b bVar = this.f75238d;
        synchronized (bVar.f37633a) {
            try {
                if (bVar.f37634b == 3) {
                    return;
                }
                try {
                    this.f75235a.onBillingSetupFinished(dVar);
                } catch (Throwable unused) {
                    C.h("BillingClient");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void e(Exception exc, boolean z10, int i10) {
        A2 a10;
        C.h("BillingClient");
        boolean z11 = exc instanceof DeadObjectException;
        if (z11) {
            a10 = A2.INITIALIZE_DEAD_OBJECT_EXCEPTION;
        } else if (exc instanceof RemoteException) {
            a10 = A2.INITIALIZE_REMOTE_EXCEPTION;
        } else {
            a10 = exc instanceof SecurityException ? A2.INITIALIZE_SECURITY_EXCEPTION : A2.INITIALIZE_SERVICE_CALL_EXCEPTION;
        }
        A2 a11 = a10;
        String strA = O.a(exc);
        this.f75238d.E(0);
        b(z11 ? i.f37737j : i.f37735h, a11, strA, z10, i10);
        d(z11 ? i.f37737j : i.f37735h);
    }

    public final void f(Exception exc, boolean z10) {
        A2 a10;
        C.h("BillingClient");
        boolean z11 = exc instanceof DeadObjectException;
        if (z11) {
            a10 = A2.IS_BILLING_SUPPORTED_DEAD_OBJECT_EXCEPTION;
        } else if (exc instanceof RemoteException) {
            a10 = A2.IS_BILLING_SUPPORTED_REMOTE_EXCEPTION;
        } else {
            a10 = exc instanceof SecurityException ? A2.IS_BILLING_SUPPORTED_SECURITY_EXCEPTION : A2.IS_BILLING_SUPPORTED_SERVICE_CALL_EXCEPTION;
        }
        A2 a11 = a10;
        String strA = a11.equals(A2.IS_BILLING_SUPPORTED_SERVICE_CALL_EXCEPTION) ? O.a(exc) : null;
        this.f75238d.E(0);
        b(z11 ? i.f37737j : i.f37735h, a11, strA, z10, 0);
        d(z11 ? i.f37737j : i.f37735h);
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        boolean z10;
        int i10 = C.f53942a;
        Log.isLoggable("BillingClient", 5);
        try {
            b bVar = this.f75238d;
            synchronized (bVar.f37633a) {
                z10 = true;
                if (bVar.f37634b != 1) {
                    z10 = false;
                }
            }
            if (z10) {
                T t9 = bVar.f37640h;
                C4818t2 c4818t2W = C4822u2.w();
                c4818t2W.i(6);
                C4838y2 c4838y2U = B2.u();
                c4838y2U.g(A2.BINDING_DIED);
                c4818t2W.g(c4838y2U);
                j3 j3VarT = k3.t();
                j3VarT.g(false);
                j3VarT.h();
                c4818t2W.h(j3VarT);
                t9.a((C4822u2) c4818t2W.b());
            } else {
                T t10 = bVar.f37640h;
                D2 d2T = D2.t();
                t10.getClass();
                try {
                    W2 w2V = X2.v();
                    w2V.g(t10.f75264b);
                    w2V.e();
                    X2.y((X2) w2V.f54127b, d2T);
                    t10.f75265c.a((X2) w2V.b());
                } catch (Throwable unused) {
                    C.h("BillingLogger");
                }
            }
        } catch (Throwable unused2) {
            C.h("BillingClient");
        }
        b bVar2 = this.f75238d;
        synchronized (bVar2.f37633a) {
            if (bVar2.f37634b != 3 && bVar2.f37634b != 0) {
                bVar2.E(0);
                bVar2.G();
                try {
                    this.f75235a.onBillingServiceDisconnected();
                } catch (Throwable unused3) {
                    C.h("BillingClient");
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC4760f c4752d;
        C.g("BillingClient", "Billing service connected.");
        b bVar = this.f75238d;
        synchronized (bVar.f37633a) {
            try {
                if (bVar.f37634b == 3) {
                    return;
                }
                int i10 = AbstractBinderC4756e.f54092f;
                if (iBinder == null) {
                    c4752d = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                    c4752d = iInterfaceQueryLocalInterface instanceof InterfaceC4760f ? (InterfaceC4760f) iInterfaceQueryLocalInterface : new C4752d(iBinder, "com.android.vending.billing.IInAppBillingService");
                }
                bVar.f37641i = c4752d;
                if (b.h(new Callable() { // from class: s6.B
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Bundle bundleD;
                        InterfaceC4760f interfaceC4760f;
                        boolean z10 = true;
                        D d10 = this.f75233a;
                        b bVar2 = d10.f75238d;
                        synchronized (bVar2.f37633a) {
                            try {
                                if (bVar2.f37634b == 3) {
                                    return null;
                                }
                                int i11 = 0;
                                boolean z11 = bVar2.f37634b == 1;
                                if (TextUtils.isEmpty(null)) {
                                    bundleD = null;
                                } else {
                                    bundleD = g.d("accountName", null);
                                    C.b(bundleD, bVar2.f37636d, bVar2.f37631G.longValue());
                                }
                                A2 a10 = A2.REASON_UNSPECIFIED;
                                synchronized (bVar2.f37633a) {
                                    interfaceC4760f = bVar2.f37641i;
                                }
                                if (interfaceC4760f == null) {
                                    b bVar3 = d10.f75238d;
                                    bVar3.E(0);
                                    A2 a11 = A2.SERVICE_RESET_TO_NULL;
                                    d dVar = i.f37737j;
                                    bVar3.D(dVar, a11);
                                    d10.d(dVar);
                                    return null;
                                }
                                String packageName = d10.f75238d.f37639g.getPackageName();
                                try {
                                    if (interfaceC4760f.K0(25, packageName, "inapp") != 0) {
                                        int iK0 = 3;
                                        int i12 = 29;
                                        while (true) {
                                            if (i12 < 3) {
                                                i12 = 0;
                                                break;
                                            }
                                            try {
                                                C.g("BillingClient", e.m(i12, "trying subs apiVersion: "));
                                                iK0 = bundleD == null ? interfaceC4760f.K0(i12, packageName, "subs") : interfaceC4760f.k0(i12, bundleD, packageName, "subs");
                                                if (iK0 == 0) {
                                                    C.g("BillingClient", e.m(i12, "highestLevelSupportedForSubs: "));
                                                    break;
                                                }
                                                i12--;
                                            } catch (Exception e10) {
                                                d10.f(e10, z11);
                                            }
                                        }
                                        b bVar4 = d10.f75238d;
                                        bVar4.l = i12 >= 5;
                                        if (i12 < 3) {
                                            z10 = false;
                                        }
                                        bVar4.f37643k = z10;
                                        if (i12 < 3) {
                                            a10 = A2.SUBSCRIPTIONS_NOT_SUPPORTED;
                                            C.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                        }
                                        for (int i13 = 29; i13 >= 3; i13--) {
                                            C.g("BillingClient", e.m(i13, "trying inapp apiVersion: "));
                                            iK0 = bundleD == null ? interfaceC4760f.K0(i13, packageName, "inapp") : interfaceC4760f.k0(i13, bundleD, packageName, "inapp");
                                            if (iK0 == 0) {
                                                bVar4.f37644m = i13;
                                                C.g("BillingClient", "mHighestLevelSupportedForInApp: " + i13);
                                                break;
                                            }
                                        }
                                        b.p(bVar4, bVar4.f37644m);
                                        if (bVar4.f37644m < 3) {
                                            a10 = A2.ONE_TIME_PRODUCT_NOT_SUPPORTED;
                                            int i14 = C.f53942a;
                                            Log.isLoggable("BillingClient", 5);
                                        }
                                        A2 a12 = a10;
                                        b.q(bVar4, iK0);
                                        if (iK0 == 0) {
                                            d10.c(0, z11);
                                            d10.d(i.f37736i);
                                            return null;
                                        }
                                        d dVar2 = i.f37729b;
                                        d10.b(dVar2, a12, null, z11, 0);
                                        d10.d(dVar2);
                                        return null;
                                    }
                                    b bVar5 = d10.f75238d;
                                    Context context = bVar5.f37639g;
                                    synchronized (W.class) {
                                    }
                                    synchronized (W.class) {
                                    }
                                    synchronized (W.class) {
                                    }
                                    synchronized (W.class) {
                                    }
                                    long jMin = 100;
                                    Exception e11 = null;
                                    while (true) {
                                        long j10 = i11;
                                        if (j10 > 3) {
                                            break;
                                        }
                                        try {
                                            Boolean boolValueOf = Boolean.valueOf(z11);
                                            Bundle bundle = new Bundle();
                                            bundle.putString("callingPackage", bVar5.f37639g.getPackageName());
                                            C.b(bundle, bVar5.f37636d, bVar5.f37631G.longValue());
                                            if (bVar5.f37628D != null) {
                                                bundle.putBoolean("enablePendingPurchases", true);
                                            }
                                            interfaceC4760f.G0(bVar5.f37639g.getPackageName(), bundle, new E(bVar5, d10, boolValueOf, i11));
                                        } catch (SecurityException e12) {
                                            d10.e(e12, z11, i11);
                                        } catch (Exception e13) {
                                            e11 = e13;
                                            if (j10 != 3) {
                                                C.h("BillingClient");
                                                try {
                                                    Thread.sleep(jMin);
                                                    jMin = (long) Math.min(jMin * 2.0d, DefaultLoadErrorHandlingPolicy.DEFAULT_TRACK_BLACKLIST_MS);
                                                    i11++;
                                                } catch (InterruptedException e14) {
                                                    Thread.currentThread().interrupt();
                                                    d10.e(e14, z11, i11);
                                                }
                                            } else {
                                                d10.e(e11, z11, i11);
                                            }
                                        }
                                    }
                                    d10.e(e11, z11, i11);
                                } catch (Exception e15) {
                                    d10.f(e15, z11);
                                }
                                return null;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                }, 30000L, new Runnable() { // from class: s6.C
                    @Override // java.lang.Runnable
                    public final void run() {
                        D d10 = this.f75234a;
                        b bVar2 = d10.f75238d;
                        bVar2.E(0);
                        A2 a10 = A2.EXECUTE_ASYNC_TIMEOUT;
                        d dVar = i.f37738k;
                        bVar2.D(dVar, a10);
                        d10.d(dVar);
                    }
                }, bVar.i(), bVar.g()) == null) {
                    d dVarL = bVar.l();
                    bVar.D(dVarL, A2.MISSING_RESULT_FROM_EXECUTE_ASYNC);
                    d(dVarL);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        boolean z10;
        int i10 = C.f53942a;
        Log.isLoggable("BillingClient", 5);
        try {
            b bVar = this.f75238d;
            synchronized (bVar.f37633a) {
                z10 = true;
                if (bVar.f37634b != 1) {
                    z10 = false;
                }
            }
            if (z10) {
                T t9 = bVar.f37640h;
                C4818t2 c4818t2W = C4822u2.w();
                c4818t2W.i(6);
                C4838y2 c4838y2U = B2.u();
                c4838y2U.g(A2.SERVICE_DISCONNECTED);
                c4818t2W.g(c4838y2U);
                j3 j3VarT = k3.t();
                j3VarT.g(false);
                j3VarT.h();
                c4818t2W.h(j3VarT);
                t9.a((C4822u2) c4818t2W.b());
            } else {
                T t10 = bVar.f37640h;
                i3 i3VarT = i3.t();
                t10.getClass();
                if (i3VarT != null) {
                    try {
                        W2 w2V = X2.v();
                        w2V.g(t10.f75264b);
                        w2V.e();
                        X2.u((X2) w2V.f54127b, i3VarT);
                        t10.f75265c.a((X2) w2V.b());
                    } catch (Throwable unused) {
                        C.h("BillingLogger");
                    }
                }
            }
        } catch (Throwable unused2) {
            C.h("BillingClient");
        }
        b bVar2 = this.f75238d;
        synchronized (bVar2.f37633a) {
            try {
                if (C1149a.f5514e) {
                    if (bVar2.f37634b != 3 && bVar2.f37634b != 0) {
                        C4815t c4815t = this.f75237c;
                        c4815t.f54169c = 0L;
                        c4815t.f54168b = false;
                        c4815t.a();
                    }
                    return;
                }
                C4815t c4815t2 = this.f75237c;
                c4815t2.f54169c = 0L;
                c4815t2.f54168b = false;
                c4815t2.a();
                if (bVar2.f37634b == 3) {
                    return;
                }
                bVar2.E(0);
                try {
                    this.f75235a.onBillingServiceDisconnected();
                } catch (Throwable unused3) {
                    C.h("BillingClient");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
