package com.android.billingclient.api;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.util.Log;
import com.android.billingclient.api.d;
import com.android.billingclient.api.h;
import com.android.billingclient.api.i;
import com.google.android.gms.internal.play_billing.A2;
import com.google.android.gms.internal.play_billing.AbstractC4773i0;
import com.google.android.gms.internal.play_billing.C;
import com.google.android.gms.internal.play_billing.C4742a1;
import com.google.android.gms.internal.play_billing.C4793n0;
import com.google.android.gms.internal.play_billing.C4812s0;
import com.google.android.gms.internal.play_billing.C4822u2;
import com.google.android.gms.internal.play_billing.C4834x2;
import com.google.android.gms.internal.play_billing.EnumC4777j0;
import com.google.android.gms.internal.play_billing.F2;
import com.google.android.gms.internal.play_billing.InterfaceC4792n;
import com.google.android.gms.internal.play_billing.InterfaceFutureC4801p0;
import com.google.android.gms.internal.play_billing.RunnableC4789m0;
import com.google.android.gms.internal.play_billing.RunnableC4805q0;
import com.google.android.gms.internal.play_billing.m3;
import com.google.android.gms.internal.play_billing.n3;
import com.google.android.gms.internal.play_billing.p3;
import com.google.android.gms.internal.play_billing.q3;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p186ie.n;
import p377s6.C6258b;
import p377s6.InterfaceC6259c;
import p377s6.InterfaceC6260d;
import p377s6.InterfaceC6266j;
import p377s6.InterfaceC6270n;
import p377s6.J;
import p377s6.L;
import p377s6.N;
import p377s6.O;
import p377s6.T;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends b {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final Context f37717I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public volatile int f37718J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public volatile InterfaceC4792n f37719K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public volatile N f37720L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public volatile ScheduledExecutorService f37721M;

    public h(Bh.b bVar, Context context, a.C0456a c0456a) {
        super(bVar, context, c0456a);
        this.f37718J = 0;
        this.f37717I = context;
    }

    public final synchronized boolean N() {
        return (this.f37718J != 2 || this.f37719K == null || this.f37720L == null) ? false : true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [s6.J] */
    public final InterfaceFutureC4801p0 O(final int i10) {
        if (!N()) {
            int i11 = C.f53942a;
            Log.isLoggable("BillingClientTesting", 5);
            P(28, i.a(-1, "Billing Override Service connection is disconnected."), A2.BILLING_OVERRIDE_SERVICE_CONNECTION_NOT_READY);
            return new C4793n0(0);
        }
        ?? r10 = new Object() { // from class: s6.J
            public final String a(n3 n3Var) {
                String str;
                h hVar = this.f75253a;
                int i12 = i10;
                try {
                    if (hVar.f37719K == null) {
                        throw null;
                    }
                    InterfaceC4792n interfaceC4792n = hVar.f37719K;
                    String packageName = hVar.f37717I.getPackageName();
                    if (i12 == 2) {
                        str = "LAUNCH_BILLING_FLOW";
                    } else if (i12 == 3) {
                        str = "ACKNOWLEDGE_PURCHASE";
                    } else if (i12 == 4) {
                        str = "CONSUME_ASYNC";
                    } else if (i12 != 5) {
                        str = i12 != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION";
                    } else {
                        str = "IS_FEATURE_SUPPORTED";
                    }
                    interfaceC4792n.W1(packageName, str, new M(n3Var));
                    return "billingOverrideService.getBillingOverride";
                } catch (Exception unused) {
                    hVar.P(28, i.f37727F, A2.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION);
                    C.h("BillingClientTesting");
                    n3Var.a(0);
                    return "billingOverrideService.getBillingOverride";
                }
            }
        };
        n3 n3Var = new n3();
        q3 q3Var = new q3(n3Var);
        n3Var.f54148b = q3Var;
        n3Var.f54147a = J.class;
        try {
            r10.a(n3Var);
            n3Var.f54147a = "billingOverrideService.getBillingOverride";
            return q3Var;
        } catch (Exception e10) {
            C4742a1 c4742a1 = new C4742a1(e10);
            AbstractC4773i0 abstractC4773i0 = m3.f54140f;
            p3 p3Var = q3Var.f54163b;
            if (abstractC4773i0.d(p3Var, null, c4742a1)) {
                m3.b(p3Var);
            }
            return q3Var;
        }
    }

    public final void P(int i10, d dVar, A2 a10) {
        int i11 = O.f75262a;
        C4822u2 c4822u2B = O.b(a10, i10, dVar, null, F2.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(c4822u2B, "ApiFailure should not be null");
        this.f37640h.a(c4822u2B);
    }

    public final void Q(int i10) {
        int i11 = O.f75262a;
        C4834x2 c4834x2C = O.c(i10, F2.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(c4834x2C, "ApiSuccess should not be null");
        T t9 = this.f37640h;
        t9.getClass();
        try {
            t9.j(c4834x2C, t9.f75264b);
        } catch (Throwable unused) {
            C.h("BillingLogger");
        }
    }

    public final void R(int i10, p448w2.a aVar, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        InterfaceFutureC4801p0 interfaceFutureC4801p0O = O(i10);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            try {
                if (this.f37721M == null) {
                    this.f37721M = Executors.newSingleThreadScheduledExecutor();
                }
                scheduledExecutorService = this.f37721M;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (!interfaceFutureC4801p0O.isDone()) {
            C4812s0 c4812s0 = new C4812s0();
            c4812s0.f54165h = interfaceFutureC4801p0O;
            RunnableC4805q0 runnableC4805q0 = new RunnableC4805q0();
            runnableC4805q0.f54157a = c4812s0;
            c4812s0.f54166j = scheduledExecutorService.schedule(runnableC4805q0, 28500L, timeUnit);
            interfaceFutureC4801p0O.p(runnableC4805q0, EnumC4777j0.zza);
            interfaceFutureC4801p0O = c4812s0;
        }
        L l = new L(this, i10, aVar, runnable);
        interfaceFutureC4801p0O.p(new RunnableC4789m0(interfaceFutureC4801p0O, l), g());
    }

    @Override // com.android.billingclient.api.b, com.android.billingclient.api.a
    public final void a(C6258b c6258b, final InterfaceC6259c interfaceC6259c) {
        R(3, new p448w2.a() { // from class: s6.K
            @Override // p448w2.a
            public final void accept(Object obj) {
                interfaceC6259c.onAcknowledgePurchaseResponse((d) obj);
            }
        }, new n(this, c6258b, interfaceC6259c, 1));
    }

    @Override // com.android.billingclient.api.b, com.android.billingclient.api.a
    public final void b() {
        synchronized (this) {
            Q(27);
            try {
                try {
                    if (this.f37720L != null && this.f37719K != null) {
                        C.g("BillingClientTesting", "Unbinding from Billing Override Service.");
                        this.f37717I.unbindService(this.f37720L);
                        this.f37720L = new N(this);
                    }
                    this.f37719K = null;
                    if (this.f37721M != null) {
                        this.f37721M.shutdownNow();
                        this.f37721M = null;
                    }
                } catch (RuntimeException unused) {
                    C.h("BillingClientTesting");
                }
                this.f37718J = 3;
            } catch (Throwable th2) {
                this.f37718J = 3;
                throw th2;
            }
        }
        super.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.billingclient.api.b, com.android.billingclient.api.a
    public final d c(Activity activity, c cVar) {
        int iIntValue = 0;
        try {
            iIntValue = ((Integer) O(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException unused) {
            P(28, i.f37727F, A2.BILLING_OVERRIDE_SERVICE_CALL_TIMEOUT);
            C.h("BillingClientTesting");
        } catch (Exception e10) {
            if (e10 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            P(28, i.f37727F, A2.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION);
            C.h("BillingClientTesting");
        }
        if (iIntValue > 0) {
            d dVarA = i.a(iIntValue, "Billing override value was set by a license tester.");
            P(2, dVarA, A2.LICENSE_TESTER_BILLING_OVERRIDE);
            K(dVarA);
            return dVarA;
        }
        try {
            return super.c(activity, cVar);
        } catch (Exception unused2) {
            A2 a10 = A2.BILLING_OVERRIDE_SERVICE_FALLBACK_ERROR;
            d dVar = i.f37735h;
            P(2, dVar, a10);
            C.h("BillingClientTesting");
            return dVar;
        }
    }

    @Override // com.android.billingclient.api.b, com.android.billingclient.api.a
    public final void d(final f fVar, final InterfaceC6266j interfaceC6266j) {
        R(7, new p448w2.a() { // from class: s6.H
            @Override // p448w2.a
            public final void accept(Object obj) {
                C6271o c6271o = new C6271o(new ArrayList(), new ArrayList());
                interfaceC6266j.onProductDetailsResponse((d) obj, c6271o);
            }
        }, new Runnable() { // from class: s6.I
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.b*/.d(fVar, interfaceC6266j);
            }
        });
    }

    @Override // com.android.billingclient.api.b, com.android.billingclient.api.a
    public final void f(InterfaceC6260d interfaceC6260d) {
        synchronized (this) {
            if (N()) {
                C.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                Q(26);
            } else if (this.f37718J == 1) {
                int i10 = C.f53942a;
                Log.isLoggable("BillingClientTesting", 5);
            } else if (this.f37718J == 3) {
                int i11 = C.f53942a;
                Log.isLoggable("BillingClientTesting", 5);
                P(26, i.a(-1, "Billing Override Service connection is disconnected."), A2.BILLING_CLIENT_CLOSED);
            } else {
                this.f37718J = 1;
                C.g("BillingClientTesting", "Starting Billing Override Service setup.");
                this.f37720L = new N(this);
                Intent intent = new Intent("com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND");
                intent.setPackage("com.google.android.apps.play.billingtestcompanion");
                Context context = this.f37717I;
                List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
                A2 a10 = A2.REASON_UNSPECIFIED;
                if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                    a10 = A2.INTENT_SERVICE_NOT_FOUND;
                } else {
                    ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                    if (serviceInfo != null) {
                        String str = serviceInfo.packageName;
                        String str2 = serviceInfo.name;
                        if (!Objects.equals(str, "com.google.android.apps.play.billingtestcompanion") || str2 == null) {
                            a10 = A2.BILLING_SERVICE_BLOCKED;
                            Log.isLoggable("BillingClientTesting", 5);
                        } else {
                            ComponentName componentName = new ComponentName(str, str2);
                            Intent intent2 = new Intent(intent);
                            intent2.setComponent(componentName);
                            if (context.bindService(intent2, this.f37720L, 1)) {
                                C.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                            } else {
                                a10 = A2.BILLING_SERVICE_BLOCKED;
                                Log.isLoggable("BillingClientTesting", 5);
                            }
                        }
                    }
                }
                this.f37718J = 0;
                C.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                P(26, i.a(2, "Billing Override Service unavailable on device."), a10);
            }
        }
        F(interfaceC6260d);
    }

    public h(Bh.b bVar, Context context, InterfaceC6270n interfaceC6270n, a.C0456a c0456a) {
        super(bVar, context, interfaceC6270n, c0456a);
        this.f37718J = 0;
        this.f37717I = context;
    }
}
