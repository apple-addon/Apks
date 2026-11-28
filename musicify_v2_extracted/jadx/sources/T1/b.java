package T1;

import H.C1151a;
import J3.C1334e;
import Zf.q;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class b<V> implements q<V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f20757d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Logger f20758e = Logger.getLogger(b.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f20759f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f20760g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f20761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile d f20762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile h f20763c;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {
        public abstract boolean a(b<?> bVar, d dVar, d dVar2);

        public abstract boolean b(b<?> bVar, Object obj, Object obj2);

        public abstract boolean c(b<?> bVar, h hVar, h hVar2);

        public abstract void d(h hVar, h hVar2);

        public abstract void e(h hVar, Thread thread);
    }

    /* JADX INFO: renamed from: T1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0207b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0207b f20764c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final C0207b f20765d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f20766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final CancellationException f20767b;

        static {
            if (b.f20757d) {
                f20765d = null;
                f20764c = null;
            } else {
                f20765d = new C0207b(false, null);
                f20764c = new C0207b(true, null);
            }
        }

        public C0207b(boolean z10, CancellationException cancellationException) {
            this.f20766a = z10;
            this.f20767b = cancellationException;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f20768a;

        /* JADX INFO: compiled from: MusicApp */
        public class a extends Throwable {
            @Override // java.lang.Throwable
            public final synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        static {
            new c(new a("Failure occurred while trying to finish a future."));
        }

        public c(Throwable th2) {
            boolean z10 = b.f20757d;
            th2.getClass();
            this.f20768a = th2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final d f20769d = new d(null, null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Runnable f20770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Executor f20771b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public d f20772c;

        public d(Runnable runnable, Executor executor) {
            this.f20770a = runnable;
            this.f20771b = executor;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<h, Thread> f20773a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<h, h> f20774b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<b, h> f20775c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<b, d> f20776d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<b, Object> f20777e;

        public e(AtomicReferenceFieldUpdater<h, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<h, h> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<b, h> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<b, d> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<b, Object> atomicReferenceFieldUpdater5) {
            this.f20773a = atomicReferenceFieldUpdater;
            this.f20774b = atomicReferenceFieldUpdater2;
            this.f20775c = atomicReferenceFieldUpdater3;
            this.f20776d = atomicReferenceFieldUpdater4;
            this.f20777e = atomicReferenceFieldUpdater5;
        }

        @Override // T1.b.a
        public final boolean a(b<?> bVar, d dVar, d dVar2) {
            AtomicReferenceFieldUpdater<b, d> atomicReferenceFieldUpdater;
            do {
                atomicReferenceFieldUpdater = this.f20776d;
                if (atomicReferenceFieldUpdater.compareAndSet(bVar, dVar, dVar2)) {
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(bVar) == dVar);
            return false;
        }

        @Override // T1.b.a
        public final boolean b(b<?> bVar, Object obj, Object obj2) {
            AtomicReferenceFieldUpdater<b, Object> atomicReferenceFieldUpdater;
            do {
                atomicReferenceFieldUpdater = this.f20777e;
                if (atomicReferenceFieldUpdater.compareAndSet(bVar, obj, obj2)) {
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(bVar) == obj);
            return false;
        }

        @Override // T1.b.a
        public final boolean c(b<?> bVar, h hVar, h hVar2) {
            AtomicReferenceFieldUpdater<b, h> atomicReferenceFieldUpdater;
            do {
                atomicReferenceFieldUpdater = this.f20775c;
                if (atomicReferenceFieldUpdater.compareAndSet(bVar, hVar, hVar2)) {
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(bVar) == hVar);
            return false;
        }

        @Override // T1.b.a
        public final void d(h hVar, h hVar2) {
            this.f20774b.lazySet(hVar, hVar2);
        }

        @Override // T1.b.a
        public final void e(h hVar, Thread thread) {
            this.f20773a.lazySet(hVar, thread);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f<V> implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends a {
        @Override // T1.b.a
        public final boolean a(b<?> bVar, d dVar, d dVar2) {
            synchronized (bVar) {
                try {
                    if (bVar.f20762b != dVar) {
                        return false;
                    }
                    bVar.f20762b = dVar2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // T1.b.a
        public final boolean b(b<?> bVar, Object obj, Object obj2) {
            synchronized (bVar) {
                try {
                    if (bVar.f20761a != obj) {
                        return false;
                    }
                    bVar.f20761a = obj2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // T1.b.a
        public final boolean c(b<?> bVar, h hVar, h hVar2) {
            synchronized (bVar) {
                try {
                    if (bVar.f20763c != hVar) {
                        return false;
                    }
                    bVar.f20763c = hVar2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // T1.b.a
        public final void d(h hVar, h hVar2) {
            hVar.f20780b = hVar2;
        }

        @Override // T1.b.a
        public final void e(h hVar, Thread thread) {
            hVar.f20779a = thread;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final h f20778c = new h();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile Thread f20779a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile h f20780b;

        public h() {
            b.f20759f.e(this, Thread.currentThread());
        }
    }

    static {
        a gVar;
        try {
            gVar = new e(AtomicReferenceFieldUpdater.newUpdater(h.class, Thread.class, CarrierLinkQueryParameters.ADAM_ID), AtomicReferenceFieldUpdater.newUpdater(h.class, h.class, "b"), AtomicReferenceFieldUpdater.newUpdater(b.class, h.class, "c"), AtomicReferenceFieldUpdater.newUpdater(b.class, d.class, "b"), AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, CarrierLinkQueryParameters.ADAM_ID));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            gVar = new g();
        }
        f20759f = gVar;
        if (th != null) {
            f20758e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f20760g = new Object();
    }

    public static void g(b<?> bVar) {
        h hVar;
        d dVar;
        do {
            hVar = bVar.f20763c;
        } while (!f20759f.c(bVar, hVar, h.f20778c));
        while (hVar != null) {
            Thread thread = hVar.f20779a;
            if (thread != null) {
                hVar.f20779a = null;
                LockSupport.unpark(thread);
            }
            hVar = hVar.f20780b;
        }
        bVar.e();
        do {
            dVar = bVar.f20762b;
        } while (!f20759f.a(bVar, dVar, d.f20769d));
        d dVar2 = null;
        while (dVar != null) {
            d dVar3 = dVar.f20772c;
            dVar.f20772c = dVar2;
            dVar2 = dVar;
            dVar = dVar3;
        }
        while (dVar2 != null) {
            d dVar4 = dVar2.f20772c;
            Runnable runnable = dVar2.f20770a;
            if (runnable instanceof f) {
                ((f) runnable).getClass();
                throw null;
            }
            n(runnable, dVar2.f20771b);
            dVar2 = dVar4;
        }
    }

    public static void n(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f20758e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    public static Object q(Object obj) throws ExecutionException {
        if (obj instanceof C0207b) {
            CancellationException cancellationException = ((C0207b) obj).f20767b;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof c) {
            throw new ExecutionException(((c) obj).f20768a);
        }
        if (obj == f20760g) {
            return null;
        }
        return obj;
    }

    public static <V> V r(Future<V> future) throws ExecutionException {
        V v9;
        boolean z10 = false;
        while (true) {
            try {
                v9 = future.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return v9;
    }

    public final void a(StringBuilder sb2) {
        try {
            Object objR = r(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(objR == this ? "this future" : String.valueOf(objR));
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (RuntimeException e10) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e10.getClass());
            sb2.append(" thrown from get()]");
        } catch (ExecutionException e11) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e11.getCause());
            sb2.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        C0207b c0207b;
        Object obj = this.f20761a;
        if ((obj == null) | (obj instanceof f)) {
            if (f20757d) {
                c0207b = new C0207b(z10, new CancellationException("Future.cancel() was called."));
            } else {
                c0207b = z10 ? C0207b.f20764c : C0207b.f20765d;
            }
            while (!f20759f.b(this, obj, c0207b)) {
                obj = this.f20761a;
                if (!(obj instanceof f)) {
                }
            }
            g(this);
            if (!(obj instanceof f)) {
                return true;
            }
            ((f) obj).getClass();
            throw null;
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final V get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        boolean z10;
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f20761a;
        if ((obj != null) && (!(obj instanceof f))) {
            return (V) q(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            h hVar = this.f20763c;
            h hVar2 = h.f20778c;
            if (hVar != hVar2) {
                h hVar3 = new h();
                z10 = true;
                while (true) {
                    a aVar = f20759f;
                    aVar.d(hVar3, hVar);
                    if (aVar.c(this, hVar, hVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                t(hVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f20761a;
                            if ((obj2 != null) && (!(obj2 instanceof f))) {
                                return (V) q(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        t(hVar3);
                        break;
                    }
                    hVar = this.f20763c;
                    if (hVar == hVar2) {
                    }
                }
            }
            return (V) q(this.f20761a);
        }
        z10 = true;
        while (nanos > 0) {
            Object obj3 = this.f20761a;
            if ((obj3 != null ? z10 : false) && (!(obj3 instanceof f))) {
                return (V) q(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        StringBuilder sbG = C1151a.g(j10, "Waited ", " ");
        sbG.append(timeUnit.toString().toLowerCase(locale));
        String string3 = sbG.toString();
        if (nanos + 1000 < 0) {
            String strD = A.c.d(string3, " (plus ");
            long j11 = -nanos;
            long jConvert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
            long nanos2 = j11 - timeUnit.toNanos(jConvert);
            boolean z11 = (jConvert == 0 || nanos2 > 1000) ? z10 : false;
            if (jConvert > 0) {
                String strD2 = strD + jConvert + " " + lowerCase;
                if (z11) {
                    strD2 = A.c.d(strD2, ",");
                }
                strD = A.c.d(strD2, " ");
            }
            if (z11) {
                strD = strD + nanos2 + " nanoseconds ";
            }
            string3 = A.c.d(strD, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(A.c.d(string3, " but future completed as timeout expired"));
        }
        throw new TimeoutException(C1334e.a(string3, " for ", string));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f20761a instanceof C0207b;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f20761a;
        return (!(obj instanceof f)) & (obj != null);
    }

    @Override // Zf.q
    public final void o(Runnable runnable, Executor executor) {
        executor.getClass();
        d dVar = this.f20762b;
        d dVar2 = d.f20769d;
        if (dVar != dVar2) {
            d dVar3 = new d(runnable, executor);
            do {
                dVar3.f20772c = dVar;
                if (f20759f.a(this, dVar, dVar3)) {
                    return;
                } else {
                    dVar = this.f20762b;
                }
            } while (dVar != dVar2);
        }
        n(runnable, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String s() {
        Object obj = this.f20761a;
        if (obj instanceof f) {
            StringBuilder sb2 = new StringBuilder("setFuture=[");
            ((f) obj).getClass();
            sb2.append("null");
            sb2.append("]");
            return sb2.toString();
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void t(h hVar) {
        hVar.f20779a = null;
        while (true) {
            h hVar2 = this.f20763c;
            if (hVar2 == h.f20778c) {
                return;
            }
            h hVar3 = null;
            while (hVar2 != null) {
                h hVar4 = hVar2.f20780b;
                if (hVar2.f20779a != null) {
                    hVar3 = hVar2;
                } else if (hVar3 != null) {
                    hVar3.f20780b = hVar4;
                    if (hVar3.f20779a == null) {
                    }
                } else if (!f20759f.c(this, hVar2, hVar4)) {
                }
                hVar2 = hVar4;
            }
            return;
        }
    }

    public final String toString() {
        String strS;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (this.f20761a instanceof C0207b) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            a(sb2);
        } else {
            try {
                strS = s();
            } catch (RuntimeException e10) {
                strS = "Exception thrown from implementation: " + e10.getClass();
            }
            if (strS != null && !strS.isEmpty()) {
                T1.a.a(sb2, "PENDING, info=[", strS, "]");
            } else if (isDone()) {
                a(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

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
    public boolean u(V v9) {
        if (v9 == null) {
            v9 = (V) f20760g;
        }
        if (!f20759f.b(this, null, v9)) {
            return false;
        }
        g(this);
        return true;
    }

    public boolean v(Throwable th2) {
        th2.getClass();
        if (!f20759f.b(this, null, new c(th2))) {
            return false;
        }
        g(this);
        return true;
    }

    public void e() {
    }

    @Override // java.util.concurrent.Future
    public final V get() throws ExecutionException, InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f20761a;
            if ((obj2 != null) & (!(obj2 instanceof f))) {
                return (V) q(obj2);
            }
            h hVar = this.f20763c;
            h hVar2 = h.f20778c;
            if (hVar != hVar2) {
                h hVar3 = new h();
                do {
                    a aVar = f20759f;
                    aVar.d(hVar3, hVar);
                    if (aVar.c(this, hVar, hVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f20761a;
                            } else {
                                t(hVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof f))));
                        return (V) q(obj);
                    }
                    hVar = this.f20763c;
                } while (hVar != hVar2);
            }
            return (V) q(this.f20761a);
        }
        throw new InterruptedException();
    }
}
