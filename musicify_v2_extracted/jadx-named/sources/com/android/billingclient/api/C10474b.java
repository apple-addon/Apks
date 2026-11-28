package com.android.billingclient.api;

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
import com.android.billingclient.api.C10474b;
import com.android.billingclient.api.C10476d;
import com.android.billingclient.api.C10477e;
import com.android.billingclient.api.C10478f;
import com.android.billingclient.api.C10481i;
import com.apple.mediaservices.amskit.AMSException;
import com.google.android.gms.internal.play_billing.AbstractC17311D;
import com.google.android.gms.internal.play_billing.AbstractC17327H;
import com.google.android.gms.internal.play_billing.AbstractC17508w;
import com.google.android.gms.internal.play_billing.C17299A;
import com.google.android.gms.internal.play_billing.C17300A0;
import com.google.android.gms.internal.play_billing.C17306B2;
import com.google.android.gms.internal.play_billing.C17307C;
import com.google.android.gms.internal.play_billing.C17335J;
import com.google.android.gms.internal.play_billing.C17342K2;
import com.google.android.gms.internal.play_billing.C17346L2;
import com.google.android.gms.internal.play_billing.C17358O2;
import com.google.android.gms.internal.play_billing.C17359P;
import com.google.android.gms.internal.play_billing.C17366Q2;
import com.google.android.gms.internal.play_billing.C17451j3;
import com.google.android.gms.internal.play_billing.C17456k3;
import com.google.android.gms.internal.play_billing.C17482q;
import com.google.android.gms.internal.play_billing.C17496t;
import com.google.android.gms.internal.play_billing.C17499t2;
import com.google.android.gms.internal.play_billing.C17503u2;
import com.google.android.gms.internal.play_billing.C17511w2;
import com.google.android.gms.internal.play_billing.C17515x2;
import com.google.android.gms.internal.play_billing.C17519y2;
import com.google.android.gms.internal.play_billing.C17521z0;
import com.google.android.gms.internal.play_billing.EnumC17302A2;
import com.google.android.gms.internal.play_billing.EnumC17322F2;
import com.google.android.gms.internal.play_billing.InterfaceC17427f;
import ge.RunnableC18726G;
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
import p039Bh.C0404b;
import p040Bi.C0414e;
import p149Gj.C1710a;
import p279N5.C3874b0;
import p279N5.C3909w;
import p371Re.RunnableC5180N1;
import p371Re.RunnableC5318m3;
import p371Re.RunnableC5336p3;
import p868s6.C23037G;
import p868s6.C23045O;
import p868s6.C23049T;
import p868s6.C23053X;
import p868s6.C23055Z;
import p868s6.C23057a0;
import p868s6.C23058b;
import p868s6.C23071o;
import p868s6.C23072p;
import p868s6.CallableC23082z;
import p868s6.InterfaceC23059c;
import p868s6.InterfaceC23060d;
import p868s6.InterfaceC23062f;
import p868s6.InterfaceC23066j;
import p868s6.InterfaceC23069m;
import p868s6.InterfaceC23070n;
import p868s6.ServiceConnectionC23034D;
import p868s6.ThreadFactoryC23081y;

