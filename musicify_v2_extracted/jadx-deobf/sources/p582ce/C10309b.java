package p582ce;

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
import be.C9953A;
import com.apple.android.music.common.views.RunnableC12123b;
import com.google.android.gms.internal.cast.BinderC16531F;
import com.google.android.gms.internal.cast.BinderC16690Z;
import com.google.android.gms.internal.cast.C16494A2;
import com.google.android.gms.internal.cast.C16539G;
import com.google.android.gms.internal.cast.C16563J;
import com.google.android.gms.internal.cast.C16619Q;
import com.google.android.gms.internal.cast.C16650U;
import com.google.android.gms.internal.cast.C16723c6;
import com.google.android.gms.internal.cast.C16726d0;
import com.google.android.gms.internal.cast.C16852r0;
import com.google.android.gms.internal.cast.HandlerC16861s0;
import com.google.android.gms.internal.cast.InterfaceExecutorServiceC16714b6;
import com.google.android.gms.internal.cast.ScheduledExecutorServiceC16750f6;
import ge.C18721B;
import ge.C18732b;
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
import je.C19514d;
import ne.C20856m;
import p278N4.C3831l;
import p278N4.C3832m;
import p307Od.C4483n;
import p371Re.C5134E0;
import p452Ve.C7190F;
import p452Ve.C7204n;
import p452Ve.InterfaceC7197g;
import p742l2.C20117a;
import p750le.AbstractC20376p;
import p899ue.C23514c;
import ve.BinderC23744b;

