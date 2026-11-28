package p868s6;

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
import com.android.billingclient.api.C10474b;
import com.android.billingclient.api.C10476d;
import com.android.billingclient.api.C10481i;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import com.google.android.gms.internal.play_billing.AbstractBinderC17422e;
import com.google.android.gms.internal.play_billing.AbstractC17508w;
import com.google.android.gms.internal.play_billing.C17306B2;
import com.google.android.gms.internal.play_billing.C17307C;
import com.google.android.gms.internal.play_billing.C17314D2;
import com.google.android.gms.internal.play_billing.C17389W2;
import com.google.android.gms.internal.play_billing.C17393X2;
import com.google.android.gms.internal.play_billing.C17417d;
import com.google.android.gms.internal.play_billing.C17426e3;
import com.google.android.gms.internal.play_billing.C17431f3;
import com.google.android.gms.internal.play_billing.C17446i3;
import com.google.android.gms.internal.play_billing.C17451j3;
import com.google.android.gms.internal.play_billing.C17456k3;
import com.google.android.gms.internal.play_billing.C17496t;
import com.google.android.gms.internal.play_billing.C17499t2;
import com.google.android.gms.internal.play_billing.C17503u2;
import com.google.android.gms.internal.play_billing.C17511w2;
import com.google.android.gms.internal.play_billing.C17515x2;
import com.google.android.gms.internal.play_billing.C17519y2;
import com.google.android.gms.internal.play_billing.EnumC17302A2;
import com.google.android.gms.internal.play_billing.InterfaceC17427f;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import p040Bi.C0414e;
import p118F9.C1361g;
import p149Gj.C1710a;