/* JADX INFO: renamed from: com.android.billingclient.api.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C10474b extends AbstractC10473a {

    /* JADX INFO: renamed from: A */
    public boolean f38214A;

    /* JADX INFO: renamed from: B */
    public boolean f38215B;

    /* JADX INFO: renamed from: C */
    public boolean f38216C;

    /* JADX INFO: renamed from: D */
    public final C0404b f38217D;

    /* JADX INFO: renamed from: E */
    public AbstractC17327H f38218E;

    /* JADX INFO: renamed from: F */
    public ExecutorService f38219F;

    /* JADX INFO: renamed from: G */
    public final Long f38220G;

    /* JADX INFO: renamed from: H */
    public final AbstractC17508w f38221H;

    /* JADX INFO: renamed from: c */
    public final String f38224c;

    /* JADX INFO: renamed from: d */
    public final String f38225d;

    /* JADX INFO: renamed from: f */
    public volatile C23057a0 f38227f;

    /* JADX INFO: renamed from: g */
    public final Context f38228g;

    /* JADX INFO: renamed from: h */
    public final C23049T f38229h;

    /* JADX INFO: renamed from: i */
    public volatile InterfaceC17427f f38230i;

    /* JADX INFO: renamed from: j */
    public volatile ServiceConnectionC23034D f38231j;

    /* JADX INFO: renamed from: k */
    public boolean f38232k;

    /* JADX INFO: renamed from: l */
    public boolean f38233l;

    /* JADX INFO: renamed from: n */
    public boolean f38235n;

    /* JADX INFO: renamed from: o */
    public boolean f38236o;

    /* JADX INFO: renamed from: p */
    public boolean f38237p;

    /* JADX INFO: renamed from: q */
    public boolean f38238q;

    /* JADX INFO: renamed from: r */
    public boolean f38239r;

    /* JADX INFO: renamed from: s */
    public boolean f38240s;

    /* JADX INFO: renamed from: t */
    public boolean f38241t;

    /* JADX INFO: renamed from: u */
    public boolean f38242u;

    /* JADX INFO: renamed from: v */
    public boolean f38243v;

    /* JADX INFO: renamed from: w */
    public boolean f38244w;

    /* JADX INFO: renamed from: x */
    public boolean f38245x;

    /* JADX INFO: renamed from: y */
    public boolean f38246y;

    /* JADX INFO: renamed from: z */
    public boolean f38247z;

    /* JADX INFO: renamed from: a */
    public final Object f38222a = new Object();

    /* JADX INFO: renamed from: b */
    public volatile int f38223b = 0;

    /* JADX INFO: renamed from: e */
    public final Handler f38226e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: m */
    public int f38234m = 0;

    public C10474b(C0404b c0404b, Context context, InterfaceC23070n interfaceC23070n, AbstractC10473a.a aVar) {
        int i10 = AbstractC17327H.f55402c;
        this.f38218E = C17359P.f55447k;
        long jNextLong = new Random().nextLong();
        this.f38220G = Long.valueOf(jNextLong);
        this.f38221H = C17482q.f55601a;
        this.f38224c = "9.1.0";
        String strM15006n = m15006n();
        this.f38225d = strM15006n;
        this.f38228g = context.getApplicationContext();
        C17342K2 c17342k2M21853D = C17346L2.m21853D();
        c17342k2M21853D.m21843n();
        if (strM15006n != null) {
            c17342k2M21853D.m22112e();
            C17346L2.m21852C((C17346L2) c17342k2M21853D.f55572b, strM15006n);
        }
        c17342k2M21853D.m21842l(this.f38228g.getPackageName());
        c17342k2M21853D.m22112e();
        C17346L2.m21857H((C17346L2) c17342k2M21853D.f55572b, jNextLong);
        aVar.getClass();
        c17342k2M21853D.m22112e();
        C17346L2.m21850A((C17346L2) c17342k2M21853D.f55572b);
        c17342k2M21853D.m21838g(Build.VERSION.SDK_INT);
        c17342k2M21853D.m21841j();
        m15009r(c17342k2M21853D, context);
        try {
            c17342k2M21853D.m21839h(this.f38228g.getPackageManager().getPackageInfo(this.f38228g.getPackageName(), 0).versionCode);
        } catch (Throwable unused) {
            C17307C.m21795h("BillingClient");
        }
        this.f38229h = new C23049T(this.f38228g, (C17346L2) c17342k2M21853D.m22110b());
        if (interfaceC23070n == null) {
            int i11 = C17307C.f55387a;
            Log.isLoggable("BillingClient", 5);
        }
        this.f38227f = new C23057a0(this.f38228g, interfaceC23070n, this.f38229h);
        this.f38217D = c0404b;
        this.f38228g.getPackageName();
    }

    /* JADX INFO: renamed from: h */
    public static Future m15005h(Callable callable, long j10, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future futureSubmit = executorService.submit(callable);
            handler.postDelayed(new RunnableC5336p3(futureSubmit, runnable), (long) (j10 * 0.95d));
            return futureSubmit;
        } catch (Exception unused) {
            C17307C.m21795h("BillingClient");
            return null;
        }
    }

    @SuppressLint({"PrivateApi"})
    /* JADX INFO: renamed from: n */
    public static String m15006n() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: p */
    public static /* bridge */ /* synthetic */ void m15007p(C10474b c10474b, int i10) {
        c10474b.f38234m = i10;
        c10474b.f38216C = i10 >= 28;
        c10474b.f38215B = i10 >= 26;
        c10474b.f38214A = i10 >= 24;
        c10474b.f38247z = i10 >= 23;
        c10474b.f38246y = i10 >= 21;
        c10474b.f38245x = i10 >= 20;
        c10474b.f38244w = i10 >= 19;
        c10474b.f38243v = i10 >= 18;
        c10474b.f38242u = i10 >= 17;
        c10474b.f38241t = i10 >= 16;
        c10474b.f38240s = i10 >= 15;
        c10474b.f38239r = i10 >= 14;
        c10474b.f38238q = i10 >= 12;
        c10474b.f38237p = i10 >= 9;
        c10474b.f38236o = i10 >= 8;
        c10474b.f38235n = i10 >= 6;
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
    /* JADX INFO: renamed from: q */
    public static void m15008q(C10474b c10474b, int i10) {
        if (i10 != 0) {
            c10474b.m15014E(0);
            return;
        }
        synchronized (c10474b.f38222a) {
            try {
                if (c10474b.f38223b == 3) {
                    return;
                }
                c10474b.m15014E(2);
                C23057a0 c23057a0 = c10474b.f38227f != null ? c10474b.f38227f : null;
                if (c23057a0 != null) {
                    boolean z10 = c10474b.f38246y;
                    IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                    IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                    intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                    c23057a0.f77009f = z10;
                    C23055Z c23055z = c23057a0.f77008e;
                    Context context = c23057a0.f77004a;
                    c23055z.m29388a(context, intentFilter2);
                    if (!c23057a0.f77009f) {
                        c23057a0.f77007d.m29388a(context, intentFilter);
                        return;
                    }
                    C23055Z c23055z2 = c23057a0.f77007d;
                    synchronized (c23055z2) {
                        try {
                            if (c23055z2.f76999a) {
                                return;
                            }
                            if (Build.VERSION.SDK_INT >= 33) {
                                context.registerReceiver(c23055z2, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != c23055z2.f77000b ? 4 : 2);
                            } else {
                                context.registerReceiver(c23055z2, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                            }
                            c23055z2.f76999a = true;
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

    /* JADX INFO: renamed from: r */
    public static final void m15009r(C17342K2 c17342k2, Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                int i10 = (int) (memoryInfo.totalMem / 1048576);
                c17342k2.m22112e();
                C17346L2.m21865z((C17346L2) c17342k2.f55572b, i10);
                String str = Build.BRAND;
                c17342k2.m22112e();
                C17346L2.m21861v((C17346L2) c17342k2.f55572b);
                String str2 = Build.MODEL;
                c17342k2.m22112e();
                C17346L2.m21864y((C17346L2) c17342k2.f55572b);
                String str3 = Build.MANUFACTURER;
                c17342k2.m22112e();
                C17346L2.m21863x((C17346L2) c17342k2.f55572b);
                String str4 = Build.FINGERPRINT;
                c17342k2.m22112e();
                C17346L2.m21862w((C17346L2) c17342k2.f55572b);
            }
        } catch (RuntimeException unused) {
            C17307C.m21795h("BillingClient");
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m15010A(int i10, EnumC17302A2 enumC17302A2, Exception exc) {
        C17503u2 c17503u2;
        C17307C.m21795h("BillingClient");
        C23049T c23049t = this.f38229h;
        String strM29369a = C23045O.m29369a(exc);
        try {
            C17519y2 c17519y2M21782u = C17306B2.m21782u();
            c17519y2M21782u.m22181h(i10);
            if (enumC17302A2 != null) {
                c17519y2M21782u.m22180g(enumC17302A2);
            }
            if (strM29369a != null) {
                c17519y2M21782u.m22112e();
                C17306B2.m21783v((C17306B2) c17519y2M21782u.f55572b, strM29369a);
            }
            C17499t2 c17499t2M22164w = C17503u2.m22164w();
            c17499t2M22164w.m22154g(c17519y2M21782u);
            c17499t2M22164w.m22156i(30);
            c17503u2 = (C17503u2) c17499t2M22164w.m22110b();
        } catch (Throwable unused) {
            C17307C.m21795h("BillingLogger");
            c17503u2 = null;
        }
        c23049t.m29376a(c17503u2);
    }

    /* JADX INFO: renamed from: B */
    public final void m15011B(C17503u2 c17503u2) {
        try {
            this.f38229h.m29377b(c17503u2, this.f38234m);
        } catch (Throwable unused) {
            C17307C.m21795h("BillingClient");
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m15012C(C17515x2 c17515x2) {
        try {
            C23049T c23049t = this.f38229h;
            int i10 = this.f38234m;
            c23049t.getClass();
            try {
                C17342K2 c17342k2 = (C17342K2) c23049t.f76992b.m22136l();
                c17342k2.m22112e();
                C17346L2.m21856G((C17346L2) c17342k2.f55572b, i10);
                C17346L2 c17346l2 = (C17346L2) c17342k2.m22110b();
                c23049t.f76992b = c17346l2;
                try {
                    c23049t.m29385j(c17515x2, c17346l2);
                } catch (Throwable unused) {
                    C17307C.m21795h("BillingLogger");
                }
            } catch (Throwable unused2) {
                C17307C.m21795h("BillingLogger");
            }
        } catch (Throwable unused3) {
            C17307C.m21795h("BillingClient");
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m15013D(C10476d c10476d, EnumC17302A2 enumC17302A2) {
        try {
            int i10 = C23045O.f76990a;
            C17499t2 c17499t2 = (C17499t2) C23045O.m29370b(enumC17302A2, 6, c10476d, null, EnumC17322F2.BROADCAST_ACTION_UNSPECIFIED).m22136l();
            C17451j3 c17451j3M22104t = C17456k3.m22104t();
            c17451j3M22104t.m22086g(false);
            c17451j3M22104t.m22087h();
            c17499t2.m22155h(c17451j3M22104t);
            m15011B((C17503u2) c17499t2.m22110b());
        } catch (Throwable unused) {
            C17307C.m21795h("BillingClient");
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m15014E(int i10) {
        String str;
        String str2;
        synchronized (this.f38222a) {
            try {
                if (this.f38223b == 3) {
                    return;
                }
                int i11 = this.f38223b;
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
                C17307C.m21794g("BillingClient", "Setting clientState from " + str + " to " + str2);
                this.f38223b = i10;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m15015F(InterfaceC23060d interfaceC23060d) {
        EnumC17302A2 enumC17302A2;
        C10476d c10476dM15024k;
        C10476d c10476d;
        synchronized (this.f38222a) {
            try {
                if (m15019J()) {
                    c10476dM15024k = m15024k();
                } else {
                    if (this.f38223b == 1) {
                        int i10 = C17307C.f55387a;
                        Log.isLoggable("BillingClient", 5);
                        EnumC17302A2 enumC17302A3 = EnumC17302A2.BILLING_CLIENT_CONNECTING;
                        c10476d = C10481i.f38322d;
                        m15013D(c10476d, enumC17302A3);
                    } else if (this.f38223b == 3) {
                        int i11 = C17307C.f55387a;
                        Log.isLoggable("BillingClient", 5);
                        EnumC17302A2 enumC17302A4 = EnumC17302A2.BILLING_CLIENT_CLOSED;
                        c10476d = C10481i.f38328j;
                        m15013D(c10476d, enumC17302A4);
                    } else {
                        m15014E(1);
                        m15016G();
                        C17307C.m21794g("BillingClient", "Starting in-app billing setup.");
                        this.f38231j = new ServiceConnectionC23034D(this, interfaceC23060d);
                        ServiceConnectionC23034D serviceConnectionC23034D = this.f38231j;
                        synchronized (serviceConnectionC23034D.f76966d.f38222a) {
                            C17496t c17496t = serviceConnectionC23034D.f76964b;
                            c17496t.f55614c = 0L;
                            c17496t.f55613b = false;
                            c17496t.m22153a();
                        }
                        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                        intent.setPackage("com.android.vending");
                        List<ResolveInfo> listQueryIntentServices = this.f38228g.getPackageManager().queryIntentServices(intent, 0);
                        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                            enumC17302A2 = EnumC17302A2.INTENT_SERVICE_NOT_FOUND;
                        } else {
                            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                            if (serviceInfo != null) {
                                String str = serviceInfo.packageName;
                                String str2 = serviceInfo.name;
                                if (!Objects.equals(str, "com.android.vending") || str2 == null) {
                                    enumC17302A2 = EnumC17302A2.INVALID_PHONESKY_PACKAGE;
                                    Log.isLoggable("BillingClient", 5);
                                } else {
                                    ComponentName componentName = new ComponentName(str, str2);
                                    Intent intent2 = new Intent(intent);
                                    intent2.setComponent(componentName);
                                    intent2.putExtra("playBillingLibraryVersion", this.f38224c);
                                    synchronized (this.f38222a) {
                                        try {
                                            if (this.f38223b == 2) {
                                                c10476dM15024k = m15024k();
                                            } else if (this.f38223b != 1) {
                                                Log.isLoggable("BillingClient", 5);
                                                EnumC17302A2 enumC17302A5 = EnumC17302A2.BILLING_CLIENT_TRANSITIONED_OUT_OF_CONNECTING;
                                                c10476d = C10481i.f38328j;
                                                m15013D(c10476d, enumC17302A5);
                                            } else {
                                                ServiceConnectionC23034D serviceConnectionC23034D2 = this.f38231j;
                                                if (this.f38228g.bindService(intent2, serviceConnectionC23034D2, 1)) {
                                                    C17307C.m21794g("BillingClient", "Service was bonded successfully.");
                                                    c10476dM15024k = null;
                                                } else {
                                                    enumC17302A2 = EnumC17302A2.BILLING_SERVICE_BLOCKED;
                                                    Log.isLoggable("BillingClient", 5);
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                }
                            } else {
                                enumC17302A2 = EnumC17302A2.INVALID_PHONESKY_PACKAGE;
                                Log.isLoggable("BillingClient", 5);
                            }
                        }
                        m15014E(0);
                        C17307C.m21794g("BillingClient", "Billing service unavailable on device.");
                        C10476d c10476d2 = C10481i.f38320b;
                        m15013D(c10476d2, enumC17302A2);
                        c10476dM15024k = c10476d2;
                    }
                    c10476dM15024k = c10476d;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (c10476dM15024k != null) {
            interfaceC23060d.onBillingSetupFinished(c10476dM15024k);
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m15016G() {
        synchronized (this.f38222a) {
            if (this.f38231j != null) {
                try {
                    try {
                        this.f38228g.unbindService(this.f38231j);
                        this.f38230i = null;
                        this.f38231j = null;
                    } catch (Throwable th2) {
                        this.f38230i = null;
                        this.f38231j = null;
                        throw th2;
                    }
                } catch (Throwable unused) {
                    C17307C.m21795h("BillingClient");
                    this.f38230i = null;
                    this.f38231j = null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public final boolean m15017H() {
        try {
            C17307C.m21794g("BillingClient", "Already connected or not opted into auto reconnection.");
            C10476d c10476d = C10481i.f38327i;
            TimeUnit.MILLISECONDS.getClass();
            int i10 = c10476d.f38263a;
            if (i10 == 0) {
                C17307C.m21794g("BillingClient", "Reconnection succeeded with result: " + i10);
            } else {
                Log.isLoggable("BillingClient", 5);
            }
        } catch (Exception e10) {
            if (e10 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            C17307C.m21795h("BillingClient");
        }
        return m15019J();
    }

    /* JADX INFO: renamed from: I */
    public final boolean m15018I(long j10) {
        C10474b c10474b = this;
        AbstractC17508w abstractC17508w = c10474b.f38221H;
        if (abstractC17508w == null) {
            throw new NullPointerException("ticker");
        }
        long jMo22123a = abstractC17508w.mo22123a();
        int i10 = C1710a.f5559d;
        long jConvert = j10;
        int i11 = 1;
        while (i11 <= i10) {
            try {
                if (Math.max(0L, jConvert) <= 0) {
                    int i12 = C17307C.f55387a;
                    Log.isLoggable("BillingClient", 5);
                    return c10474b.m15019J();
                }
                C17307C.m21794g("BillingClient", "Already connected or not opted into auto reconnection.");
                C10476d c10476d = C10481i.f38327i;
                TimeUnit.MILLISECONDS.getClass();
                int i13 = c10476d.f38263a;
                if (i13 == 0) {
                    C17307C.m21794g("BillingClient", "Reconnection succeeded with result: " + i13);
                    return c10474b.m15019J();
                }
                Log.isLoggable("BillingClient", 5);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                long jMo22123a2 = (abstractC17508w.mo22123a() - jMo22123a) + 0;
                TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
                jConvert = j10 - timeUnit.convert(jMo22123a2, timeUnit2);
                long jPow = ((long) Math.pow(2.0d, i11 - 1)) * 1000;
                if (jConvert < jPow) {
                    Log.isLoggable("BillingClient", 5);
                    return m15019J();
                }
                if (i11 < i10 && jPow > 0) {
                    try {
                        Thread.sleep(jPow);
                        jConvert = j10 - timeUnit.convert((abstractC17508w.mo22123a() - jMo22123a) + 0, timeUnit2);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        C17307C.m21795h("BillingClient");
                    }
                }
                i11++;
                c10474b = this;
            } catch (Exception e10) {
                if (e10 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                C17307C.m21795h("BillingClient");
            }
        }
        int i14 = C17307C.f55387a;
        Log.isLoggable("BillingClient", 5);
        return m15019J();
    }

    /* JADX INFO: renamed from: J */
    public final boolean m15019J() {
        boolean z10;
        synchronized (this.f38222a) {
            try {
                z10 = false;
                if (this.f38223b == 2 && this.f38230i != null && this.f38231j != null) {
                    z10 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: K */
    public final void m15020K(C10476d c10476d) {
        if (Thread.interrupted()) {
            return;
        }
        this.f38226e.post(new RunnableC18726G(this, c10476d));
    }

    @Override // com.android.billingclient.api.AbstractC10473a
    /* JADX INFO: renamed from: a */
    public void mo14997a(final C23058b c23058b, final InterfaceC23059c interfaceC23059c) {
        if (m15005h(new Callable() { // from class: s6.t
            @Override // java.util.concurrent.Callable
            public final Object call() {
                InterfaceC17427f interfaceC17427f;
                C10474b c10474b = this.f77033a;
                InterfaceC23059c interfaceC23059c2 = interfaceC23059c;
                C23058b c23058b2 = c23058b;
                c10474b.getClass();
                try {
                    if (!c10474b.m15018I(C1710a.f5558c)) {
                        EnumC17302A2 enumC17302A2 = EnumC17302A2.SERVICE_CONNECTION_NOT_READY;
                        C10476d c10476d = C10481i.f38328j;
                        c10474b.m15030u(3, c10476d, enumC17302A2);
                        interfaceC23059c2.onAcknowledgePurchaseResponse(c10476d);
                        return null;
                    }
                    if (TextUtils.isEmpty(c23058b2.f77011a)) {
                        int i10 = C17307C.f55387a;
                        Log.isLoggable("BillingClient", 5);
                        EnumC17302A2 enumC17302A3 = EnumC17302A2.EMPTY_PURCHASE_TOKEN;
                        C10476d c10476d2 = C10481i.f38325g;
                        c10474b.m15030u(3, c10476d2, enumC17302A3);
                        interfaceC23059c2.onAcknowledgePurchaseResponse(c10476d2);
                        return null;
                    }
                    if (!c10474b.f38237p) {
                        EnumC17302A2 enumC17302A4 = EnumC17302A2.API_VERSION_NOT_V9;
                        C10476d c10476d3 = C10481i.f38319a;
                        c10474b.m15030u(3, c10476d3, enumC17302A4);
                        interfaceC23059c2.onAcknowledgePurchaseResponse(c10476d3);
                        return null;
                    }
                    synchronized (c10474b.f38222a) {
                        interfaceC17427f = c10474b.f38230i;
                    }
                    if (interfaceC17427f == null) {
                        c10474b.m15027o(interfaceC23059c2, C10481i.f38328j, EnumC17302A2.SERVICE_RESET_TO_NULL, null);
                        return null;
                    }
                    String packageName = c10474b.f38228g.getPackageName();
                    String str = c23058b2.f77011a;
                    String str2 = c10474b.f38225d;
                    long jLongValue = c10474b.f38220G.longValue();
                    int i11 = C17307C.f55387a;
                    Bundle bundle = new Bundle();
                    C17307C.m21789b(bundle, str2, jLongValue);
                    Bundle bundleMo22038P = interfaceC17427f.mo22038P(packageName, str, bundle);
                    interfaceC23059c2.onAcknowledgePurchaseResponse(C10481i.m15050a(C17307C.m21788a("BillingClient", bundleMo22038P), C17307C.m21793f("BillingClient", bundleMo22038P)));
                    return null;
                } catch (DeadObjectException e10) {
                    c10474b.m15027o(interfaceC23059c2, C10481i.f38328j, EnumC17302A2.ACKNOWLEDGE_PURCHASE_SERVICE_CALL_EXCEPTION, e10);
                    return null;
                } catch (Exception e11) {
                    c10474b.m15027o(interfaceC23059c2, C10481i.f38326h, EnumC17302A2.ACKNOWLEDGE_PURCHASE_SERVICE_CALL_EXCEPTION, e11);
                    return null;
                }
            }
        }, 30000L, new RunnableC5318m3(this, 2, interfaceC23059c), m15022i(), m15021g()) == null) {
            C10476d c10476dM15025l = m15025l();
            m15030u(3, c10476dM15025l, EnumC17302A2.MISSING_RESULT_FROM_EXECUTE_ASYNC);
            interfaceC23059c.onAcknowledgePurchaseResponse(c10476dM15025l);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0045 A[Catch: all -> 0x004c, TRY_LEAVE, TryCatch #4 {, blocks: (B:17:0x0041, B:19:0x0045), top: B:44:0x0041, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.android.billingclient.api.AbstractC10473a
    /* JADX INFO: renamed from: b */
    public void mo14998b() {
        ExecutorService executorService;
        try {
            int i10 = C23045O.f76990a;
            m15012C(C23045O.m29371c(12, EnumC17322F2.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable unused) {
            C17307C.m21795h("BillingClient");
        }
        synchronized (this.f38222a) {
            try {
                if (this.f38227f != null) {
                    C23057a0 c23057a0 = this.f38227f;
                    C23055Z c23055z = c23057a0.f77007d;
                    Context context = c23057a0.f77004a;
                    c23055z.m29389b(context);
                    c23057a0.f77008e.m29389b(context);
                    try {
                        C17307C.m21794g("BillingClient", "Unbinding from service.");
                        m15016G();
                    } catch (Throwable unused2) {
                        C17307C.m21795h("BillingClient");
                    }
                    try {
                        try {
                            synchronized (this) {
                                executorService = this.f38219F;
                                if (executorService != null) {
                                    executorService.shutdownNow();
                                    this.f38219F = null;
                                }
                            }
                        } catch (Throwable unused3) {
                            C17307C.m21795h("BillingClient");
                        }
                        m15014E(3);
                    } catch (Throwable th2) {
                        m15014E(3);
                        throw th2;
                    }
                } else {
                    C17307C.m21794g("BillingClient", "Unbinding from service.");
                    m15016G();
                    synchronized (this) {
                        executorService = this.f38219F;
                        if (executorService != null) {
                            executorService.shutdownNow();
                            this.f38219F = null;
                        }
                        m15014E(3);
                    }
                }
            } catch (Throwable unused4) {
                C17307C.m21795h("BillingClient");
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
    @Override // com.android.billingclient.api.AbstractC10473a
    /* JADX INFO: renamed from: c */
    public C10476d mo14999c(Activity activity, final C10475c c10475c) {
        String str;
        boolean z10;
        String str2;
        C10476d c10476dM15050a;
        ?? r10;
        C10476d c10476d;
        C10476d c10476dM15050a2;
        Bundle bundle;
        long j10;
        long j11;
        boolean z11;
        Future futureM15005h;
        String str3;
        ?? r11;
        ?? r12;
        ?? r13;
        ?? r14;
        boolean z12;
        long j12;
        Bundle bundle2;
        int iM21788a;
        String strM21793f;
        EnumC17302A2 enumC17302A2M21774e;
        String string;
        Object obj;
        boolean z13;
        final Bundle bundle3;
        int i10;
        String str4;
        ArrayList arrayList;
        C17299A c17299aListIterator;
        ArrayList<String> arrayList2;
        ArrayList<String> arrayList3;
        ArrayList<String> arrayList4;
        ArrayList<String> arrayList5;
        ArrayList<String> arrayList6;
        ArrayList<Integer> arrayList7;
        int i11;
        boolean z14;
        C10477e c10477e;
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
        if (this.f38227f == null || this.f38227f.f77005b == null) {
            EnumC17302A2 enumC17302A2 = EnumC17302A2.MISSING_LISTENER;
            C10476d c10476d2 = C10481i.f38317E;
            m15031v(enumC17302A2, c10476d2, jNextLong);
            return c10476d2;
        }
        c10475c.getClass();
        if (!m15017H()) {
            EnumC17302A2 enumC17302A3 = EnumC17302A2.SERVICE_CONNECTION_NOT_READY;
            C10476d c10476d3 = C10481i.f38328j;
            m15031v(enumC17302A3, c10476d3, jNextLong);
            m15020K(c10476d3);
            return c10476d3;
        }
        synchronized (this.f38222a) {
            try {
                if (this.f38231j != null) {
                    this.f38231j.getClass();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ArrayList arrayList12 = new ArrayList();
        arrayList12.addAll(c10475c.f38251d);
        AbstractC17311D abstractC17311D = c10475c.f38250c;
        Iterator it2 = arrayList12.iterator();
        C23053X c23053x = (C23053X) (it2.hasNext() ? it2.next() : null);
        C17299A c17299a = (C17299A) abstractC17311D.iterator();
        C10475c.b bVar = (C10475c.b) (c17299a.hasNext() ? c17299a.next() : null);
        if (c23053x != null) {
            throw null;
        }
        C10477e c10477e2 = bVar.f38254a;
        final String str7 = c10477e2.f38271c;
        String str8 = c10477e2.f38272d;
        if (str8.equals("subs") && !this.f38232k) {
            int i13 = C17307C.f55387a;
            Log.isLoggable("BillingClient", 5);
            EnumC17302A2 enumC17302A4 = EnumC17302A2.SUBSCRIPTIONS_NOT_SUPPORTED;
            C10476d c10476d4 = C10481i.f38330l;
            m15033x(enumC17302A4, c10476d4, jNextLong, false);
            m15020K(c10476d4);
            return c10476d4;
        }
        C10475c.c cVar = c10475c.f38249b;
        cVar.getClass();
        if (cVar.f38259b != 0 || c10475c.f38248a) {
            str = null;
            if (!this.f38235n) {
                int i14 = C17307C.f55387a;
                Log.isLoggable("BillingClient", 5);
                EnumC17302A2 enumC17302A5 = EnumC17302A2.EXTRA_PARAMS_NOT_SUPPORTED;
                C10476d c10476d5 = C10481i.f38324f;
                m15033x(enumC17302A5, c10476d5, jNextLong, false);
                m15020K(c10476d5);
                return c10476d5;
            }
        } else {
            AbstractC17311D abstractC17311D2 = c10475c.f38250c;
            if (abstractC17311D2 != null) {
                int size = abstractC17311D2.size();
                str = null;
                for (int i15 = 0; i15 < size; i15++) {
                    ((C10475c.b) abstractC17311D2.get(i15)).getClass();
                }
            } else {
                str = null;
            }
        }
        if (arrayList12.size() > 1 && !this.f38241t) {
            int i16 = C17307C.f55387a;
            Log.isLoggable("BillingClient", 5);
            EnumC17302A2 enumC17302A6 = EnumC17302A2.MULTI_ITEM_NOT_SUPPORTED;
            C10476d c10476d6 = C10481i.f38334p;
            m15033x(enumC17302A6, c10476d6, jNextLong, false);
            m15020K(c10476d6);
            return c10476d6;
        }
        if (!abstractC17311D.isEmpty() && !this.f38242u) {
            int i17 = C17307C.f55387a;
            Log.isLoggable("BillingClient", 5);
            EnumC17302A2 enumC17302A7 = EnumC17302A2.PRODUCT_DETAILS_NOT_SUPPORTED;
            C10476d c10476d7 = C10481i.f38337s;
            m15033x(enumC17302A7, c10476d7, jNextLong, false);
            m15020K(c10476d7);
            return c10476d7;
        }
        C17299A c17299aListIterator2 = abstractC17311D.listIterator(0);
        while (c17299aListIterator2.hasNext()) {
            String str9 = ((C10475c.b) c17299aListIterator2.next()).f38255b;
            if (str9 != null) {
                if (str9.contains(":") && !this.f38216C) {
                    int i18 = C17307C.f55387a;
                    Log.isLoggable("BillingClient", 5);
                    EnumC17302A2 enumC17302A8 = EnumC17302A2.GIFT_CODE_PURCHASE_NOT_SUPPORTED;
                    C10476d c10476d8 = C10481i.f38336r;
                    m15033x(enumC17302A8, c10476d8, jNextLong, false);
                    m15020K(c10476d8);
                    return c10476d8;
                }
            }
        }
        if (c10475c.f38250c.isEmpty()) {
            c10476dM15050a2 = C10481i.f38327i;
            z10 = true;
        } else {
            C10475c.b bVar2 = (C10475c.b) c10475c.f38250c.get(0);
            int i19 = 1;
            while (true) {
                if (i19 >= c10475c.f38250c.size()) {
                    z10 = z16;
                    String strOptString = bVar2.f38254a.f38270b.optString("packageName");
                    HashMap map = new HashMap();
                    HashSet hashSet = new HashSet();
                    AbstractC17311D abstractC17311D3 = c10475c.f38250c;
                    int size2 = abstractC17311D3.size();
                    int i20 = 0;
                    while (true) {
                        str2 = str8;
                        C10477e c10477e3 = bVar2.f38254a;
                        if (i20 < size2) {
                            AbstractC17311D abstractC17311D4 = abstractC17311D3;
                            C10475c.b bVar3 = (C10475c.b) abstractC17311D3.get(i20);
                            bVar3.getClass();
                            int i21 = size2;
                            C10477e c10477e4 = bVar3.f38254a;
                            int i22 = i20;
                            ArrayList arrayList13 = c10477e4.f38278j;
                            String str10 = c10477e4.f38271c;
                            if (arrayList13 != null && bVar3.f38255b == null) {
                                c10476dM15050a = C10481i.m15050a(5, "offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: " + str10);
                                break;
                            }
                            if (map.containsKey(str10)) {
                                c10476dM15050a = C10481i.m15050a(5, "ProductId can not be duplicated. Invalid product id: " + str10 + ".");
                                break;
                            }
                            map.put(str10, bVar3);
                            if (!c10477e3.f38272d.equals("play_pass_subs") && !c10477e4.f38272d.equals("play_pass_subs") && !strOptString.equals(c10477e4.f38270b.optString("packageName"))) {
                                c10476dM15050a = C10481i.m15050a(5, "All products must have the same package name.");
                                break;
                            }
                            i20 = i22 + 1;
                            str8 = str2;
                            size2 = i21;
                            abstractC17311D3 = abstractC17311D4;
                            hashSet = hashSet;
                        } else {
                            Iterator it3 = hashSet.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    ArrayList arrayList14 = c10477e3.f38279k;
                                    String str11 = bVar2.f38255b;
                                    if (str11 != null && arrayList14 != null) {
                                        Iterator it4 = arrayList14.iterator();
                                        do {
                                            if (!it4.hasNext()) {
                                                r10 = str;
                                                break;
                                            }
                                            r10 = (C10477e.a) it4.next();
                                        } while (!str11.equals(r10.f38283d));
                                        if (r10 != 0 && r10.f38286g != null) {
                                            c10476dM15050a = C10481i.m15050a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
                                            break;
                                        }
                                        c10476dM15050a = C10481i.f38327i;
                                        break;
                                    }
                                    c10476dM15050a = C10481i.f38327i;
                                    break;
                                }
                                String str12 = (String) it3.next();
                                if (map.containsKey(str12)) {
                                    ((C10475c.b) map.get(str12)).getClass();
                                    c10476dM15050a = C10481i.m15050a(5, "OldProductId must not be one of the products to be purchased. Invalid old product id: " + str12 + ".");
                                    break;
                                }
                            }
                        }
                    }
                    c10476d = c10476dM15050a;
                    break;
                }
                C10475c.b bVar4 = (C10475c.b) c10475c.f38250c.get(i19);
                z10 = z16;
                if (bVar4.f38254a.f38272d.equals(bVar2.f38254a.f38272d) || bVar4.f38254a.f38272d.equals("play_pass_subs")) {
                    i19++;
                    z16 = z10;
                } else {
                    c10476dM15050a2 = C10481i.m15050a(5, "All products should have same ProductType.");
                }
            }
            if (c10476d != C10481i.f38327i) {
                m15033x(EnumC17302A2.INVALID_BILLING_FLOW_PARAMS, c10476d, jNextLong, false);
                m15020K(c10476d);
                return c10476d;
            }
            bundle = null;
            j10 = r4;
            if (this.f38235n) {
                z13 = this.f38237p;
                this.f38217D.getClass();
                this.f38217D.getClass();
                String str13 = this.f38225d;
                long jLongValue = this.f38220G.longValue();
                this.f38228g.getPackageName();
                int i23 = C17307C.f55387a;
                z11 = false;
                bundle3 = new Bundle();
                C17307C.m21789b(bundle3, str13, jLongValue);
                bundle3.putLong("billingClientTransactionId", j10);
                i10 = c10475c.f38249b.f38259b;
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
                if (!TextUtils.isEmpty(c10475c.f38249b.f38258a)) {
                    bundle3.putString("oldSkuPurchaseToken", c10475c.f38249b.f38258a);
                }
                if (!TextUtils.isEmpty(null)) {
                    bundle3.putString("oldSkuPurchaseId", null);
                }
                c10475c.f38249b.getClass();
                if (!TextUtils.isEmpty(null)) {
                    c10475c.f38249b.getClass();
                    bundle3.putString("originalExternalTransactionId", null);
                }
                if (!TextUtils.isEmpty(null)) {
                    bundle3.putString("paymentsPurchaseParams", null);
                }
                if (z13) {
                    bundle3.putBoolean("enablePendingPurchases", z10);
                }
                arrayList = new ArrayList();
                c17299aListIterator = c10475c.f38250c.listIterator(0);
                while (c17299aListIterator.hasNext()) {
                    ((C10475c.b) c17299aListIterator.next()).getClass();
                }
                if (!arrayList.isEmpty()) {
                    C17521z0 c17521z0M21771t = C17300A0.m21771t();
                    c17521z0M21771t.m22112e();
                    C17300A0.m21772u((C17300A0) c17521z0M21771t.f55572b, arrayList);
                    bundle3.putByteArray("subscriptionProductReplacementParamsList", ((C17300A0) c17521z0M21771t.m22110b()).m21833b());
                }
                if (arrayList12.isEmpty()) {
                    arrayList2 = new ArrayList<>(abstractC17311D.size() - 1);
                    arrayList3 = new ArrayList<>(abstractC17311D.size() - 1);
                    arrayList4 = new ArrayList<>();
                    arrayList5 = new ArrayList<>();
                    arrayList6 = new ArrayList<>();
                    arrayList7 = new ArrayList<>();
                    i11 = 0;
                    while (i11 < abstractC17311D.size()) {
                        C10475c.b bVar5 = (C10475c.b) abstractC17311D.get(i11);
                        long j13 = j10;
                        c10477e = bVar5.f38254a;
                        if (!c10477e.f38276h.isEmpty()) {
                            arrayList4.add(c10477e.f38276h);
                        }
                        str5 = bVar5.f38255b;
                        arrayList5.add(str5);
                        if (TextUtils.isEmpty(str5) || (arrayList8 = c10477e.f38279k) == null || arrayList8.isEmpty()) {
                            str6 = c10477e.f38277i;
                            break;
                        }
                        Iterator it5 = arrayList8.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                str6 = c10477e.f38277i;
                                break;
                            }
                            C10477e.a aVar = (C10477e.a) it5.next();
                            Iterator it6 = it5;
                            if (!TextUtils.isEmpty(aVar.f38285f) && Objects.equals(aVar.f38283d, str5)) {
                                str6 = aVar.f38285f;
                                break;
                            }
                            it5 = it6;
                        }
                        if (!TextUtils.isEmpty(str6)) {
                            arrayList6.add(str6);
                        }
                        if (i11 > 0) {
                            arrayList2.add(((C10475c.b) abstractC17311D.get(i11)).f38254a.f38271c);
                            arrayList3.add(((C10475c.b) abstractC17311D.get(i11)).f38254a.f38272d);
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
                if (!bundle3.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.f38239r) {
                    EnumC17302A2 enumC17302A9 = EnumC17302A2.OFFER_ID_TOKEN_NOT_SUPPORTED;
                    C10476d c10476d9 = C10481i.f38335q;
                    m15033x(enumC17302A9, c10476d9, j11, false);
                    m15020K(c10476d9);
                    return c10476d9;
                }
                if (TextUtils.isEmpty(bVar.f38254a.f38270b.optString("packageName"))) {
                    z15 = false;
                } else {
                    bundle3.putString("skuPackageName", bVar.f38254a.f38270b.optString("packageName"));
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
                        bundle3.putString("proxyPackageVersion", this.f38228g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                    } catch (PackageManager.NameNotFoundException unused) {
                        bundle3.putString("proxyPackageVersion", "package not found");
                    }
                }
                if (this.f38216C) {
                    i12 = 28;
                } else if (!this.f38242u && !abstractC17311D.isEmpty()) {
                    i12 = 17;
                } else if (!this.f38240s && z15) {
                    i12 = 15;
                } else if (this.f38237p) {
                    i12 = 9;
                } else {
                    i12 = 6;
                }
                final int i24 = i12;
                final String str14 = str2;
                futureM15005h = m15005h(new Callable(i24, str7, str14, c10475c, bundle3) { // from class: s6.r

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ int f77026b;

                    /* JADX INFO: renamed from: c */
                    public final /* synthetic */ String f77027c;

                    /* JADX INFO: renamed from: d */
                    public final /* synthetic */ String f77028d;

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Bundle f77029e;

                    {
                        this.f77029e = bundle3;
                    }

                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Bundle bundleM21790c;
                        InterfaceC17427f interfaceC17427f;
                        C10474b c10474b = this.f77025a;
                        int i25 = this.f77026b;
                        String str15 = this.f77027c;
                        String str16 = this.f77028d;
                        Bundle bundle4 = this.f77029e;
                        c10474b.getClass();
                        try {
                            synchronized (c10474b.f38222a) {
                                interfaceC17427f = c10474b.f38230i;
                            }
                            return interfaceC17427f == null ? C17307C.m21790c(C10481i.f38328j, EnumC17302A2.SERVICE_RESET_TO_NULL) : interfaceC17427f.mo22040Y1(i25, c10474b.f38228g.getPackageName(), str15, str16, bundle4);
                        } catch (DeadObjectException e10) {
                            C10476d c10476d10 = C10481i.f38328j;
                            EnumC17302A2 enumC17302A10 = EnumC17302A2.LAUNCH_BILLING_FLOW_EXCEPTION;
                            String strM29369a = C23045O.m29369a(e10);
                            bundleM21790c = C17307C.m21790c(c10476d10, enumC17302A10);
                            if (strM29369a != null) {
                                bundleM21790c.putString("ADDITIONAL_LOG_DETAILS", strM29369a);
                            }
                            return bundleM21790c;
                        } catch (Exception e11) {
                            C10476d c10476d11 = C10481i.f38326h;
                            EnumC17302A2 enumC17302A11 = EnumC17302A2.LAUNCH_BILLING_FLOW_EXCEPTION;
                            String strM29369a2 = C23045O.m29369a(e11);
                            bundleM21790c = C17307C.m21790c(c10476d11, enumC17302A11);
                            if (strM29369a2 != null) {
                                bundleM21790c.putString("ADDITIONAL_LOG_DETAILS", strM29369a2);
                            }
                            return bundleM21790c;
                        }
                    }
                }, 5000L, null, this.f38226e, m15021g());
                str3 = str14;
                bundle = bundle3;
            } else {
                j11 = j10;
                z11 = false;
                final String str15 = str2;
                futureM15005h = m15005h(new Callable() { // from class: s6.s
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Bundle bundleM21790c;
                        InterfaceC17427f interfaceC17427f;
                        C10474b c10474b = this.f77030a;
                        String str16 = str7;
                        String str17 = str15;
                        c10474b.getClass();
                        try {
                            synchronized (c10474b.f38222a) {
                                interfaceC17427f = c10474b.f38230i;
                            }
                            return interfaceC17427f == null ? C17307C.m21790c(C10481i.f38328j, EnumC17302A2.SERVICE_RESET_TO_NULL) : interfaceC17427f.mo22045w3(c10474b.f38228g.getPackageName(), str16, str17);
                        } catch (DeadObjectException e10) {
                            C10476d c10476d10 = C10481i.f38328j;
                            EnumC17302A2 enumC17302A10 = EnumC17302A2.LAUNCH_BILLING_FLOW_EXCEPTION;
                            String strM29369a = C23045O.m29369a(e10);
                            bundleM21790c = C17307C.m21790c(c10476d10, enumC17302A10);
                            if (strM29369a != null) {
                                bundleM21790c.putString("ADDITIONAL_LOG_DETAILS", strM29369a);
                            }
                            return bundleM21790c;
                        } catch (Exception e11) {
                            C10476d c10476d11 = C10481i.f38326h;
                            EnumC17302A2 enumC17302A11 = EnumC17302A2.LAUNCH_BILLING_FLOW_EXCEPTION;
                            String strM29369a2 = C23045O.m29369a(e11);
                            bundleM21790c = C17307C.m21790c(c10476d11, enumC17302A11);
                            if (strM29369a2 != null) {
                                bundleM21790c.putString("ADDITIONAL_LOG_DETAILS", strM29369a2);
                            }
                            return bundleM21790c;
                        }
                    }
                }, 5000L, null, this.f38226e, m15021g());
                str3 = str15;
            }
            try {
                try {
                    if (futureM15005h == null) {
                        try {
                            EnumC17302A2 enumC17302A10 = EnumC17302A2.MISSING_RESULT_FROM_EXECUTE_ASYNC;
                            C10476d c10476d10 = C10481i.f38321c;
                            m15033x(enumC17302A10, c10476d10, j11, z11);
                            m15020K(c10476d10);
                            return c10476d10;
                        } catch (CancellationException | TimeoutException e10) {
                            e = e10;
                            r13 = z11;
                            r14 = j11;
                            C17307C.m21795h("BillingClient");
                            EnumC17302A2 enumC17302A11 = EnumC17302A2.LAUNCH_BILLING_FLOW_TIMEOUT;
                            C10476d c10476d11 = C10481i.f38329k;
                            m15034y(enumC17302A11, c10476d11, C23045O.m29369a(e), r14, r13);
                            m15020K(c10476d11);
                            return c10476d11;
                        } catch (Exception e11) {
                            e = e11;
                            r11 = z11;
                            r12 = j11;
                            C17307C.m21795h("BillingClient");
                            EnumC17302A2 enumC17302A12 = EnumC17302A2.LAUNCH_BILLING_FLOW_EXCEPTION;
                            C10476d c10476d12 = C10481i.f38328j;
                            m15034y(enumC17302A12, c10476d12, C23045O.m29369a(e), r12, r11);
                            m15020K(c10476d12);
                            return c10476d12;
                        }
                    }
                    z12 = z11;
                    j12 = j11;
                    bundle2 = (Bundle) futureM15005h.get(5000L, TimeUnit.MILLISECONDS);
                    iM21788a = C17307C.m21788a("BillingClient", bundle2);
                    strM21793f = C17307C.m21793f("BillingClient", bundle2);
                    if (iM21788a != 0) {
                        Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                        intent2.putExtra("BUY_INTENT", (PendingIntent) bundle2.getParcelable("BUY_INTENT"));
                        intent2.putExtra("billingClientTransactionId", j12);
                        intent2.putExtra("wasServiceAutoReconnected", z12);
                        activity.startActivity(intent2);
                        return C10481i.f38327i;
                    }
                    C0414e.m744m(iM21788a, "Unable to buy item, Error response code: ");
                    Log.isLoggable("BillingClient", 5);
                    C10476d c10476dM15050a3 = C10481i.m15050a(iM21788a, strM21793f);
                    try {
                        if (bundle2 != null || (obj = bundle2.get("LOG_REASON")) == null) {
                            enumC17302A2M21774e = EnumC17302A2.REASON_UNSPECIFIED;
                        } else if (obj instanceof Integer) {
                            enumC17302A2M21774e = EnumC17302A2.m21774e(((Integer) obj).intValue());
                        } else {
                            Log.isLoggable("BillingClient", 5);
                            enumC17302A2M21774e = EnumC17302A2.REASON_UNSPECIFIED;
                        }
                    } catch (Throwable th3) {
                        "Failed to get log reason from bundle: ".concat(String.valueOf(th3.getMessage()));
                        Log.isLoggable("BillingClient", 5);
                        enumC17302A2M21774e = EnumC17302A2.REASON_UNSPECIFIED;
                    }
                    if (enumC17302A2M21774e == EnumC17302A2.REASON_UNSPECIFIED) {
                        enumC17302A2M21774e = EnumC17302A2.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
                    }
                    EnumC17302A2 enumC17302A13 = enumC17302A2M21774e;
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
                        m15034y(enumC17302A13, c10476dM15050a3, string, j12, z12);
                        m15020K(c10476dM15050a3);
                        return c10476dM15050a3;
                    } catch (CancellationException | TimeoutException e12) {
                        e = e12;
                        r14 = j12;
                        r13 = z12;
                        C17307C.m21795h("BillingClient");
                        EnumC17302A2 enumC17302A14 = EnumC17302A2.LAUNCH_BILLING_FLOW_TIMEOUT;
                        C10476d c10476d13 = C10481i.f38329k;
                        m15034y(enumC17302A14, c10476d13, C23045O.m29369a(e), r14, r13);
                        m15020K(c10476d13);
                        return c10476d13;
                    } catch (Exception e13) {
                        e = e13;
                        r12 = j12;
                        r11 = z12;
                        C17307C.m21795h("BillingClient");
                        EnumC17302A2 enumC17302A15 = EnumC17302A2.LAUNCH_BILLING_FLOW_EXCEPTION;
                        C10476d c10476d14 = C10481i.f38328j;
                        m15034y(enumC17302A15, c10476d14, C23045O.m29369a(e), r12, r11);
                        m15020K(c10476d14);
                        return c10476d14;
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
        c10476d = c10476dM15050a2;
        str2 = str8;
        if (c10476d != C10481i.f38327i) {
            m15033x(EnumC17302A2.INVALID_BILLING_FLOW_PARAMS, c10476d, jNextLong, false);
            m15020K(c10476d);
            return c10476d;
        }
        bundle = null;
        j10 = r4;
        if (this.f38235n) {
            z13 = this.f38237p;
            this.f38217D.getClass();
            this.f38217D.getClass();
            String str16 = this.f38225d;
            long jLongValue2 = this.f38220G.longValue();
            this.f38228g.getPackageName();
            int i25 = C17307C.f55387a;
            z11 = false;
            bundle3 = new Bundle();
            C17307C.m21789b(bundle3, str16, jLongValue2);
            bundle3.putLong("billingClientTransactionId", j10);
            i10 = c10475c.f38249b.f38259b;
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
            if (!TextUtils.isEmpty(c10475c.f38249b.f38258a)) {
                bundle3.putString("oldSkuPurchaseToken", c10475c.f38249b.f38258a);
            }
            if (!TextUtils.isEmpty(null)) {
                bundle3.putString("oldSkuPurchaseId", null);
            }
            c10475c.f38249b.getClass();
            if (!TextUtils.isEmpty(null)) {
                c10475c.f38249b.getClass();
                bundle3.putString("originalExternalTransactionId", null);
            }
            if (!TextUtils.isEmpty(null)) {
                bundle3.putString("paymentsPurchaseParams", null);
            }
            if (z13) {
                bundle3.putBoolean("enablePendingPurchases", z10);
            }
            arrayList = new ArrayList();
            c17299aListIterator = c10475c.f38250c.listIterator(0);
            while (c17299aListIterator.hasNext()) {
                ((C10475c.b) c17299aListIterator.next()).getClass();
            }
            if (!arrayList.isEmpty()) {
                C17521z0 c17521z0M21771t2 = C17300A0.m21771t();
                c17521z0M21771t2.m22112e();
                C17300A0.m21772u((C17300A0) c17521z0M21771t2.f55572b, arrayList);
                bundle3.putByteArray("subscriptionProductReplacementParamsList", ((C17300A0) c17521z0M21771t2.m22110b()).m21833b());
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
                arrayList2 = new ArrayList<>(abstractC17311D.size() - 1);
                arrayList3 = new ArrayList<>(abstractC17311D.size() - 1);
                arrayList4 = new ArrayList<>();
                arrayList5 = new ArrayList<>();
                arrayList6 = new ArrayList<>();
                arrayList7 = new ArrayList<>();
                i11 = 0;
                while (i11 < abstractC17311D.size()) {
                    C10475c.b bVar6 = (C10475c.b) abstractC17311D.get(i11);
                    long j14 = j10;
                    c10477e = bVar6.f38254a;
                    if (!c10477e.f38276h.isEmpty()) {
                        arrayList4.add(c10477e.f38276h);
                    }
                    str5 = bVar6.f38255b;
                    arrayList5.add(str5);
                    if (TextUtils.isEmpty(str5)) {
                        str6 = c10477e.f38277i;
                        break;
                    }
                    str6 = c10477e.f38277i;
                    break;
                    if (!TextUtils.isEmpty(str6)) {
                        arrayList6.add(str6);
                    }
                    if (i11 > 0) {
                        arrayList2.add(((C10475c.b) abstractC17311D.get(i11)).f38254a.f38271c);
                        arrayList3.add(((C10475c.b) abstractC17311D.get(i11)).f38254a.f38272d);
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
            if (TextUtils.isEmpty(bVar.f38254a.f38270b.optString("packageName"))) {
                bundle3.putString("skuPackageName", bVar.f38254a.f38270b.optString("packageName"));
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
                bundle3.putString("proxyPackageVersion", this.f38228g.getPackageManager().getPackageInfo(stringExtra2, 0).versionName);
            }
            if (this.f38216C) {
                i12 = 28;
            } else if (!this.f38242u) {
                if (!this.f38240s) {
                    if (this.f38237p) {
                        i12 = 9;
                    } else {
                        i12 = 6;
                    }
                } else if (this.f38237p) {
                    i12 = 9;
                } else {
                    i12 = 6;
                }
            } else if (!this.f38240s) {
                if (this.f38237p) {
                    i12 = 9;
                } else {
                    i12 = 6;
                }
            } else if (this.f38237p) {
                i12 = 9;
            } else {
                i12 = 6;
            }
            final int i26 = i12;
            final String str17 = str2;
            futureM15005h = m15005h(new Callable(i26, str7, str17, c10475c, bundle3) { // from class: s6.r

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ int f77026b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ String f77027c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ String f77028d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Bundle f77029e;

                {
                    this.f77029e = bundle3;
                }

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Bundle bundleM21790c;
                    InterfaceC17427f interfaceC17427f;
                    C10474b c10474b = this.f77025a;
                    int i27 = this.f77026b;
                    String str18 = this.f77027c;
                    String str19 = this.f77028d;
                    Bundle bundle4 = this.f77029e;
                    c10474b.getClass();
                    try {
                        synchronized (c10474b.f38222a) {
                            interfaceC17427f = c10474b.f38230i;
                        }
                        return interfaceC17427f == null ? C17307C.m21790c(C10481i.f38328j, EnumC17302A2.SERVICE_RESET_TO_NULL) : interfaceC17427f.mo22040Y1(i27, c10474b.f38228g.getPackageName(), str18, str19, bundle4);
                    } catch (DeadObjectException e16) {
                        C10476d c10476d15 = C10481i.f38328j;
                        EnumC17302A2 enumC17302A16 = EnumC17302A2.LAUNCH_BILLING_FLOW_EXCEPTION;
                        String strM29369a = C23045O.m29369a(e16);
                        bundleM21790c = C17307C.m21790c(c10476d15, enumC17302A16);
                        if (strM29369a != null) {
                            bundleM21790c.putString("ADDITIONAL_LOG_DETAILS", strM29369a);
                        }
                        return bundleM21790c;
                    } catch (Exception e17) {
                        C10476d c10476d16 = C10481i.f38326h;
                        EnumC17302A2 enumC17302A17 = EnumC17302A2.LAUNCH_BILLING_FLOW_EXCEPTION;
                        String strM29369a2 = C23045O.m29369a(e17);
                        bundleM21790c = C17307C.m21790c(c10476d16, enumC17302A17);
                        if (strM29369a2 != null) {
                            bundleM21790c.putString("ADDITIONAL_LOG_DETAILS", strM29369a2);
                        }
                        return bundleM21790c;
                    }
                }
            }, 5000L, null, this.f38226e, m15021g());
            str3 = str17;
            bundle = bundle3;
        } else {
            j11 = j10;
            z11 = false;
            final String str18 = str2;
            futureM15005h = m15005h(new Callable() { // from class: s6.s
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Bundle bundleM21790c;
                    InterfaceC17427f interfaceC17427f;
                    C10474b c10474b = this.f77030a;
                    String str19 = str7;
                    String str110 = str18;
                    c10474b.getClass();
                    try {
                        synchronized (c10474b.f38222a) {
                            interfaceC17427f = c10474b.f38230i;
                        }
                        return interfaceC17427f == null ? C17307C.m21790c(C10481i.f38328j, EnumC17302A2.SERVICE_RESET_TO_NULL) : interfaceC17427f.mo22045w3(c10474b.f38228g.getPackageName(), str19, str110);
                    } catch (DeadObjectException e16) {
                        C10476d c10476d15 = C10481i.f38328j;
                        EnumC17302A2 enumC17302A16 = EnumC17302A2.LAUNCH_BILLING_FLOW_EXCEPTION;
                        String strM29369a = C23045O.m29369a(e16);
                        bundleM21790c = C17307C.m21790c(c10476d15, enumC17302A16);
                        if (strM29369a != null) {
                            bundleM21790c.putString("ADDITIONAL_LOG_DETAILS", strM29369a);
                        }
                        return bundleM21790c;
                    } catch (Exception e17) {
                        C10476d c10476d16 = C10481i.f38326h;
                        EnumC17302A2 enumC17302A17 = EnumC17302A2.LAUNCH_BILLING_FLOW_EXCEPTION;
                        String strM29369a2 = C23045O.m29369a(e17);
                        bundleM21790c = C17307C.m21790c(c10476d16, enumC17302A17);
                        if (strM29369a2 != null) {
                            bundleM21790c.putString("ADDITIONAL_LOG_DETAILS", strM29369a2);
                        }
                        return bundleM21790c;
                    }
                }
            }, 5000L, null, this.f38226e, m15021g());
            str3 = str18;
        }
        if (futureM15005h == null) {
            EnumC17302A2 enumC17302A16 = EnumC17302A2.MISSING_RESULT_FROM_EXECUTE_ASYNC;
            C10476d c10476d15 = C10481i.f38321c;
            m15033x(enumC17302A16, c10476d15, j11, z11);
            m15020K(c10476d15);
            return c10476d15;
        }
        z12 = z11;
        j12 = j11;
        bundle2 = (Bundle) futureM15005h.get(5000L, TimeUnit.MILLISECONDS);
        iM21788a = C17307C.m21788a("BillingClient", bundle2);
        strM21793f = C17307C.m21793f("BillingClient", bundle2);
        if (iM21788a != 0) {
            Intent intent3 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
            intent3.putExtra("BUY_INTENT", (PendingIntent) bundle2.getParcelable("BUY_INTENT"));
            intent3.putExtra("billingClientTransactionId", j12);
            intent3.putExtra("wasServiceAutoReconnected", z12);
            activity.startActivity(intent3);
            return C10481i.f38327i;
        }
        C0414e.m744m(iM21788a, "Unable to buy item, Error response code: ");
        Log.isLoggable("BillingClient", 5);
        C10476d c10476dM15050a4 = C10481i.m15050a(iM21788a, strM21793f);
        if (bundle2 != null) {
            enumC17302A2M21774e = EnumC17302A2.REASON_UNSPECIFIED;
        } else if (obj instanceof Integer) {
            enumC17302A2M21774e = EnumC17302A2.m21774e(((Integer) obj).intValue());
        } else {
            Log.isLoggable("BillingClient", 5);
            enumC17302A2M21774e = EnumC17302A2.REASON_UNSPECIFIED;
        }
        if (enumC17302A2M21774e == EnumC17302A2.REASON_UNSPECIFIED) {
            enumC17302A2M21774e = EnumC17302A2.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
        }
        EnumC17302A2 enumC17302A17 = enumC17302A2M21774e;
        if (bundle2 == null) {
            string = null;
        } else {
            string = bundle2.getString("ADDITIONAL_LOG_DETAILS");
        }
        m15034y(enumC17302A17, c10476dM15050a4, string, j12, z12);
        m15020K(c10476dM15050a4);
        return c10476dM15050a4;
    }

    @Override // com.android.billingclient.api.AbstractC10473a
    /* JADX INFO: renamed from: d */
    public void mo15000d(final C10478f c10478f, final InterfaceC23066j interfaceC23066j) {
        if (m15005h(new Callable() { // from class: s6.v
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C23037G c23037g;
                InterfaceC17427f interfaceC17427f;
                int i10 = 0;
                int i11 = 1;
                C10474b c10474b = this.f77038a;
                InterfaceC23066j interfaceC23066j2 = interfaceC23066j;
                C10478f c10478f2 = c10478f;
                Exception exc = null;
                if (!c10474b.m15018I(C1710a.f5558c)) {
                    EnumC17302A2 enumC17302A2 = EnumC17302A2.SERVICE_CONNECTION_NOT_READY;
                    C10476d c10476d = C10481i.f38328j;
                    c10474b.m15030u(7, c10476d, enumC17302A2);
                    C17299A c17299a = AbstractC17311D.f55388b;
                    C17335J c17335j = C17335J.f55411e;
                    interfaceC23066j2.onProductDetailsResponse(c10476d, new C23071o(c17335j, c17335j));
                    return null;
                }
                if (!c10474b.f38242u) {
                    int i12 = C17307C.f55387a;
                    Log.isLoggable("BillingClient", 5);
                    EnumC17302A2 enumC17302A3 = EnumC17302A2.PRODUCT_DETAILS_NOT_SUPPORTED;
                    C10476d c10476d2 = C10481i.f38337s;
                    c10474b.m15030u(7, c10476d2, enumC17302A3);
                    C17299A c17299a2 = AbstractC17311D.f55388b;
                    C17335J c17335j2 = C17335J.f55411e;
                    interfaceC23066j2.onProductDetailsResponse(c10476d2, new C23071o(c17335j2, c17335j2));
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String str = ((C10478f.b) c10478f2.f38299a.get(0)).f38302b;
                AbstractC17311D abstractC17311D = c10478f2.f38299a;
                int size = abstractC17311D.size();
                int i13 = 0;
                while (i13 < size) {
                    int i14 = i13 + 20;
                    ArrayList<C10478f.b> arrayList3 = new ArrayList(abstractC17311D.subList(i13, i14 > size ? size : i14));
                    ArrayList<String> arrayList4 = new ArrayList<>();
                    int size2 = arrayList3.size();
                    for (int i15 = i10; i15 < size2; i15 += i11) {
                        arrayList4.add(((C10478f.b) arrayList3.get(i15)).f38301a);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
                    bundle.putString("playBillingLibraryVersion", c10474b.f38224c);
                    try {
                        synchronized (c10474b.f38222a) {
                            interfaceC17427f = c10474b.f38230i;
                        }
                        if (interfaceC17427f == null) {
                            c23037g = c10474b.m15023j(C10481i.f38328j, EnumC17302A2.SERVICE_RESET_TO_NULL, exc);
                        } else {
                            if (c10474b.f38244w) {
                                c10474b.f38217D.getClass();
                            }
                            c10474b.m15026m();
                            c10474b.m15026m();
                            c10474b.m15026m();
                            c10474b.m15026m();
                            int i16 = i11;
                            AbstractC17311D abstractC17311D2 = abstractC17311D;
                            Bundle bundleMo22046x3 = interfaceC17427f.mo22046x3(i11 != c10474b.f38245x ? 17 : 20, c10474b.f38228g.getPackageName(), str, bundle, C17307C.m21791d(c10474b.f38225d, arrayList3, new C3874b0(10), c10474b.f38220G.longValue()));
                            if (bundleMo22046x3 == null) {
                                c23037g = c10474b.m15023j(C10481i.f38314B, EnumC17302A2.NULL_BUNDLE_FROM_GET_SKU_DETAILS_SERVICE_CALL, null);
                            } else if (bundleMo22046x3.containsKey("DETAILS_LIST")) {
                                ArrayList<String> stringArrayList = bundleMo22046x3.getStringArrayList("DETAILS_LIST");
                                if (stringArrayList == null) {
                                    c23037g = c10474b.m15023j(C10481i.f38314B, EnumC17302A2.NULL_DETAILS_LIST_IN_GET_SKU_DETAILS_RESPONSE, null);
                                } else {
                                    ArrayList arrayList5 = new ArrayList();
                                    int size3 = stringArrayList.size();
                                    for (int i17 = 0; i17 < size3; i17++) {
                                        try {
                                            C10477e c10477e = new C10477e(stringArrayList.get(i17));
                                            C17307C.m21794g("BillingClient", "Got product details: ".concat(c10477e.toString()));
                                            arrayList5.add(c10477e);
                                        } catch (JSONException e10) {
                                            c23037g = c10474b.m15023j(C10481i.m15050a(6, "Error trying to decode SkuDetails."), EnumC17302A2.ERROR_DECODING_SKU_DETAILS, e10);
                                        }
                                    }
                                    ArrayList<String> stringArrayList2 = bundleMo22046x3.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                                    new ArrayList();
                                    try {
                                        ArrayList arrayList6 = new ArrayList();
                                        if (stringArrayList2 == null) {
                                            for (C10478f.b bVar : arrayList3) {
                                                Iterator it = arrayList5.iterator();
                                                while (true) {
                                                    if (!it.hasNext()) {
                                                        arrayList6.add(new C23073q(new JSONObject().put("productId", bVar.f38301a).put("type", bVar.f38302b).put(AMSException.ErrorStatusCode, 0).toString()));
                                                        break;
                                                    }
                                                    C10477e c10477e2 = (C10477e) it.next();
                                                    if (bVar.f38301a.equals(c10477e2.f38271c) && bVar.f38302b.equals(c10477e2.f38272d)) {
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            Iterator<String> it2 = stringArrayList2.iterator();
                                            while (it2.hasNext()) {
                                                C23073q c23073q = new C23073q(it2.next());
                                                C17307C.m21794g("BillingClient", "Got unfetchedProduct: ".concat(c23073q.toString()));
                                                arrayList6.add(c23073q);
                                            }
                                        }
                                        arrayList.addAll(arrayList5);
                                        arrayList2.addAll(arrayList6);
                                        i13 = i14;
                                        i11 = i16;
                                        abstractC17311D = abstractC17311D2;
                                        i10 = 0;
                                        exc = null;
                                    } catch (JSONException e11) {
                                        c23037g = c10474b.m15023j(C10481i.m15050a(6, "Error trying to decode SkuDetails."), EnumC17302A2.ERROR_DECODING_SKU_DETAILS, e11);
                                    }
                                }
                            } else {
                                int iM21788a = C17307C.m21788a("BillingClient", bundleMo22046x3);
                                String strM21793f = C17307C.m21793f("BillingClient", bundleMo22046x3);
                                if (iM21788a != 0) {
                                    C10476d c10476dM15050a = C10481i.m15050a(iM21788a, strM21793f);
                                    EnumC17302A2 enumC17302A4 = EnumC17302A2.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
                                    C0414e.m744m(iM21788a, "getSkuDetails() failed for queryProductDetailsAsync. Response code: ");
                                    c23037g = c10474b.m15023j(c10476dM15050a, enumC17302A4, null);
                                } else {
                                    c23037g = c10474b.m15023j(C10481i.m15050a(6, strM21793f), EnumC17302A2.MISSING_DETAILS_LIST_IN_GET_SKU_DETAILS_RESPONSE, null);
                                }
                            }
                        }
                    } catch (DeadObjectException e12) {
                        c23037g = c10474b.m15023j(C10481i.f38328j, EnumC17302A2.GET_SKU_DETAILS_SERVICE_CALL_EXCEPTION, e12);
                    } catch (Exception e13) {
                        c23037g = c10474b.m15023j(C10481i.f38326h, EnumC17302A2.GET_SKU_DETAILS_SERVICE_CALL_EXCEPTION, e13);
                    }
                    interfaceC23066j2.onProductDetailsResponse(C10481i.m15050a(c23037g.f76975c, c23037g.f76976d), new C23071o(c23037g.f76973a, c23037g.f76974b));
                    return null;
                }
                c23037g = new C23037G(0, "", arrayList, arrayList2);
                interfaceC23066j2.onProductDetailsResponse(C10481i.m15050a(c23037g.f76975c, c23037g.f76976d), new C23071o(c23037g.f76973a, c23037g.f76974b));
                return null;
            }
        }, 30000L, new Runnable() { // from class: s6.w
            @Override // java.lang.Runnable
            public final void run() {
                EnumC17302A2 enumC17302A2 = EnumC17302A2.EXECUTE_ASYNC_TIMEOUT;
                C10476d c10476d = C10481i.f38329k;
                this.f77041a.m15030u(7, c10476d, enumC17302A2);
                C17299A c17299a = AbstractC17311D.f55388b;
                C17335J c17335j = C17335J.f55411e;
                interfaceC23066j.onProductDetailsResponse(c10476d, new C23071o(c17335j, c17335j));
            }
        }, m15022i(), m15021g()) == null) {
            C10476d c10476dM15025l = m15025l();
            m15030u(7, c10476dM15025l, EnumC17302A2.MISSING_RESULT_FROM_EXECUTE_ASYNC);
            C17299A c17299a = AbstractC17311D.f55388b;
            C17335J c17335j = C17335J.f55411e;
            interfaceC23066j.onProductDetailsResponse(c10476dM15025l, new C23071o(c17335j, c17335j));
        }
    }

    @Override // com.android.billingclient.api.AbstractC10473a
    /* JADX INFO: renamed from: e */
    public final void mo15001e(C23072p c23072p, InterfaceC23069m interfaceC23069m) {
        if (m15005h(new CallableC23082z(this, interfaceC23069m, c23072p.f77019a), 30000L, new RunnableC5180N1(this, interfaceC23069m), m15022i(), m15021g()) == null) {
            C10476d c10476dM15025l = m15025l();
            m15030u(9, c10476dM15025l, EnumC17302A2.MISSING_RESULT_FROM_EXECUTE_ASYNC);
            C17299A c17299a = AbstractC17311D.f55388b;
            interfaceC23069m.onQueryPurchasesResponse(c10476dM15025l, C17335J.f55411e);
        }
    }

    @Override // com.android.billingclient.api.AbstractC10473a
    /* JADX INFO: renamed from: f */
    public void mo15002f(InterfaceC23060d interfaceC23060d) {
        m15015F(interfaceC23060d);
    }

    /* JADX INFO: renamed from: g */
    public final synchronized ExecutorService m15021g() {
        try {
            if (this.f38219F == null) {
                this.f38219F = Executors.newFixedThreadPool(C17307C.f55387a, new ThreadFactoryC23081y(this));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f38219F;
    }

    /* JADX INFO: renamed from: i */
    public final Handler m15022i() {
        return Looper.myLooper() == null ? this.f38226e : new Handler(Looper.myLooper());
    }

    /* JADX INFO: renamed from: j */
    public final C23037G m15023j(C10476d c10476d, EnumC17302A2 enumC17302A2, Exception exc) {
        C17307C.m21795h("BillingClient");
        m15032w(enumC17302A2, 7, c10476d, C23045O.m29369a(exc));
        return new C23037G(c10476d.f38263a, c10476d.f38265c, new ArrayList(), new ArrayList());
    }

    /* JADX INFO: renamed from: k */
    public final C10476d m15024k() {
        C17307C.m21794g("BillingClient", "Service connection is valid. No need to re-initialize.");
        C17511w2 c17511w2M22172u = C17515x2.m22172u();
        c17511w2M22172u.m22112e();
        C17515x2.m22171t((C17515x2) c17511w2M22172u.f55572b, 6);
        C17451j3 c17451j3M22104t = C17456k3.m22104t();
        c17451j3M22104t.m22112e();
        C17456k3.m22109y((C17456k3) c17451j3M22104t.f55572b);
        c17451j3M22104t.m22086g(false);
        c17451j3M22104t.m22087h();
        c17511w2M22172u.m22112e();
        C17515x2.m22176z((C17515x2) c17511w2M22172u.f55572b, (C17456k3) c17451j3M22104t.m22110b());
        m15012C((C17515x2) c17511w2M22172u.m22110b());
        return C10481i.f38327i;
    }

    /* JADX INFO: renamed from: l */
    public final C10476d m15025l() {
        int[] iArr = {0, 3};
        synchronized (this.f38222a) {
            for (int i10 = 0; i10 < 2; i10++) {
                if (this.f38223b == iArr[i10]) {
                    return C10481i.f38328j;
                }
            }
            return C10481i.f38326h;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m15026m() {
        if (TextUtils.isEmpty(null)) {
            this.f38228g.getPackageName();
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m15027o(InterfaceC23059c interfaceC23059c, C10476d c10476d, EnumC17302A2 enumC17302A2, Exception exc) {
        C17307C.m21795h("BillingClient");
        m15032w(enumC17302A2, 3, c10476d, C23045O.m29369a(exc));
        interfaceC23059c.onAcknowledgePurchaseResponse(c10476d);
    }

    /* JADX INFO: renamed from: s */
    public final C3909w m15028s(C10476d c10476d, EnumC17302A2 enumC17302A2, Exception exc) {
        m15032w(enumC17302A2, 9, c10476d, C23045O.m29369a(exc));
        C17307C.m21795h("BillingClient");
        return new C3909w(c10476d, (ArrayList) null);
    }

    /* JADX INFO: renamed from: t */
    public final void m15029t(int i10, C10476d c10476d, EnumC17302A2 enumC17302A2) {
        C17515x2 c17515x2 = null;
        C17503u2 c17503u2 = null;
        if (c10476d.f38263a == 0) {
            int i11 = C23045O.f76990a;
            try {
                C17511w2 c17511w2M22172u = C17515x2.m22172u();
                c17511w2M22172u.m22112e();
                C17515x2.m22171t((C17515x2) c17511w2M22172u.f55572b, 5);
                C17358O2 c17358o2M21922t = C17366Q2.m21922t();
                c17358o2M21922t.m22112e();
                C17366Q2.m21923u((C17366Q2) c17358o2M21922t.f55572b, i10);
                C17366Q2 c17366q2 = (C17366Q2) c17358o2M21922t.m22110b();
                c17511w2M22172u.m22112e();
                C17515x2.m22174x((C17515x2) c17511w2M22172u.f55572b, c17366q2);
                c17515x2 = (C17515x2) c17511w2M22172u.m22110b();
            } catch (Exception unused) {
                C17307C.m21795h("BillingLogger");
            }
            m15012C(c17515x2);
            return;
        }
        int i12 = C23045O.f76990a;
        try {
            C17499t2 c17499t2M22164w = C17503u2.m22164w();
            C17519y2 c17519y2M21782u = C17306B2.m21782u();
            c17519y2M21782u.m22181h(c10476d.f38263a);
            String str = c10476d.f38265c;
            c17519y2M21782u.m22112e();
            C17306B2.m21784w((C17306B2) c17519y2M21782u.f55572b, str);
            c17519y2M21782u.m22180g(enumC17302A2);
            c17499t2M22164w.m22154g(c17519y2M21782u);
            c17499t2M22164w.m22156i(5);
            C17358O2 c17358o2M21922t2 = C17366Q2.m21922t();
            c17358o2M21922t2.m22112e();
            C17366Q2.m21923u((C17366Q2) c17358o2M21922t2.f55572b, i10);
            C17366Q2 c17366q3 = (C17366Q2) c17358o2M21922t2.m22110b();
            c17499t2M22164w.m22112e();
            C17503u2.m22160B((C17503u2) c17499t2M22164w.f55572b, c17366q3);
            c17503u2 = (C17503u2) c17499t2M22164w.m22110b();
        } catch (Exception unused2) {
            C17307C.m21795h("BillingLogger");
        }
        m15011B(c17503u2);
    }

    /* JADX INFO: renamed from: u */
    public final void m15030u(int i10, C10476d c10476d, EnumC17302A2 enumC17302A2) {
        try {
            int i11 = C23045O.f76990a;
            m15011B(C23045O.m29370b(enumC17302A2, i10, c10476d, null, EnumC17322F2.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable unused) {
            C17307C.m21795h("BillingClient");
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m15031v(EnumC17302A2 enumC17302A2, C10476d c10476d, long j10) {
        try {
            int i10 = C23045O.f76990a;
            try {
                this.f38229h.m29378c(C23045O.m29370b(enumC17302A2, 2, c10476d, null, EnumC17322F2.BROADCAST_ACTION_UNSPECIFIED), this.f38234m, j10);
            } catch (Throwable unused) {
                C17307C.m21795h("BillingClient");
            }
        } catch (Throwable unused2) {
            C17307C.m21795h("BillingClient");
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m15032w(EnumC17302A2 enumC17302A2, int i10, C10476d c10476d, String str) {
        try {
            int i11 = C23045O.f76990a;
            m15011B(C23045O.m29370b(enumC17302A2, i10, c10476d, str, EnumC17322F2.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable unused) {
            C17307C.m21795h("BillingClient");
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m15033x(EnumC17302A2 enumC17302A2, C10476d c10476d, long j10, boolean z10) {
        try {
            int i10 = C23045O.f76990a;
            try {
                this.f38229h.m29380e(C23045O.m29370b(enumC17302A2, 2, c10476d, null, EnumC17322F2.BROADCAST_ACTION_UNSPECIFIED), this.f38234m, j10, z10);
            } catch (Throwable unused) {
                C17307C.m21795h("BillingClient");
            }
        } catch (Throwable unused2) {
            C17307C.m21795h("BillingClient");
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m15034y(EnumC17302A2 enumC17302A2, C10476d c10476d, String str, long j10, boolean z10) {
        try {
            int i10 = C23045O.f76990a;
            try {
                this.f38229h.m29380e(C23045O.m29370b(enumC17302A2, 2, c10476d, str, EnumC17322F2.BROADCAST_ACTION_UNSPECIFIED), this.f38234m, j10, z10);
            } catch (Throwable unused) {
                C17307C.m21795h("BillingClient");
            }
        } catch (Throwable unused2) {
            C17307C.m21795h("BillingClient");
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m15035z(InterfaceC23062f interfaceC23062f, C10476d c10476d, EnumC17302A2 enumC17302A2, Exception exc) {
        C17307C.m21795h("BillingClient");
        m15032w(enumC17302A2, 13, c10476d, C23045O.m29369a(exc));
        interfaceC23062f.onBillingConfigResponse(c10476d, null);
    }

    public C10474b(C0404b c0404b, Context context, AbstractC10473a.a aVar) {
        int i10 = AbstractC17327H.f55402c;
        this.f38218E = C17359P.f55447k;
        long jNextLong = new Random().nextLong();
        this.f38220G = Long.valueOf(jNextLong);
        this.f38221H = C17482q.f55601a;
        this.f38224c = "9.1.0";
        String strM15006n = m15006n();
        this.f38225d = strM15006n;
        this.f38228g = context.getApplicationContext();
        C17342K2 c17342k2M21853D = C17346L2.m21853D();
        c17342k2M21853D.m21843n();
        if (strM15006n != null) {
            c17342k2M21853D.m22112e();
            C17346L2.m21852C((C17346L2) c17342k2M21853D.f55572b, strM15006n);
        }
        c17342k2M21853D.m21842l(this.f38228g.getPackageName());
        c17342k2M21853D.m22112e();
        C17346L2.m21857H((C17346L2) c17342k2M21853D.f55572b, jNextLong);
        aVar.getClass();
        c17342k2M21853D.m22112e();
        C17346L2.m21850A((C17346L2) c17342k2M21853D.f55572b);
        c17342k2M21853D.m21838g(Build.VERSION.SDK_INT);
        c17342k2M21853D.m21841j();
        m15009r(c17342k2M21853D, context);
        try {
            c17342k2M21853D.m21839h(this.f38228g.getPackageManager().getPackageInfo(this.f38228g.getPackageName(), 0).versionCode);
        } catch (Throwable unused) {
            C17307C.m21795h("BillingClient");
        }
        this.f38229h = new C23049T(this.f38228g, (C17346L2) c17342k2M21853D.m22110b());
        int i11 = C17307C.f55387a;
        Log.isLoggable("BillingClient", 5);
        this.f38227f = new C23057a0(this.f38228g, null, this.f38229h);
        this.f38217D = c0404b;
        this.f38228g.getPackageName();
    }
}
