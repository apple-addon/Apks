package C3;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import p509z3.C7054q;

/* JADX INFO: renamed from: C3.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1004w<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0992j f1818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Thread f1819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC1001t f1820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b<T> f1821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CopyOnWriteArraySet<c<T>> f1822e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayDeque<Runnable> f1823f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayDeque<Runnable> f1824g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f1825h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1826i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f1827j;

    /* JADX INFO: renamed from: C3.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a<T> {
        void invoke(T t9);
    }

    /* JADX INFO: renamed from: C3.w$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b<T> {
        void a(T t9, C7054q c7054q);
    }

    /* JADX INFO: renamed from: C3.w$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f1828a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public C7054q.a f1829b = new C7054q.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f1830c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f1831d;

        public c(T t9) {
            this.f1828a = t9;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            return this.f1828a.equals(((c) obj).f1828a);
        }

        public final int hashCode() {
            return this.f1828a.hashCode();
        }
    }

    public C1004w(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }

    public final void a(T t9) {
        t9.getClass();
        synchronized (this.f1825h) {
            try {
                if (this.f1826i) {
                    return;
                }
                this.f1822e.add(new c<>(t9));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b() {
        if (this.f1827j) {
            F3.m.y(Thread.currentThread() == this.f1819b);
        }
        ArrayDeque<Runnable> arrayDeque = this.f1824g;
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (this.f1821d != null) {
            InterfaceC1001t interfaceC1001t = this.f1820c;
            interfaceC1001t.getClass();
            if (!interfaceC1001t.c(1)) {
                interfaceC1001t.d(interfaceC1001t.obtainMessage(1));
            }
        }
        ArrayDeque<Runnable> arrayDeque2 = this.f1823f;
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

    public final void c(final int i10, final a<T> aVar) {
        if (this.f1827j) {
            F3.m.y(Thread.currentThread() == this.f1819b);
        }
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f1822e);
        this.f1824g.add(new Runnable() { // from class: C3.v
            @Override // java.lang.Runnable
            public final void run() {
                for (C1004w.c cVar : copyOnWriteArraySet) {
                    if (!cVar.f1831d) {
                        int i11 = i10;
                        if (i11 != -1) {
                            cVar.f1829b.a(i11);
                        }
                        cVar.f1830c = true;
                        aVar.invoke(cVar.f1828a);
                    }
                }
            }
        });
    }

    public final void d() {
        if (this.f1827j) {
            F3.m.y(Thread.currentThread() == this.f1819b);
        }
        synchronized (this.f1825h) {
            this.f1826i = true;
        }
        for (c<T> cVar : this.f1822e) {
            b<T> bVar = this.f1821d;
            cVar.f1831d = true;
            if (bVar != null && cVar.f1830c) {
                cVar.f1830c = false;
                bVar.a(cVar.f1828a, cVar.f1829b.d());
            }
        }
        this.f1822e.clear();
    }

    public final void e(z3.F.c cVar) {
        if (this.f1827j) {
            F3.m.y(Thread.currentThread() == this.f1819b);
        }
        CopyOnWriteArraySet<c<T>> copyOnWriteArraySet = this.f1822e;
        for (c<T> cVar2 : copyOnWriteArraySet) {
            if (cVar2.f1828a.equals(cVar)) {
                cVar2.f1831d = true;
                b<T> bVar = this.f1821d;
                if (bVar != null && cVar2.f1830c) {
                    cVar2.f1830c = false;
                    bVar.a(cVar2.f1828a, cVar2.f1829b.d());
                }
                copyOnWriteArraySet.remove(cVar2);
            }
        }
    }

    public final void f(int i10, a<T> aVar) {
        c(i10, aVar);
        b();
    }

    public C1004w(Looper looper, Q q2, b bVar) {
        this(new CopyOnWriteArraySet(), looper, looper.getThread(), q2, bVar, true);
    }

    public C1004w(CopyOnWriteArraySet<c<T>> copyOnWriteArraySet, Looper looper, Thread thread, InterfaceC0992j interfaceC0992j, b<T> bVar, boolean z10) {
        this.f1818a = interfaceC0992j;
        this.f1819b = thread;
        this.f1822e = copyOnWriteArraySet;
        this.f1821d = bVar;
        this.f1825h = new Object();
        this.f1823f = new ArrayDeque<>();
        this.f1824g = new ArrayDeque<>();
        if (looper != null && interfaceC0992j != null && bVar != null) {
            this.f1820c = interfaceC0992j.createHandler(looper, new Handler.Callback() { // from class: C3.u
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
                    C1004w c1004w = this.f1814a;
                    C1004w.b<T> bVar2 = c1004w.f1821d;
                    bVar2.getClass();
                    Iterator it = c1004w.f1822e.iterator();
                    while (it.hasNext()) {
                        C1004w.c cVar = (C1004w.c) it.next();
                        if (!cVar.f1831d && cVar.f1830c) {
                            C7054q c7054qD = cVar.f1829b.d();
                            cVar.f1829b = new C7054q.a();
                            cVar.f1830c = false;
                            bVar2.a(cVar.f1828a, c7054qD);
                        }
                        InterfaceC1001t interfaceC1001t = c1004w.f1820c;
                        interfaceC1001t.getClass();
                        if (interfaceC1001t.c(1)) {
                            break;
                        }
                    }
                    return true;
                }
            });
        } else {
            this.f1820c = null;
        }
        this.f1827j = z10;
    }
}
