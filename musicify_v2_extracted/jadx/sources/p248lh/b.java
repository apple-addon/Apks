package p248lh;

import Re.RunnableC1913f1;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static volatile b f64481o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final p248lh.c f64482p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final HashMap f64483q;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k f64491h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ExecutorService f64492i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f64493j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f64494k;
    public final boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f64495m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f64496n;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f64487d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f64484a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f64485b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f64486c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f64488e = new e(this, Looper.getMainLooper());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p248lh.a f64489f = new p248lh.a(this);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RunnableC1913f1 f64490g = new RunnableC1913f1(this);

    /* JADX INFO: compiled from: MusicApp */
    public class a extends ThreadLocal<c> {
        @Override // java.lang.ThreadLocal
        public final c initialValue() {
            return new c();
        }
    }

    /* JADX INFO: renamed from: lh.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C0761b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f64497a;

        static {
            int[] iArr = new int[m.values().length];
            f64497a = iArr;
            try {
                iArr[m.PostThread.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f64497a[m.MainThread.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f64497a[m.BackgroundThread.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f64497a[m.Async.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f64498a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f64499b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f64500c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f64501d;
    }

    static {
        p248lh.c cVar = new p248lh.c();
        cVar.f64503a = p248lh.c.f64502b;
        f64482p = cVar;
        f64483q = new HashMap();
    }

    public b() {
        p248lh.c cVar = f64482p;
        cVar.getClass();
        this.f64491h = new k();
        this.f64493j = true;
        this.f64494k = true;
        this.l = true;
        this.f64495m = true;
        this.f64496n = true;
        this.f64492i = cVar.f64503a;
    }

    public static void a(ArrayList arrayList, Class[] clsArr) {
        for (Class cls : clsArr) {
            if (!arrayList.contains(cls)) {
                arrayList.add(cls);
                a(arrayList, cls.getInterfaces());
            }
        }
    }

    public static b b() {
        if (f64481o == null) {
            synchronized (b.class) {
                try {
                    if (f64481o == null) {
                        f64481o = new b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f64481o;
    }

    public final void c(g gVar) {
        Object obj = gVar.f64510a;
        l lVar = gVar.f64511b;
        gVar.f64510a = null;
        gVar.f64511b = null;
        gVar.f64512c = null;
        ArrayList arrayList = g.f64509d;
        synchronized (arrayList) {
            if (arrayList.size() < 10000) {
                arrayList.add(gVar);
            }
        }
        if (lVar.f64526d) {
            d(lVar, obj);
        }
    }

    public final void d(l lVar, Object obj) {
        try {
            lVar.f64524b.f64517a.invoke(lVar.f64523a, obj);
        } catch (IllegalAccessException e10) {
            throw new IllegalStateException("Unexpected exception", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            boolean z10 = obj instanceof i;
            boolean z11 = this.f64493j;
            if (z10) {
                if (z11) {
                    lVar.f64523a.getClass().toString();
                    i iVar = (i) obj;
                    Objects.toString(iVar.f64515a);
                    Objects.toString(iVar.f64516b);
                    return;
                }
                return;
            }
            if (z11) {
                obj.getClass().toString();
                lVar.f64523a.getClass().toString();
            }
            if (this.l) {
                f(new i(cause, obj, lVar.f64523a));
            }
        }
    }

    public final synchronized boolean e(Object obj) {
        return this.f64485b.containsKey(obj);
    }

    public final void f(Object obj) {
        c cVar = this.f64487d.get();
        ArrayList arrayList = cVar.f64498a;
        arrayList.add(obj);
        if (cVar.f64499b) {
            return;
        }
        cVar.f64500c = Looper.getMainLooper() == Looper.myLooper();
        cVar.f64499b = true;
        while (!arrayList.isEmpty()) {
            try {
                g(arrayList.remove(0), cVar);
            } catch (Throwable th2) {
                cVar.f64499b = false;
                cVar.f64500c = false;
                throw th2;
            }
        }
        cVar.f64499b = false;
        cVar.f64500c = false;
    }

    public final void g(Object obj, c cVar) throws Error {
        boolean zH;
        List list;
        Class<?> cls = obj.getClass();
        if (this.f64496n) {
            HashMap map = f64483q;
            synchronized (map) {
                try {
                    List list2 = (List) map.get(cls);
                    list = list2;
                    if (list2 == null) {
                        ArrayList arrayList = new ArrayList();
                        for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                            arrayList.add(superclass);
                            a(arrayList, superclass.getInterfaces());
                        }
                        f64483q.put(cls, arrayList);
                        list = arrayList;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            int size = list.size();
            zH = false;
            for (int i10 = 0; i10 < size; i10++) {
                zH |= h(obj, cVar, (Class) list.get(i10));
            }
        } else {
            zH = h(obj, cVar, cls);
        }
        if (zH) {
            return;
        }
        if (this.f64494k) {
            cls.toString();
        }
        if (!this.f64495m || cls == f.class || cls == i.class) {
            return;
        }
        f(new f(obj));
    }

    public final boolean h(Object obj, c cVar, Class<?> cls) {
        CopyOnWriteArrayList<l> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = (CopyOnWriteArrayList) this.f64484a.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        for (l lVar : copyOnWriteArrayList) {
            cVar.f64501d = obj;
            i(lVar, obj, cVar.f64500c);
        }
        return true;
    }

    public final void i(l lVar, Object obj, boolean z10) {
        int i10 = C0761b.f64497a[lVar.f64524b.f64518b.ordinal()];
        if (i10 == 1) {
            d(lVar, obj);
            return;
        }
        if (i10 == 2) {
            if (z10) {
                d(lVar, obj);
                return;
            }
            e eVar = this.f64488e;
            eVar.getClass();
            g gVarA = g.a(lVar, obj);
            synchronized (eVar) {
                try {
                    eVar.f64504a.a(gVarA);
                    if (!eVar.f64507d) {
                        eVar.f64507d = true;
                        if (!eVar.sendMessage(eVar.obtainMessage())) {
                            throw new d("Could not send handler message");
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return;
        }
        if (i10 != 3) {
            if (i10 != 4) {
                throw new IllegalStateException("Unknown thread mode: " + lVar.f64524b.f64518b);
            }
            RunnableC1913f1 runnableC1913f1 = this.f64490g;
            runnableC1913f1.getClass();
            ((h) runnableC1913f1.f17826b).a(g.a(lVar, obj));
            ((b) runnableC1913f1.f17827c).f64492i.execute(runnableC1913f1);
            return;
        }
        if (!z10) {
            d(lVar, obj);
            return;
        }
        p248lh.a aVar = this.f64489f;
        aVar.getClass();
        g gVarA2 = g.a(lVar, obj);
        synchronized (aVar) {
            try {
                aVar.f64478a.a(gVarA2);
                if (!aVar.f64480c) {
                    aVar.f64480c = true;
                    aVar.f64479b.f64492i.execute(aVar);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final synchronized void j(int i10, Object obj, boolean z10) {
        Iterator<j> it = this.f64491h.a(obj.getClass()).iterator();
        while (it.hasNext()) {
            k(obj, it.next(), z10, i10);
        }
    }

    public final void k(Object obj, j jVar, boolean z10, int i10) {
        Object obj2;
        Class<?> cls = jVar.f64519c;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.f64484a.get(cls);
        l lVar = new l(obj, jVar, i10);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            this.f64484a.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(lVar)) {
            throw new d("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i11 = 0; i11 <= size; i11++) {
            if (i11 == size || lVar.f64525c > ((l) copyOnWriteArrayList.get(i11)).f64525c) {
                copyOnWriteArrayList.add(i11, lVar);
                break;
            }
        }
        List arrayList = (List) this.f64485b.get(obj);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f64485b.put(obj, arrayList);
        }
        arrayList.add(cls);
        if (z10) {
            synchronized (this.f64486c) {
                obj2 = this.f64486c.get(cls);
            }
            if (obj2 != null) {
                i(lVar, obj2, Looper.getMainLooper() == Looper.myLooper());
            }
        }
    }

    public final synchronized void l(Object obj) {
        try {
            List list = (List) this.f64485b.get(obj);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    List list2 = (List) this.f64484a.get((Class) it.next());
                    if (list2 != null) {
                        int size = list2.size();
                        int i10 = 0;
                        while (i10 < size) {
                            l lVar = (l) list2.get(i10);
                            if (lVar.f64523a == obj) {
                                lVar.f64526d = false;
                                list2.remove(i10);
                                i10--;
                                size--;
                            }
                            i10++;
                        }
                    }
                }
                this.f64485b.remove(obj);
            } else {
                obj.getClass().toString();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
