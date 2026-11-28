package p047C3;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import p112F3.C1255m;
import p987z3.C25738q;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: C3.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0549w<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0530j f1812a;

    /* JADX INFO: renamed from: b */
    public final Thread f1813b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC0546t f1814c;

    /* JADX INFO: renamed from: d */
    public final b<T> f1815d;

    /* JADX INFO: renamed from: e */
    public final CopyOnWriteArraySet<c<T>> f1816e;

    /* JADX INFO: renamed from: f */
    public final ArrayDeque<Runnable> f1817f;

    /* JADX INFO: renamed from: g */
    public final ArrayDeque<Runnable> f1818g;

    /* JADX INFO: renamed from: h */
    public final Object f1819h;

    /* JADX INFO: renamed from: i */
    public boolean f1820i;

    /* JADX INFO: renamed from: j */
    public final boolean f1821j;

    /* JADX INFO: renamed from: C3.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a<T> {
        void invoke(T t9);
    }

    /* JADX INFO: renamed from: C3.w$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b<T> {
        /* JADX INFO: renamed from: a */
        void mo830a(T t9, C25738q c25738q);
    }

    /* JADX INFO: renamed from: C3.w$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> {

        /* JADX INFO: renamed from: a */
        public final T f1822a;

        /* JADX INFO: renamed from: b */
        public C25738q.a f1823b = new C25738q.a();

        /* JADX INFO: renamed from: c */
        public boolean f1824c;

        /* JADX INFO: renamed from: d */
        public boolean f1825d;

        public c(T t9) {
            this.f1822a = t9;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            return this.f1822a.equals(((c) obj).f1822a);
        }

        public final int hashCode() {
            return this.f1822a.hashCode();
        }
    }

    public C0549w(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }

    /* JADX INFO: renamed from: a */
    public final void m1050a(T t9) {
        t9.getClass();
        synchronized (this.f1819h) {
            try {
                if (this.f1820i) {
                    return;
                }
                this.f1816e.add(new c<>(t9));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1051b() {
        if (this.f1821j) {
            C1255m.m2211y(Thread.currentThread() == this.f1813b);
        }
        ArrayDeque<Runnable> arrayDeque = this.f1818g;
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (this.f1815d != null) {
            InterfaceC0546t interfaceC0546t = this.f1814c;
            interfaceC0546t.getClass();
            if (!interfaceC0546t.mo915c(1)) {
                interfaceC0546t.mo916d(interfaceC0546t.obtainMessage(1));
            }
        }
        ArrayDeque<Runnable> arrayDeque2 = this.f1817f;
        boolean zIsEmpty = arrayDeque2.isEmpty();
        arrayDeque2.addAll(arrayDeque);
        arrayDeque.clear();
        if (zIsEmpty) {
            while (!arrayDeque2.isEmpty()) {
                arrayDeque2.peekFirst().run();
                arrayDeque2.removeFirst();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m1052c(final int i10, final a<T> aVar) {
        if (this.f1821j) {
            C1255m.m2211y(Thread.currentThread() == this.f1813b);
        }
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f1816e);
        this.f1818g.add(new Runnable() { // from class: C3.v
            @Override // java.lang.Runnable
            public final void run() {
                for (C0549w.c cVar : copyOnWriteArraySet) {
                    if (!cVar.f1825d) {
                        int i11 = i10;
                        if (i11 != -1) {
                            cVar.f1823b.m32150a(i11);
                        }
                        cVar.f1824c = true;
                        aVar.invoke(cVar.f1822a);
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final void m1053d() {
        if (this.f1821j) {
            C1255m.m2211y(Thread.currentThread() == this.f1813b);
        }
        synchronized (this.f1819h) {
            this.f1820i = true;
        }
        for (c<T> cVar : this.f1816e) {
            b<T> bVar = this.f1815d;
            cVar.f1825d = true;
            if (bVar != null && cVar.f1824c) {
                cVar.f1824c = false;
                bVar.mo830a(cVar.f1822a, cVar.f1823b.m32153d());
            }
        }
        this.f1816e.clear();
    }

    /* JADX INFO: renamed from: e */
    public final void m1054e(InterfaceC25705F.c cVar) {
        if (this.f1821j) {
            C1255m.m2211y(Thread.currentThread() == this.f1813b);
        }
        CopyOnWriteArraySet<c<T>> copyOnWriteArraySet = this.f1816e;
        for (c<T> cVar2 : copyOnWriteArraySet) {
            if (cVar2.f1822a.equals(cVar)) {
                cVar2.f1825d = true;
                b<T> bVar = this.f1815d;
                if (bVar != null && cVar2.f1824c) {
                    cVar2.f1824c = false;
                    bVar.mo830a(cVar2.f1822a, cVar2.f1823b.m32153d());
                }
                copyOnWriteArraySet.remove(cVar2);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m1055f(int i10, a<T> aVar) {
        m1052c(i10, aVar);
        m1051b();
    }

    public C0549w(Looper looper, C0503Q c0503q, b bVar) {
        this(new CopyOnWriteArraySet(), looper, looper.getThread(), c0503q, bVar, true);
    }

    public C0549w(CopyOnWriteArraySet<c<T>> copyOnWriteArraySet, Looper looper, Thread thread, InterfaceC0530j interfaceC0530j, b<T> bVar, boolean z10) {
        this.f1812a = interfaceC0530j;
        this.f1813b = thread;
        this.f1816e = copyOnWriteArraySet;
        this.f1815d = bVar;
        this.f1819h = new Object();
        this.f1817f = new ArrayDeque<>();
        this.f1818g = new ArrayDeque<>();
        if (looper != null && interfaceC0530j != null && bVar != null) {
            this.f1814c = interfaceC0530j.createHandler(looper, new Handler.Callback() { // from class: C3.u
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    C0549w c0549w = this.f1808a;
                    C0549w.b<T> bVar2 = c0549w.f1815d;
                    bVar2.getClass();
                    Iterator it = c0549w.f1816e.iterator();
                    while (it.hasNext()) {
                        C0549w.c cVar = (C0549w.c) it.next();
                        if (!cVar.f1825d && cVar.f1824c) {
                            C25738q c25738qM32153d = cVar.f1823b.m32153d();
                            cVar.f1823b = new C25738q.a();
                            cVar.f1824c = false;
                            bVar2.mo830a(cVar.f1822a, c25738qM32153d);
                        }
                        InterfaceC0546t interfaceC0546t = c0549w.f1814c;
                        interfaceC0546t.getClass();
                        if (interfaceC0546t.mo915c(1)) {
                            break;
                        }
                    }
                    return true;
                }
            });
        } else {
            this.f1814c = null;
        }
        this.f1821j = z10;
    }
}