/* JADX INFO: renamed from: ce.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10309b {

    /* JADX INFO: renamed from: n */
    public static final C18732b f37800n = new C18732b("CastContext", null);

    /* JADX INFO: renamed from: o */
    public static final Object f37801o = new Object();

    /* JADX INFO: renamed from: p */
    public static volatile C10309b f37802p;

    /* JADX INFO: renamed from: a */
    public final Context f37803a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC10326s f37804b;

    /* JADX INFO: renamed from: c */
    public final C10317j f37805c;

    /* JADX INFO: renamed from: d */
    public final C10321n f37806d;

    /* JADX INFO: renamed from: e */
    public final C10310c f37807e;

    /* JADX INFO: renamed from: f */
    public final C18721B f37808f;

    /* JADX INFO: renamed from: g */
    public final BinderC16531F f37809g;

    /* JADX INFO: renamed from: h */
    public final BinderC16690Z f37810h;

    /* JADX INFO: renamed from: i */
    public final C16650U f37811i;

    /* JADX INFO: renamed from: j */
    public final List f37812j;

    /* JADX INFO: renamed from: k */
    public final C16726d0 f37813k;

    /* JADX INFO: renamed from: l */
    public final C16563J f37814l;

    /* JADX INFO: renamed from: m */
    public C10311d f37815m;

    public C10309b(Context context, C10310c c10310c, List list, BinderC16690Z binderC16690Z, C18721B c18721b) throws C10313f {
        ConnectivityManager connectivityManager;
        LinkProperties linkProperties;
        this.f37803a = context;
        this.f37807e = c10310c;
        this.f37810h = binderC16690Z;
        this.f37808f = c18721b;
        this.f37812j = list;
        this.f37811i = new C16650U(context);
        this.f37813k = binderC16690Z.f54477i;
        this.f37814l = !TextUtils.isEmpty(c10310c.f37824a) ? new C16563J(context, c10310c, binderC16690Z) : null;
        HashMap map = new HashMap();
        C16563J c16563j = this.f37814l;
        if (c16563j != null) {
            map.put(c16563j.f37857b, c16563j.f37858c);
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC10319l abstractC10319l = (AbstractC10319l) it.next();
                C20856m.m27428i(abstractC10319l, "Additional SessionProvider must not be null.");
                String str = abstractC10319l.f37857b;
                C20856m.m27425f(str, "Category for SessionProvider must not be null or empty string.");
                C20856m.m27420a("SessionProvider for category " + str + " already added", !map.containsKey(str));
                map.put(str, abstractC10319l.f37858c);
            }
        }
        c10310c.f37821M = new C10301Q(1);
        try {
            InterfaceC10326s interfaceC10326sMo20402U1 = C16539G.m20387a(context).mo20402U1(new BinderC23744b(context.getApplicationContext()), c10310c, binderC16690Z, map);
            this.f37804b = interfaceC10326sMo20402U1;
            try {
                this.f37806d = new C10321n(interfaceC10326sMo20402U1.mo14810g());
                try {
                    C10317j c10317j = new C10317j(interfaceC10326sMo20402U1.mo14811h(), context);
                    this.f37805c = c10317j;
                    C20856m.m27425f("PrecacheManager", "The log tag cannot be null or empty.");
                    C16726d0 c16726d0 = this.f37813k;
                    if (c16726d0 != null) {
                        c16726d0.f54546g = c10317j;
                        HandlerC16861s0 handlerC16861s0 = c16726d0.f54542c;
                        C20856m.m27427h(handlerC16861s0);
                        handlerC16861s0.post(new RunnableC12123b(c16726d0, 1));
                    }
                    ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(3);
                    C16852r0 c16852r0 = new C16852r0(context, executorServiceNewFixedThreadPool instanceof InterfaceExecutorServiceC16714b6 ? (InterfaceExecutorServiceC16714b6) executorServiceNewFixedThreadPool : executorServiceNewFixedThreadPool instanceof ScheduledExecutorService ? new ScheduledExecutorServiceC16750f6((ScheduledExecutorService) executorServiceNewFixedThreadPool) : new C16723c6(executorServiceNewFixedThreadPool));
                    C20856m.m27425f("BaseNetUtils", "The log tag cannot be null or empty.");
                    C16852r0.f54697l.m24856a("Start monitoring connectivity changes", new Object[0]);
                    if (!c16852r0.f54703f && (connectivityManager = c16852r0.f54700c) != null) {
                        Context context2 = c16852r0.f54704g;
                        if (C20117a.m26661a(context2, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                            Network activeNetwork = connectivityManager.getActiveNetwork();
                            if (activeNetwork != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
                                c16852r0.m20643a(activeNetwork, linkProperties);
                            }
                            NetworkRequest.Builder builderAddTransportType = new NetworkRequest.Builder().addTransportType(1);
                            if (c16852r0.f54706i) {
                                builderAddTransportType.setIncludeOtherUidNetworks(true);
                            } else {
                                context2.registerReceiver(c16852r0.f54707j, new IntentFilter("android.net.wifi.STATE_CHANGE"));
                            }
                            connectivityManager.registerNetworkCallback(builderAddTransportType.build(), c16852r0.f54699b);
                            c16852r0.f54703f = true;
                        }
                    }
                    BinderC16531F binderC16531F = new BinderC16531F();
                    this.f37809g = binderC16531F;
                    try {
                        interfaceC10326sMo20402U1.mo14812v1(binderC16531F);
                        binderC16531F.f54334f.add(this.f37811i.f54437a);
                        if (!Collections.unmodifiableList(c10310c.f37835x).isEmpty()) {
                            f37800n.m24858c("Setting Route Discovery for appIds: ".concat(String.valueOf(Collections.unmodifiableList(this.f37807e.f37835x))), new Object[0]);
                            C16650U c16650u = this.f37811i;
                            List listUnmodifiableList = Collections.unmodifiableList(this.f37807e.f37835x);
                            c16650u.getClass();
                            C18732b c18732b = C16650U.f54436f;
                            int size = listUnmodifiableList.size();
                            StringBuilder sb2 = new StringBuilder(String.valueOf(size).length() + 26);
                            sb2.append("SetRouteDiscovery for ");
                            sb2.append(size);
                            sb2.append(" IDs");
                            c18732b.m24856a(sb2.toString(), new Object[0]);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                            Iterator it2 = listUnmodifiableList.iterator();
                            while (it2.hasNext()) {
                                linkedHashSet.add(C16494A2.m20367a((String) it2.next()));
                            }
                            Map map2 = c16650u.f54439c;
                            c18732b.m24856a("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(map2.keySet())), new Object[0]);
                            HashMap map3 = new HashMap();
                            synchronized (map2) {
                                try {
                                    for (String str2 : linkedHashSet) {
                                        C16619Q c16619q = (C16619Q) map2.get(C16494A2.m20367a(str2));
                                        if (c16619q != null) {
                                            map3.put(str2, c16619q);
                                        }
                                    }
                                    map2.clear();
                                    map2.putAll(map3);
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            c18732b.m24856a("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(map2.keySet())), new Object[0]);
                            LinkedHashSet linkedHashSet2 = c16650u.f54440d;
                            synchronized (linkedHashSet2) {
                                linkedHashSet2.clear();
                                linkedHashSet2.addAll(linkedHashSet);
                            }
                            c16650u.m20459b();
                        }
                        c18721b.m24840e(new String[]{"com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE", "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE", "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_ANALYTICS_CONSENT_TIMEOUT_SECONDS"}).mo9666f(new C5134E0(this));
                        AbstractC20376p.a aVarM26842a = AbstractC20376p.m26842a();
                        aVarM26842a.f66090a = new C4483n(c18721b, new String[]{"com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"});
                        aVarM26842a.f66092c = new C19514d[]{C9953A.f36453d};
                        aVarM26842a.f66091b = false;
                        aVarM26842a.f66093d = 8427;
                        c18721b.m26404d(0, aVarM26842a.m26843a()).mo9666f(new InterfaceC7197g() { // from class: ce.M
                            @Override // p452Ve.InterfaceC7197g
                            public final /* synthetic */ void onSuccess(Object obj) {
                                C10309b c10309b = this.f37786a;
                                c10309b.getClass();
                                c10309b.f37815m = new C10311d((Bundle) obj);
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

    /* JADX INFO: renamed from: d */
    public static C7190F m14778d(Context context, ExecutorService executorService) {
        C20856m.m27423d("Must be called from the main thread.");
        if (f37802p != null) {
            return C7204n.m9693e(f37802p);
        }
        final Context applicationContext = context.getApplicationContext();
        final InterfaceC10314g interfaceC10314gM14780g = m14780g(applicationContext);
        final C10310c castOptions = interfaceC10314gM14780g.getCastOptions(applicationContext);
        final C18721B c18721b = new C18721B(applicationContext);
        final BinderC16690Z binderC16690Z = new BinderC16690Z(applicationContext, C3832m.m5880d(applicationContext), castOptions, c18721b);
        return C7204n.m9691c(executorService, new Callable() { // from class: ce.N
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                Context context2 = applicationContext;
                C10310c c10310c = castOptions;
                InterfaceC10314g interfaceC10314g = interfaceC10314gM14780g;
                BinderC16690Z binderC16690Z2 = binderC16690Z;
                C18721B c18721b2 = c18721b;
                synchronized (C10309b.f37801o) {
                    try {
                        if (C10309b.f37802p == null) {
                            C10309b.f37802p = new C10309b(context2, c10310c, interfaceC10314g.getAdditionalSessionProviders(context2), binderC16690Z2, c18721b2);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return C10309b.f37802p;
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public static C10309b m14779e(Context context) throws IllegalStateException {
        C20856m.m27423d("Must be called from the main thread.");
        if (f37802p == null) {
            synchronized (f37801o) {
                if (f37802p == null) {
                    Context applicationContext = context.getApplicationContext();
                    InterfaceC10314g interfaceC10314gM14780g = m14780g(applicationContext);
                    C10310c castOptions = interfaceC10314gM14780g.getCastOptions(applicationContext);
                    C18721B c18721b = new C18721B(applicationContext);
                    try {
                        f37802p = new C10309b(applicationContext, castOptions, interfaceC10314gM14780g.getAdditionalSessionProviders(applicationContext), new BinderC16690Z(applicationContext, C3832m.m5880d(applicationContext), castOptions, c18721b), c18721b);
                    } catch (C10313f e10) {
                        throw new RuntimeException(e10);
                    }
                }
            }
        }
        return f37802p;
    }

    /* JADX INFO: renamed from: g */
    public static InterfaceC10314g m14780g(Context context) throws IllegalStateException {
        try {
            Bundle bundle = C23514c.m29838a(context).m29835a(128, context.getPackageName()).metaData;
            if (bundle == null) {
                f37800n.m24858c("Bundle is null", new Object[0]);
            }
            String string = bundle.getString("com.google.android.gms.cast.framework.OPTIONS_PROVIDER_CLASS_NAME");
            if (string != null) {
                return (InterfaceC10314g) Class.forName(string).asSubclass(InterfaceC10314g.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            }
            throw new IllegalStateException("The fully qualified name of the implementation of OptionsProvider must be provided as a metadata in the AndroidManifest.xml with key com.google.android.gms.cast.framework.OPTIONS_PROVIDER_CLASS_NAME.");
        } catch (PackageManager.NameNotFoundException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | NullPointerException | InvocationTargetException e10) {
            throw new IllegalStateException("Failed to initialize CastContext.", e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m14781a(int i10) {
        Integer num;
        C10311d c10311d = this.f37815m;
        if (c10311d == null) {
            f37800n.m24858c("castReasonCodes hasn't been initialized yet", new Object[0]);
            return 0;
        }
        Map map = c10311d.f37837a;
        if (map != null) {
            Integer numValueOf = Integer.valueOf(i10);
            if (map.containsKey(numValueOf) && (num = (Integer) map.get(numValueOf)) != null) {
                return num.intValue();
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public final C3831l m14782b() throws IllegalStateException {
        C20856m.m27423d("Must be called from the main thread.");
        try {
            return C3831l.m5873b(this.f37804b.mo14809d());
        } catch (RemoteException unused) {
            f37800n.m24857b("Unable to call %s on %s.", "getMergedSelectorAsBundle", InterfaceC10326s.class.getSimpleName());
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final C10317j m14783c() throws IllegalStateException {
        C20856m.m27423d("Must be called from the main thread.");
        return this.f37805c;
    }

    /* JADX INFO: renamed from: f */
    public final void m14784f(AbstractC10320m abstractC10320m) {
        C20856m.m27423d("Must be called from the main thread.");
        C20856m.m27427h(abstractC10320m);
        BinderC16690Z binderC16690Z = this.f37810h;
        C16726d0 c16726d0 = binderC16690Z.f54477i;
        if (c16726d0 != null) {
            C16726d0.f54539j.m24856a("unregister callback = %s", abstractC10320m);
            C20856m.m27423d("Must be called from the main thread.");
            c16726d0.f54541b.remove(abstractC10320m);
            binderC16690Z.f54474f.getClass();
            C3832m.m5878b();
            C3832m.m5879c().f12876f = null;
        }
    }
}
