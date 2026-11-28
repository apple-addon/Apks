package com.google.android.gms.internal.cast;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import p038be.C3117f;
import p146ge.C4993b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U extends N4.m.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C4993b f53000f = new C4993b("MRDiscoveryCallback", null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C4353a0 f53005e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f53003c = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f53004d = new LinkedHashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f53002b = Collections.synchronizedSet(new LinkedHashSet());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S f53001a = new S(this);

    public U(Context context) {
        this.f53005e = new C4353a0(context);
    }

    public final void a(N4.m.g gVar, boolean z10) {
        boolean z11;
        Set setR;
        boolean zRemove;
        C4993b c4993b = f53000f;
        c4993b.a("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z10), gVar);
        Map map = this.f53003c;
        synchronized (map) {
            try {
                String strValueOf = String.valueOf(map.keySet());
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 45);
                sb2.append("appIdToRouteInfo has these appId route keys: ");
                sb2.append(strValueOf);
                c4993b.a(sb2.toString(), new Object[0]);
                z11 = false;
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    Q q2 = (Q) entry.getValue();
                    if (gVar.h(q2.f52969b)) {
                        if (z10) {
                            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 32);
                            sb3.append("Adding/updating route for appId ");
                            sb3.append(str);
                            c4993b.a(sb3.toString(), new Object[0]);
                            zRemove = q2.f52968a.add(gVar);
                            if (!zRemove) {
                                String strValueOf2 = String.valueOf(gVar);
                                StringBuilder sb4 = new StringBuilder(strValueOf2.length() + 32 + String.valueOf(str).length());
                                sb4.append("Route ");
                                sb4.append(strValueOf2);
                                sb4.append(" already exists for appId ");
                                sb4.append(str);
                                c4993b.c(sb4.toString(), new Object[0]);
                            }
                        } else {
                            StringBuilder sb5 = new StringBuilder(String.valueOf(str).length() + 25);
                            sb5.append("Removing route for appId ");
                            sb5.append(str);
                            c4993b.a(sb5.toString(), new Object[0]);
                            zRemove = q2.f52968a.remove(gVar);
                            if (!zRemove) {
                                String strValueOf3 = String.valueOf(gVar);
                                StringBuilder sb6 = new StringBuilder(strValueOf3.length() + 34 + String.valueOf(str).length());
                                sb6.append("Route ");
                                sb6.append(strValueOf3);
                                sb6.append(" already removed from appId ");
                                sb6.append(str);
                                c4993b.c(sb6.toString(), new Object[0]);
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
            f53000f.a("Invoking callback.onRouteUpdated.", new Object[0]);
            synchronized (this.f53002b) {
                try {
                    HashMap map2 = new HashMap();
                    Map map3 = this.f53003c;
                    synchronized (map3) {
                        try {
                            for (String str2 : map3.keySet()) {
                                Q q10 = (Q) map3.get(A2.a(str2));
                                if (q10 == null) {
                                    int i10 = AbstractC4418i1.f53161c;
                                    setR = C4497s1.f53279k;
                                } else {
                                    LinkedHashSet linkedHashSet = q10.f52968a;
                                    int i11 = AbstractC4418i1.f53161c;
                                    Object[] array = linkedHashSet.toArray();
                                    setR = AbstractC4418i1.r(array.length, array);
                                }
                                if (!setR.isEmpty()) {
                                    map2.put(str2, setR);
                                }
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    AbstractC4410h1.a(map2.entrySet());
                    Iterator it = this.f53002b.iterator();
                    while (it.hasNext()) {
                        ((p060ce.I) it.next()).a();
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    public final void b() {
        int size = this.f53004d.size();
        StringBuilder sb2 = new StringBuilder(String.valueOf(size).length() + 33);
        sb2.append("Starting RouteDiscovery with ");
        sb2.append(size);
        sb2.append(" IDs");
        C4993b c4993b = f53000f;
        c4993b.a(sb2.toString(), new Object[0]);
        c4993b.a("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.f53003c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            c();
        } else {
            new HandlerC4496s0(Looper.getMainLooper()).post(new Runnable() { // from class: com.google.android.gms.internal.cast.T
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f52989a.c();
                }
            });
        }
    }

    public final void c() {
        C4353a0 c4353a0 = this.f53005e;
        if (c4353a0.f53057b == null) {
            c4353a0.f53057b = N4.m.d(c4353a0.f53056a);
        }
        N4.m mVar = c4353a0.f53057b;
        if (mVar != null) {
            mVar.j(this);
        }
        LinkedHashSet<String> linkedHashSet = this.f53004d;
        synchronized (linkedHashSet) {
            try {
                for (String str : linkedHashSet) {
                    String strA = C3117f.a(str);
                    if (strA == null) {
                        throw new IllegalArgumentException("category must not be null");
                    }
                    ArrayList<String> arrayList = new ArrayList<>();
                    if (!arrayList.contains(strA)) {
                        arrayList.add(strA);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putStringArrayList("controlCategories", arrayList);
                    N4.l lVar = new N4.l(bundle, arrayList);
                    Map map = this.f53003c;
                    if (((Q) map.get(str)) == null) {
                        map.put(str, new Q(lVar));
                    }
                    C4993b c4993b = f53000f;
                    String strA2 = C3117f.a(str);
                    StringBuilder sb2 = new StringBuilder(strA2.length() + 49);
                    sb2.append("Adding mediaRouter callback for control category ");
                    sb2.append(strA2);
                    c4993b.a(sb2.toString(), new Object[0]);
                    if (c4353a0.f53057b == null) {
                        c4353a0.f53057b = N4.m.d(c4353a0.f53056a);
                    }
                    c4353a0.f53057b.a(lVar, this, 4);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Map map2 = this.f53003c;
        f53000f.a("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(map2.keySet())), new Object[0]);
    }

    @Override // N4.m.a
    public final void onRouteAdded(N4.m mVar, N4.m.g gVar) {
        f53000f.a("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        a(gVar, true);
    }

    @Override // N4.m.a
    public final void onRouteChanged(N4.m mVar, N4.m.g gVar) {
        f53000f.a("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        a(gVar, true);
    }

    @Override // N4.m.a
    public final void onRouteRemoved(N4.m mVar, N4.m.g gVar) {
        f53000f.a("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        a(gVar, false);
    }
}
