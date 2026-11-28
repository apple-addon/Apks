package p443vg;

import Bg.e;
import Bg.g;
import Cg.b;
import Cg.e.a;
import Dg.h;
import Ed.c;
import Eg.a;
import Eg.d;
import Re.C3;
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
import p462wg.i;
import p481xg.f;
import p481xg.o;
import p501yg.C6922b;
import p501yg.C6925e;
import p501yg.F;
import p501yg.l;
import p501yg.m;
import p501yg.n;
import p501yg.p;
import p501yg.q;
import p501yg.r;
import p501yg.v;
import p501yg.w;
import p501yg.x;
import p501yg.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f77786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f77787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f77788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f77789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o f77790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final K f77791f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f77792g;

    public S(B b10, e eVar, b bVar, f fVar, o oVar, K k10, i iVar) {
        this.f77786a = b10;
        this.f77787b = eVar;
        this.f77788c = bVar;
        this.f77789d = fVar;
        this.f77790e = oVar;
        this.f77791f = k10;
        this.f77792g = iVar;
    }

    public static l a(l lVar, f fVar, o oVar, Map map) {
        Map mapUnmodifiableMap;
        Map mapUnmodifiableMap2;
        Map mapUnmodifiableMap3;
        F.e.d.a.b bVar;
        l.a aVarG = lVar.g();
        String strB = fVar.f83866b.b();
        if (strB != null) {
            aVarG.f85542e = new v(strB);
        } else {
            Log.isLoggable("FirebaseCrashlytics", 2);
        }
        boolean zIsEmpty = map.isEmpty();
        o.a aVar = oVar.f83901d;
        if (zIsEmpty) {
            p481xg.e reference = aVar.f83905a.getReference();
            synchronized (reference) {
                mapUnmodifiableMap2 = Collections.unmodifiableMap(new HashMap(reference.f83861a));
            }
        } else {
            p481xg.e reference2 = aVar.f83905a.getReference();
            synchronized (reference2) {
                mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(reference2.f83861a));
            }
            HashMap map2 = new HashMap(mapUnmodifiableMap);
            for (Map.Entry entry : map.entrySet()) {
                String strA = p481xg.e.a(1024, (String) entry.getKey());
                if (map2.size() < 64 || map2.containsKey(strA)) {
                    map2.put(strA, p481xg.e.a(1024, (String) entry.getValue()));
                }
            }
            mapUnmodifiableMap2 = Collections.unmodifiableMap(map2);
        }
        List<F.c> listD = d(mapUnmodifiableMap2);
        p481xg.e reference3 = oVar.f83902e.f83905a.getReference();
        synchronized (reference3) {
            mapUnmodifiableMap3 = Collections.unmodifiableMap(new HashMap(reference3.f83861a));
        }
        List<F.c> listD2 = d(mapUnmodifiableMap3);
        if (!listD.isEmpty() || !listD2.isEmpty()) {
            m.a aVarH = lVar.f85534c.h();
            aVarH.f85553b = listD;
            aVarH.f85554c = listD2;
            if (aVarH.f85559h != 1 || (bVar = aVarH.f85552a) == null) {
                StringBuilder sb2 = new StringBuilder();
                if (aVarH.f85552a == null) {
                    sb2.append(" execution");
                }
                if ((aVarH.f85559h & 1) == 0) {
                    sb2.append(" uiOrientation");
                }
                throw new IllegalStateException(A3.f.d("Missing required properties:", sb2));
            }
            aVarG.f85540c = new m(bVar, listD, listD2, aVarH.f85555d, aVarH.f85556e, aVarH.f85557f, aVarH.f85558g);
        }
        return aVarG.a();
    }

    public static F.e.d b(l lVar, o oVar) {
        List listUnmodifiableList;
        p481xg.m mVar = oVar.f83903f;
        synchronized (mVar) {
            listUnmodifiableList = Collections.unmodifiableList(new ArrayList(mVar.f83892a));
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < listUnmodifiableList.size(); i10++) {
            p481xg.l lVar2 = (p481xg.l) listUnmodifiableList.get(i10);
            w.a aVar = new w.a();
            String strF = lVar2.f();
            if (strF == null) {
                throw new NullPointerException("Null variantId");
            }
            String strD = lVar2.d();
            if (strD == null) {
                throw new NullPointerException("Null rolloutId");
            }
            aVar.f85618a = new x(strD, strF);
            String strB = lVar2.b();
            if (strB == null) {
                throw new NullPointerException("Null parameterKey");
            }
            aVar.f85619b = strB;
            String strC = lVar2.c();
            if (strC == null) {
                throw new NullPointerException("Null parameterValue");
            }
            aVar.f85620c = strC;
            aVar.f85621d = lVar2.e();
            aVar.f85622e = (byte) (aVar.f85622e | 1);
            arrayList.add(aVar.a());
        }
        if (arrayList.isEmpty()) {
            return lVar;
        }
        l.a aVarG = lVar.g();
        aVarG.f85543f = new y(arrayList);
        return aVarG.a();
    }

    public static S c(Context context, K k10, g gVar, C6346a c6346a, f fVar, o oVar, a aVar, h hVar, C3 c10, C6357l c6357l, i iVar) {
        B b10 = new B(context, k10, c6346a, aVar, hVar);
        e eVar = new e(gVar, hVar, c6357l);
        p521zg.a aVar2 = b.f2147b;
        Hd.y.b(context);
        return new S(b10, eVar, new b(new Cg.e(Hd.y.a().c(new Fd.a(b.f2148c, b.f2149d)).a("FIREBASE_CRASHLYTICS_REPORT", new c("json"), b.f2150e), hVar.b(), c10)), fVar, oVar, k10, iVar);
    }

    public static List<F.c> d(Map<String, String> map) {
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
            arrayList.add(new C6925e(key, value));
        }
        Collections.sort(arrayList, new Q());
        return Collections.unmodifiableList(arrayList);
    }

    public final void e(Throwable th2, Thread thread, String str, final p481xg.c cVar, boolean z10) {
        a aVar;
        final boolean zEquals = str.equals("crash");
        B b10 = this.f77786a;
        Context context = b10.f77747a;
        int i10 = context.getResources().getConfiguration().orientation;
        Stack stack = new Stack();
        for (Throwable cause = th2; cause != null; cause = cause.getCause()) {
            stack.push(cause);
        }
        d dVar = null;
        while (true) {
            boolean zIsEmpty = stack.isEmpty();
            aVar = b10.f77750d;
            if (zIsEmpty) {
                break;
            }
            Throwable th3 = (Throwable) stack.pop();
            dVar = new d(th3.getLocalizedMessage(), th3.getClass().getName(), aVar.b(th3.getStackTrace()), dVar);
        }
        l.a aVar2 = new l.a();
        aVar2.f85539b = str;
        aVar2.f85538a = cVar.f83859b;
        aVar2.f85544g = (byte) (aVar2.f85544g | 1);
        F.e.d.a.c cVarC = p385sg.g.f75698a.c(context);
        Boolean boolValueOf = cVarC.a() > 0 ? Boolean.valueOf(cVarC.a() != 100) : null;
        ArrayList arrayListB = p385sg.g.b(context);
        byte b11 = (byte) 1;
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = dVar.f3393c;
        String name = thread.getName();
        Boolean bool = boolValueOf;
        if (name == null) {
            throw new NullPointerException("Null name");
        }
        byte b12 = (byte) 1;
        List listD = B.d(stackTraceElementArr, 4);
        if (listD == null) {
            throw new NullPointerException("Null frames");
        }
        if (b12 != 1) {
            StringBuilder sb2 = new StringBuilder();
            if (b12 == 0) {
                sb2.append(" importance");
            }
            throw new IllegalStateException(A3.f.d("Missing required properties:", sb2));
        }
        arrayList.add(new r(4, name, listD));
        if (z10) {
            Iterator<Map.Entry<Thread, StackTraceElement[]>> it = Thread.getAllStackTraces().entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<Thread, StackTraceElement[]> next = it.next();
                Thread key = next.getKey();
                if (!key.equals(thread)) {
                    StackTraceElement[] stackTraceElementArrB = aVar.b(next.getValue());
                    String name2 = key.getName();
                    if (name2 == null) {
                        throw new NullPointerException("Null name");
                    }
                    List listD2 = B.d(stackTraceElementArrB, 0);
                    if (listD2 == null) {
                        throw new NullPointerException("Null frames");
                    }
                    if (b12 != 1) {
                        StringBuilder sb3 = new StringBuilder();
                        if (b12 == 0) {
                            sb3.append(" importance");
                        }
                        throw new IllegalStateException(A3.f.d("Missing required properties:", sb3));
                    }
                    arrayList.add(new r(0, name2, listD2));
                }
                it = it;
                aVar = aVar;
            }
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        p pVarC = B.c(dVar, 0);
        q qVarE = B.e();
        List<F.e.d.a.b.AbstractC0899a> listA = b10.a();
        if (listA == null) {
            throw new NullPointerException("Null binaries");
        }
        n nVar = new n(listUnmodifiableList, pVarC, null, qVarE, listA);
        if (b11 != 1) {
            StringBuilder sb4 = new StringBuilder();
            if (b11 == 0) {
                sb4.append(" uiOrientation");
            }
            throw new IllegalStateException(A3.f.d("Missing required properties:", sb4));
        }
        aVar2.f85540c = new m(nVar, null, null, bool, cVarC, arrayListB, i10);
        aVar2.f85541d = b10.b(i10);
        l lVarA = aVar2.a();
        f fVar = this.f77789d;
        o oVar = this.f77790e;
        final F.e.d dVarB = b(a(lVarA, fVar, oVar, cVar.f83860c), oVar);
        if (z10) {
            this.f77787b.d(dVarB, cVar.f83858a, zEquals);
        } else {
            this.f77792g.f82339b.a(new Runnable() { // from class: vg.P
                @Override // java.lang.Runnable
                public final void run() {
                    S s10 = this.f77782a;
                    s10.getClass();
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    s10.f77787b.d(dVarB, cVar.f83858a, zEquals);
                }
            });
        }
    }

    public final Ve.F f(String str, Executor executor) {
        Ve.l<C> lVar;
        ArrayList<File> arrayListB = this.f77787b.b();
        ArrayList<C> arrayList = new ArrayList();
        for (File file : arrayListB) {
            try {
                p521zg.a aVar = e.f1426g;
                String strE = e.e(file);
                aVar.getClass();
                arrayList.add(new C6347b(p521zg.a.i(strE), file.getName(), file));
            } catch (IOException unused) {
                Objects.toString(file);
                file.delete();
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (C c6347b : arrayList) {
            if (str == null || str.equals(c6347b.c())) {
                b bVar = this.f77788c;
                boolean z10 = true;
                if (c6347b.a().f() == null || c6347b.a().e() == null) {
                    J jB = this.f77791f.b(true);
                    C6922b.a aVarM = c6347b.a().m();
                    aVarM.f85448e = jB.f77771a;
                    C6922b.a aVarM2 = aVarM.a().m();
                    aVarM2.f85449f = jB.f77772b;
                    c6347b = new C6347b(aVarM2.a(), c6347b.c(), c6347b.b());
                }
                boolean z11 = str != null;
                Cg.e eVar = bVar.f2151a;
                synchronized (eVar.f2164f) {
                    try {
                        lVar = new Ve.l<>();
                        if (z11) {
                            ((AtomicInteger) eVar.f2167i.f17210a).getAndIncrement();
                            if (eVar.f2164f.size() >= eVar.f2163e) {
                                z10 = false;
                            }
                            if (z10) {
                                Log.isLoggable("FirebaseCrashlytics", 3);
                                eVar.f2164f.size();
                                Log.isLoggable("FirebaseCrashlytics", 3);
                                eVar.f2165g.execute(eVar.new a(c6347b, lVar));
                                Log.isLoggable("FirebaseCrashlytics", 3);
                                lVar.d(c6347b);
                            } else {
                                eVar.a();
                                Log.isLoggable("FirebaseCrashlytics", 3);
                                ((AtomicInteger) eVar.f2167i.f17211b).getAndIncrement();
                                lVar.d(c6347b);
                            }
                        } else {
                            eVar.b(c6347b, lVar);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                arrayList2.add(lVar.f24187a.h(executor, new C2.e(this, 7)));
            }
        }
        return Ve.n.f(arrayList2);
    }
}
