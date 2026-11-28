package p753lh;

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
import p371Re.RunnableC5274f1;

/* JADX INFO: renamed from: lh.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20390b {

    /* JADX INFO: renamed from: o */
    public static volatile C20390b f66126o;

    /* JADX INFO: renamed from: p */
    public static final C20391c f66127p;

    /* JADX INFO: renamed from: q */
    public static final HashMap f66128q;

    /* JADX INFO: renamed from: h */
    public final C20399k f66136h;

    /* JADX INFO: renamed from: i */
    public final ExecutorService f66137i;

    /* JADX INFO: renamed from: j */
    public final boolean f66138j;

    /* JADX INFO: renamed from: k */
    public final boolean f66139k;

    /* JADX INFO: renamed from: l */
    public final boolean f66140l;

    /* JADX INFO: renamed from: m */
    public final boolean f66141m;

    /* JADX INFO: renamed from: n */
    public final boolean f66142n;

    /* JADX INFO: renamed from: d */
    public final a f66132d = new a();

    /* JADX INFO: renamed from: a */
    public final HashMap f66129a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final HashMap f66130b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final ConcurrentHashMap f66131c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e */
    public final HandlerC20393e f66133e = new HandlerC20393e(this, Looper.getMainLooper());

    /* JADX INFO: renamed from: f */
    public final RunnableC20389a f66134f = new RunnableC20389a(this);

    /* JADX INFO: renamed from: g */
    public final RunnableC5274f1 f66135g = new RunnableC5274f1(this);

    /* JADX INFO: renamed from: lh.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends ThreadLocal<c> {
        @Override // java.lang.ThreadLocal
        public final c initialValue() {
            return new c();
        }
    }

    /* JADX INFO: renamed from: lh.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f66143a;

        static {
            int[] iArr = new int[EnumC20401m.values().length];
            f66143a = iArr;
            try {
                iArr[EnumC20401m.PostThread.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f66143a[EnumC20401m.MainThread.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f66143a[EnumC20401m.BackgroundThread.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f66143a[EnumC20401m.Async.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: lh.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final ArrayList f66144a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public boolean f66145b;

        /* JADX INFO: renamed from: c */
        public boolean f66146c;

        /* JADX INFO: renamed from: d */
        public Object f66147d;
    }

    static {
        C20391c c20391c = new C20391c();
        c20391c.f66149a = C20391c.f66148b;
        f66127p = c20391c;
        f66128q = new HashMap();
    }

    public C20390b() {
        C20391c c20391c = f66127p;
        c20391c.getClass();
        this.f66136h = new C20399k();
        this.f66138j = true;
        this.f66139k = true;
        this.f66140l = true;
        this.f66141m = true;
        this.f66142n = true;
        this.f66137i = c20391c.f66149a;
    }

    /* JADX INFO: renamed from: a */
    public static void m26862a(ArrayList arrayList, Class[] clsArr) {
        for (Class cls : clsArr) {
            if (!arrayList.contains(cls)) {
                arrayList.add(cls);
                m26862a(arrayList, cls.getInterfaces());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static C20390b m26863b() {
        if (f66126o == null) {
            synchronized (C20390b.class) {
                try {
                    if (f66126o == null) {
                        f66126o = new C20390b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f66126o;
    }

    /* JADX INFO: renamed from: c */
    public final void m26864c(C20395g c20395g) {
        Object obj = c20395g.f66156a;
        C20400l c20400l = c20395g.f66157b;
        c20395g.f66156a = null;
        c20395g.f66157b = null;
        c20395g.f66158c = null;
        ArrayList arrayList = C20395g.f66155d;
        synchronized (arrayList) {
            if (arrayList.size() < 10000) {
                arrayList.add(c20395g);
            }
        }
        if (c20400l.f66172d) {
            m26865d(c20400l, obj);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m26865d(C20400l c20400l, Object obj) {
        try {
            c20400l.f66170b.f66163a.invoke(c20400l.f66169a, obj);
        } catch (IllegalAccessException e10) {
            throw new IllegalStateException("Unexpected exception", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            boolean z10 = obj instanceof C20397i;
            boolean z11 = this.f66138j;
            if (z10) {
                if (z11) {
                    c20400l.f66169a.getClass().toString();
                    C20397i c20397i = (C20397i) obj;
                    Objects.toString(c20397i.f66161a);
                    Objects.toString(c20397i.f66162b);
                    return;
                }
                return;
            }
            if (z11) {
                obj.getClass().toString();
                c20400l.f66169a.getClass().toString();
            }
            if (this.f66140l) {
                m26867f(new C20397i(cause, obj, c20400l.f66169a));
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final synchronized boolean m26866e(Object obj) {
        return this.f66130b.containsKey(obj);
    }

    /* JADX INFO: renamed from: f */
    public final void m26867f(Object obj) {
        c cVar = this.f66132d.get();
        ArrayList arrayList = cVar.f66144a;
        arrayList.add(obj);
        if (cVar.f66145b) {
            return;
        }
        cVar.f66146c = Looper.getMainLooper() == Looper.myLooper();
        cVar.f66145b = true;
        while (!arrayList.isEmpty()) {
            try {
                m26868g(arrayList.remove(0), cVar);
            } catch (Throwable th2) {
                cVar.f66145b = false;
                cVar.f66146c = false;
                throw th2;
            }
        }
        cVar.f66145b = false;
        cVar.f66146c = false;
    }

    /* JADX INFO: renamed from: g */
    public final void m26868g(Object obj, c cVar) throws Error {
        boolean zM26869h;
        List list;
        Class<?> cls = obj.getClass();
        if (this.f66142n) {
            HashMap map = f66128q;
            synchronized (map) {
                try {
                    List list2 = (List) map.get(cls);
                    list = list2;
                    if (list2 == null) {
                        ArrayList arrayList = new ArrayList();
                        for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                            arrayList.add(superclass);
                            m26862a(arrayList, superclass.getInterfaces());
                        }
                        f66128q.put(cls, arrayList);
                        list = arrayList;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            int size = list.size();
            zM26869h = false;
            for (int i10 = 0; i10 < size; i10++) {
                zM26869h |= m26869h(obj, cVar, (Class) list.get(i10));
            }
        } else {
            zM26869h = m26869h(obj, cVar, cls);
        }
        if (zM26869h) {
            return;
        }
        if (this.f66139k) {
            cls.toString();
        }
        if (!this.f66141m || cls == C20394f.class || cls == C20397i.class) {
            return;
        }
        m26867f(new C20394f(obj));
    }

    /* JADX INFO: renamed from: h */
    public final boolean m26869h(Object obj, c cVar, Class<?> cls) {
        CopyOnWriteArrayList<C20400l> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = (CopyOnWriteArrayList) this.f66129a.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        for (C20400l c20400l : copyOnWriteArrayList) {
            cVar.f66147d = obj;
            m26870i(c20400l, obj, cVar.f66146c);
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final void m26870i(C20400l c20400l, Object obj, boolean z10) {
        int i10 = b.f66143a[c20400l.f66170b.f66164b.ordinal()];
        if (i10 == 1) {
            m26865d(c20400l, obj);
            return;
        }
        if (i10 == 2) {
            if (z10) {
                m26865d(c20400l, obj);
                return;
            }
            HandlerC20393e handlerC20393e = this.f66133e;
            handlerC20393e.getClass();
            C20395g c20395gM26874a = C20395g.m26874a(c20400l, obj);
            synchronized (handlerC20393e) {
                try {
                    handlerC20393e.f66150a.m26875a(c20395gM26874a);
                    if (!handlerC20393e.f66153d) {
                        handlerC20393e.f66153d = true;
                        if (!handlerC20393e.sendMessage(handlerC20393e.obtainMessage())) {
                            throw new C20392d("Could not send handler message");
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
                throw new IllegalStateException("Unknown thread mode: " + c20400l.f66170b.f66164b);
            }
            RunnableC5274f1 runnableC5274f1 = this.f66135g;
            runnableC5274f1.getClass();
            ((C20396h) runnableC5274f1.f18057b).m26875a(C20395g.m26874a(c20400l, obj));
            ((C20390b) runnableC5274f1.f18058c).f66137i.execute(runnableC5274f1);
            return;
        }
        if (!z10) {
            m26865d(c20400l, obj);
            return;
        }
        RunnableC20389a runnableC20389a = this.f66134f;
        runnableC20389a.getClass();
        C20395g c20395gM26874a2 = C20395g.m26874a(c20400l, obj);
        synchronized (runnableC20389a) {
            try {
                runnableC20389a.f66123a.m26875a(c20395gM26874a2);
                if (!runnableC20389a.f66125c) {
                    runnableC20389a.f66125c = true;
                    runnableC20389a.f66124b.f66137i.execute(runnableC20389a);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final synchronized void m26871j(int i10, Object obj, boolean z10) {
        Iterator<C20398j> it = this.f66136h.m26878a(obj.getClass()).iterator();
        while (it.hasNext()) {
            m26872k(obj, it.next(), z10, i10);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m26872k(Object obj, C20398j c20398j, boolean z10, int i10) {
        Object obj2;
        Class<?> cls = c20398j.f66165c;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.f66129a.get(cls);
        C20400l c20400l = new C20400l(obj, c20398j, i10);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            this.f66129a.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(c20400l)) {
            throw new C20392d("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i11 = 0; i11 <= size; i11++) {
            if (i11 == size || c20400l.f66171c > ((C20400l) copyOnWriteArrayList.get(i11)).f66171c) {
                copyOnWriteArrayList.add(i11, c20400l);
                break;
            }
        }
        List arrayList = (List) this.f66130b.get(obj);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f66130b.put(obj, arrayList);
        }
        arrayList.add(cls);
        if (z10) {
            synchronized (this.f66131c) {
                obj2 = this.f66131c.get(cls);
            }
            if (obj2 != null) {
                m26870i(c20400l, obj2, Looper.getMainLooper() == Looper.myLooper());
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final synchronized void m26873l(Object obj) {
        try {
            List list = (List) this.f66130b.get(obj);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    List list2 = (List) this.f66129a.get((Class) it.next());
                    if (list2 != null) {
                        int size = list2.size();
                        int i10 = 0;
                        while (i10 < size) {
                            C20400l c20400l = (C20400l) list2.get(i10);
                            if (c20400l.f66169a == obj) {
                                c20400l.f66172d = false;
                                list2.remove(i10);
                                i10--;
                                size--;
                            }
                            i10++;
                        }
                    }
                }
                this.f66130b.remove(obj);
            } else {
                obj.getClass().toString();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
