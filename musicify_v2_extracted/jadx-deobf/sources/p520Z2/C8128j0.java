package p520Z2;

import ai.C8535l;
import ai.C8541r;
import ai.C8543t;
import android.app.Application;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Context;
import androidx.glance.appwidget.AbstractC9045a;
import bi.C10056H;
import bi.C10077p;
import bi.C10080s;
import bi.C10083v;
import bi.C10085x;
import bi.C10086y;
import com.apple.android.music.library3.C12947Q0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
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
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19995z;
import p032Ba.C0287J;
import p104Eg.C1097b;
import p215K2.InterfaceC3125i;
import p276N2.C3806c;
import p296O2.AbstractC4310e;
import p296O2.C4313h;
import p355Qj.InterfaceC4864g;
import p480X2.InterfaceC7615r;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: Z2.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8128j0 {

    /* JADX INFO: renamed from: f */
    public static InterfaceC3125i<AbstractC4310e> f28172f;

    /* JADX INFO: renamed from: a */
    public final Context f28174a;

    /* JADX INFO: renamed from: b */
    public final AppWidgetManager f28175b;

    /* JADX INFO: renamed from: c */
    public final C8543t f28176c = C8535l.m11031b(new C0287J(this, 4));

    /* JADX INFO: renamed from: d */
    public static final a f28170d = new a();

    /* JADX INFO: renamed from: e */
    public static final C3806c f28171e = C1097b.m1805e("GlanceAppWidgetManager-" + Application.getProcessName(), null, null, 14);

    /* JADX INFO: renamed from: g */
    public static final AbstractC4310e.a<Set<String>> f28173g = C4313h.m6546e("list::Providers");

    /* JADX INFO: renamed from: Z2.j0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ InterfaceC23823l<Object>[] f28177a = {C19965G.f64588a.mo26500h(new C19995z("appManagerDataStore", "getAppManagerDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", a.class))};

        /* JADX INFO: renamed from: a */
        public static final AbstractC4310e.a m10654a(a aVar, String str) {
            aVar.getClass();
            return C4313h.m6545d("provider:" + str);
        }
    }

    /* JADX INFO: renamed from: Z2.j0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Map<ComponentName, String> f28178a;

        /* JADX INFO: renamed from: b */
        public final Map<String, List<ComponentName>> f28179b;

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
            return C19981l.m26521c(this.f28178a, bVar.f28178a) && C19981l.m26521c(this.f28179b, bVar.f28179b);
        }

        public final int hashCode() {
            return this.f28179b.hashCode() + (this.f28178a.hashCode() * 31);
        }

        public final String toString() {
            return "State(receiverToProviderName=" + this.f28178a + ", providerNameToReceivers=" + this.f28179b + ')';
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ b(int i10) {
            C10086y c10086y = C10086y.f36820a;
            this(c10086y, c10086y);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(Map<ComponentName, String> map, Map<String, ? extends List<ComponentName>> map2) {
            this.f28178a = map;
            this.f28179b = map2;
        }
    }

    public C8128j0(Context context) {
        this.f28174a = context;
        this.f28175b = AppWidgetManager.getInstance(context);
    }

    /* JADX INFO: renamed from: b */
    public static int m10648b(InterfaceC7615r interfaceC7615r) {
        if (interfaceC7615r instanceof C8124i) {
            return ((C8124i) interfaceC7615r).f28162a;
        }
        throw new IllegalArgumentException("This method only accepts App Widget Glance Id");
    }

    /* JADX INFO: renamed from: a */
    public final Object m10649a(AbstractC18781i abstractC18781i) {
        String packageName = this.f28174a.getPackageName();
        List<AppWidgetProviderInfo> installedProviders = this.f28175b.getInstalledProviders();
        ArrayList arrayList = new ArrayList();
        for (Object obj : installedProviders) {
            if (C19981l.m26521c(((AppWidgetProviderInfo) obj).provider.getPackageName(), packageName)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((AppWidgetProviderInfo) it.next()).provider.getClassName());
        }
        Object objMo4920a = ((InterfaceC3125i) this.f28176c.getValue()).mo4920a(new C8134l0(C10083v.m14433R0(arrayList2), null), abstractC18781i);
        return objMo4920a == EnumC18475a.COROUTINE_SUSPENDED ? objMo4920a : Unit.f64582a;
    }

    /* JADX INFO: renamed from: c */
    public final C8124i m10650c(int i10) {
        if (this.f28175b.getAppWidgetInfo(i10) != null) {
            return new C8124i(i10);
        }
        throw new IllegalArgumentException("Invalid AppWidget ID.");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Serializable m10651d(Class cls, AbstractC18775c abstractC18775c) {
        C8137m0 c8137m0;
        if (abstractC18775c instanceof C8137m0) {
            c8137m0 = (C8137m0) abstractC18775c;
            int i10 = c8137m0.f28215d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c8137m0.f28215d = i10 - Integer.MIN_VALUE;
            } else {
                c8137m0 = new C8137m0(this, abstractC18775c);
            }
        } else {
            c8137m0 = new C8137m0(this, abstractC18775c);
        }
        Object objM10652e = c8137m0.f28213b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c8137m0.f28215d;
        if (i11 == 0) {
            C8541r.m11034b(objM10652e);
            c8137m0.f28212a = cls;
            c8137m0.f28215d = 1;
            objM10652e = m10652e(c8137m0);
            if (objM10652e == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cls = c8137m0.f28212a;
            C8541r.m11034b(objM10652e);
        }
        b bVar = (b) objM10652e;
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("no canonical provider name");
        }
        List<ComponentName> list = bVar.f28179b.get(canonicalName);
        if (list == null) {
            return C10085x.f36819a;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int[] appWidgetIds = this.f28175b.getAppWidgetIds((ComponentName) it.next());
            ArrayList arrayList2 = new ArrayList(appWidgetIds.length);
            for (int i12 : appWidgetIds) {
                arrayList2.add(new C8124i(i12));
            }
            C10080s.m14400D(arrayList2, arrayList);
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
    /* JADX INFO: renamed from: e */
    public final Object m10652e(AbstractC18775c abstractC18775c) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        C8140n0 c8140n0;
        C8128j0 c8128j0;
        AbstractC4310e abstractC4310e;
        C8128j0 c8128j1;
        String packageName;
        Set<String> set;
        ArrayList arrayList;
        LinkedHashMap linkedHashMap;
        String str;
        Object arrayList2;
        ComponentName componentName;
        String str2;
        Pair pair;
        if (abstractC18775c instanceof C8140n0) {
            c8140n0 = (C8140n0) abstractC18775c;
            int i10 = c8140n0.f28224d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c8140n0.f28224d = i10 - Integer.MIN_VALUE;
            } else {
                c8140n0 = new C8140n0(this, abstractC18775c);
            }
        } else {
            c8140n0 = new C8140n0(this, abstractC18775c);
        }
        Object objM16692v = c8140n0.f28222b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c8140n0.f28224d;
        int i12 = 0;
        C8543t c8543t = this.f28176c;
        a aVar = f28170d;
        AbstractC4310e.a<Set<String>> aVar2 = f28173g;
        if (i11 == 0) {
            C8541r.m11034b(objM16692v);
            InterfaceC4864g data = ((InterfaceC3125i) c8543t.getValue()).getData();
            c8140n0.f28221a = this;
            c8140n0.f28224d = 1;
            objM16692v = C12947Q0.m16692v(data, c8140n0);
            if (objM16692v != enumC18475a) {
                c8128j0 = this;
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            c8128j0 = c8140n0.f28221a;
            C8541r.m11034b(objM16692v);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c8128j1 = c8140n0.f28221a;
            C8541r.m11034b(objM16692v);
        }
        abstractC4310e = (AbstractC4310e) objM16692v;
        c8128j0 = c8128j1;
        packageName = c8128j0.f28174a.getPackageName();
        set = (Set) abstractC4310e.mo6534c(aVar2);
        if (set == null) {
            return new b(i12);
        }
        arrayList = new ArrayList();
        for (String str3 : set) {
            componentName = new ComponentName(packageName, str3);
            str2 = (String) abstractC4310e.mo6534c(a.m10654a(aVar, str3));
            if (str2 == null) {
                pair = null;
            } else {
                pair = new Pair(componentName, str2);
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Map mapM14330y = C10056H.m14330y(arrayList);
        Set<Map.Entry> setEntrySet = mapM14330y.entrySet();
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
        return new b(mapM14330y, linkedHashMap);
        if (((AbstractC4310e) objM16692v).mo6534c(aVar2) == null) {
            objM16692v = null;
        }
        abstractC4310e = (AbstractC4310e) objM16692v;
        if (abstractC4310e == null) {
            c8140n0.f28221a = c8128j0;
            c8140n0.f28224d = 2;
            List<AppWidgetProviderInfo> installedProviders = this.f28175b.getInstalledProviders();
            ArrayList<AppWidgetProviderInfo> arrayList3 = new ArrayList();
            for (Object obj : installedProviders) {
                if (C19981l.m26521c(((AppWidgetProviderInfo) obj).provider.getPackageName(), this.f28174a.getPackageName())) {
                    arrayList3.add(obj);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            for (AppWidgetProviderInfo appWidgetProviderInfo : arrayList3) {
                aVar.getClass();
                Object objNewInstance = Class.forName(appWidgetProviderInfo.provider.getClassName()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                AbstractC9045a abstractC9045a = objNewInstance instanceof AbstractC9045a ? (AbstractC9045a) objNewInstance : null;
                if (abstractC9045a != null) {
                    arrayList4.add(abstractC9045a);
                }
            }
            objM16692v = ((InterfaceC3125i) c8543t.getValue()).mo4920a(new C8131k0(arrayList4, null), c8140n0);
            if (objM16692v != enumC18475a) {
                c8128j1 = c8128j0;
                abstractC4310e = (AbstractC4310e) objM16692v;
                c8128j0 = c8128j1;
            }
            return enumC18475a;
        }
        packageName = c8128j0.f28174a.getPackageName();
        set = (Set) abstractC4310e.mo6534c(aVar2);
        if (set == null) {
            return new b(i12);
        }
        arrayList = new ArrayList();
        while (r0.hasNext()) {
            componentName = new ComponentName(packageName, str3);
            str2 = (String) abstractC4310e.mo6534c(a.m10654a(aVar, str3));
            if (str2 == null) {
                pair = null;
            } else {
                pair = new Pair(componentName, str2);
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Map mapM14330y2 = C10056H.m14330y(arrayList);
        Set<Map.Entry> setEntrySet2 = mapM14330y2.entrySet();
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
        return new b(mapM14330y2, linkedHashMap);
    }

    /* JADX INFO: renamed from: f */
    public final Object m10653f(AbstractC9045a abstractC9045a, AbstractC8116f0 abstractC8116f0, AbstractC9045a.e eVar) {
        f28170d.getClass();
        String canonicalName = abstractC9045a.getClass().getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("no receiver name");
        }
        String canonicalName2 = abstractC8116f0.getClass().getCanonicalName();
        if (canonicalName2 == null) {
            throw new IllegalArgumentException("no provider name");
        }
        Object objMo4920a = ((InterfaceC3125i) this.f28176c.getValue()).mo4920a(new C8143o0(canonicalName, canonicalName2, null), eVar);
        return objMo4920a == EnumC18475a.COROUTINE_SUSPENDED ? objMo4920a : Unit.f64582a;
    }
}
