package com.android.billingclient.api;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.util.Log;
import com.android.billingclient.api.C10476d;
import com.android.billingclient.api.C10480h;
import com.android.billingclient.api.C10481i;
import com.google.android.gms.internal.play_billing.AbstractC17443i0;
import com.google.android.gms.internal.play_billing.C17307C;
import com.google.android.gms.internal.play_billing.C17404a1;
import com.google.android.gms.internal.play_billing.C17466m3;
import com.google.android.gms.internal.play_billing.C17468n0;
import com.google.android.gms.internal.play_billing.C17471n3;
import com.google.android.gms.internal.play_billing.C17481p3;
import com.google.android.gms.internal.play_billing.C17486q3;
import com.google.android.gms.internal.play_billing.C17493s0;
import com.google.android.gms.internal.play_billing.C17503u2;
import com.google.android.gms.internal.play_billing.C17515x2;
import com.google.android.gms.internal.play_billing.EnumC17302A2;
import com.google.android.gms.internal.play_billing.EnumC17322F2;
import com.google.android.gms.internal.play_billing.EnumC17448j0;
import com.google.android.gms.internal.play_billing.InterfaceC17467n;
import com.google.android.gms.internal.play_billing.InterfaceFutureC17478p0;
import com.google.android.gms.internal.play_billing.RunnableC17463m0;
import com.google.android.gms.internal.play_billing.RunnableC17483q0;
import ie.RunnableC19159n;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p039Bh.C0404b;
import p868s6.C23040J;
import p868s6.C23042L;
import p868s6.C23045O;
import p868s6.C23049T;
import p868s6.C23058b;
import p868s6.InterfaceC23059c;
import p868s6.InterfaceC23060d;
import p868s6.InterfaceC23066j;
import p868s6.InterfaceC23070n;
import p868s6.ServiceConnectionC23044N;
import p922w2.InterfaceC24286a;

