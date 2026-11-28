package vg;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Stack;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p003A3.C0051f;
import p038Bg.C0400e;
import p038Bg.C0402g;
import p046C2.C0479e;
import p060Cg.C0639b;
import p060Cg.C0642e;
import p060Cg.C0642e.a;
import p082Dg.C0864h;
import p101Ed.C1061c;
import p104Eg.C1096a;
import p104Eg.C1099d;
import p122Fd.C1414a;
import p163Hd.C1962y;
import p371Re.C5127C3;
import p452Ve.C7190F;
import p452Ve.C7202l;
import p452Ve.C7204n;
import p935wg.C24705i;
import p957xg.AbstractC25131l;
import p957xg.C25122c;
import p957xg.C25124e;
import p957xg.C25125f;
import p957xg.C25132m;
import p957xg.C25134o;
import p978yg.AbstractC25403F;
import p978yg.C25406b;
import p978yg.C25409e;
import p978yg.C25416l;
import p978yg.C25417m;
import p978yg.C25418n;
import p978yg.C25420p;
import p978yg.C25421q;
import p978yg.C25422r;
import p978yg.C25426v;
import p978yg.C25427w;
import p978yg.C25428x;
import p978yg.C25429y;
import p999zg.C25914a;
import sg.C23203g;

/* JADX INFO: renamed from: vg.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23780S {

    /* JADX INFO: renamed from: a */
    public final C23764B f79548a;

    /* JADX INFO: renamed from: b */
    public final C0400e f79549b;

    /* JADX INFO: renamed from: c */
    public final C0639b f79550c;

    /* JADX INFO: renamed from: d */
    public final C25125f f79551d;

    /* JADX INFO: renamed from: e */
    public final C25134o f79552e;

    /* JADX INFO: renamed from: f */
    public final C23773K f79553f;

    /* JADX INFO: renamed from: g */
    public final C24705i f79554g;

    public C23780S(C23764B c23764b, C0400e c0400e, C0639b c0639b, C25125f c25125f, C25134o c25134o, C23773K c23773k, C24705i c24705i) {
        this.f79548a = c23764b;
        this.f79549b = c0400e;
        this.f79550c = c0639b;
        this.f79551d = c25125f;
        this.f79552e = c25134o;
        this.f79553f = c23773k;
        this.f79554g = c24705i;
    }

    /* JADX INFO: renamed from: a */
    public static C25416l m30139a(C25416l c25416l, C25125f c25125f, C25134o c25134o, Map map) {
        Map mapUnmodifiableMap;
        Map mapUnmodifiableMap2;
        Map mapUnmodifiableMap3;
        AbstractC25403F.e.d.a.b bVar;
        C25416l.a aVarM31563g = c25416l.m31563g();
        String strMo31251b = c25125f.f85723b.mo31251b();
        if (strMo31251b != null) {
            aVarM31563g.f87443e = new C25426v(strMo31251b);
        } else {
            Log.isLoggable("FirebaseCrashlytics", 2);
        }
        boolean zIsEmpty = map.isEmpty();
        C25134o.a aVar = c25134o.f85758d;
        if (zIsEmpty) {
            C25124e reference = aVar.f85762a.getReference();
            synchronized (reference) {
                mapUnmodifiableMap2 = Collections.unmodifiableMap(new HashMap(reference.f85718a));
            }
        } else {
            C25124e reference2 = aVar.f85762a.getReference();
            synchronized (reference2) {
                mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(reference2.f85718a));
            }
            HashMap map2 = new HashMap(mapUnmodifiableMap);
            for (Map.Entry entry : map.entrySet()) {
                String strM31255a = C25124e.m31255a(1024, (String) entry.getKey());
                if (map2.size() < 64 || map2.containsKey(strM31255a)) {
                    map2.put(strM31255a, C25124e.m31255a(1024, (String) entry.getValue()));
                }
            }
            mapUnmodifiableMap2 = Collections.unmodifiableMap(map2);
        }
        List<AbstractC25403F.c> listM30142d = m30142d(mapUnmodifiableMap2);
        C25124e reference3 = c25134o.f85759e.f85762a.getReference();
        synchronized (reference3) {
            mapUnmodifiableMap3 = Collections.unmodifiableMap(new HashMap(reference3.f85718a));
        }
        List<AbstractC25403F.c> listM30142d2 = m30142d(mapUnmodifiableMap3);
        if (!listM30142d.isEmpty() || !listM30142d2.isEmpty()) {
            C25417m.a aVarMo31511h = c25416l.f87435c.mo31511h();
            aVarMo31511h.f87454b = listM30142d;
            aVarMo31511h.f87455c = listM30142d2;
            if (aVarMo31511h.f87460h != 1 || (bVar = aVarMo31511h.f87453a) == null) {
                StringBuilder sb2 = new StringBuilder();
                if (aVarMo31511h.f87453a == null) {
                    sb2.append(" execution");
                }
                if ((aVarMo31511h.f87460h & 1) == 0) {
                    sb2.append(" uiOrientation");
                }
                throw new IllegalStateException(C0051f.m133d("Missing required properties:", sb2));
            }
            aVarM31563g.f87441c = new C25417m(bVar, listM30142d, listM30142d2, aVarMo31511h.f87456d, aVarMo31511h.f87457e, aVarMo31511h.f87458f, aVarMo31511h.f87459g);
        }
        return aVarM31563g.m31564a();
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC25403F.e.d m30140b(C25416l c25416l, C25134o c25134o) {
        List listUnmodifiableList;
        C25132m c25132m = c25134o.f85760f;
        synchronized (c25132m) {
            listUnmodifiableList = Collections.unmodifiableList(new ArrayList(c25132m.f85749a));
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < listUnmodifiableList.size(); i10++) {
            AbstractC25131l abstractC25131l = (AbstractC25131l) listUnmodifiableList.get(i10);
            C25427w.a aVar = new C25427w.a();
            String strMo31249f = abstractC25131l.mo31249f();
            if (strMo31249f == null) {
                throw new NullPointerException("Null variantId");
            }
            String strMo31247d = abstractC25131l.mo31247d();
            if (strMo31247d == null) {
                throw new NullPointerException("Null rolloutId");
            }
            aVar.f87519a = new C25428x(strMo31247d, strMo31249f);
            String strMo31245b = abstractC25131l.mo31245b();
            if (strMo31245b == null) {
                throw new NullPointerException("Null parameterKey");
            }
            aVar.f87520b = strMo31245b;
            String strMo31246c = abstractC25131l.mo31246c();
            if (strMo31246c == null) {
                throw new NullPointerException("Null parameterValue");
            }
            aVar.f87521c = strMo31246c;
            aVar.f87522d = abstractC25131l.mo31248e();
            aVar.f87523e = (byte) (aVar.f87523e | 1);
            arrayList.add(aVar.m31568a());
        }
        if (arrayList.isEmpty()) {
            return c25416l;
        }
        C25416l.a aVarM31563g = c25416l.m31563g();
        aVarM31563g.f87444f = new C25429y(arrayList);
        return aVarM31563g.m31564a();
    }

    /* JADX INFO: renamed from: c */
    public static C23780S m30141c(Context context, C23773K c23773k, C0402g c0402g, C23782a c23782a, C25125f c25125f, C25134o c25134o, C1096a c1096a, C0864h c0864h, C5127C3 c5127c3, C23793l c23793l, C24705i c24705i) {
        C23764B c23764b = new C23764B(context, c23773k, c23782a, c1096a, c0864h);
        C0400e c0400e = new C0400e(c0402g, c0864h, c23793l);
        C25914a c25914a = C0639b.f2144b;
        C1962y.m3270b(context);
        return new C23780S(c23764b, c0400e, new C0639b(new C0642e(C1962y.m3269a().m3271c(new C1414a(C0639b.f2145c, C0639b.f2146d)).mo1788a("FIREBASE_CRASHLYTICS_REPORT", new C1061c("json"), C0639b.f2147e), c0864h.m1525b(), c5127c3)), c25125f, c25134o, c23773k, c24705i);
    }

    /* JADX INFO: renamed from: d */
    public static List<AbstractC25403F.c> m30142d(Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key == null) {
                throw new NullPointerException("Null key");
            }
            String value = entry.getValue();
            if (value == null) {
                throw new NullPointerException("Null value");
            }
            arrayList.add(new C25409e(key, value));
        }
        Collections.sort(arrayList, new C23779Q());
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: e */
    public final void m30143e(Throwable th2, Thread thread, String str, final C25122c c25122c, boolean z10) {
        C1096a c1096a;
        final boolean zEquals = str.equals("crash");
        C23764B c23764b = this.f79548a;
        Context context = c23764b.f79509a;
        int i10 = context.getResources().getConfiguration().orientation;
        Stack stack = new Stack();
        for (Throwable cause = th2; cause != null; cause = cause.getCause()) {
            stack.push(cause);
        }
        C1099d c1099d = null;
        while (true) {
            boolean zIsEmpty = stack.isEmpty();
            c1096a = c23764b.f79512d;
            if (zIsEmpty) {
                break;
            }
            Throwable th3 = (Throwable) stack.pop();
            c1099d = new C1099d(th3.getLocalizedMessage(), th3.getClass().getName(), c1096a.mo1386b(th3.getStackTrace()), c1099d);
        }
        C25416l.a aVar = new C25416l.a();
        aVar.f87440b = str;
        aVar.f87439a = c25122c.f85716b;
        aVar.f87445g = (byte) (aVar.f87445g | 1);
        AbstractC25403F.e.d.a.c cVarM29498c = C23203g.f77432a.m29498c(context);
        Boolean boolValueOf = cVarM29498c.mo31537a() > 0 ? Boolean.valueOf(cVarM29498c.mo31537a() != 100) : null;
        ArrayList arrayListM29497b = C23203g.m29497b(context);
        byte b10 = (byte) 1;
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = c1099d.f3401c;
        String name = thread.getName();
        Boolean bool = boolValueOf;
        if (name == null) {
            throw new NullPointerException("Null name");
        }
        byte b11 = (byte) 1;
        List listM30119d = C23764B.m30119d(stackTraceElementArr, 4);
        if (listM30119d == null) {
            throw new NullPointerException("Null frames");
        }
        if (b11 != 1) {
            StringBuilder sb2 = new StringBuilder();
            if (b11 == 0) {
                sb2.append(" importance");
            }
            throw new IllegalStateException(C0051f.m133d("Missing required properties:", sb2));
        }
        arrayList.add(new C25422r(4, name, listM30119d));
        if (z10) {
            Iterator<Map.Entry<Thread, StackTraceElement[]>> it = Thread.getAllStackTraces().entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<Thread, StackTraceElement[]> next = it.next();
                Thread key = next.getKey();
                if (!key.equals(thread)) {
                    StackTraceElement[] stackTraceElementArrMo1386b = c1096a.mo1386b(next.getValue());
                    String name2 = key.getName();
                    if (name2 == null) {
                        throw new NullPointerException("Null name");
                    }
                    List listM30119d2 = C23764B.m30119d(stackTraceElementArrMo1386b, 0);
                    if (listM30119d2 == null) {
                        throw new NullPointerException("Null frames");
                    }
                    if (b11 != 1) {
                        StringBuilder sb3 = new StringBuilder();
                        if (b11 == 0) {
                            sb3.append(" importance");
                        }
                        throw new IllegalStateException(C0051f.m133d("Missing required properties:", sb3));
                    }
                    arrayList.add(new C25422r(0, name2, listM30119d2));
                }
                it = it;
                c1096a = c1096a;
            }
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        C25420p c25420pM30118c = C23764B.m30118c(c1099d, 0);
        C25421q c25421qM30120e = C23764B.m30120e();
        List<AbstractC25403F.e.d.a.b.AbstractC26295a> listM30121a = c23764b.m30121a();
        if (listM30121a == null) {
            throw new NullPointerException("Null binaries");
        }
        C25418n c25418n = new C25418n(listUnmodifiableList, c25420pM30118c, null, c25421qM30120e, listM30121a);
        if (b10 != 1) {
            StringBuilder sb4 = new StringBuilder();
            if (b10 == 0) {
                sb4.append(" uiOrientation");
            }
            throw new IllegalStateException(C0051f.m133d("Missing required properties:", sb4));
        }
        aVar.f87441c = new C25417m(c25418n, null, null, bool, cVarM29498c, arrayListM29497b, i10);
        aVar.f87442d = c23764b.m30122b(i10);
        C25416l c25416lM31564a = aVar.m31564a();
        C25125f c25125f = this.f79551d;
        C25134o c25134o = this.f79552e;
        final AbstractC25403F.e.d dVarM30140b = m30140b(m30139a(c25416lM31564a, c25125f, c25134o, c25122c.f85717c), c25134o);
        if (z10) {
            this.f79549b.m711d(dVarM30140b, c25122c.f85715a, zEquals);
        } else {
            this.f79554g.f84183b.m30703a(new Runnable() { // from class: vg.P
                @Override // java.lang.Runnable
                public final void run() {
                    C23780S c23780s = this.f79544a;
                    c23780s.getClass();
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    c23780s.f79549b.m711d(dVarM30140b, c25122c.f85715a, zEquals);
                }
            });
        }
    }

    /* JADX INFO: renamed from: f */
    public final C7190F m30144f(String str, Executor executor) {
        C7202l<AbstractC23765C> c7202l;
        ArrayList<File> arrayListM709b = this.f79549b.m709b();
        ArrayList<AbstractC23765C> arrayList = new ArrayList();
        for (File file : arrayListM709b) {
            try {
                C25914a c25914a = C0400e.f1414g;
                String strM707e = C0400e.m707e(file);
                c25914a.getClass();
                arrayList.add(new C23783b(C25914a.m32263i(strM707e), file.getName(), file));
            } catch (IOException unused) {
                Objects.toString(file);
                file.delete();
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (AbstractC23765C c23783b : arrayList) {
            if (str == null || str.equals(c23783b.mo30125c())) {
                C0639b c0639b = this.f79550c;
                boolean z10 = true;
                if (c23783b.mo30123a().mo31441f() == null || c23783b.mo30123a().mo31440e() == null) {
                    C23772J c23772jM30132b = this.f79553f.m30132b(true);
                    C25406b.a aVarMo31448m = c23783b.mo30123a().mo31448m();
                    aVarMo31448m.f87346e = c23772jM30132b.f79533a;
                    C25406b.a aVarMo31448m2 = aVarMo31448m.m31559a().mo31448m();
                    aVarMo31448m2.f87347f = c23772jM30132b.f79534b;
                    c23783b = new C23783b(aVarMo31448m2.m31559a(), c23783b.mo30125c(), c23783b.mo30124b());
                }
                boolean z11 = str != null;
                C0642e c0642e = c0639b.f2148a;
                synchronized (c0642e.f2161f) {
                    try {
                        c7202l = new C7202l<>();
                        if (z11) {
                            ((AtomicInteger) c0642e.f2164i.f17429a).getAndIncrement();
                            if (c0642e.f2161f.size() >= c0642e.f2160e) {
                                z10 = false;
                            }
                            if (z10) {
                                Log.isLoggable("FirebaseCrashlytics", 3);
                                c0642e.f2161f.size();
                                Log.isLoggable("FirebaseCrashlytics", 3);
                                c0642e.f2162g.execute(c0642e.new a(c23783b, c7202l));
                                Log.isLoggable("FirebaseCrashlytics", 3);
                                c7202l.m9688d(c23783b);
                            } else {
                                c0642e.m1211a();
                                Log.isLoggable("FirebaseCrashlytics", 3);
                                ((AtomicInteger) c0642e.f2164i.f17430b).getAndIncrement();
                                c7202l.m9688d(c23783b);
                            }
                        } else {
                            c0642e.m1212b(c23783b, c7202l);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                arrayList2.add(c7202l.f24506a.mo9668h(executor, new C0479e(this, 7)));
            }
        }
        return C7204n.m9694f(arrayList2);
    }
}
