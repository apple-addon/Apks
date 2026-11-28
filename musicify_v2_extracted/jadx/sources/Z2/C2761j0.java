package Z2;

import K2.InterfaceC1581i;
import Qj.InterfaceC1832g;
import android.app.Application;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Context;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: renamed from: Z2.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2761j0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static InterfaceC1581i<O2.e> f27780f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f27782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AppWidgetManager f27783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p020ai.t f27784c = p020ai.l.b(new Ba.J(this, 4));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f27778d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final N2.c f27779e = Eg.b.e("GlanceAppWidgetManager-" + Application.getProcessName(), null, null, 14);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final O2.e.a<Set<String>> f27781g = O2.h.e("list::Providers");

    /* JADX INFO: renamed from: Z2.j0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ p445vi.l<Object>[] f27785a = {kotlin.jvm.internal.G.f62970a.h(new kotlin.jvm.internal.z("appManagerDataStore", "getAppManagerDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", a.class))};

        public static final O2.e.a a(a aVar, String str) {
            aVar.getClass();
            return O2.h.d("provider:" + str);
        }
    }

    /* JADX INFO: renamed from: Z2.j0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Map<ComponentName, String> f27786a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map<String, List<ComponentName>> f27787b;

        public b() {
            this(0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.l.c(this.f27786a, bVar.f27786a) && kotlin.jvm.internal.l.c(this.f27787b, bVar.f27787b);
        }

        public final int hashCode() {
            return this.f27787b.hashCode() + (this.f27786a.hashCode() * 31);
        }

        public final String toString() {
            return "State(receiverToProviderName=" + this.f27786a + ", providerNameToReceivers=" + this.f27787b + ')';
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ b(int i10) {
            p042bi.y yVar = p042bi.y.f36259a;
            this(yVar, yVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(Map<ComponentName, String> map, Map<String, ? extends List<ComponentName>> map2) {
            this.f27786a = map;
            this.f27787b = map2;
        }
    }

    public C2761j0(Context context) {
        this.f27782a = context;
        this.f27783b = AppWidgetManager.getInstance(context);
    }

    public static int b(X2.r rVar) {
        if (rVar instanceof C2758i) {
            return ((C2758i) rVar).f27770a;
        }
        throw new IllegalArgumentException("This method only accepts App Widget Glance Id");
    }

    public final Object a(p150gi.i iVar) {
        String packageName = this.f27782a.getPackageName();
        List<AppWidgetProviderInfo> installedProviders = this.f27783b.getInstalledProviders();
        ArrayList arrayList = new ArrayList();
        for (Object obj : installedProviders) {
            if (kotlin.jvm.internal.l.c(((AppWidgetProviderInfo) obj).provider.getPackageName(), packageName)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(p042bi.p.A(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((AppWidgetProviderInfo) it.next()).provider.getClassName());
        }
        Object objA = ((InterfaceC1581i) this.f27784c.getValue()).a(new C2765l0(p042bi.v.R0(arrayList2), null), iVar);
        return objA == p129fi.a.COROUTINE_SUSPENDED ? objA : Unit.f62964a;
    }

    public final C2758i c(int i10) {
        if (this.f27783b.getAppWidgetInfo(i10) != null) {
            return new C2758i(i10);
        }
        throw new IllegalArgumentException("Invalid AppWidget ID.");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable d(Class cls, p150gi.c cVar) {
        C2767m0 c2767m0;
        if (cVar instanceof C2767m0) {
            c2767m0 = (C2767m0) cVar;
            int i10 = c2767m0.f27822d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2767m0.f27822d = i10 - Integer.MIN_VALUE;
            } else {
                c2767m0 = new C2767m0(this, cVar);
            }
        } else {
            c2767m0 = new C2767m0(this, cVar);
        }
        Object objE = c2767m0.f27820b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c2767m0.f27822d;
        if (i11 == 0) {
            p020ai.r.b(objE);
            c2767m0.f27819a = cls;
            c2767m0.f27822d = 1;
            objE = e(c2767m0);
            if (objE == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cls = c2767m0.f27819a;
            p020ai.r.b(objE);
        }
        b bVar = (b) objE;
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("no canonical provider name");
        }
        List<ComponentName> list = bVar.f27787b.get(canonicalName);
        if (list == null) {
            return p042bi.x.f36258a;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int[] appWidgetIds = this.f27783b.getAppWidgetIds((ComponentName) it.next());
            ArrayList arrayList2 = new ArrayList(appWidgetIds.length);
            for (int i12 : appWidgetIds) {
                arrayList2.add(new C2758i(i12));
            }
            p042bi.s.D(arrayList2, arrayList);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0104  */
    /* JADX WARN: Code duplicated, block: B:50:0x010a  */
    /* JADX WARN: Code duplicated, block: B:53:0x011b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0132  */
    /* JADX WARN: Code duplicated, block: B:56:0x0134  */
    /* JADX WARN: Code duplicated, block: B:62:0x015a  */
    /* JADX WARN: Code duplicated, block: B:64:0x016c  */
    /* JADX WARN: Code duplicated, block: B:69:0x013b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0115 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0174 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(p150gi.c cVar) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        C2769n0 c2769n0;
        C2761j0 c2761j0;
        O2.e eVar;
        C2761j0 c2761j1;
        String packageName;
        Set<String> set;
        ArrayList arrayList;
        LinkedHashMap linkedHashMap;
        String str;
        Object arrayList2;
        ComponentName componentName;
        String str2;
        Pair pair;
        if (cVar instanceof C2769n0) {
            c2769n0 = (C2769n0) cVar;
            int i10 = c2769n0.f27831d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2769n0.f27831d = i10 - Integer.MIN_VALUE;
            } else {
                c2769n0 = new C2769n0(this, cVar);
            }
        } else {
            c2769n0 = new C2769n0(this, cVar);
        }
        Object objV = c2769n0.f27829b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c2769n0.f27831d;
        int i12 = 0;
        p020ai.t tVar = this.f27784c;
        a aVar2 = f27778d;
        O2.e.a<Set<String>> aVar3 = f27781g;
        if (i11 == 0) {
            p020ai.r.b(objV);
            InterfaceC1832g data = ((InterfaceC1581i) tVar.getValue()).getData();
            c2769n0.f27828a = this;
            c2769n0.f27831d = 1;
            objV = com.apple.android.music.library3.Q0.v(data, c2769n0);
            if (objV != aVar) {
                c2761j0 = this;
            }
            return aVar;
        }
        if (i11 == 1) {
            c2761j0 = c2769n0.f27828a;
            p020ai.r.b(objV);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c2761j1 = c2769n0.f27828a;
            p020ai.r.b(objV);
        }
        eVar = (O2.e) objV;
        c2761j0 = c2761j1;
        packageName = c2761j0.f27782a.getPackageName();
        set = (Set) eVar.c(aVar3);
        if (set == null) {
            return new b(i12);
        }
        arrayList = new ArrayList();
        for (String str3 : set) {
            componentName = new ComponentName(packageName, str3);
            str2 = (String) eVar.c(a.a(aVar2, str3));
            if (str2 == null) {
                pair = null;
            } else {
                pair = new Pair(componentName, str2);
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Map mapY = p042bi.H.y(arrayList);
        Set<Map.Entry> setEntrySet = mapY.entrySet();
        linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : setEntrySet) {
            str = (String) entry.getValue();
            arrayList2 = linkedHashMap.get(str);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(str, arrayList2);
            }
            ((List) arrayList2).add((ComponentName) entry.getKey());
        }
        return new b(mapY, linkedHashMap);
        if (((O2.e) objV).c(aVar3) == null) {
            objV = null;
        }
        eVar = (O2.e) objV;
        if (eVar == null) {
            c2769n0.f27828a = c2761j0;
            c2769n0.f27831d = 2;
            List<AppWidgetProviderInfo> installedProviders = this.f27783b.getInstalledProviders();
            ArrayList<AppWidgetProviderInfo> arrayList3 = new ArrayList();
            for (Object obj : installedProviders) {
                if (kotlin.jvm.internal.l.c(((AppWidgetProviderInfo) obj).provider.getPackageName(), this.f27782a.getPackageName())) {
                    arrayList3.add(obj);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            for (AppWidgetProviderInfo appWidgetProviderInfo : arrayList3) {
                aVar2.getClass();
                Object objNewInstance = Class.forName(appWidgetProviderInfo.provider.getClassName()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                androidx.glance.appwidget.a aVar4 = objNewInstance instanceof androidx.glance.appwidget.a ? (androidx.glance.appwidget.a) objNewInstance : null;
                if (aVar4 != null) {
                    arrayList4.add(aVar4);
                }
            }
            objV = ((InterfaceC1581i) tVar.getValue()).a(new C2763k0(arrayList4, null), c2769n0);
            if (objV != aVar) {
                c2761j1 = c2761j0;
                eVar = (O2.e) objV;
                c2761j0 = c2761j1;
            }
            return aVar;
        }
        packageName = c2761j0.f27782a.getPackageName();
        set = (Set) eVar.c(aVar3);
        if (set == null) {
            return new b(i12);
        }
        arrayList = new ArrayList();
        while (r0.hasNext()) {
            componentName = new ComponentName(packageName, str3);
            str2 = (String) eVar.c(a.a(aVar2, str3));
            if (str2 == null) {
                pair = null;
            } else {
                pair = new Pair(componentName, str2);
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Map mapY2 = p042bi.H.y(arrayList);
        Set<Map.Entry> setEntrySet2 = mapY2.entrySet();
        linkedHashMap = new LinkedHashMap();
        while (r0.hasNext()) {
            str = (String) entry.getValue();
            arrayList2 = linkedHashMap.get(str);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(str, arrayList2);
            }
            ((List) arrayList2).add((ComponentName) entry.getKey());
        }
        return new b(mapY2, linkedHashMap);
    }

    public final Object f(androidx.glance.appwidget.a aVar, AbstractC2753f0 abstractC2753f0, androidx.glance.appwidget.a.e eVar) {
        f27778d.getClass();
        String canonicalName = aVar.getClass().getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("no receiver name");
        }
        String canonicalName2 = abstractC2753f0.getClass().getCanonicalName();
        if (canonicalName2 == null) {
            throw new IllegalArgumentException("no provider name");
        }
        Object objA = ((InterfaceC1581i) this.f27784c.getValue()).a(new C2771o0(canonicalName, canonicalName2, null), eVar);
        return objA == p129fi.a.COROUTINE_SUSPENDED ? objA : Unit.f62964a;
    }
}
