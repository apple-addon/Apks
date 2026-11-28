package com.android.billingclient.api;

import Gj.C1149a;
import N5.C1671w;
import N5.b0;
import Re.N1;
import Re.RunnableC1950m3;
import Re.RunnableC1965p3;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.android.billingclient.api.b;
import com.android.billingclient.api.d;
import com.android.billingclient.api.e;
import com.android.billingclient.api.f;
import com.android.billingclient.api.i;
import com.apple.mediaservices.amskit.AMSException;
import com.google.android.gms.internal.play_billing.A;
import com.google.android.gms.internal.play_billing.A0;
import com.google.android.gms.internal.play_billing.A2;
import com.google.android.gms.internal.play_billing.AbstractC4827w;
import com.google.android.gms.internal.play_billing.B2;
import com.google.android.gms.internal.play_billing.C;
import com.google.android.gms.internal.play_billing.C4804q;
import com.google.android.gms.internal.play_billing.C4815t;
import com.google.android.gms.internal.play_billing.C4818t2;
import com.google.android.gms.internal.play_billing.C4822u2;
import com.google.android.gms.internal.play_billing.C4830w2;
import com.google.android.gms.internal.play_billing.C4834x2;
import com.google.android.gms.internal.play_billing.C4838y2;
import com.google.android.gms.internal.play_billing.C4840z0;
import com.google.android.gms.internal.play_billing.F2;
import com.google.android.gms.internal.play_billing.H;
import com.google.android.gms.internal.play_billing.InterfaceC4760f;
import com.google.android.gms.internal.play_billing.J;
import com.google.android.gms.internal.play_billing.K2;
import com.google.android.gms.internal.play_billing.L2;
import com.google.android.gms.internal.play_billing.O2;
import com.google.android.gms.internal.play_billing.P;
import com.google.android.gms.internal.play_billing.Q2;
import com.google.android.gms.internal.play_billing.j3;
import com.google.android.gms.internal.play_billing.k3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;
import p146ge.G;
import p377s6.C6258b;
import p377s6.C6271o;
import p377s6.C6272p;
import p377s6.CallableC6281z;
import p377s6.D;
import p377s6.InterfaceC6259c;
import p377s6.InterfaceC6260d;
import p377s6.InterfaceC6262f;
import p377s6.InterfaceC6266j;
import p377s6.InterfaceC6269m;
import p377s6.InterfaceC6270n;
import p377s6.O;
import p377s6.T;
import p377s6.ThreadFactoryC6280y;
import p377s6.X;
import p377s6.Z;
import p377s6.a0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class b extends a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f37625A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f37626B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f37627C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final Bh.b f37628D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public H f37629E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public ExecutorService f37630F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final Long f37631G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final AbstractC4827w f37632H;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f37636d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile a0 f37638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f37639g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final T f37640h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile InterfaceC4760f f37641i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile D f37642j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f37643k;
    public boolean l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f37645n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f37646o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f37647p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f37648q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f37649r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f37650s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f37651t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f37652u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f37653v;
    public boolean w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f37654x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f37655y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f37656z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f37633a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile int f37634b = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f37637e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f37644m = 0;

    public b(Bh.b bVar, Context context, InterfaceC6270n interfaceC6270n, a.C0456a c0456a) {
        int i10 = H.f53957c;
        this.f37629E = P.f54002k;
        long jNextLong = new Random().nextLong();
        this.f37631G = Long.valueOf(jNextLong);
        this.f37632H = C4804q.f54156a;
        this.f37635c = "9.1.0";
        String strN = n();
        this.f37636d = strN;
        this.f37639g = context.getApplicationContext();
        K2 k2D = L2.D();
        k2D.n();
        if (strN != null) {
            k2D.e();
            L2.C((L2) k2D.f54127b, strN);
        }
        k2D.l(this.f37639g.getPackageName());
        k2D.e();
        L2.H((L2) k2D.f54127b, jNextLong);
        c0456a.getClass();
        k2D.e();
        L2.A((L2) k2D.f54127b);
        k2D.g(Build.VERSION.SDK_INT);
        k2D.j();
        r(k2D, context);
        try {
            k2D.h(this.f37639g.getPackageManager().getPackageInfo(this.f37639g.getPackageName(), 0).versionCode);
        } catch (Throwable unused) {
            C.h("BillingClient");
        }
        this.f37640h = new T(this.f37639g, (L2) k2D.b());
        if (interfaceC6270n == null) {
            int i11 = C.f53942a;
            Log.isLoggable("BillingClient", 5);
        }
        this.f37638f = new a0(this.f37639g, interfaceC6270n, this.f37640h);
        this.f37628D = bVar;
        this.f37639g.getPackageName();
    }

    public static Future h(Callable callable, long j10, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future futureSubmit = executorService.submit(callable);
            handler.postDelayed(new RunnableC1965p3(futureSubmit, runnable), (long) (j10 * 0.95d));
            return futureSubmit;
        } catch (Exception unused) {
            C.h("BillingClient");
            return null;
        }
    }

    @SuppressLint({"PrivateApi"})
    public static String n() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ void p(b bVar, int i10) {
        bVar.f37644m = i10;
        bVar.f37627C = i10 >= 28;
        bVar.f37626B = i10 >= 26;
        bVar.f37625A = i10 >= 24;
        bVar.f37656z = i10 >= 23;
        bVar.f37655y = i10 >= 21;
        bVar.f37654x = i10 >= 20;
        bVar.w = i10 >= 19;
        bVar.f37653v = i10 >= 18;
        bVar.f37652u = i10 >= 17;
        bVar.f37651t = i10 >= 16;
        bVar.f37650s = i10 >= 15;
        bVar.f37649r = i10 >= 14;
        bVar.f37648q = i10 >= 12;
        bVar.f37647p = i10 >= 9;
        bVar.f37646o = i10 >= 8;
        bVar.f37645n = i10 >= 6;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void q(b bVar, int i10) {
        if (i10 != 0) {
            bVar.E(0);
            return;
        }
        synchronized (bVar.f37633a) {
            try {
                if (bVar.f37634b == 3) {
                    return;
                }
                bVar.E(2);
                a0 a0Var = bVar.f37638f != null ? bVar.f37638f : null;
                if (a0Var != null) {
                    boolean z10 = bVar.f37655y;
                    IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                    IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                    intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                    a0Var.f75281f = z10;
                    Z z11 = a0Var.f75280e;
                    Context context = a0Var.f75276a;
                    z11.a(context, intentFilter2);
                    if (!a0Var.f75281f) {
                        a0Var.f75279d.a(context, intentFilter);
                        return;
                    }
                    Z z12 = a0Var.f75279d;
                    synchronized (z12) {
                        try {
                            if (z12.f75271a) {
                                return;
                            }
                            if (Build.VERSION.SDK_INT >= 33) {
                                context.registerReceiver(z12, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != z12.f75272b ? 4 : 2);
                            } else {
                                context.registerReceiver(z12, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                            }
                            z12.f75271a = true;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public static final void r(K2 k10, Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                int i10 = (int) (memoryInfo.totalMem / 1048576);
                k10.e();
                L2.z((L2) k10.f54127b, i10);
                String str = Build.BRAND;
                k10.e();
                L2.v((L2) k10.f54127b);
                String str2 = Build.MODEL;
                k10.e();
                L2.y((L2) k10.f54127b);
                String str3 = Build.MANUFACTURER;
                k10.e();
                L2.x((L2) k10.f54127b);
                String str4 = Build.FINGERPRINT;
                k10.e();
                L2.w((L2) k10.f54127b);
            }
        } catch (RuntimeException unused) {
            C.h("BillingClient");
        }
    }

    public final void A(int i10, A2 a10, Exception exc) {
        C4822u2 c4822u2;
        C.h("BillingClient");
        T t9 = this.f37640h;
        String strA = O.a(exc);
        try {
            C4838y2 c4838y2U = B2.u();
            c4838y2U.h(i10);
            if (a10 != null) {
                c4838y2U.g(a10);
            }
            if (strA != null) {
                c4838y2U.e();
                B2.v((B2) c4838y2U.f54127b, strA);
            }
            C4818t2 c4818t2W = C4822u2.w();
            c4818t2W.g(c4838y2U);
            c4818t2W.i(30);
            c4822u2 = (C4822u2) c4818t2W.b();
        } catch (Throwable unused) {
            C.h("BillingLogger");
            c4822u2 = null;
        }
        t9.a(c4822u2);
    }

    public final void B(C4822u2 c4822u2) {
        try {
            this.f37640h.b(c4822u2, this.f37644m);
        } catch (Throwable unused) {
            C.h("BillingClient");
        }
    }

    public final void C(C4834x2 c4834x2) {
        try {
            T t9 = this.f37640h;
            int i10 = this.f37644m;
            t9.getClass();
            try {
                K2 k10 = (K2) t9.f75264b.l();
                k10.e();
                L2.G((L2) k10.f54127b, i10);
                L2 l10 = (L2) k10.b();
                t9.f75264b = l10;
                try {
                    t9.j(c4834x2, l10);
                } catch (Throwable unused) {
                    C.h("BillingLogger");
                }
            } catch (Throwable unused2) {
                C.h("BillingLogger");
            }
        } catch (Throwable unused3) {
            C.h("BillingClient");
        }
    }

    public final void D(d dVar, A2 a10) {
        try {
            int i10 = O.f75262a;
            C4818t2 c4818t2 = (C4818t2) O.b(a10, 6, dVar, null, F2.BROADCAST_ACTION_UNSPECIFIED).l();
            j3 j3VarT = k3.t();
            j3VarT.g(false);
            j3VarT.h();
            c4818t2.h(j3VarT);
            B((C4822u2) c4818t2.b());
        } catch (Throwable unused) {
            C.h("BillingClient");
        }
    }

    public final void E(int i10) {
        String str;
        String str2;
        synchronized (this.f37633a) {
            try {
                if (this.f37634b == 3) {
                    return;
                }
                int i11 = this.f37634b;
                if (i11 == 0) {
                    str = "DISCONNECTED";
                } else if (i11 != 1) {
                    str = i11 != 2 ? "CLOSED" : "CONNECTED";
                } else {
                    str = "CONNECTING";
                }
                if (i10 == 0) {
                    str2 = "DISCONNECTED";
                } else if (i10 != 1) {
                    str2 = i10 != 2 ? "CLOSED" : "CONNECTED";
                } else {
                    str2 = "CONNECTING";
                }
                C.g("BillingClient", "Setting clientState from " + str + " to " + str2);
                this.f37634b = i10;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void F(InterfaceC6260d interfaceC6260d) {
        A2 a10;
        d dVarK;
        d dVar;
        synchronized (this.f37633a) {
            try {
                if (J()) {
                    dVarK = k();
                } else {
                    if (this.f37634b == 1) {
                        int i10 = C.f53942a;
                        Log.isLoggable("BillingClient", 5);
                        A2 a11 = A2.BILLING_CLIENT_CONNECTING;
                        dVar = i.f37731d;
                        D(dVar, a11);
                    } else if (this.f37634b == 3) {
                        int i11 = C.f53942a;
                        Log.isLoggable("BillingClient", 5);
                        A2 a12 = A2.BILLING_CLIENT_CLOSED;
                        dVar = i.f37737j;
                        D(dVar, a12);
                    } else {
                        E(1);
                        G();
                        C.g("BillingClient", "Starting in-app billing setup.");
                        this.f37642j = new D(this, interfaceC6260d);
                        D d10 = this.f37642j;
                        synchronized (d10.f75238d.f37633a) {
                            C4815t c4815t = d10.f75236b;
                            c4815t.f54169c = 0L;
                            c4815t.f54168b = false;
                            c4815t.a();
                        }
                        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                        intent.setPackage("com.android.vending");
                        List<ResolveInfo> listQueryIntentServices = this.f37639g.getPackageManager().queryIntentServices(intent, 0);
                        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                            a10 = A2.INTENT_SERVICE_NOT_FOUND;
                        } else {
                            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                            if (serviceInfo != null) {
                                String str = serviceInfo.packageName;
                                String str2 = serviceInfo.name;
                                if (!Objects.equals(str, "com.android.vending") || str2 == null) {
                                    a10 = A2.INVALID_PHONESKY_PACKAGE;
                                    Log.isLoggable("BillingClient", 5);
                                } else {
                                    ComponentName componentName = new ComponentName(str, str2);
                                    Intent intent2 = new Intent(intent);
                                    intent2.setComponent(componentName);
                                    intent2.putExtra("playBillingLibraryVersion", this.f37635c);
                                    synchronized (this.f37633a) {
                                        try {
                                            if (this.f37634b == 2) {
                                                dVarK = k();
                                            } else if (this.f37634b != 1) {
                                                Log.isLoggable("BillingClient", 5);
                                                A2 a13 = A2.BILLING_CLIENT_TRANSITIONED_OUT_OF_CONNECTING;
                                                dVar = i.f37737j;
                                                D(dVar, a13);
                                            } else {
                                                D d11 = this.f37642j;
                                                if (this.f37639g.bindService(intent2, d11, 1)) {
                                                    C.g("BillingClient", "Service was bonded successfully.");
                                                    dVarK = null;
                                                } else {
                                                    a10 = A2.BILLING_SERVICE_BLOCKED;
                                                    Log.isLoggable("BillingClient", 5);
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                }
                            } else {
                                a10 = A2.INVALID_PHONESKY_PACKAGE;
                                Log.isLoggable("BillingClient", 5);
                            }
                        }
                        E(0);
                        C.g("BillingClient", "Billing service unavailable on device.");
                        d dVar2 = i.f37729b;
                        D(dVar2, a10);
                        dVarK = dVar2;
                    }
                    dVarK = dVar;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (dVarK != null) {
            interfaceC6260d.onBillingSetupFinished(dVarK);
        }
    }

    public final void G() {
        synchronized (this.f37633a) {
            if (this.f37642j != null) {
                try {
                    try {
                        this.f37639g.unbindService(this.f37642j);
                        this.f37641i = null;
                        this.f37642j = null;
                    } catch (Throwable th2) {
                        this.f37641i = null;
                        this.f37642j = null;
                        throw th2;
                    }
                } catch (Throwable unused) {
                    C.h("BillingClient");
                    this.f37641i = null;
                    this.f37642j = null;
                }
            }
        }
    }

    public final boolean H() {
        try {
            C.g("BillingClient", "Already connected or not opted into auto reconnection.");
            d dVar = i.f37736i;
            TimeUnit.MILLISECONDS.getClass();
            int i10 = dVar.f37672a;
            if (i10 == 0) {
                C.g("BillingClient", "Reconnection succeeded with result: " + i10);
            } else {
                Log.isLoggable("BillingClient", 5);
            }
        } catch (Exception e10) {
            if (e10 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            C.h("BillingClient");
        }
        return J();
    }

    public final boolean I(long j10) {
        b bVar = this;
        AbstractC4827w abstractC4827w = bVar.f37632H;
        if (abstractC4827w == null) {
            throw new NullPointerException("ticker");
        }
        long jA = abstractC4827w.a();
        int i10 = C1149a.f5513d;
        long jConvert = j10;
        int i11 = 1;
        while (i11 <= i10) {
            try {
                if (Math.max(0L, jConvert) <= 0) {
                    int i12 = C.f53942a;
                    Log.isLoggable("BillingClient", 5);
                    return bVar.J();
                }
                C.g("BillingClient", "Already connected or not opted into auto reconnection.");
                d dVar = i.f37736i;
                TimeUnit.MILLISECONDS.getClass();
                int i13 = dVar.f37672a;
                if (i13 == 0) {
                    C.g("BillingClient", "Reconnection succeeded with result: " + i13);
                    return bVar.J();
                }
                Log.isLoggable("BillingClient", 5);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                long jA2 = (abstractC4827w.a() - jA) + 0;
                TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
                jConvert = j10 - timeUnit.convert(jA2, timeUnit2);
                long jPow = ((long) Math.pow(2.0d, i11 - 1)) * 1000;
                if (jConvert < jPow) {
                    Log.isLoggable("BillingClient", 5);
                    return J();
                }
                if (i11 < i10 && jPow > 0) {
                    try {
                        Thread.sleep(jPow);
                        jConvert = j10 - timeUnit.convert((abstractC4827w.a() - jA) + 0, timeUnit2);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        C.h("BillingClient");
                    }
                }
                i11++;
                bVar = this;
            } catch (Exception e10) {
                if (e10 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                C.h("BillingClient");
            }
        }
        int i14 = C.f53942a;
        Log.isLoggable("BillingClient", 5);
        return J();
    }

    public final boolean J() {
        boolean z10;
        synchronized (this.f37633a) {
            try {
                z10 = false;
                if (this.f37634b == 2 && this.f37641i != null && this.f37642j != null) {
                    z10 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    public final void K(d dVar) {
        if (Thread.interrupted()) {
            return;
        }
        this.f37637e.post(new G(this, dVar));
    }

    @Override // com.android.billingclient.api.a
    public void a(final C6258b c6258b, final InterfaceC6259c interfaceC6259c) {
        if (h(new Callable() { // from class: s6.t
            @Override // java.util.concurrent.Callable
            public final Object call() {
                InterfaceC4760f interfaceC4760f;
                b bVar = this.f75305a;
                InterfaceC6259c interfaceC6259c2 = interfaceC6259c;
                C6258b c6258b2 = c6258b;
                bVar.getClass();
                try {
                    if (!bVar.I(C1149a.f5512c)) {
                        A2 a10 = A2.SERVICE_CONNECTION_NOT_READY;
                        d dVar = i.f37737j;
                        bVar.u(3, dVar, a10);
                        interfaceC6259c2.onAcknowledgePurchaseResponse(dVar);
                        return null;
                    }
                    if (TextUtils.isEmpty(c6258b2.f75283a)) {
                        int i10 = C.f53942a;
                        Log.isLoggable("BillingClient", 5);
                        A2 a11 = A2.EMPTY_PURCHASE_TOKEN;
                        d dVar2 = i.f37734g;
                        bVar.u(3, dVar2, a11);
                        interfaceC6259c2.onAcknowledgePurchaseResponse(dVar2);
                        return null;
                    }
                    if (!bVar.f37647p) {
                        A2 a12 = A2.API_VERSION_NOT_V9;
                        d dVar3 = i.f37728a;
                        bVar.u(3, dVar3, a12);
                        interfaceC6259c2.onAcknowledgePurchaseResponse(dVar3);
                        return null;
                    }
                    synchronized (bVar.f37633a) {
                        interfaceC4760f = bVar.f37641i;
                    }
                    if (interfaceC4760f == null) {
                        bVar.o(interfaceC6259c2, i.f37737j, A2.SERVICE_RESET_TO_NULL, null);
                        return null;
                    }
                    String packageName = bVar.f37639g.getPackageName();
                    String str = c6258b2.f75283a;
                    String str2 = bVar.f37636d;
                    long jLongValue = bVar.f37631G.longValue();
                    int i11 = C.f53942a;
                    Bundle bundle = new Bundle();
                    C.b(bundle, str2, jLongValue);
                    Bundle bundleP = interfaceC4760f.P(packageName, str, bundle);
                    interfaceC6259c2.onAcknowledgePurchaseResponse(i.a(C.a("BillingClient", bundleP), C.f("BillingClient", bundleP)));
                    return null;
                } catch (DeadObjectException e10) {
                    bVar.o(interfaceC6259c2, i.f37737j, A2.ACKNOWLEDGE_PURCHASE_SERVICE_CALL_EXCEPTION, e10);
                    return null;
                } catch (Exception e11) {
                    bVar.o(interfaceC6259c2, i.f37735h, A2.ACKNOWLEDGE_PURCHASE_SERVICE_CALL_EXCEPTION, e11);
                    return null;
                }
            }
        }, 30000L, new RunnableC1950m3(this, 2, interfaceC6259c), i(), g()) == null) {
            d dVarL = l();
            u(3, dVarL, A2.MISSING_RESULT_FROM_EXECUTE_ASYNC);
            interfaceC6259c.onAcknowledgePurchaseResponse(dVarL);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0045 A[Catch: all -> 0x004c, TRY_LEAVE, TryCatch #4 {, blocks: (B:17:0x0041, B:19:0x0045), top: B:44:0x0041, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.android.billingclient.api.a
    public void b() {
        ExecutorService executorService;
        try {
            int i10 = O.f75262a;
            C(O.c(12, F2.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable unused) {
            C.h("BillingClient");
        }
        synchronized (this.f37633a) {
            try {
                if (this.f37638f != null) {
                    a0 a0Var = this.f37638f;
                    Z z10 = a0Var.f75279d;
                    Context context = a0Var.f75276a;
                    z10.b(context);
                    a0Var.f75280e.b(context);
                    try {
                        C.g("BillingClient", "Unbinding from service.");
                        G();
                    } catch (Throwable unused2) {
                        C.h("BillingClient");
                    }
                    try {
                        try {
                            synchronized (this) {
                                executorService = this.f37630F;
                                if (executorService != null) {
                                    executorService.shutdownNow();
                                    this.f37630F = null;
                                }
                            }
                        } catch (Throwable unused3) {
                            C.h("BillingClient");
                        }
                        E(3);
                    } catch (Throwable th2) {
                        E(3);
                        throw th2;
                    }
                } else {
                    C.g("BillingClient", "Unbinding from service.");
                    G();
                    synchronized (this) {
                        executorService = this.f37630F;
                        if (executorService != null) {
                            executorService.shutdownNow();
                            this.f37630F = null;
                        }
                        E(3);
                    }
                }
            } catch (Throwable unused4) {
                C.h("BillingClient");
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:129:0x02c4 A[EDGE_INSN: B:129:0x02c4->B:95:0x0203 BREAK  A[LOOP:6: B:88:0x01c7->B:108:0x024d]] */
    /* JADX WARN: Code duplicated, block: B:132:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:134:0x02da  */
    /* JADX WARN: Code duplicated, block: B:136:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:138:0x0313  */
    /* JADX WARN: Code duplicated, block: B:141:0x031e  */
    /* JADX WARN: Code duplicated, block: B:142:0x0326  */
    /* JADX WARN: Code duplicated, block: B:145:0x032e  */
    /* JADX WARN: Code duplicated, block: B:148:0x0339  */
    /* JADX WARN: Code duplicated, block: B:151:0x0355  */
    /* JADX WARN: Code duplicated, block: B:154:0x0365  */
    /* JADX WARN: Code duplicated, block: B:157:0x0375  */
    /* JADX WARN: Code duplicated, block: B:160:0x0385  */
    /* JADX WARN: Code duplicated, block: B:162:0x038c  */
    /* JADX WARN: Code duplicated, block: B:166:0x03a5 A[LOOP:2: B:164:0x039f->B:166:0x03a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:169:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:172:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:174:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:176:0x0401  */
    /* JADX WARN: Code duplicated, block: B:179:0x040d  */
    /* JADX WARN: Code duplicated, block: B:181:0x0429  */
    /* JADX WARN: Code duplicated, block: B:183:0x0439  */
    /* JADX WARN: Code duplicated, block: B:185:0x0442  */
    /* JADX WARN: Code duplicated, block: B:186:0x0445  */
    /* JADX WARN: Code duplicated, block: B:188:0x044e  */
    /* JADX WARN: Code duplicated, block: B:191:0x047f  */
    /* JADX WARN: Code duplicated, block: B:193:0x0491  */
    /* JADX WARN: Code duplicated, block: B:209:0x04d7 A[EDGE_INSN: B:209:0x04d7->B:210:0x04d9 BREAK  A[LOOP:4: B:201:0x04af->B:208:0x04d2]] */
    /* JADX WARN: Code duplicated, block: B:212:0x04df  */
    /* JADX WARN: Code duplicated, block: B:214:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:218:0x0517  */
    /* JADX WARN: Code duplicated, block: B:221:0x0522  */
    /* JADX WARN: Code duplicated, block: B:224:0x052d  */
    /* JADX WARN: Code duplicated, block: B:227:0x0538  */
    /* JADX WARN: Code duplicated, block: B:236:0x056d  */
    /* JADX WARN: Code duplicated, block: B:238:0x0580  */
    /* JADX WARN: Code duplicated, block: B:241:0x0588  */
    /* JADX WARN: Code duplicated, block: B:244:0x0593  */
    /* JADX WARN: Code duplicated, block: B:245:0x059a  */
    /* JADX WARN: Code duplicated, block: B:247:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:253:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:255:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:260:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:262:0x05e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:264:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:266:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:267:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:269:0x060c  */
    /* JADX WARN: Code duplicated, block: B:283:0x064b A[Catch: Exception -> 0x0637, CancellationException | TimeoutException -> 0x063a, TryCatch #0 {CancellationException | TimeoutException -> 0x063a, blocks: (B:273:0x0630, B:283:0x064b, B:285:0x0668, B:299:0x06b4, B:299:0x06b4, B:301:0x06b8, B:301:0x06b8, B:312:0x06e7, B:312:0x06e7, B:308:0x06d0, B:308:0x06d0, B:298:0x06a1, B:298:0x06a1, B:318:0x06f3, B:318:0x06f3), top: B:331:0x0626 }] */
    /* JADX WARN: Code duplicated, block: B:285:0x0668 A[Catch: Exception -> 0x0637, CancellationException | TimeoutException -> 0x063a, TRY_LEAVE, TryCatch #0 {CancellationException | TimeoutException -> 0x063a, blocks: (B:273:0x0630, B:283:0x064b, B:285:0x0668, B:299:0x06b4, B:299:0x06b4, B:301:0x06b8, B:301:0x06b8, B:312:0x06e7, B:312:0x06e7, B:308:0x06d0, B:308:0x06d0, B:298:0x06a1, B:298:0x06a1, B:318:0x06f3, B:318:0x06f3), top: B:331:0x0626 }] */
    /* JADX WARN: Code duplicated, block: B:295:0x068f A[Catch: all -> 0x067e, TryCatch #8 {all -> 0x067e, blocks: (B:287:0x067b, B:290:0x0680, B:292:0x0688, B:293:0x068b, B:295:0x068f, B:296:0x069a), top: B:337:0x0679 }] */
    /* JADX WARN: Code duplicated, block: B:296:0x069a A[Catch: all -> 0x067e, TRY_LEAVE, TryCatch #8 {all -> 0x067e, blocks: (B:287:0x067b, B:290:0x0680, B:292:0x0688, B:293:0x068b, B:295:0x068f, B:296:0x069a), top: B:337:0x0679 }] */
    /* JADX WARN: Code duplicated, block: B:301:0x06b8 A[Catch: Exception -> 0x0637, CancellationException | TimeoutException -> 0x063a, CancellationException | TimeoutException -> 0x063a, TryCatch #0 {CancellationException | TimeoutException -> 0x063a, blocks: (B:273:0x0630, B:283:0x064b, B:285:0x0668, B:299:0x06b4, B:299:0x06b4, B:301:0x06b8, B:301:0x06b8, B:312:0x06e7, B:312:0x06e7, B:308:0x06d0, B:308:0x06d0, B:298:0x06a1, B:298:0x06a1, B:318:0x06f3, B:318:0x06f3), top: B:331:0x0626 }] */
    /* JADX WARN: Code duplicated, block: B:304:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:318:0x06f3 A[Catch: Exception -> 0x0637, CancellationException | TimeoutException -> 0x063a, CancellationException | TimeoutException -> 0x063a, TRY_LEAVE, TryCatch #0 {CancellationException | TimeoutException -> 0x063a, blocks: (B:273:0x0630, B:283:0x064b, B:285:0x0668, B:299:0x06b4, B:299:0x06b4, B:301:0x06b8, B:301:0x06b8, B:312:0x06e7, B:312:0x06e7, B:308:0x06d0, B:308:0x06d0, B:298:0x06a1, B:298:0x06a1, B:318:0x06f3, B:318:0x06f3), top: B:331:0x0626 }] */
    /* JADX WARN: Code duplicated, block: B:339:0x06c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:341:0x0628 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:355:0x04fe A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r28v0, types: [com.android.billingclient.api.b] */
    /* JADX WARN: Type inference failed for: r2v10, types: [com.android.billingclient.api.e$a] */
    /* JADX WARN: Type inference failed for: r2v13, types: [com.android.billingclient.api.e$a] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r5v2, types: [long] */
    /* JADX WARN: Type inference failed for: r5v3, types: [long] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v2, types: [boolean] */
    @Override // com.android.billingclient.api.a
    public d c(Activity activity, final c cVar) {
        String str;
        boolean z10;
        String str2;
        d dVarA;
        ?? r10;
        d dVar;
        d dVarA2;
        Bundle bundle;
        long j10;
        long j11;
        boolean z11;
        Future futureH;
        String str3;
        ?? r11;
        ?? r12;
        ?? r13;
        ?? r14;
        boolean z12;
        long j12;
        Bundle bundle2;
        int iA;
        String strF;
        A2 a2E;
        String string;
        Object obj;
        boolean z13;
        final Bundle bundle3;
        int i10;
        String str4;
        ArrayList arrayList;
        A aListIterator;
        ArrayList<String> arrayList2;
        ArrayList<String> arrayList3;
        ArrayList<String> arrayList4;
        ArrayList<String> arrayList5;
        ArrayList<String> arrayList6;
        ArrayList<Integer> arrayList7;
        int i11;
        boolean z14;
        e eVar;
        String str5;
        String str6;
        ArrayList arrayList8;
        boolean z15;
        Intent intent;
        int i12;
        ArrayList<String> arrayList9;
        Iterator it;
        ArrayList<String> arrayList10;
        ArrayList<String> arrayList11;
        boolean z16 = true;
        long jNextLong = new Random().nextLong();
        if (this.f37638f == null || this.f37638f.f75277b == null) {
            A2 a10 = A2.MISSING_LISTENER;
            d dVar2 = i.f37726E;
            v(a10, dVar2, jNextLong);
            return dVar2;
        }
        cVar.getClass();
        if (!H()) {
            A2 a11 = A2.SERVICE_CONNECTION_NOT_READY;
            d dVar3 = i.f37737j;
            v(a11, dVar3, jNextLong);
            K(dVar3);
            return dVar3;
        }
        synchronized (this.f37633a) {
            try {
                if (this.f37642j != null) {
                    this.f37642j.getClass();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ArrayList arrayList12 = new ArrayList();
        arrayList12.addAll(cVar.f37660d);
        com.google.android.gms.internal.play_billing.D d10 = cVar.f37659c;
        Iterator it2 = arrayList12.iterator();
        X x10 = (X) (it2.hasNext() ? it2.next() : null);
        A a12 = (A) d10.iterator();
        c.b bVar = (c.b) (a12.hasNext() ? a12.next() : null);
        if (x10 != null) {
            throw null;
        }
        e eVar2 = bVar.f37663a;
        final String str7 = eVar2.f37680c;
        String str8 = eVar2.f37681d;
        if (str8.equals("subs") && !this.f37643k) {
            int i13 = C.f53942a;
            Log.isLoggable("BillingClient", 5);
            A2 a13 = A2.SUBSCRIPTIONS_NOT_SUPPORTED;
            d dVar4 = i.l;
            x(a13, dVar4, jNextLong, false);
            K(dVar4);
            return dVar4;
        }
        c.C0457c c0457c = cVar.f37658b;
        c0457c.getClass();
        if (c0457c.f37668b != 0 || cVar.f37657a) {
            str = null;
            if (!this.f37645n) {
                int i14 = C.f53942a;
                Log.isLoggable("BillingClient", 5);
                A2 a14 = A2.EXTRA_PARAMS_NOT_SUPPORTED;
                d dVar5 = i.f37733f;
                x(a14, dVar5, jNextLong, false);
                K(dVar5);
                return dVar5;
            }
        } else {
            com.google.android.gms.internal.play_billing.D d11 = cVar.f37659c;
            if (d11 != null) {
                int size = d11.size();
                str = null;
                for (int i15 = 0; i15 < size; i15++) {
                    ((c.b) d11.get(i15)).getClass();
                }
            } else {
                str = null;
            }
        }
        if (arrayList12.size() > 1 && !this.f37651t) {
            int i16 = C.f53942a;
            Log.isLoggable("BillingClient", 5);
            A2 a15 = A2.MULTI_ITEM_NOT_SUPPORTED;
            d dVar6 = i.f37742p;
            x(a15, dVar6, jNextLong, false);
            K(dVar6);
            return dVar6;
        }
        if (!d10.isEmpty() && !this.f37652u) {
            int i17 = C.f53942a;
            Log.isLoggable("BillingClient", 5);
            A2 a16 = A2.PRODUCT_DETAILS_NOT_SUPPORTED;
            d dVar7 = i.f37745s;
            x(a16, dVar7, jNextLong, false);
            K(dVar7);
            return dVar7;
        }
        A aListIterator2 = d10.listIterator(0);
        while (aListIterator2.hasNext()) {
            String str9 = ((c.b) aListIterator2.next()).f37664b;
            if (str9 != null) {
                if (str9.contains(":") && !this.f37627C) {
                    int i18 = C.f53942a;
                    Log.isLoggable("BillingClient", 5);
                    A2 a17 = A2.GIFT_CODE_PURCHASE_NOT_SUPPORTED;
                    d dVar8 = i.f37744r;
                    x(a17, dVar8, jNextLong, false);
                    K(dVar8);
                    return dVar8;
                }
            }
        }
        if (cVar.f37659c.isEmpty()) {
            dVarA2 = i.f37736i;
            z10 = true;
        } else {
            c.b bVar2 = (c.b) cVar.f37659c.get(0);
            int i19 = 1;
            while (true) {
                if (i19 >= cVar.f37659c.size()) {
                    z10 = z16;
                    String strOptString = bVar2.f37663a.f37679b.optString("packageName");
                    HashMap map = new HashMap();
                    HashSet hashSet = new HashSet();
                    com.google.android.gms.internal.play_billing.D d12 = cVar.f37659c;
                    int size2 = d12.size();
                    int i20 = 0;
                    while (true) {
                        str2 = str8;
                        e eVar3 = bVar2.f37663a;
                        if (i20 < size2) {
                            com.google.android.gms.internal.play_billing.D d13 = d12;
                            c.b bVar3 = (c.b) d12.get(i20);
                            bVar3.getClass();
                            int i21 = size2;
                            e eVar4 = bVar3.f37663a;
                            int i22 = i20;
                            ArrayList arrayList13 = eVar4.f37687j;
                            String str10 = eVar4.f37680c;
                            if (arrayList13 != null && bVar3.f37664b == null) {
                                dVarA = i.a(5, "offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: " + str10);
                                break;
                            }
                            if (map.containsKey(str10)) {
                                dVarA = i.a(5, "ProductId can not be duplicated. Invalid product id: " + str10 + ".");
                                break;
                            }
                            map.put(str10, bVar3);
                            if (!eVar3.f37681d.equals("play_pass_subs") && !eVar4.f37681d.equals("play_pass_subs") && !strOptString.equals(eVar4.f37679b.optString("packageName"))) {
                                dVarA = i.a(5, "All products must have the same package name.");
                                break;
                            }
                            i20 = i22 + 1;
                            str8 = str2;
                            size2 = i21;
                            d12 = d13;
                            hashSet = hashSet;
                        } else {
                            Iterator it3 = hashSet.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    ArrayList arrayList14 = eVar3.f37688k;
                                    String str11 = bVar2.f37664b;
                                    if (str11 != null && arrayList14 != null) {
                                        Iterator it4 = arrayList14.iterator();
                                        do {
                                            if (!it4.hasNext()) {
                                                r10 = str;
                                                break;
                                            }
                                            r10 = (e.a) it4.next();
                                        } while (!str11.equals(r10.f37692d));
                                        if (r10 != 0 && r10.f37695g != null) {
                                            dVarA = i.a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
                                            break;
                                        }
                                        dVarA = i.f37736i;
                                        break;
                                    }
                                    dVarA = i.f37736i;
                                    break;
                                }
                                String str12 = (String) it3.next();
                                if (map.containsKey(str12)) {
                                    ((c.b) map.get(str12)).getClass();
                                    dVarA = i.a(5, "OldProductId must not be one of the products to be purchased. Invalid old product id: " + str12 + ".");
                                    break;
                                }
                            }
                        }
                    }
                    dVar = dVarA;
                    break;
                }
                c.b bVar4 = (c.b) cVar.f37659c.get(i19);
                z10 = z16;
                if (bVar4.f37663a.f37681d.equals(bVar2.f37663a.f37681d) || bVar4.f37663a.f37681d.equals("play_pass_subs")) {
                    i19++;
                    z16 = z10;
                } else {
                    dVarA2 = i.a(5, "All products should have same ProductType.");
                }
            }
            if (dVar != i.f37736i) {
                x(A2.INVALID_BILLING_FLOW_PARAMS, dVar, jNextLong, false);
                K(dVar);
                return dVar;
            }
            bundle = null;
            j10 = r4;
            if (this.f37645n) {
                z13 = this.f37647p;
                this.f37628D.getClass();
                this.f37628D.getClass();
                String str13 = this.f37636d;
                long jLongValue = this.f37631G.longValue();
                this.f37639g.getPackageName();
                int i23 = C.f53942a;
                z11 = false;
                bundle3 = new Bundle();
                C.b(bundle3, str13, jLongValue);
                bundle3.putLong("billingClientTransactionId", j10);
                i10 = cVar.f37658b.f37668b;
                if (i10 != 0) {
                    bundle3.putInt("prorationMode", i10);
                }
                if (TextUtils.isEmpty(str)) {
                    str4 = str;
                } else {
                    str4 = str;
                    bundle3.putString("accountId", str4);
                }
                if (!TextUtils.isEmpty(str4)) {
                    bundle3.putString("obfuscatedProfileId", str4);
                }
                if (!TextUtils.isEmpty(str4)) {
                    bundle3.putStringArrayList("skusToReplace", new ArrayList<>(Arrays.asList(str4)));
                }
                if (!TextUtils.isEmpty(cVar.f37658b.f37667a)) {
                    bundle3.putString("oldSkuPurchaseToken", cVar.f37658b.f37667a);
                }
                if (!TextUtils.isEmpty(null)) {
                    bundle3.putString("oldSkuPurchaseId", null);
                }
                cVar.f37658b.getClass();
                if (!TextUtils.isEmpty(null)) {
                    cVar.f37658b.getClass();
                    bundle3.putString("originalExternalTransactionId", null);
                }
                if (!TextUtils.isEmpty(null)) {
                    bundle3.putString("paymentsPurchaseParams", null);
                }
                if (z13) {
                    bundle3.putBoolean("enablePendingPurchases", z10);
                }
                arrayList = new ArrayList();
                aListIterator = cVar.f37659c.listIterator(0);
                while (aListIterator.hasNext()) {
                    ((c.b) aListIterator.next()).getClass();
                }
                if (!arrayList.isEmpty()) {
                    C4840z0 c4840z0T = A0.t();
                    c4840z0T.e();
                    A0.u((A0) c4840z0T.f54127b, arrayList);
                    bundle3.putByteArray("subscriptionProductReplacementParamsList", ((A0) c4840z0T.b()).b());
                }
                if (arrayList12.isEmpty()) {
                    arrayList2 = new ArrayList<>(d10.size() - 1);
                    arrayList3 = new ArrayList<>(d10.size() - 1);
                    arrayList4 = new ArrayList<>();
                    arrayList5 = new ArrayList<>();
                    arrayList6 = new ArrayList<>();
                    arrayList7 = new ArrayList<>();
                    i11 = 0;
                    while (i11 < d10.size()) {
                        c.b bVar5 = (c.b) d10.get(i11);
                        long j13 = j10;
                        eVar = bVar5.f37663a;
                        if (!eVar.f37685h.isEmpty()) {
                            arrayList4.add(eVar.f37685h);
                        }
                        str5 = bVar5.f37664b;
                        arrayList5.add(str5);
                        if (TextUtils.isEmpty(str5) || (arrayList8 = eVar.f37688k) == null || arrayList8.isEmpty()) {
                            str6 = eVar.f37686i;
                            break;
                        }
                        Iterator it5 = arrayList8.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                str6 = eVar.f37686i;
                                break;
                            }
                            e.a aVar = (e.a) it5.next();
                            Iterator it6 = it5;
                            if (!TextUtils.isEmpty(aVar.f37694f) && Objects.equals(aVar.f37692d, str5)) {
                                str6 = aVar.f37694f;
                                break;
                            }
                            it5 = it6;
                        }
                        if (!TextUtils.isEmpty(str6)) {
                            arrayList6.add(str6);
                        }
                        if (i11 > 0) {
                            arrayList2.add(((c.b) d10.get(i11)).f37663a.f37680c);
                            arrayList3.add(((c.b) d10.get(i11)).f37663a.f37681d);
                        }
                        i11++;
                        j10 = j13;
                    }
                    j11 = j10;
                    z14 = true;
                    bundle3.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList5);
                    if (!arrayList7.isEmpty()) {
                        bundle3.putIntegerArrayList("autoPayBalanceThresholdList", arrayList7);
                    }
                    if (!arrayList4.isEmpty()) {
                        bundle3.putStringArrayList("skuDetailsTokens", arrayList4);
                    }
                    if (!arrayList6.isEmpty()) {
                        bundle3.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList6);
                    }
                    if (!arrayList2.isEmpty()) {
                        bundle3.putStringArrayList("additionalSkus", arrayList2);
                        bundle3.putStringArrayList("additionalSkuTypes", arrayList3);
                    }
                } else {
                    arrayList9 = new ArrayList<>();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    it = arrayList12.iterator();
                    if (!it.hasNext()) {
                        throw null;
                    }
                    if (!arrayList9.isEmpty()) {
                        bundle3.putStringArrayList("skuDetailsTokens", arrayList9);
                    }
                    if (arrayList12.size() > 1) {
                        arrayList10 = new ArrayList<>(arrayList12.size() - 1);
                        arrayList11 = new ArrayList<>(arrayList12.size() - 1);
                        if (arrayList12.size() <= 1) {
                            throw null;
                        }
                        bundle3.putStringArrayList("additionalSkus", arrayList10);
                        bundle3.putStringArrayList("additionalSkuTypes", arrayList11);
                    }
                    z14 = true;
                    j11 = j10;
                }
                if (!bundle3.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.f37649r) {
                    A2 a18 = A2.OFFER_ID_TOKEN_NOT_SUPPORTED;
                    d dVar9 = i.f37743q;
                    x(a18, dVar9, j11, false);
                    K(dVar9);
                    return dVar9;
                }
                if (TextUtils.isEmpty(bVar.f37663a.f37679b.optString("packageName"))) {
                    z15 = false;
                } else {
                    bundle3.putString("skuPackageName", bVar.f37663a.f37679b.optString("packageName"));
                    z15 = z14;
                }
                if (!TextUtils.isEmpty(null)) {
                    bundle3.putString("accountName", null);
                }
                intent = activity.getIntent();
                if (intent == null) {
                    Log.isLoggable("BillingClient", 5);
                } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                    String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                    bundle3.putString("proxyPackage", stringExtra);
                    try {
                        bundle3.putString("proxyPackageVersion", this.f37639g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                    } catch (PackageManager.NameNotFoundException unused) {
                        bundle3.putString("proxyPackageVersion", "package not found");
                    }
                }
                if (this.f37627C) {
                    i12 = 28;
                } else if (!this.f37652u && !d10.isEmpty()) {
                    i12 = 17;
                } else if (!this.f37650s && z15) {
                    i12 = 15;
                } else if (this.f37647p) {
                    i12 = 9;
                } else {
                    i12 = 6;
                }
                final int i24 = i12;
                final String str14 = str2;
                futureH = h(new Callable(i24, str7, str14, cVar, bundle3) { // from class: s6.r

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ int f75298b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ String f75299c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ String f75300d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ Bundle f75301e;

                    {
                        this.f75301e = bundle3;
                    }

                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Bundle bundleC;
                        InterfaceC4760f interfaceC4760f;
                        b bVar6 = this.f75297a;
                        int i25 = this.f75298b;
                        String str15 = this.f75299c;
                        String str16 = this.f75300d;
                        Bundle bundle4 = this.f75301e;
                        bVar6.getClass();
                        try {
                            synchronized (bVar6.f37633a) {
                                interfaceC4760f = bVar6.f37641i;
                            }
                            return interfaceC4760f == null ? C.c(i.f37737j, A2.SERVICE_RESET_TO_NULL) : interfaceC4760f.Y1(i25, bVar6.f37639g.getPackageName(), str15, str16, bundle4);
                        } catch (DeadObjectException e10) {
                            d dVar10 = i.f37737j;
                            A2 a19 = A2.LAUNCH_BILLING_FLOW_EXCEPTION;
                            String strA = O.a(e10);
                            bundleC = C.c(dVar10, a19);
                            if (strA != null) {
                                bundleC.putString("ADDITIONAL_LOG_DETAILS", strA);
                            }
                            return bundleC;
                        } catch (Exception e11) {
                            d dVar11 = i.f37735h;
                            A2 a20 = A2.LAUNCH_BILLING_FLOW_EXCEPTION;
                            String strA2 = O.a(e11);
                            bundleC = C.c(dVar11, a20);
                            if (strA2 != null) {
                                bundleC.putString("ADDITIONAL_LOG_DETAILS", strA2);
                            }
                            return bundleC;
                        }
                    }
                }, 5000L, null, this.f37637e, g());
                str3 = str14;
                bundle = bundle3;
            } else {
                j11 = j10;
                z11 = false;
                final String str15 = str2;
                futureH = h(new Callable() { // from class: s6.s
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Bundle bundleC;
                        InterfaceC4760f interfaceC4760f;
                        b bVar6 = this.f75302a;
                        String str16 = str7;
                        String str17 = str15;
                        bVar6.getClass();
                        try {
                            synchronized (bVar6.f37633a) {
                                interfaceC4760f = bVar6.f37641i;
                            }
                            return interfaceC4760f == null ? C.c(i.f37737j, A2.SERVICE_RESET_TO_NULL) : interfaceC4760f.w3(bVar6.f37639g.getPackageName(), str16, str17);
                        } catch (DeadObjectException e10) {
                            d dVar10 = i.f37737j;
                            A2 a19 = A2.LAUNCH_BILLING_FLOW_EXCEPTION;
                            String strA = O.a(e10);
                            bundleC = C.c(dVar10, a19);
                            if (strA != null) {
                                bundleC.putString("ADDITIONAL_LOG_DETAILS", strA);
                            }
                            return bundleC;
                        } catch (Exception e11) {
                            d dVar11 = i.f37735h;
                            A2 a20 = A2.LAUNCH_BILLING_FLOW_EXCEPTION;
                            String strA2 = O.a(e11);
                            bundleC = C.c(dVar11, a20);
                            if (strA2 != null) {
                                bundleC.putString("ADDITIONAL_LOG_DETAILS", strA2);
                            }
                            return bundleC;
                        }
                    }
                }, 5000L, null, this.f37637e, g());
                str3 = str15;
            }
            try {
                try {
                    if (futureH == null) {
                        try {
                            A2 a19 = A2.MISSING_RESULT_FROM_EXECUTE_ASYNC;
                            d dVar10 = i.f37730c;
                            x(a19, dVar10, j11, z11);
                            K(dVar10);
                            return dVar10;
                        } catch (CancellationException | TimeoutException e10) {
                            e = e10;
                            r13 = z11;
                            r14 = j11;
                            C.h("BillingClient");
                            A2 a20 = A2.LAUNCH_BILLING_FLOW_TIMEOUT;
                            d dVar11 = i.f37738k;
                            y(a20, dVar11, O.a(e), r14, r13);
                            K(dVar11);
                            return dVar11;
                        } catch (Exception e11) {
                            e = e11;
                            r11 = z11;
                            r12 = j11;
                            C.h("BillingClient");
                            A2 a21 = A2.LAUNCH_BILLING_FLOW_EXCEPTION;
                            d dVar12 = i.f37737j;
                            y(a21, dVar12, O.a(e), r12, r11);
                            K(dVar12);
                            return dVar12;
                        }
                    }
                    z12 = z11;
                    j12 = j11;
                    bundle2 = (Bundle) futureH.get(5000L, TimeUnit.MILLISECONDS);
                    iA = C.a("BillingClient", bundle2);
                    strF = C.f("BillingClient", bundle2);
                    if (iA != 0) {
                        Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                        intent2.putExtra("BUY_INTENT", (PendingIntent) bundle2.getParcelable("BUY_INTENT"));
                        intent2.putExtra("billingClientTransactionId", j12);
                        intent2.putExtra("wasServiceAutoReconnected", z12);
                        activity.startActivity(intent2);
                        return i.f37736i;
                    }
                    Bi.e.m(iA, "Unable to buy item, Error response code: ");
                    Log.isLoggable("BillingClient", 5);
                    d dVarA3 = i.a(iA, strF);
                    try {
                        if (bundle2 != null || (obj = bundle2.get("LOG_REASON")) == null) {
                            a2E = A2.REASON_UNSPECIFIED;
                        } else if (obj instanceof Integer) {
                            a2E = A2.e(((Integer) obj).intValue());
                        } else {
                            Log.isLoggable("BillingClient", 5);
                            a2E = A2.REASON_UNSPECIFIED;
                        }
                    } catch (Throwable th3) {
                        "Failed to get log reason from bundle: ".concat(String.valueOf(th3.getMessage()));
                        Log.isLoggable("BillingClient", 5);
                        a2E = A2.REASON_UNSPECIFIED;
                    }
                    if (a2E == A2.REASON_UNSPECIFIED) {
                        a2E = A2.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
                    }
                    A2 a22 = a2E;
                    if (bundle2 == null) {
                        string = null;
                    } else {
                        try {
                            string = bundle2.getString("ADDITIONAL_LOG_DETAILS");
                        } catch (Throwable th4) {
                            "Failed to get additional log details from bundle: ".concat(String.valueOf(th4.getMessage()));
                            Log.isLoggable("BillingClient", 5);
                            string = null;
                        }
                    }
                    try {
                        y(a22, dVarA3, string, j12, z12);
                        K(dVarA3);
                        return dVarA3;
                    } catch (CancellationException | TimeoutException e12) {
                        e = e12;
                        r14 = j12;
                        r13 = z12;
                        C.h("BillingClient");
                        A2 a23 = A2.LAUNCH_BILLING_FLOW_TIMEOUT;
                        d dVar13 = i.f37738k;
                        y(a23, dVar13, O.a(e), r14, r13);
                        K(dVar13);
                        return dVar13;
                    } catch (Exception e13) {
                        e = e13;
                        r12 = j12;
                        r11 = z12;
                        C.h("BillingClient");
                        A2 a24 = A2.LAUNCH_BILLING_FLOW_EXCEPTION;
                        d dVar14 = i.f37737j;
                        y(a24, dVar14, O.a(e), r12, r11);
                        K(dVar14);
                        return dVar14;
                    }
                } catch (CancellationException | TimeoutException e14) {
                    e = e14;
                    r14 = str3;
                    r13 = bundle;
                }
            } catch (Exception e15) {
                e = e15;
                r12 = str3;
                r11 = bundle;
            }
        }
        dVar = dVarA2;
        str2 = str8;
        if (dVar != i.f37736i) {
            x(A2.INVALID_BILLING_FLOW_PARAMS, dVar, jNextLong, false);
            K(dVar);
            return dVar;
        }
        bundle = null;
        j10 = r4;
        if (this.f37645n) {
            z13 = this.f37647p;
            this.f37628D.getClass();
            this.f37628D.getClass();
            String str16 = this.f37636d;
            long jLongValue2 = this.f37631G.longValue();
            this.f37639g.getPackageName();
            int i25 = C.f53942a;
            z11 = false;
            bundle3 = new Bundle();
            C.b(bundle3, str16, jLongValue2);
            bundle3.putLong("billingClientTransactionId", j10);
            i10 = cVar.f37658b.f37668b;
            if (i10 != 0) {
                bundle3.putInt("prorationMode", i10);
            }
            if (TextUtils.isEmpty(str)) {
                str4 = str;
                bundle3.putString("accountId", str4);
            } else {
                str4 = str;
            }
            if (!TextUtils.isEmpty(str4)) {
                bundle3.putString("obfuscatedProfileId", str4);
            }
            if (!TextUtils.isEmpty(str4)) {
                bundle3.putStringArrayList("skusToReplace", new ArrayList<>(Arrays.asList(str4)));
            }
            if (!TextUtils.isEmpty(cVar.f37658b.f37667a)) {
                bundle3.putString("oldSkuPurchaseToken", cVar.f37658b.f37667a);
            }
            if (!TextUtils.isEmpty(null)) {
                bundle3.putString("oldSkuPurchaseId", null);
            }
            cVar.f37658b.getClass();
            if (!TextUtils.isEmpty(null)) {
                cVar.f37658b.getClass();
                bundle3.putString("originalExternalTransactionId", null);
            }
            if (!TextUtils.isEmpty(null)) {
                bundle3.putString("paymentsPurchaseParams", null);
            }
            if (z13) {
                bundle3.putBoolean("enablePendingPurchases", z10);
            }
            arrayList = new ArrayList();
            aListIterator = cVar.f37659c.listIterator(0);
            while (aListIterator.hasNext()) {
                ((c.b) aListIterator.next()).getClass();
            }
            if (!arrayList.isEmpty()) {
                C4840z0 c4840z0T2 = A0.t();
                c4840z0T2.e();
                A0.u((A0) c4840z0T2.f54127b, arrayList);
                bundle3.putByteArray("subscriptionProductReplacementParamsList", ((A0) c4840z0T2.b()).b());
            }
            if (arrayList12.isEmpty()) {
                arrayList9 = new ArrayList<>();
                new ArrayList();
                new ArrayList();
                new ArrayList();
                new ArrayList();
                it = arrayList12.iterator();
                if (!it.hasNext()) {
                    throw null;
                }
                if (!arrayList9.isEmpty()) {
                    bundle3.putStringArrayList("skuDetailsTokens", arrayList9);
                }
                if (arrayList12.size() > 1) {
                    arrayList10 = new ArrayList<>(arrayList12.size() - 1);
                    arrayList11 = new ArrayList<>(arrayList12.size() - 1);
                    if (arrayList12.size() <= 1) {
                        throw null;
                    }
                    bundle3.putStringArrayList("additionalSkus", arrayList10);
                    bundle3.putStringArrayList("additionalSkuTypes", arrayList11);
                }
                z14 = true;
                j11 = j10;
            } else {
                arrayList2 = new ArrayList<>(d10.size() - 1);
                arrayList3 = new ArrayList<>(d10.size() - 1);
                arrayList4 = new ArrayList<>();
                arrayList5 = new ArrayList<>();
                arrayList6 = new ArrayList<>();
                arrayList7 = new ArrayList<>();
                i11 = 0;
                while (i11 < d10.size()) {
                    c.b bVar6 = (c.b) d10.get(i11);
                    long j14 = j10;
                    eVar = bVar6.f37663a;
                    if (!eVar.f37685h.isEmpty()) {
                        arrayList4.add(eVar.f37685h);
                    }
                    str5 = bVar6.f37664b;
                    arrayList5.add(str5);
                    if (TextUtils.isEmpty(str5)) {
                        str6 = eVar.f37686i;
                        break;
                    }
                    str6 = eVar.f37686i;
                    break;
                    if (!TextUtils.isEmpty(str6)) {
                        arrayList6.add(str6);
                    }
                    if (i11 > 0) {
                        arrayList2.add(((c.b) d10.get(i11)).f37663a.f37680c);
                        arrayList3.add(((c.b) d10.get(i11)).f37663a.f37681d);
                    }
                    i11++;
                    j10 = j14;
                }
                j11 = j10;
                z14 = true;
                bundle3.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList5);
                if (!arrayList7.isEmpty()) {
                    bundle3.putIntegerArrayList("autoPayBalanceThresholdList", arrayList7);
                }
                if (!arrayList4.isEmpty()) {
                    bundle3.putStringArrayList("skuDetailsTokens", arrayList4);
                }
                if (!arrayList6.isEmpty()) {
                    bundle3.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList6);
                }
                if (!arrayList2.isEmpty()) {
                    bundle3.putStringArrayList("additionalSkus", arrayList2);
                    bundle3.putStringArrayList("additionalSkuTypes", arrayList3);
                }
            }
            if (!bundle3.containsKey("SKU_OFFER_ID_TOKEN_LIST")) {
            }
            if (TextUtils.isEmpty(bVar.f37663a.f37679b.optString("packageName"))) {
                bundle3.putString("skuPackageName", bVar.f37663a.f37679b.optString("packageName"));
                z15 = z14;
            } else {
                z15 = false;
            }
            if (!TextUtils.isEmpty(null)) {
                bundle3.putString("accountName", null);
            }
            intent = activity.getIntent();
            if (intent == null) {
                Log.isLoggable("BillingClient", 5);
            } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                String stringExtra2 = intent.getStringExtra("PROXY_PACKAGE");
                bundle3.putString("proxyPackage", stringExtra2);
                bundle3.putString("proxyPackageVersion", this.f37639g.getPackageManager().getPackageInfo(stringExtra2, 0).versionName);
            }
            if (this.f37627C) {
                i12 = 28;
            } else if (!this.f37652u) {
                if (!this.f37650s) {
                    if (this.f37647p) {
                        i12 = 9;
                    } else {
                        i12 = 6;
                    }
                } else if (this.f37647p) {
                    i12 = 9;
                } else {
                    i12 = 6;
                }
            } else if (!this.f37650s) {
                if (this.f37647p) {
                    i12 = 9;
                } else {
                    i12 = 6;
                }
            } else if (this.f37647p) {
                i12 = 9;
            } else {
                i12 = 6;
            }
            final int i26 = i12;
            final String str17 = str2;
            futureH = h(new Callable(i26, str7, str17, cVar, bundle3) { // from class: s6.r

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ int f75298b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f75299c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ String f75300d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Bundle f75301e;

                {
                    this.f75301e = bundle3;
                }

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Bundle bundleC;
                    InterfaceC4760f interfaceC4760f;
                    b bVar7 = this.f75297a;
                    int i27 = this.f75298b;
                    String str18 = this.f75299c;
                    String str19 = this.f75300d;
                    Bundle bundle4 = this.f75301e;
                    bVar7.getClass();
                    try {
                        synchronized (bVar7.f37633a) {
                            interfaceC4760f = bVar7.f37641i;
                        }
                        return interfaceC4760f == null ? C.c(i.f37737j, A2.SERVICE_RESET_TO_NULL) : interfaceC4760f.Y1(i27, bVar7.f37639g.getPackageName(), str18, str19, bundle4);
                    } catch (DeadObjectException e16) {
                        d dVar15 = i.f37737j;
                        A2 a110 = A2.LAUNCH_BILLING_FLOW_EXCEPTION;
                        String strA = O.a(e16);
                        bundleC = C.c(dVar15, a110);
                        if (strA != null) {
                            bundleC.putString("ADDITIONAL_LOG_DETAILS", strA);
                        }
                        return bundleC;
                    } catch (Exception e17) {
                        d dVar16 = i.f37735h;
                        A2 a25 = A2.LAUNCH_BILLING_FLOW_EXCEPTION;
                        String strA2 = O.a(e17);
                        bundleC = C.c(dVar16, a25);
                        if (strA2 != null) {
                            bundleC.putString("ADDITIONAL_LOG_DETAILS", strA2);
                        }
                        return bundleC;
                    }
                }
            }, 5000L, null, this.f37637e, g());
            str3 = str17;
            bundle = bundle3;
        } else {
            j11 = j10;
            z11 = false;
            final String str18 = str2;
            futureH = h(new Callable() { // from class: s6.s
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Bundle bundleC;
                    InterfaceC4760f interfaceC4760f;
                    b bVar7 = this.f75302a;
                    String str19 = str7;
                    String str110 = str18;
                    bVar7.getClass();
                    try {
                        synchronized (bVar7.f37633a) {
                            interfaceC4760f = bVar7.f37641i;
                        }
                        return interfaceC4760f == null ? C.c(i.f37737j, A2.SERVICE_RESET_TO_NULL) : interfaceC4760f.w3(bVar7.f37639g.getPackageName(), str19, str110);
                    } catch (DeadObjectException e16) {
                        d dVar15 = i.f37737j;
                        A2 a110 = A2.LAUNCH_BILLING_FLOW_EXCEPTION;
                        String strA = O.a(e16);
                        bundleC = C.c(dVar15, a110);
                        if (strA != null) {
                            bundleC.putString("ADDITIONAL_LOG_DETAILS", strA);
                        }
                        return bundleC;
                    } catch (Exception e17) {
                        d dVar16 = i.f37735h;
                        A2 a25 = A2.LAUNCH_BILLING_FLOW_EXCEPTION;
                        String strA2 = O.a(e17);
                        bundleC = C.c(dVar16, a25);
                        if (strA2 != null) {
                            bundleC.putString("ADDITIONAL_LOG_DETAILS", strA2);
                        }
                        return bundleC;
                    }
                }
            }, 5000L, null, this.f37637e, g());
            str3 = str18;
        }
        if (futureH == null) {
            A2 a110 = A2.MISSING_RESULT_FROM_EXECUTE_ASYNC;
            d dVar15 = i.f37730c;
            x(a110, dVar15, j11, z11);
            K(dVar15);
            return dVar15;
        }
        z12 = z11;
        j12 = j11;
        bundle2 = (Bundle) futureH.get(5000L, TimeUnit.MILLISECONDS);
        iA = C.a("BillingClient", bundle2);
        strF = C.f("BillingClient", bundle2);
        if (iA != 0) {
            Intent intent3 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
            intent3.putExtra("BUY_INTENT", (PendingIntent) bundle2.getParcelable("BUY_INTENT"));
            intent3.putExtra("billingClientTransactionId", j12);
            intent3.putExtra("wasServiceAutoReconnected", z12);
            activity.startActivity(intent3);
            return i.f37736i;
        }
        Bi.e.m(iA, "Unable to buy item, Error response code: ");
        Log.isLoggable("BillingClient", 5);
        d dVarA4 = i.a(iA, strF);
        if (bundle2 != null) {
            a2E = A2.REASON_UNSPECIFIED;
        } else if (obj instanceof Integer) {
            a2E = A2.e(((Integer) obj).intValue());
        } else {
            Log.isLoggable("BillingClient", 5);
            a2E = A2.REASON_UNSPECIFIED;
        }
        if (a2E == A2.REASON_UNSPECIFIED) {
            a2E = A2.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
        }
        A2 a25 = a2E;
        if (bundle2 == null) {
            string = null;
        } else {
            string = bundle2.getString("ADDITIONAL_LOG_DETAILS");
        }
        y(a25, dVarA4, string, j12, z12);
        K(dVarA4);
        return dVarA4;
    }

    @Override // com.android.billingclient.api.a
    public void d(final f fVar, final InterfaceC6266j interfaceC6266j) {
        if (h(new Callable() { // from class: s6.v
            @Override // java.util.concurrent.Callable
            public final Object call() {
                G g10;
                InterfaceC4760f interfaceC4760f;
                int i10 = 0;
                int i11 = 1;
                b bVar = this.f75310a;
                InterfaceC6266j interfaceC6266j2 = interfaceC6266j;
                f fVar2 = fVar;
                Exception exc = null;
                if (!bVar.I(C1149a.f5512c)) {
                    A2 a10 = A2.SERVICE_CONNECTION_NOT_READY;
                    d dVar = i.f37737j;
                    bVar.u(7, dVar, a10);
                    A a11 = com.google.android.gms.internal.play_billing.D.f53943b;
                    J j10 = J.f53966e;
                    interfaceC6266j2.onProductDetailsResponse(dVar, new C6271o(j10, j10));
                    return null;
                }
                if (!bVar.f37652u) {
                    int i12 = C.f53942a;
                    Log.isLoggable("BillingClient", 5);
                    A2 a12 = A2.PRODUCT_DETAILS_NOT_SUPPORTED;
                    d dVar2 = i.f37745s;
                    bVar.u(7, dVar2, a12);
                    A a13 = com.google.android.gms.internal.play_billing.D.f53943b;
                    J j11 = J.f53966e;
                    interfaceC6266j2.onProductDetailsResponse(dVar2, new C6271o(j11, j11));
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String str = ((f.b) fVar2.f37708a.get(0)).f37711b;
                com.google.android.gms.internal.play_billing.D d10 = fVar2.f37708a;
                int size = d10.size();
                int i13 = 0;
                while (i13 < size) {
                    int i14 = i13 + 20;
                    ArrayList<f.b> arrayList3 = new ArrayList(d10.subList(i13, i14 > size ? size : i14));
                    ArrayList<String> arrayList4 = new ArrayList<>();
                    int size2 = arrayList3.size();
                    for (int i15 = i10; i15 < size2; i15 += i11) {
                        arrayList4.add(((f.b) arrayList3.get(i15)).f37710a);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
                    bundle.putString("playBillingLibraryVersion", bVar.f37635c);
                    try {
                        synchronized (bVar.f37633a) {
                            interfaceC4760f = bVar.f37641i;
                        }
                        if (interfaceC4760f == null) {
                            g10 = bVar.j(i.f37737j, A2.SERVICE_RESET_TO_NULL, exc);
                        } else {
                            if (bVar.w) {
                                bVar.f37628D.getClass();
                            }
                            bVar.m();
                            bVar.m();
                            bVar.m();
                            bVar.m();
                            int i16 = i11;
                            com.google.android.gms.internal.play_billing.D d11 = d10;
                            Bundle bundleX3 = interfaceC4760f.x3(i11 != bVar.f37654x ? 17 : 20, bVar.f37639g.getPackageName(), str, bundle, C.d(bVar.f37636d, arrayList3, new b0(10), bVar.f37631G.longValue()));
                            if (bundleX3 == null) {
                                g10 = bVar.j(i.f37723B, A2.NULL_BUNDLE_FROM_GET_SKU_DETAILS_SERVICE_CALL, null);
                            } else if (bundleX3.containsKey("DETAILS_LIST")) {
                                ArrayList<String> stringArrayList = bundleX3.getStringArrayList("DETAILS_LIST");
                                if (stringArrayList == null) {
                                    g10 = bVar.j(i.f37723B, A2.NULL_DETAILS_LIST_IN_GET_SKU_DETAILS_RESPONSE, null);
                                } else {
                                    ArrayList arrayList5 = new ArrayList();
                                    int size3 = stringArrayList.size();
                                    for (int i17 = 0; i17 < size3; i17++) {
                                        try {
                                            e eVar = new e(stringArrayList.get(i17));
                                            C.g("BillingClient", "Got product details: ".concat(eVar.toString()));
                                            arrayList5.add(eVar);
                                        } catch (JSONException e10) {
                                            g10 = bVar.j(i.a(6, "Error trying to decode SkuDetails."), A2.ERROR_DECODING_SKU_DETAILS, e10);
                                        }
                                    }
                                    ArrayList<String> stringArrayList2 = bundleX3.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                                    new ArrayList();
                                    try {
                                        ArrayList arrayList6 = new ArrayList();
                                        if (stringArrayList2 == null) {
                                            for (f.b bVar2 : arrayList3) {
                                                Iterator it = arrayList5.iterator();
                                                while (true) {
                                                    if (!it.hasNext()) {
                                                        arrayList6.add(new C6273q(new JSONObject().put("productId", bVar2.f37710a).put("type", bVar2.f37711b).put(AMSException.ErrorStatusCode, 0).toString()));
                                                        break;
                                                    }
                                                    e eVar2 = (e) it.next();
                                                    if (bVar2.f37710a.equals(eVar2.f37680c) && bVar2.f37711b.equals(eVar2.f37681d)) {
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            Iterator<String> it2 = stringArrayList2.iterator();
                                            while (it2.hasNext()) {
                                                C6273q c6273q = new C6273q(it2.next());
                                                C.g("BillingClient", "Got unfetchedProduct: ".concat(c6273q.toString()));
                                                arrayList6.add(c6273q);
                                            }
                                        }
                                        arrayList.addAll(arrayList5);
                                        arrayList2.addAll(arrayList6);
                                        i13 = i14;
                                        i11 = i16;
                                        d10 = d11;
                                        i10 = 0;
                                        exc = null;
                                    } catch (JSONException e11) {
                                        g10 = bVar.j(i.a(6, "Error trying to decode SkuDetails."), A2.ERROR_DECODING_SKU_DETAILS, e11);
                                    }
                                }
                            } else {
                                int iA = C.a("BillingClient", bundleX3);
                                String strF = C.f("BillingClient", bundleX3);
                                if (iA != 0) {
                                    d dVarA = i.a(iA, strF);
                                    A2 a14 = A2.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
                                    Bi.e.m(iA, "getSkuDetails() failed for queryProductDetailsAsync. Response code: ");
                                    g10 = bVar.j(dVarA, a14, null);
                                } else {
                                    g10 = bVar.j(i.a(6, strF), A2.MISSING_DETAILS_LIST_IN_GET_SKU_DETAILS_RESPONSE, null);
                                }
                            }
                        }
                    } catch (DeadObjectException e12) {
                        g10 = bVar.j(i.f37737j, A2.GET_SKU_DETAILS_SERVICE_CALL_EXCEPTION, e12);
                    } catch (Exception e13) {
                        g10 = bVar.j(i.f37735h, A2.GET_SKU_DETAILS_SERVICE_CALL_EXCEPTION, e13);
                    }
                    interfaceC6266j2.onProductDetailsResponse(i.a(g10.f75247c, g10.f75248d), new C6271o(g10.f75245a, g10.f75246b));
                    return null;
                }
                g10 = new G(0, "", arrayList, arrayList2);
                interfaceC6266j2.onProductDetailsResponse(i.a(g10.f75247c, g10.f75248d), new C6271o(g10.f75245a, g10.f75246b));
                return null;
            }
        }, 30000L, new Runnable() { // from class: s6.w
            @Override // java.lang.Runnable
            public final void run() {
                A2 a10 = A2.EXECUTE_ASYNC_TIMEOUT;
                d dVar = i.f37738k;
                this.f75313a.u(7, dVar, a10);
                A a11 = com.google.android.gms.internal.play_billing.D.f53943b;
                J j10 = J.f53966e;
                interfaceC6266j.onProductDetailsResponse(dVar, new C6271o(j10, j10));
            }
        }, i(), g()) == null) {
            d dVarL = l();
            u(7, dVarL, A2.MISSING_RESULT_FROM_EXECUTE_ASYNC);
            A a10 = com.google.android.gms.internal.play_billing.D.f53943b;
            J j10 = J.f53966e;
            interfaceC6266j.onProductDetailsResponse(dVarL, new C6271o(j10, j10));
        }
    }

    @Override // com.android.billingclient.api.a
    public final void e(C6272p c6272p, InterfaceC6269m interfaceC6269m) {
        if (h(new CallableC6281z(this, interfaceC6269m, c6272p.f75291a), 30000L, new N1(this, interfaceC6269m), i(), g()) == null) {
            d dVarL = l();
            u(9, dVarL, A2.MISSING_RESULT_FROM_EXECUTE_ASYNC);
            A a10 = com.google.android.gms.internal.play_billing.D.f53943b;
            interfaceC6269m.onQueryPurchasesResponse(dVarL, J.f53966e);
        }
    }

    @Override // com.android.billingclient.api.a
    public void f(InterfaceC6260d interfaceC6260d) {
        F(interfaceC6260d);
    }

    public final synchronized ExecutorService g() {
        try {
            if (this.f37630F == null) {
                this.f37630F = Executors.newFixedThreadPool(C.f53942a, new ThreadFactoryC6280y(this));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f37630F;
    }

    public final Handler i() {
        return Looper.myLooper() == null ? this.f37637e : new Handler(Looper.myLooper());
    }

    public final p377s6.G j(d dVar, A2 a10, Exception exc) {
        C.h("BillingClient");
        w(a10, 7, dVar, O.a(exc));
        return new p377s6.G(dVar.f37672a, dVar.f37674c, new ArrayList(), new ArrayList());
    }

    public final d k() {
        C.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        C4830w2 c4830w2U = C4834x2.u();
        c4830w2U.e();
        C4834x2.t((C4834x2) c4830w2U.f54127b, 6);
        j3 j3VarT = k3.t();
        j3VarT.e();
        k3.y((k3) j3VarT.f54127b);
        j3VarT.g(false);
        j3VarT.h();
        c4830w2U.e();
        C4834x2.z((C4834x2) c4830w2U.f54127b, (k3) j3VarT.b());
        C((C4834x2) c4830w2U.b());
        return i.f37736i;
    }

    public final d l() {
        int[] iArr = {0, 3};
        synchronized (this.f37633a) {
            for (int i10 = 0; i10 < 2; i10++) {
                if (this.f37634b == iArr[i10]) {
                    return i.f37737j;
                }
            }
            return i.f37735h;
        }
    }

    public final void m() {
        if (TextUtils.isEmpty(null)) {
            this.f37639g.getPackageName();
        }
    }

    public final void o(InterfaceC6259c interfaceC6259c, d dVar, A2 a10, Exception exc) {
        C.h("BillingClient");
        w(a10, 3, dVar, O.a(exc));
        interfaceC6259c.onAcknowledgePurchaseResponse(dVar);
    }

    public final C1671w s(d dVar, A2 a10, Exception exc) {
        w(a10, 9, dVar, O.a(exc));
        C.h("BillingClient");
        return new C1671w(dVar, (ArrayList) null);
    }

    public final void t(int i10, d dVar, A2 a10) {
        C4834x2 c4834x2 = null;
        C4822u2 c4822u2 = null;
        if (dVar.f37672a == 0) {
            int i11 = O.f75262a;
            try {
                C4830w2 c4830w2U = C4834x2.u();
                c4830w2U.e();
                C4834x2.t((C4834x2) c4830w2U.f54127b, 5);
                O2 o2T = Q2.t();
                o2T.e();
                Q2.u((Q2) o2T.f54127b, i10);
                Q2 q2 = (Q2) o2T.b();
                c4830w2U.e();
                C4834x2.x((C4834x2) c4830w2U.f54127b, q2);
                c4834x2 = (C4834x2) c4830w2U.b();
            } catch (Exception unused) {
                C.h("BillingLogger");
            }
            C(c4834x2);
            return;
        }
        int i12 = O.f75262a;
        try {
            C4818t2 c4818t2W = C4822u2.w();
            C4838y2 c4838y2U = B2.u();
            c4838y2U.h(dVar.f37672a);
            String str = dVar.f37674c;
            c4838y2U.e();
            B2.w((B2) c4838y2U.f54127b, str);
            c4838y2U.g(a10);
            c4818t2W.g(c4838y2U);
            c4818t2W.i(5);
            O2 o2T2 = Q2.t();
            o2T2.e();
            Q2.u((Q2) o2T2.f54127b, i10);
            Q2 q10 = (Q2) o2T2.b();
            c4818t2W.e();
            C4822u2.B((C4822u2) c4818t2W.f54127b, q10);
            c4822u2 = (C4822u2) c4818t2W.b();
        } catch (Exception unused2) {
            C.h("BillingLogger");
        }
        B(c4822u2);
    }

    public final void u(int i10, d dVar, A2 a10) {
        try {
            int i11 = O.f75262a;
            B(O.b(a10, i10, dVar, null, F2.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable unused) {
            C.h("BillingClient");
        }
    }

    public final void v(A2 a10, d dVar, long j10) {
        try {
            int i10 = O.f75262a;
            try {
                this.f37640h.c(O.b(a10, 2, dVar, null, F2.BROADCAST_ACTION_UNSPECIFIED), this.f37644m, j10);
            } catch (Throwable unused) {
                C.h("BillingClient");
            }
        } catch (Throwable unused2) {
            C.h("BillingClient");
        }
    }

    public final void w(A2 a10, int i10, d dVar, String str) {
        try {
            int i11 = O.f75262a;
            B(O.b(a10, i10, dVar, str, F2.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable unused) {
            C.h("BillingClient");
        }
    }

    public final void x(A2 a10, d dVar, long j10, boolean z10) {
        try {
            int i10 = O.f75262a;
            try {
                this.f37640h.e(O.b(a10, 2, dVar, null, F2.BROADCAST_ACTION_UNSPECIFIED), this.f37644m, j10, z10);
            } catch (Throwable unused) {
                C.h("BillingClient");
            }
        } catch (Throwable unused2) {
            C.h("BillingClient");
        }
    }

    public final void y(A2 a10, d dVar, String str, long j10, boolean z10) {
        try {
            int i10 = O.f75262a;
            try {
                this.f37640h.e(O.b(a10, 2, dVar, str, F2.BROADCAST_ACTION_UNSPECIFIED), this.f37644m, j10, z10);
            } catch (Throwable unused) {
                C.h("BillingClient");
            }
        } catch (Throwable unused2) {
            C.h("BillingClient");
        }
    }

    public final void z(InterfaceC6262f interfaceC6262f, d dVar, A2 a10, Exception exc) {
        C.h("BillingClient");
        w(a10, 13, dVar, O.a(exc));
        interfaceC6262f.onBillingConfigResponse(dVar, null);
    }

    public b(Bh.b bVar, Context context, a.C0456a c0456a) {
        int i10 = H.f53957c;
        this.f37629E = P.f54002k;
        long jNextLong = new Random().nextLong();
        this.f37631G = Long.valueOf(jNextLong);
        this.f37632H = C4804q.f54156a;
        this.f37635c = "9.1.0";
        String strN = n();
        this.f37636d = strN;
        this.f37639g = context.getApplicationContext();
        K2 k2D = L2.D();
        k2D.n();
        if (strN != null) {
            k2D.e();
            L2.C((L2) k2D.f54127b, strN);
        }
        k2D.l(this.f37639g.getPackageName());
        k2D.e();
        L2.H((L2) k2D.f54127b, jNextLong);
        c0456a.getClass();
        k2D.e();
        L2.A((L2) k2D.f54127b);
        k2D.g(Build.VERSION.SDK_INT);
        k2D.j();
        r(k2D, context);
        try {
            k2D.h(this.f37639g.getPackageManager().getPackageInfo(this.f37639g.getPackageName(), 0).versionCode);
        } catch (Throwable unused) {
            C.h("BillingClient");
        }
        this.f37640h = new T(this.f37639g, (L2) k2D.b());
        int i11 = C.f53942a;
        Log.isLoggable("BillingClient", 5);
        this.f37638f = new a0(this.f37639g, null, this.f37640h);
        this.f37628D = bVar;
        this.f37639g.getPackageName();
    }
}