/* JADX INFO: renamed from: s6.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC23034D implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final InterfaceC23060d f76963a;

    /* JADX INFO: renamed from: b */
    public final C17496t f76964b;

    /* JADX INFO: renamed from: c */
    public final C17496t f76965c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C10474b f76966d;

    public ServiceConnectionC23034D(C10474b c10474b, InterfaceC23060d interfaceC23060d) {
        Objects.requireNonNull(c10474b);
        this.f76966d = c10474b;
        AbstractC17508w abstractC17508w = c10474b.f38221H;
        this.f76964b = new C17496t(abstractC17508w);
        this.f76965c = new C17496t(abstractC17508w);
        this.f76963a = interfaceC23060d;
    }

    /* JADX INFO: renamed from: a */
    public final Long m29360a(boolean z10) {
        try {
            if (z10) {
                synchronized (this.f76966d.f38222a) {
                    try {
                        C17496t c17496t = this.f76964b;
                        if (!c17496t.f55613b) {
                            return null;
                        }
                        long jMo22123a = c17496t.f55612a.mo22123a();
                        if (!c17496t.f55613b) {
                            throw new IllegalStateException("This stopwatch is already stopped.");
                        }
                        c17496t.f55613b = false;
                        long j10 = (jMo22123a - c17496t.f55615d) + c17496t.f55614c;
                        c17496t.f55614c = j10;
                        return Long.valueOf(TimeUnit.MILLISECONDS.convert(j10, TimeUnit.NANOSECONDS));
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            synchronized (this.f76966d.f38222a) {
                try {
                    C17496t c17496t2 = this.f76965c;
                    if (!c17496t2.f55613b) {
                        return null;
                    }
                    long jMo22123a2 = c17496t2.f55612a.mo22123a();
                    if (!c17496t2.f55613b) {
                        throw new IllegalStateException("This stopwatch is already stopped.");
                    }
                    c17496t2.f55613b = false;
                    long j11 = (jMo22123a2 - c17496t2.f55615d) + c17496t2.f55614c;
                    c17496t2.f55614c = j11;
                    return Long.valueOf(TimeUnit.MILLISECONDS.convert(j11, TimeUnit.NANOSECONDS));
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        } catch (Throwable unused) {
            C17307C.m21795h("BillingClient");
            return null;
        }
        C17307C.m21795h("BillingClient");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final void m29361b(C10476d c10476d, EnumC17302A2 enumC17302A2, String str, boolean z10, int i10) {
        try {
            C17519y2 c17519y2M21782u = C17306B2.m21782u();
            c17519y2M21782u.m22181h(c10476d.f38263a);
            String str2 = c10476d.f38265c;
            c17519y2M21782u.m22112e();
            C17306B2.m21784w((C17306B2) c17519y2M21782u.f55572b, str2);
            c17519y2M21782u.m22180g(enumC17302A2);
            c17519y2M21782u.m22112e();
            C17306B2.m21785x((C17306B2) c17519y2M21782u.f55572b, i10);
            if (str != null) {
                c17519y2M21782u.m22112e();
                C17306B2.m21783v((C17306B2) c17519y2M21782u.f55572b, str);
            }
            Long lM29360a = m29360a(z10);
            C10474b c10474b = this.f76966d;
            if (!z10) {
                C17426e3 c17426e3M22056t = C17431f3.m22056t();
                c17426e3M22056t.m22112e();
                C17431f3.m22057u((C17431f3) c17426e3M22056t.f55572b, (C17306B2) c17519y2M21782u.m22110b());
                if (lM29360a != null) {
                    long jLongValue = lM29360a.longValue();
                    c17426e3M22056t.m22112e();
                    C17431f3.m22058v((C17431f3) c17426e3M22056t.f55572b, jLongValue);
                }
                c10474b.f38229h.m29383h((C17431f3) c17426e3M22056t.m22110b());
                return;
            }
            C17451j3 c17451j3M22104t = C17456k3.m22104t();
            c17451j3M22104t.m22086g(false);
            c17451j3M22104t.m22087h();
            c17451j3M22104t.m22112e();
            C17456k3.m22108x((C17456k3) c17451j3M22104t.f55572b, i10);
            if (lM29360a != null) {
                long jLongValue2 = lM29360a.longValue();
                c17451j3M22104t.m22112e();
                C17456k3.m22107w((C17456k3) c17451j3M22104t.f55572b, jLongValue2);
            }
            C17499t2 c17499t2M22164w = C17503u2.m22164w();
            c17499t2M22164w.m22154g(c17519y2M21782u);
            c17499t2M22164w.m22156i(6);
            c17499t2M22164w.m22155h(c17451j3M22104t);
            c10474b.m15011B((C17503u2) c17499t2M22164w.m22110b());
        } catch (Throwable unused) {
            C17307C.m21795h("BillingClient");
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m29362c(int i10, boolean z10) {
        try {
            Long lM29360a = m29360a(z10);
            C10474b c10474b = this.f76966d;
            if (!z10) {
                C17426e3 c17426e3M22056t = C17431f3.m22056t();
                C17519y2 c17519y2M21782u = C17306B2.m21782u();
                c17519y2M21782u.m22181h(0);
                c17519y2M21782u.m22112e();
                C17306B2.m21785x((C17306B2) c17519y2M21782u.f55572b, i10);
                c17426e3M22056t.m22112e();
                C17431f3.m22057u((C17431f3) c17426e3M22056t.f55572b, (C17306B2) c17519y2M21782u.m22110b());
                if (lM29360a != null) {
                    long jLongValue = lM29360a.longValue();
                    c17426e3M22056t.m22112e();
                    C17431f3.m22058v((C17431f3) c17426e3M22056t.f55572b, jLongValue);
                }
                c10474b.f38229h.m29383h((C17431f3) c17426e3M22056t.m22110b());
                return;
            }
            C17511w2 c17511w2M22172u = C17515x2.m22172u();
            c17511w2M22172u.m22112e();
            C17515x2.m22171t((C17515x2) c17511w2M22172u.f55572b, 6);
            C17451j3 c17451j3M22104t = C17456k3.m22104t();
            c17451j3M22104t.m22086g(false);
            c17451j3M22104t.m22087h();
            c17451j3M22104t.m22112e();
            C17456k3.m22108x((C17456k3) c17451j3M22104t.f55572b, i10);
            if (lM29360a != null) {
                long jLongValue2 = lM29360a.longValue();
                c17451j3M22104t.m22112e();
                C17456k3.m22107w((C17456k3) c17451j3M22104t.f55572b, jLongValue2);
            }
            c17511w2M22172u.m22112e();
            C17515x2.m22176z((C17515x2) c17511w2M22172u.f55572b, (C17456k3) c17451j3M22104t.m22110b());
            c10474b.m15012C((C17515x2) c17511w2M22172u.m22110b());
        } catch (Throwable unused) {
            C17307C.m21795h("BillingClient");
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m29363d(C10476d c10476d) {
        C10474b c10474b = this.f76966d;
        synchronized (c10474b.f38222a) {
            try {
                if (c10474b.f38223b == 3) {
                    return;
                }
                try {
                    this.f76963a.onBillingSetupFinished(c10476d);
                } catch (Throwable unused) {
                    C17307C.m21795h("BillingClient");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m29364e(Exception exc, boolean z10, int i10) {
        EnumC17302A2 enumC17302A2;
        C17307C.m21795h("BillingClient");
        boolean z11 = exc instanceof DeadObjectException;
        if (z11) {
            enumC17302A2 = EnumC17302A2.INITIALIZE_DEAD_OBJECT_EXCEPTION;
        } else if (exc instanceof RemoteException) {
            enumC17302A2 = EnumC17302A2.INITIALIZE_REMOTE_EXCEPTION;
        } else {
            enumC17302A2 = exc instanceof SecurityException ? EnumC17302A2.INITIALIZE_SECURITY_EXCEPTION : EnumC17302A2.INITIALIZE_SERVICE_CALL_EXCEPTION;
        }
        EnumC17302A2 enumC17302A3 = enumC17302A2;
        String strM29369a = C23045O.m29369a(exc);
        this.f76966d.m15014E(0);
        m29361b(z11 ? C10481i.f38328j : C10481i.f38326h, enumC17302A3, strM29369a, z10, i10);
        m29363d(z11 ? C10481i.f38328j : C10481i.f38326h);
    }

    /* JADX INFO: renamed from: f */
    public final void m29365f(Exception exc, boolean z10) {
        EnumC17302A2 enumC17302A2;
        C17307C.m21795h("BillingClient");
        boolean z11 = exc instanceof DeadObjectException;
        if (z11) {
            enumC17302A2 = EnumC17302A2.IS_BILLING_SUPPORTED_DEAD_OBJECT_EXCEPTION;
        } else if (exc instanceof RemoteException) {
            enumC17302A2 = EnumC17302A2.IS_BILLING_SUPPORTED_REMOTE_EXCEPTION;
        } else {
            enumC17302A2 = exc instanceof SecurityException ? EnumC17302A2.IS_BILLING_SUPPORTED_SECURITY_EXCEPTION : EnumC17302A2.IS_BILLING_SUPPORTED_SERVICE_CALL_EXCEPTION;
        }
        EnumC17302A2 enumC17302A3 = enumC17302A2;
        String strM29369a = enumC17302A3.equals(EnumC17302A2.IS_BILLING_SUPPORTED_SERVICE_CALL_EXCEPTION) ? C23045O.m29369a(exc) : null;
        this.f76966d.m15014E(0);
        m29361b(z11 ? C10481i.f38328j : C10481i.f38326h, enumC17302A3, strM29369a, z10, 0);
        m29363d(z11 ? C10481i.f38328j : C10481i.f38326h);
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        boolean z10;
        int i10 = C17307C.f55387a;
        Log.isLoggable("BillingClient", 5);
        try {
            C10474b c10474b = this.f76966d;
            synchronized (c10474b.f38222a) {
                z10 = true;
                if (c10474b.f38223b != 1) {
                    z10 = false;
                }
            }
            if (z10) {
                C23049T c23049t = c10474b.f38229h;
                C17499t2 c17499t2M22164w = C17503u2.m22164w();
                c17499t2M22164w.m22156i(6);
                C17519y2 c17519y2M21782u = C17306B2.m21782u();
                c17519y2M21782u.m22180g(EnumC17302A2.BINDING_DIED);
                c17499t2M22164w.m22154g(c17519y2M21782u);
                C17451j3 c17451j3M22104t = C17456k3.m22104t();
                c17451j3M22104t.m22086g(false);
                c17451j3M22104t.m22087h();
                c17499t2M22164w.m22155h(c17451j3M22104t);
                c23049t.m29376a((C17503u2) c17499t2M22164w.m22110b());
            } else {
                C23049T c23049t2 = c10474b.f38229h;
                C17314D2 c17314d2M21807t = C17314D2.m21807t();
                c23049t2.getClass();
                try {
                    C17389W2 c17389w2M21993v = C17393X2.m21993v();
                    c17389w2M21993v.m21988g(c23049t2.f76992b);
                    c17389w2M21993v.m22112e();
                    C17393X2.m21996y((C17393X2) c17389w2M21993v.f55572b, c17314d2M21807t);
                    c23049t2.f76993c.m29386a((C17393X2) c17389w2M21993v.m22110b());
                } catch (Throwable unused) {
                    C17307C.m21795h("BillingLogger");
                }
            }
        } catch (Throwable unused2) {
            C17307C.m21795h("BillingClient");
        }
        C10474b c10474b2 = this.f76966d;
        synchronized (c10474b2.f38222a) {
            if (c10474b2.f38223b != 3 && c10474b2.f38223b != 0) {
                c10474b2.m15014E(0);
                c10474b2.m15016G();
                try {
                    this.f76963a.onBillingServiceDisconnected();
                } catch (Throwable unused3) {
                    C17307C.m21795h("BillingClient");
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC17427f c17417d;
        C17307C.m21794g("BillingClient", "Billing service connected.");
        C10474b c10474b = this.f76966d;
        synchronized (c10474b.f38222a) {
            try {
                if (c10474b.f38223b == 3) {
                    return;
                }
                int i10 = AbstractBinderC17422e.f55537f;
                if (iBinder == null) {
                    c17417d = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                    c17417d = iInterfaceQueryLocalInterface instanceof InterfaceC17427f ? (InterfaceC17427f) iInterfaceQueryLocalInterface : new C17417d(iBinder, "com.android.vending.billing.IInAppBillingService");
                }
                c10474b.f38230i = c17417d;
                if (C10474b.m15005h(new Callable() { // from class: s6.B
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Bundle bundleM2291d;
                        InterfaceC17427f interfaceC17427f;
                        boolean z10 = true;
                        ServiceConnectionC23034D serviceConnectionC23034D = this.f76961a;
                        C10474b c10474b2 = serviceConnectionC23034D.f76966d;
                        synchronized (c10474b2.f38222a) {
                            try {
                                if (c10474b2.f38223b == 3) {
                                    return null;
                                }
                                int i11 = 0;
                                boolean z11 = c10474b2.f38223b == 1;
                                if (TextUtils.isEmpty(null)) {
                                    bundleM2291d = null;
                                } else {
                                    bundleM2291d = C1361g.m2291d("accountName", null);
                                    C17307C.m21789b(bundleM2291d, c10474b2.f38225d, c10474b2.f38220G.longValue());
                                }
                                EnumC17302A2 enumC17302A2 = EnumC17302A2.REASON_UNSPECIFIED;
                                synchronized (c10474b2.f38222a) {
                                    interfaceC17427f = c10474b2.f38230i;
                                }
                                if (interfaceC17427f == null) {
                                    C10474b c10474b3 = serviceConnectionC23034D.f76966d;
                                    c10474b3.m15014E(0);
                                    EnumC17302A2 enumC17302A3 = EnumC17302A2.SERVICE_RESET_TO_NULL;
                                    C10476d c10476d = C10481i.f38328j;
                                    c10474b3.m15013D(c10476d, enumC17302A3);
                                    serviceConnectionC23034D.m29363d(c10476d);
                                    return null;
                                }
                                String packageName = serviceConnectionC23034D.f76966d.f38228g.getPackageName();
                                try {
                                    if (interfaceC17427f.mo22037K0(25, packageName, "inapp") != 0) {
                                        int iMo22037K0 = 3;
                                        int i12 = 29;
                                        while (true) {
                                            if (i12 < 3) {
                                                i12 = 0;
                                                break;
                                            }
                                            try {
                                                C17307C.m21794g("BillingClient", C0414e.m744m(i12, "trying subs apiVersion: "));
                                                iMo22037K0 = bundleM2291d == null ? interfaceC17427f.mo22037K0(i12, packageName, "subs") : interfaceC17427f.mo22043k0(i12, bundleM2291d, packageName, "subs");
                                                if (iMo22037K0 == 0) {
                                                    C17307C.m21794g("BillingClient", C0414e.m744m(i12, "highestLevelSupportedForSubs: "));
                                                    break;
                                                }
                                                i12--;
                                            } catch (Exception e10) {
                                                serviceConnectionC23034D.m29365f(e10, z11);
                                            }
                                        }
                                        C10474b c10474b4 = serviceConnectionC23034D.f76966d;
                                        c10474b4.f38233l = i12 >= 5;
                                        if (i12 < 3) {
                                            z10 = false;
                                        }
                                        c10474b4.f38232k = z10;
                                        if (i12 < 3) {
                                            enumC17302A2 = EnumC17302A2.SUBSCRIPTIONS_NOT_SUPPORTED;
                                            C17307C.m21794g("BillingClient", "In-app billing API does not support subscription on this device.");
                                        }
                                        for (int i13 = 29; i13 >= 3; i13--) {
                                            C17307C.m21794g("BillingClient", C0414e.m744m(i13, "trying inapp apiVersion: "));
                                            iMo22037K0 = bundleM2291d == null ? interfaceC17427f.mo22037K0(i13, packageName, "inapp") : interfaceC17427f.mo22043k0(i13, bundleM2291d, packageName, "inapp");
                                            if (iMo22037K0 == 0) {
                                                c10474b4.f38234m = i13;
                                                C17307C.m21794g("BillingClient", "mHighestLevelSupportedForInApp: " + i13);
                                                break;
                                            }
                                        }
                                        C10474b.m15007p(c10474b4, c10474b4.f38234m);
                                        if (c10474b4.f38234m < 3) {
                                            enumC17302A2 = EnumC17302A2.ONE_TIME_PRODUCT_NOT_SUPPORTED;
                                            int i14 = C17307C.f55387a;
                                            Log.isLoggable("BillingClient", 5);
                                        }
                                        EnumC17302A2 enumC17302A4 = enumC17302A2;
                                        C10474b.m15008q(c10474b4, iMo22037K0);
                                        if (iMo22037K0 == 0) {
                                            serviceConnectionC23034D.m29362c(0, z11);
                                            serviceConnectionC23034D.m29363d(C10481i.f38327i);
                                            return null;
                                        }
                                        C10476d c10476d2 = C10481i.f38320b;
                                        serviceConnectionC23034D.m29361b(c10476d2, enumC17302A4, null, z11, 0);
                                        serviceConnectionC23034D.m29363d(c10476d2);
                                        return null;
                                    }
                                    C10474b c10474b5 = serviceConnectionC23034D.f76966d;
                                    Context context = c10474b5.f38228g;
                                    synchronized (C23052W.class) {
                                    }
                                    synchronized (C23052W.class) {
                                    }
                                    synchronized (C23052W.class) {
                                    }
                                    synchronized (C23052W.class) {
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
                                            bundle.putString("callingPackage", c10474b5.f38228g.getPackageName());
                                            C17307C.m21789b(bundle, c10474b5.f38225d, c10474b5.f38220G.longValue());
                                            if (c10474b5.f38217D != null) {
                                                bundle.putBoolean("enablePendingPurchases", true);
                                            }
                                            interfaceC17427f.mo22036G0(c10474b5.f38228g.getPackageName(), bundle, new BinderC23035E(c10474b5, serviceConnectionC23034D, boolValueOf, i11));
                                        } catch (SecurityException e12) {
                                            serviceConnectionC23034D.m29364e(e12, z11, i11);
                                        } catch (Exception e13) {
                                            e11 = e13;
                                            if (j10 != 3) {
                                                C17307C.m21795h("BillingClient");
                                                try {
                                                    Thread.sleep(jMin);
                                                    jMin = (long) Math.min(jMin * 2.0d, DefaultLoadErrorHandlingPolicy.DEFAULT_TRACK_BLACKLIST_MS);
                                                    i11++;
                                                } catch (InterruptedException e14) {
                                                    Thread.currentThread().interrupt();
                                                    serviceConnectionC23034D.m29364e(e14, z11, i11);
                                                }
                                            } else {
                                                serviceConnectionC23034D.m29364e(e11, z11, i11);
                                            }
                                        }
                                    }
                                    serviceConnectionC23034D.m29364e(e11, z11, i11);
                                } catch (Exception e15) {
                                    serviceConnectionC23034D.m29365f(e15, z11);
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
                        ServiceConnectionC23034D serviceConnectionC23034D = this.f76962a;
                        C10474b c10474b2 = serviceConnectionC23034D.f76966d;
                        c10474b2.m15014E(0);
                        EnumC17302A2 enumC17302A2 = EnumC17302A2.EXECUTE_ASYNC_TIMEOUT;
                        C10476d c10476d = C10481i.f38329k;
                        c10474b2.m15013D(c10476d, enumC17302A2);
                        serviceConnectionC23034D.m29363d(c10476d);
                    }
                }, c10474b.m15022i(), c10474b.m15021g()) == null) {
                    C10476d c10476dM15025l = c10474b.m15025l();
                    c10474b.m15013D(c10476dM15025l, EnumC17302A2.MISSING_RESULT_FROM_EXECUTE_ASYNC);
                    m29363d(c10476dM15025l);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        boolean z10;
        int i10 = C17307C.f55387a;
        Log.isLoggable("BillingClient", 5);
        try {
            C10474b c10474b = this.f76966d;
            synchronized (c10474b.f38222a) {
                z10 = true;
                if (c10474b.f38223b != 1) {
                    z10 = false;
                }
            }
            if (z10) {
                C23049T c23049t = c10474b.f38229h;
                C17499t2 c17499t2M22164w = C17503u2.m22164w();
                c17499t2M22164w.m22156i(6);
                C17519y2 c17519y2M21782u = C17306B2.m21782u();
                c17519y2M21782u.m22180g(EnumC17302A2.SERVICE_DISCONNECTED);
                c17499t2M22164w.m22154g(c17519y2M21782u);
                C17451j3 c17451j3M22104t = C17456k3.m22104t();
                c17451j3M22104t.m22086g(false);
                c17451j3M22104t.m22087h();
                c17499t2M22164w.m22155h(c17451j3M22104t);
                c23049t.m29376a((C17503u2) c17499t2M22164w.m22110b());
            } else {
                C23049T c23049t2 = c10474b.f38229h;
                C17446i3 c17446i3M22082t = C17446i3.m22082t();
                c23049t2.getClass();
                if (c17446i3M22082t != null) {
                    try {
                        C17389W2 c17389w2M21993v = C17393X2.m21993v();
                        c17389w2M21993v.m21988g(c23049t2.f76992b);
                        c17389w2M21993v.m22112e();
                        C17393X2.m21992u((C17393X2) c17389w2M21993v.f55572b, c17446i3M22082t);
                        c23049t2.f76993c.m29386a((C17393X2) c17389w2M21993v.m22110b());
                    } catch (Throwable unused) {
                        C17307C.m21795h("BillingLogger");
                    }
                }
            }
        } catch (Throwable unused2) {
            C17307C.m21795h("BillingClient");
        }
        C10474b c10474b2 = this.f76966d;
        synchronized (c10474b2.f38222a) {
            try {
                if (C1710a.f5560e) {
                    if (c10474b2.f38223b != 3 && c10474b2.f38223b != 0) {
                        C17496t c17496t = this.f76965c;
                        c17496t.f55614c = 0L;
                        c17496t.f55613b = false;
                        c17496t.m22153a();
                    }
                    return;
                }
                C17496t c17496t2 = this.f76965c;
                c17496t2.f55614c = 0L;
                c17496t2.f55613b = false;
                c17496t2.m22153a();
                if (c10474b2.f38223b == 3) {
                    return;
                }
                c10474b2.m15014E(0);
                try {
                    this.f76963a.onBillingServiceDisconnected();
                } catch (Throwable unused3) {
                    C17307C.m21795h("BillingClient");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
