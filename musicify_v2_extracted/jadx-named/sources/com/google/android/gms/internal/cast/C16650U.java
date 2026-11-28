package com.google.android.gms.internal.cast;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import be.C9988f;
import ge.C18732b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import p278N4.C3831l;
import p278N4.C3832m;
import p582ce.AbstractC10293I;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16650U extends C3832m.a {

    /* JADX INFO: renamed from: f */
    public static final C18732b f54436f = new C18732b("MRDiscoveryCallback", null);

    /* JADX INFO: renamed from: e */
    public final C16699a0 f54441e;

    /* JADX INFO: renamed from: c */
    public final Map f54439c = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: d */
    public final LinkedHashSet f54440d = new LinkedHashSet();

    /* JADX INFO: renamed from: b */
    public final Set f54438b = Collections.synchronizedSet(new LinkedHashSet());

    /* JADX INFO: renamed from: a */
    public final C16634S f54437a = new C16634S(this);

    public C16650U(Context context) {
        this.f54441e = new C16699a0(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m20458a(C3832m.g gVar, boolean z10) {
        boolean z11;
        Set setM20569r;
        boolean zRemove;
        C18732b c18732b = f54436f;
        c18732b.m24856a("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z10), gVar);
        Map map = this.f54439c;
        synchronized (map) {
            try {
                String strValueOf = String.valueOf(map.keySet());
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 45);
                sb2.append("appIdToRouteInfo has these appId route keys: ");
                sb2.append(strValueOf);
                c18732b.m24856a(sb2.toString(), new Object[0]);
                z11 = false;
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    C16619Q c16619q = (C16619Q) entry.getValue();
                    if (gVar.m5905h(c16619q.f54405b)) {
                        if (z10) {
                            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 32);
                            sb3.append("Adding/updating route for appId ");
                            sb3.append(str);
                            c18732b.m24856a(sb3.toString(), new Object[0]);
                            zRemove = c16619q.f54404a.add(gVar);
                            if (!zRemove) {
                                String strValueOf2 = String.valueOf(gVar);
                                StringBuilder sb4 = new StringBuilder(strValueOf2.length() + 32 + String.valueOf(str).length());
                                sb4.append("Route ");
                                sb4.append(strValueOf2);
                                sb4.append(" already exists for appId ");
                                sb4.append(str);
                                c18732b.m24858c(sb4.toString(), new Object[0]);
                            }
                        } else {
                            StringBuilder sb5 = new StringBuilder(String.valueOf(str).length() + 25);
                            sb5.append("Removing route for appId ");
                            sb5.append(str);
                            c18732b.m24856a(sb5.toString(), new Object[0]);
                            zRemove = c16619q.f54404a.remove(gVar);
                            if (!zRemove) {
                                String strValueOf3 = String.valueOf(gVar);
                                StringBuilder sb6 = new StringBuilder(strValueOf3.length() + 34 + String.valueOf(str).length());
                                sb6.append("Route ");
                                sb6.append(strValueOf3);
                                sb6.append(" already removed from appId ");
                                sb6.append(str);
                                c18732b.m24858c(sb6.toString(), new Object[0]);
                            }
                        }
                        z11 = zRemove;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z11) {
            f54436f.m24856a("Invoking callback.onRouteUpdated.", new Object[0]);
            synchronized (this.f54438b) {
                try {
                    HashMap map2 = new HashMap();
                    Map map3 = this.f54439c;
                    synchronized (map3) {
                        try {
                            for (String str2 : map3.keySet()) {
                                C16619Q c16619q2 = (C16619Q) map3.get(C16494A2.m20367a(str2));
                                if (c16619q2 == null) {
                                    int i10 = AbstractC16772i1.f54600c;
                                    setM20569r = C16862s1.f54719k;
                                } else {
                                    LinkedHashSet linkedHashSet = c16619q2.f54404a;
                                    int i11 = AbstractC16772i1.f54600c;
                                    Object[] array = linkedHashSet.toArray();
                                    setM20569r = AbstractC16772i1.m20569r(array.length, array);
                                }
                                if (!setM20569r.isEmpty()) {
                                    map2.put(str2, setM20569r);
                                }
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    AbstractC16763h1.m20552a(map2.entrySet());
                    Iterator it = this.f54438b.iterator();
                    while (it.hasNext()) {
                        ((AbstractC10293I) it.next()).m14777a();
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m20459b() {
        int size = this.f54440d.size();
        StringBuilder sb2 = new StringBuilder(String.valueOf(size).length() + 33);
        sb2.append("Starting RouteDiscovery with ");
        sb2.append(size);
        sb2.append(" IDs");
        C18732b c18732b = f54436f;
        c18732b.m24856a(sb2.toString(), new Object[0]);
        c18732b.m24856a("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.f54439c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m20460c();
        } else {
            new HandlerC16861s0(Looper.getMainLooper()).post(new Runnable() { // from class: com.google.android.gms.internal.cast.T
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f54425a.m20460c();
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m20460c() {
        C16699a0 c16699a0 = this.f54441e;
        if (c16699a0.f54494b == null) {
            c16699a0.f54494b = C3832m.m5880d(c16699a0.f54493a);
        }
        C3832m c3832m = c16699a0.f54494b;
        if (c3832m != null) {
            c3832m.m5890j(this);
        }
        LinkedHashSet<String> linkedHashSet = this.f54440d;
        synchronized (linkedHashSet) {
            try {
                for (String str : linkedHashSet) {
                    String strM14234a = C9988f.m14234a(str);
                    if (strM14234a == null) {
                        throw new IllegalArgumentException("category must not be null");
                    }
                    ArrayList<String> arrayList = new ArrayList<>();
                    if (!arrayList.contains(strM14234a)) {
                        arrayList.add(strM14234a);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putStringArrayList("controlCategories", arrayList);
                    C3831l c3831l = new C3831l(bundle, arrayList);
                    Map map = this.f54439c;
                    if (((C16619Q) map.get(str)) == null) {
                        map.put(str, new C16619Q(c3831l));
                    }
                    C18732b c18732b = f54436f;
                    String strM14234a2 = C9988f.m14234a(str);
                    StringBuilder sb2 = new StringBuilder(strM14234a2.length() + 49);
                    sb2.append("Adding mediaRouter callback for control category ");
                    sb2.append(strM14234a2);
                    c18732b.m24856a(sb2.toString(), new Object[0]);
                    if (c16699a0.f54494b == null) {
                        c16699a0.f54494b = C3832m.m5880d(c16699a0.f54493a);
                    }
                    c16699a0.f54494b.m5889a(c3831l, this, 4);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Map map2 = this.f54439c;
        f54436f.m24856a("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(map2.keySet())), new Object[0]);
    }

    @Override // p278N4.C3832m.a
    public final void onRouteAdded(C3832m c3832m, C3832m.g gVar) {
        f54436f.m24856a("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        m20458a(gVar, true);
    }

    @Override // p278N4.C3832m.a
    public final void onRouteChanged(C3832m c3832m, C3832m.g gVar) {
        f54436f.m24856a("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        m20458a(gVar, true);
    }

    @Override // p278N4.C3832m.a
    public final void onRouteRemoved(C3832m c3832m, C3832m.g gVar) {
        f54436f.m24856a("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        m20458a(gVar, false);
    }
}