/* JADX INFO: renamed from: com.android.billingclient.api.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10480h extends C10474b {

    /* JADX INFO: renamed from: I */
    public final Context f38308I;

    /* JADX INFO: renamed from: J */
    public volatile int f38309J;

    /* JADX INFO: renamed from: K */
    public volatile InterfaceC17467n f38310K;

    /* JADX INFO: renamed from: L */
    public volatile ServiceConnectionC23044N f38311L;

    /* JADX INFO: renamed from: M */
    public volatile ScheduledExecutorService f38312M;

    public C10480h(C0404b c0404b, Context context, AbstractC10473a.a aVar) {
        super(c0404b, context, aVar);
        this.f38309J = 0;
        this.f38308I = context;
    }

    /* JADX INFO: renamed from: N */
    public final synchronized boolean m15045N() {
        return (this.f38309J != 2 || this.f38310K == null || this.f38311L == null) ? false : true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [s6.J] */
    /* JADX INFO: renamed from: O */
    public final InterfaceFutureC17478p0 m15046O(final int i10) {
        if (!m15045N()) {
            int i11 = C17307C.f55387a;
            Log.isLoggable("BillingClientTesting", 5);
            m15047P(28, C10481i.m15050a(-1, "Billing Override Service connection is disconnected."), EnumC17302A2.BILLING_OVERRIDE_SERVICE_CONNECTION_NOT_READY);
            return new C17468n0(0);
        }
        ?? r10 = new Object() { // from class: s6.J
            /* JADX INFO: renamed from: a */
            public final String m29367a(C17471n3 c17471n3) {
                String str;
                C10480h c10480h = this.f76981a;
                int i12 = i10;
                try {
                    if (c10480h.f38310K == null) {
                        throw null;
                    }
                    InterfaceC17467n interfaceC17467n = c10480h.f38310K;
                    String packageName = c10480h.f38308I.getPackageName();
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
                    interfaceC17467n.mo22088W1(packageName, str, new BinderC23043M(c17471n3));
                    return "billingOverrideService.getBillingOverride";
                } catch (Exception unused) {
                    c10480h.m15047P(28, C10481i.f38318F, EnumC17302A2.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION);
                    C17307C.m21795h("BillingClientTesting");
                    c17471n3.m22122a(0);
                    return "billingOverrideService.getBillingOverride";
                }
            }
        };
        C17471n3 c17471n3 = new C17471n3();
        C17486q3 c17486q3 = new C17486q3(c17471n3);
        c17471n3.f55593b = c17486q3;
        c17471n3.f55592a = C23040J.class;
        try {
            r10.m29367a(c17471n3);
            c17471n3.f55592a = "billingOverrideService.getBillingOverride";
            return c17486q3;
        } catch (Exception e10) {
            C17404a1 c17404a1 = new C17404a1(e10);
            AbstractC17443i0 abstractC17443i0 = C17466m3.f55585f;
            C17481p3 c17481p3 = c17486q3.f55608b;
            if (abstractC17443i0.mo22030d(c17481p3, null, c17404a1)) {
                C17466m3.m22116b(c17481p3);
            }
            return c17486q3;
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m15047P(int i10, C10476d c10476d, EnumC17302A2 enumC17302A2) {
        int i11 = C23045O.f76990a;
        C17503u2 c17503u2M29370b = C23045O.m29370b(enumC17302A2, i10, c10476d, null, EnumC17322F2.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(c17503u2M29370b, "ApiFailure should not be null");
        this.f38229h.m29376a(c17503u2M29370b);
    }

    /* JADX INFO: renamed from: Q */
    public final void m15048Q(int i10) {
        int i11 = C23045O.f76990a;
        C17515x2 c17515x2M29371c = C23045O.m29371c(i10, EnumC17322F2.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(c17515x2M29371c, "ApiSuccess should not be null");
        C23049T c23049t = this.f38229h;
        c23049t.getClass();
        try {
            c23049t.m29385j(c17515x2M29371c, c23049t.f76992b);
        } catch (Throwable unused) {
            C17307C.m21795h("BillingLogger");
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m15049R(int i10, InterfaceC24286a interfaceC24286a, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        InterfaceFutureC17478p0 interfaceFutureC17478p0M15046O = m15046O(i10);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            try {
                if (this.f38312M == null) {
                    this.f38312M = Executors.newSingleThreadScheduledExecutor();
                }
                scheduledExecutorService = this.f38312M;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (!interfaceFutureC17478p0M15046O.isDone()) {
            C17493s0 c17493s0 = new C17493s0();
            c17493s0.f55610h = interfaceFutureC17478p0M15046O;
            RunnableC17483q0 runnableC17483q0 = new RunnableC17483q0();
            runnableC17483q0.f55602a = c17493s0;
            c17493s0.f55611j = scheduledExecutorService.schedule(runnableC17483q0, 28500L, timeUnit);
            interfaceFutureC17478p0M15046O.mo22008p(runnableC17483q0, EnumC17448j0.zza);
            interfaceFutureC17478p0M15046O = c17493s0;
        }
        C23042L c23042l = new C23042L(this, i10, interfaceC24286a, runnable);
        interfaceFutureC17478p0M15046O.mo22008p(new RunnableC17463m0(interfaceFutureC17478p0M15046O, c23042l), m15021g());
    }

    @Override // com.android.billingclient.api.C10474b, com.android.billingclient.api.AbstractC10473a
    /* JADX INFO: renamed from: a */
    public final void mo14997a(C23058b c23058b, final InterfaceC23059c interfaceC23059c) {
        m15049R(3, new InterfaceC24286a() { // from class: s6.K
            @Override // p922w2.InterfaceC24286a
            public final void accept(Object obj) {
                interfaceC23059c.onAcknowledgePurchaseResponse((C10476d) obj);
            }
        }, new RunnableC19159n(this, c23058b, interfaceC23059c, 1));
    }

    @Override // com.android.billingclient.api.C10474b, com.android.billingclient.api.AbstractC10473a
    /* JADX INFO: renamed from: b */
    public final void mo14998b() {
        synchronized (this) {
            m15048Q(27);
            try {
                try {
                    if (this.f38311L != null && this.f38310K != null) {
                        C17307C.m21794g("BillingClientTesting", "Unbinding from Billing Override Service.");
                        this.f38308I.unbindService(this.f38311L);
                        this.f38311L = new ServiceConnectionC23044N(this);
                    }
                    this.f38310K = null;
                    if (this.f38312M != null) {
                        this.f38312M.shutdownNow();
                        this.f38312M = null;
                    }
                } catch (RuntimeException unused) {
                    C17307C.m21795h("BillingClientTesting");
                }
                this.f38309J = 3;
            } catch (Throwable th2) {
                this.f38309J = 3;
                throw th2;
            }
        }
        super.mo14998b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.billingclient.api.C10474b, com.android.billingclient.api.AbstractC10473a
    /* JADX INFO: renamed from: c */
    public final C10476d mo14999c(Activity activity, C10475c c10475c) {
        int iIntValue = 0;
        try {
            iIntValue = ((Integer) m15046O(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException unused) {
            m15047P(28, C10481i.f38318F, EnumC17302A2.BILLING_OVERRIDE_SERVICE_CALL_TIMEOUT);
            C17307C.m21795h("BillingClientTesting");
        } catch (Exception e10) {
            if (e10 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            m15047P(28, C10481i.f38318F, EnumC17302A2.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION);
            C17307C.m21795h("BillingClientTesting");
        }
        if (iIntValue > 0) {
            C10476d c10476dM15050a = C10481i.m15050a(iIntValue, "Billing override value was set by a license tester.");
            m15047P(2, c10476dM15050a, EnumC17302A2.LICENSE_TESTER_BILLING_OVERRIDE);
            m15020K(c10476dM15050a);
            return c10476dM15050a;
        }
        try {
            return super.mo14999c(activity, c10475c);
        } catch (Exception unused2) {
            EnumC17302A2 enumC17302A2 = EnumC17302A2.BILLING_OVERRIDE_SERVICE_FALLBACK_ERROR;
            C10476d c10476d = C10481i.f38326h;
            m15047P(2, c10476d, enumC17302A2);
            C17307C.m21795h("BillingClientTesting");
            return c10476d;
        }
    }

    @Override // com.android.billingclient.api.C10474b, com.android.billingclient.api.AbstractC10473a
    /* JADX INFO: renamed from: d */
    public final void mo15000d(final C10478f c10478f, final InterfaceC23066j interfaceC23066j) {
        m15049R(7, new InterfaceC24286a() { // from class: s6.H
            @Override // p922w2.InterfaceC24286a
            public final void accept(Object obj) {
                C23071o c23071o = new C23071o(new ArrayList(), new ArrayList());
                interfaceC23066j.onProductDetailsResponse((C10476d) obj, c23071o);
            }
        }, new Runnable() { // from class: s6.I
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.b*/.mo15000d(c10478f, interfaceC23066j);
            }
        });
    }

    @Override // com.android.billingclient.api.C10474b, com.android.billingclient.api.AbstractC10473a
    /* JADX INFO: renamed from: f */
    public final void mo15002f(InterfaceC23060d interfaceC23060d) {
        synchronized (this) {
            if (m15045N()) {
                C17307C.m21794g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                m15048Q(26);
            } else if (this.f38309J == 1) {
                int i10 = C17307C.f55387a;
                Log.isLoggable("BillingClientTesting", 5);
            } else if (this.f38309J == 3) {
                int i11 = C17307C.f55387a;
                Log.isLoggable("BillingClientTesting", 5);
                m15047P(26, C10481i.m15050a(-1, "Billing Override Service connection is disconnected."), EnumC17302A2.BILLING_CLIENT_CLOSED);
            } else {
                this.f38309J = 1;
                C17307C.m21794g("BillingClientTesting", "Starting Billing Override Service setup.");
                this.f38311L = new ServiceConnectionC23044N(this);
                Intent intent = new Intent("com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND");
                intent.setPackage("com.google.android.apps.play.billingtestcompanion");
                Context context = this.f38308I;
                List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
                EnumC17302A2 enumC17302A2 = EnumC17302A2.REASON_UNSPECIFIED;
                if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                    enumC17302A2 = EnumC17302A2.INTENT_SERVICE_NOT_FOUND;
                } else {
                    ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                    if (serviceInfo != null) {
                        String str = serviceInfo.packageName;
                        String str2 = serviceInfo.name;
                        if (!Objects.equals(str, "com.google.android.apps.play.billingtestcompanion") || str2 == null) {
                            enumC17302A2 = EnumC17302A2.BILLING_SERVICE_BLOCKED;
                            Log.isLoggable("BillingClientTesting", 5);
                        } else {
                            ComponentName componentName = new ComponentName(str, str2);
                            Intent intent2 = new Intent(intent);
                            intent2.setComponent(componentName);
                            if (context.bindService(intent2, this.f38311L, 1)) {
                                C17307C.m21794g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                            } else {
                                enumC17302A2 = EnumC17302A2.BILLING_SERVICE_BLOCKED;
                                Log.isLoggable("BillingClientTesting", 5);
                            }
                        }
                    }
                }
                this.f38309J = 0;
                C17307C.m21794g("BillingClientTesting", "Billing Override Service unavailable on device.");
                m15047P(26, C10481i.m15050a(2, "Billing Override Service unavailable on device."), enumC17302A2);
            }
        }
        m15015F(interfaceC23060d);
    }

    public C10480h(C0404b c0404b, Context context, InterfaceC23070n interfaceC23070n, AbstractC10473a.a aVar) {
        super(c0404b, context, interfaceC23070n, aVar);
        this.f38309J = 0;
        this.f38308I = context;
    }
}
