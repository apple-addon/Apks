package p060ce;

import N4.l;
import N4.m;
import Od.n;
import Re.E0;
import Ve.g;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.apple.android.music.common.views.RunnableC3530b;
import com.google.android.gms.internal.cast.A2;
import com.google.android.gms.internal.cast.C4375c6;
import com.google.android.gms.internal.cast.C4377d0;
import com.google.android.gms.internal.cast.C4488r0;
import com.google.android.gms.internal.cast.F;
import com.google.android.gms.internal.cast.G;
import com.google.android.gms.internal.cast.HandlerC4496s0;
import com.google.android.gms.internal.cast.InterfaceExecutorServiceC4367b6;
import com.google.android.gms.internal.cast.J;
import com.google.android.gms.internal.cast.Q;
import com.google.android.gms.internal.cast.ScheduledExecutorServiceC4399f6;
import com.google.android.gms.internal.cast.U;
import com.google.android.gms.internal.cast.Z;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import p038be.A;
import p146ge.B;
import p146ge.C4993b;
import p206je.C5157d;
import p235l2.a;
import p245le.AbstractC5411p;
import p283ne.C5538m;
import p423ue.c;
import p441ve.b;

/* JADX INFO: renamed from: ce.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3202b {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C4993b f37221n = new C4993b("CastContext", null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Object f37222o = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static volatile C3202b f37223p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f37224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC3218s f37225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3210j f37226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3214n f37227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C3203c f37228e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final B f37229f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final F f37230g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Z f37231h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final U f37232i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f37233j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C4377d0 f37234k;
    public final J l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C3204d f37235m;

    public C3202b(Context context, C3203c c3203c, List list, Z z10, B b10) throws C3206f {
        ConnectivityManager connectivityManager;
        LinkProperties linkProperties;
        this.f37224a = context;
        this.f37228e = c3203c;
        this.f37231h = z10;
        this.f37229f = b10;
        this.f37233j = list;
        this.f37232i = new U(context);
        this.f37234k = z10.f53041i;
        this.l = !TextUtils.isEmpty(c3203c.f37244a) ? new J(context, c3203c, z10) : null;
        HashMap map = new HashMap();
        J j10 = this.l;
        if (j10 != null) {
            map.put(j10.f37275b, j10.f37276c);
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC3212l abstractC3212l = (AbstractC3212l) it.next();
                C5538m.i(abstractC3212l, "Additional SessionProvider must not be null.");
                String str = abstractC3212l.f37275b;
                C5538m.f(str, "Category for SessionProvider must not be null or empty string.");
                C5538m.a("SessionProvider for category " + str + " already added", !map.containsKey(str));
                map.put(str, abstractC3212l.f37276c);
            }
        }
        c3203c.f37241M = new Q(1);
        try {
            InterfaceC3218s interfaceC3218sU1 = G.a(context).U1(new b(context.getApplicationContext()), c3203c, z10, map);
            this.f37225b = interfaceC3218sU1;
            try {
                this.f37227d = new C3214n(interfaceC3218sU1.g());
                try {
                    C3210j c3210j = new C3210j(interfaceC3218sU1.h(), context);
                    this.f37226c = c3210j;
                    C5538m.f("PrecacheManager", "The log tag cannot be null or empty.");
                    C4377d0 c4377d0 = this.f37234k;
                    if (c4377d0 != null) {
                        c4377d0.f53107g = c3210j;
                        HandlerC4496s0 handlerC4496s0 = c4377d0.f53103c;
                        C5538m.h(handlerC4496s0);
                        handlerC4496s0.post(new RunnableC3530b(c4377d0, 1));
                    }
                    ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(3);
                    C4488r0 c4488r0 = new C4488r0(context, executorServiceNewFixedThreadPool instanceof InterfaceExecutorServiceC4367b6 ? (InterfaceExecutorServiceC4367b6) executorServiceNewFixedThreadPool : executorServiceNewFixedThreadPool instanceof ScheduledExecutorService ? new ScheduledExecutorServiceC4399f6((ScheduledExecutorService) executorServiceNewFixedThreadPool) : new C4375c6(executorServiceNewFixedThreadPool));
                    C5538m.f("BaseNetUtils", "The log tag cannot be null or empty.");
                    C4488r0.l.a("Start monitoring connectivity changes", new Object[0]);
                    if (!c4488r0.f53263f && (connectivityManager = c4488r0.f53260c) != null) {
                        Context context2 = c4488r0.f53264g;
                        if (a.a(context2, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                            Network activeNetwork = connectivityManager.getActiveNetwork();
                            if (activeNetwork != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
                                c4488r0.a(activeNetwork, linkProperties);
                            }
                            NetworkRequest.Builder builderAddTransportType = new NetworkRequest.Builder().addTransportType(1);
                            if (c4488r0.f53266i) {
                                builderAddTransportType.setIncludeOtherUidNetworks(true);
                            } else {
                                context2.registerReceiver(c4488r0.f53267j, new IntentFilter("android.net.wifi.STATE_CHANGE"));
                            }
                            connectivityManager.registerNetworkCallback(builderAddTransportType.build(), c4488r0.f53259b);
                            c4488r0.f53263f = true;
                        }
                    }
                    F f10 = new F();
                    this.f37230g = f10;
                    try {
                        interfaceC3218sU1.v1(f10);
                        f10.f52898f.add(this.f37232i.f53001a);
                        if (!Collections.unmodifiableList(c3203c.f37254x).isEmpty()) {
                            f37221n.c("Setting Route Discovery for appIds: ".concat(String.valueOf(Collections.unmodifiableList(this.f37228e.f37254x))), new Object[0]);
                            U u9 = this.f37232i;
                            List listUnmodifiableList = Collections.unmodifiableList(this.f37228e.f37254x);
                            u9.getClass();
                            C4993b c4993b = U.f53000f;
                            int size = listUnmodifiableList.size();
                            StringBuilder sb2 = new StringBuilder(String.valueOf(size).length() + 26);
                            sb2.append("SetRouteDiscovery for ");
                            sb2.append(size);
                            sb2.append(" IDs");
                            c4993b.a(sb2.toString(), new Object[0]);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                            Iterator it2 = listUnmodifiableList.iterator();
                            while (it2.hasNext()) {
                                linkedHashSet.add(A2.a((String) it2.next()));
                            }
                            Map map2 = u9.f53003c;
                            c4993b.a("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(map2.keySet())), new Object[0]);
                            HashMap map3 = new HashMap();
                            synchronized (map2) {
                                try {
                                    for (String str2 : linkedHashSet) {
                                        Q q2 = (Q) map2.get(A2.a(str2));
                                        if (q2 != null) {
                                            map3.put(str2, q2);
                                        }
                                    }
                                    map2.clear();
                                    map2.putAll(map3);
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            c4993b.a("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(map2.keySet())), new Object[0]);
                            LinkedHashSet linkedHashSet2 = u9.f53004d;
                            synchronized (linkedHashSet2) {
                                linkedHashSet2.clear();
                                linkedHashSet2.addAll(linkedHashSet);
                            }
                            u9.b();
                        }
                        b10.e(new String[]{"com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE", "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE", "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_ANALYTICS_CONSENT_TIMEOUT_SECONDS"}).f(new E0(this));
                        AbstractC5411p.a aVarA = AbstractC5411p.a();
                        aVarA.f64446a = new n(b10, new String[]{"com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"});
                        aVarA.f64448c = new C5157d[]{A.f35898d};
                        aVarA.f64447b = false;
                        aVarA.f64449d = 8427;
                        b10.d(0, aVarA.a()).f(new g() { // from class: ce.M
                            @Override // Ve.g
                            public final /* synthetic */ void onSuccess(Object obj) {
                                C3202b c3202b = this.f37207a;
                                c3202b.getClass();
                                c3202b.f37235m = new C3204d((Bundle) obj);
                            }
                        });
                    } catch (RemoteException e10) {
                        throw new IllegalStateException("Failed to call addAppVisibilityListener", e10);
                    }
                } catch (RemoteException e11) {
                    throw new IllegalStateException("Failed to call getSessionManagerImpl", e11);
                }
            } catch (RemoteException e12) {
                throw new IllegalStateException("Failed to call getDiscoveryManagerImpl", e12);
            }
        } catch (RemoteException e13) {
            throw new IllegalStateException("Failed to call newCastContextImpl", e13);
        }
    }

    public static Ve.F d(Context context, ExecutorService executorService) {
        C5538m.d("Must be called from the main thread.");
        if (f37223p != null) {
            return Ve.n.e(f37223p);
        }
        final Context applicationContext = context.getApplicationContext();
        final InterfaceC3207g interfaceC3207gG = g(applicationContext);
        final C3203c castOptions = interfaceC3207gG.getCastOptions(applicationContext);
        final B b10 = new B(applicationContext);
        final Z z10 = new Z(applicationContext, m.d(applicationContext), castOptions, b10);
        return Ve.n.c(executorService, new Callable() { // from class: ce.N
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                Context context2 = applicationContext;
                C3203c c3203c = castOptions;
                InterfaceC3207g interfaceC3207g = interfaceC3207gG;
                Z z11 = z10;
                B b11 = b10;
                synchronized (C3202b.f37222o) {
                    try {
                        if (C3202b.f37223p == null) {
                            C3202b.f37223p = new C3202b(context2, c3203c, interfaceC3207g.getAdditionalSessionProviders(context2), z11, b11);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return C3202b.f37223p;
            }
        });
    }

    public static C3202b e(Context context) throws IllegalStateException {
        C5538m.d("Must be called from the main thread.");
        if (f37223p == null) {
            synchronized (f37222o) {
                if (f37223p == null) {
                    Context applicationContext = context.getApplicationContext();
                    InterfaceC3207g interfaceC3207gG = g(applicationContext);
                    C3203c castOptions = interfaceC3207gG.getCastOptions(applicationContext);
                    B b10 = new B(applicationContext);
                    try {
                        f37223p = new C3202b(applicationContext, castOptions, interfaceC3207gG.getAdditionalSessionProviders(applicationContext), new Z(applicationContext, m.d(applicationContext), castOptions, b10), b10);
                    } catch (C3206f e10) {
                        throw new RuntimeException(e10);
                    }
                }
            }
        }
        return f37223p;
    }

    public static InterfaceC3207g g(Context context) throws IllegalStateException {
        try {
            Bundle bundle = c.a(context).a(128, context.getPackageName()).metaData;
            if (bundle == null) {
                f37221n.c("Bundle is null", new Object[0]);
            }
            String string = bundle.getString("com.google.android.gms.cast.framework.OPTIONS_PROVIDER_CLASS_NAME");
            if (string != null) {
                return (InterfaceC3207g) Class.forName(string).asSubclass(InterfaceC3207g.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            }
            throw new IllegalStateException("The fully qualified name of the implementation of OptionsProvider must be provided as a metadata in the AndroidManifest.xml with key com.google.android.gms.cast.framework.OPTIONS_PROVIDER_CLASS_NAME.");
        } catch (PackageManager.NameNotFoundException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | NullPointerException | InvocationTargetException e10) {
            throw new IllegalStateException("Failed to initialize CastContext.", e10);
        }
    }

    public final int a(int i10) {
        Integer num;
        C3204d c3204d = this.f37235m;
        if (c3204d == null) {
            f37221n.c("castReasonCodes hasn't been initialized yet", new Object[0]);
            return 0;
        }
        Map map = c3204d.f37256a;
        if (map != null) {
            Integer numValueOf = Integer.valueOf(i10);
            if (map.containsKey(numValueOf) && (num = (Integer) map.get(numValueOf)) != null) {
                return num.intValue();
            }
        }
        return 0;
    }

    public final l b() throws IllegalStateException {
        C5538m.d("Must be called from the main thread.");
        try {
            return l.b(this.f37225b.d());
        } catch (RemoteException unused) {
            f37221n.b("Unable to call %s on %s.", "getMergedSelectorAsBundle", InterfaceC3218s.class.getSimpleName());
            return null;
        }
    }

    public final C3210j c() throws IllegalStateException {
        C5538m.d("Must be called from the main thread.");
        return this.f37226c;
    }

    public final void f(AbstractC3213m abstractC3213m) {
        C5538m.d("Must be called from the main thread.");
        C5538m.h(abstractC3213m);
        Z z10 = this.f37231h;
        C4377d0 c4377d0 = z10.f53041i;
        if (c4377d0 != null) {
            C4377d0.f53100j.a("unregister callback = %s", abstractC3213m);
            C5538m.d("Must be called from the main thread.");
            c4377d0.f53102b.remove(abstractC3213m);
            z10.f53038f.getClass();
            m.b();
            m.c().f12722f = null;
        }
    }
}
