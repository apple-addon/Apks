package p399T1;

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
import p000A.C0002c;
import p150H.C1787a;
import p195J3.C2495e;
import p533Zf.InterfaceFutureC8297q;

/* JADX INFO: renamed from: T1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6264b<V> implements InterfaceFutureC8297q<V> {

    /* JADX INFO: renamed from: d */
    public static final boolean f21020d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e */
    public static final Logger f21021e = Logger.getLogger(AbstractC6264b.class.getName());

    /* JADX INFO: renamed from: f */
    public static final a f21022f;

    /* JADX INFO: renamed from: g */
    public static final Object f21023g;

    /* JADX INFO: renamed from: a */
    public volatile Object f21024a;

    /* JADX INFO: renamed from: b */
    public volatile d f21025b;

    /* JADX INFO: renamed from: c */
    public volatile h f21026c;

    /* JADX INFO: renamed from: T1.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public abstract boolean mo8599a(AbstractC6264b<?> abstractC6264b, d dVar, d dVar2);

        /* JADX INFO: renamed from: b */
        public abstract boolean mo8600b(AbstractC6264b<?> abstractC6264b, Object obj, Object obj2);

        /* JADX INFO: renamed from: c */
        public abstract boolean mo8601c(AbstractC6264b<?> abstractC6264b, h hVar, h hVar2);

        /* JADX INFO: renamed from: d */
        public abstract void mo8602d(h hVar, h hVar2);

        /* JADX INFO: renamed from: e */
        public abstract void mo8603e(h hVar, Thread thread);
    }

    /* JADX INFO: renamed from: T1.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: c */
        public static final b f21027c;

        /* JADX INFO: renamed from: d */
        public static final b f21028d;

        /* JADX INFO: renamed from: a */
        public final boolean f21029a;

        /* JADX INFO: renamed from: b */
        public final CancellationException f21030b;

        static {
            if (AbstractC6264b.f21020d) {
                f21028d = null;
                f21027c = null;
            } else {
                f21028d = new b(false, null);
                f21027c = new b(true, null);
            }
        }

        public b(boolean z10, CancellationException cancellationException) {
            this.f21029a = z10;
            this.f21030b = cancellationException;
        }
    }

    /* JADX INFO: renamed from: T1.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final Throwable f21031a;

        /* JADX INFO: renamed from: T1.b$c$a */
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
            boolean z10 = AbstractC6264b.f21020d;
            th2.getClass();
            this.f21031a = th2;
        }
    }

    /* JADX INFO: renamed from: T1.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: d */
        public static final d f21032d = new d(null, null);

        /* JADX INFO: renamed from: a */
        public final Runnable f21033a;

        /* JADX INFO: renamed from: b */
        public final Executor f21034b;

        /* JADX INFO: renamed from: c */
        public d f21035c;

        public d(Runnable runnable, Executor executor) {
            this.f21033a = runnable;
            this.f21034b = executor;
        }
    }

    /* JADX INFO: renamed from: T1.b$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends a {

        /* JADX INFO: renamed from: a */
        public final AtomicReferenceFieldUpdater<h, Thread> f21036a;

        /* JADX INFO: renamed from: b */
        public final AtomicReferenceFieldUpdater<h, h> f21037b;

        /* JADX INFO: renamed from: c */
        public final AtomicReferenceFieldUpdater<AbstractC6264b, h> f21038c;

        /* JADX INFO: renamed from: d */
        public final AtomicReferenceFieldUpdater<AbstractC6264b, d> f21039d;

        /* JADX INFO: renamed from: e */
        public final AtomicReferenceFieldUpdater<AbstractC6264b, Object> f21040e;

        public e(AtomicReferenceFieldUpdater<h, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<h, h> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<AbstractC6264b, h> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<AbstractC6264b, d> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<AbstractC6264b, Object> atomicReferenceFieldUpdater5) {
            this.f21036a = atomicReferenceFieldUpdater;
            this.f21037b = atomicReferenceFieldUpdater2;
            this.f21038c = atomicReferenceFieldUpdater3;
            this.f21039d = atomicReferenceFieldUpdater4;
            this.f21040e = atomicReferenceFieldUpdater5;
        }

        @Override // p399T1.AbstractC6264b.a
        /* JADX INFO: renamed from: a */
        public final boolean mo8599a(AbstractC6264b<?> abstractC6264b, d dVar, d dVar2) {
            AtomicReferenceFieldUpdater<AbstractC6264b, d> atomicReferenceFieldUpdater;
            do {
                atomicReferenceFieldUpdater = this.f21039d;
                if (atomicReferenceFieldUpdater.compareAndSet(abstractC6264b, dVar, dVar2)) {
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(abstractC6264b) == dVar);
            return false;
        }

        @Override // p399T1.AbstractC6264b.a
        /* JADX INFO: renamed from: b */
        public final boolean mo8600b(AbstractC6264b<?> abstractC6264b, Object obj, Object obj2) {
            AtomicReferenceFieldUpdater<AbstractC6264b, Object> atomicReferenceFieldUpdater;
            do {
                atomicReferenceFieldUpdater = this.f21040e;
                if (atomicReferenceFieldUpdater.compareAndSet(abstractC6264b, obj, obj2)) {
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(abstractC6264b) == obj);
            return false;
        }

        @Override // p399T1.AbstractC6264b.a
        /* JADX INFO: renamed from: c */
        public final boolean mo8601c(AbstractC6264b<?> abstractC6264b, h hVar, h hVar2) {
            AtomicReferenceFieldUpdater<AbstractC6264b, h> atomicReferenceFieldUpdater;
            do {
                atomicReferenceFieldUpdater = this.f21038c;
                if (atomicReferenceFieldUpdater.compareAndSet(abstractC6264b, hVar, hVar2)) {
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(abstractC6264b) == hVar);
            return false;
        }

        @Override // p399T1.AbstractC6264b.a
        /* JADX INFO: renamed from: d */
        public final void mo8602d(h hVar, h hVar2) {
            this.f21037b.lazySet(hVar, hVar2);
        }

        @Override // p399T1.AbstractC6264b.a
        /* JADX INFO: renamed from: e */
        public final void mo8603e(h hVar, Thread thread) {
            this.f21036a.lazySet(hVar, thread);
        }
    }

    /* JADX INFO: renamed from: T1.b$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f<V> implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            throw null;
        }
    }

    /* JADX INFO: renamed from: T1.b$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends a {
        @Override // p399T1.AbstractC6264b.a
        /* JADX INFO: renamed from: a */
        public final boolean mo8599a(AbstractC6264b<?> abstractC6264b, d dVar, d dVar2) {
            synchronized (abstractC6264b) {
                try {
                    if (abstractC6264b.f21025b != dVar) {
                        return false;
                    }
                    abstractC6264b.f21025b = dVar2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p399T1.AbstractC6264b.a
        /* JADX INFO: renamed from: b */
        public final boolean mo8600b(AbstractC6264b<?> abstractC6264b, Object obj, Object obj2) {
            synchronized (abstractC6264b) {
                try {
                    if (abstractC6264b.f21024a != obj) {
                        return false;
                    }
                    abstractC6264b.f21024a = obj2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p399T1.AbstractC6264b.a
        /* JADX INFO: renamed from: c */
        public final boolean mo8601c(AbstractC6264b<?> abstractC6264b, h hVar, h hVar2) {
            synchronized (abstractC6264b) {
                try {
                    if (abstractC6264b.f21026c != hVar) {
                        return false;
                    }
                    abstractC6264b.f21026c = hVar2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p399T1.AbstractC6264b.a
        /* JADX INFO: renamed from: d */
        public final void mo8602d(h hVar, h hVar2) {
            hVar.f21043b = hVar2;
        }

        @Override // p399T1.AbstractC6264b.a
        /* JADX INFO: renamed from: e */
        public final void mo8603e(h hVar, Thread thread) {
            hVar.f21042a = thread;
        }
    }

    /* JADX INFO: renamed from: T1.b$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h {

        /* JADX INFO: renamed from: c */
        public static final h f21041c = new h();

        /* JADX INFO: renamed from: a */
        public volatile Thread f21042a;

        /* JADX INFO: renamed from: b */
        public volatile h f21043b;

        public h() {
            AbstractC6264b.f21022f.mo8603e(this, Thread.currentThread());
        }
    }

    static {
        a gVar;
        try {
            gVar = new e(AtomicReferenceFieldUpdater.newUpdater(h.class, Thread.class, CarrierLinkQueryParameters.ADAM_ID), AtomicReferenceFieldUpdater.newUpdater(h.class, h.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC6264b.class, h.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractC6264b.class, d.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC6264b.class, Object.class, CarrierLinkQueryParameters.ADAM_ID));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            gVar = new g();
        }
        f21022f = gVar;
        if (th != null) {
            f21021e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f21023g = new Object();
    }

    /* JADX INFO: renamed from: g */
    public static void m8588g(AbstractC6264b<?> abstractC6264b) {
        h hVar;
        d dVar;
        do {
            hVar = abstractC6264b.f21026c;
        } while (!f21022f.mo8601c(abstractC6264b, hVar, h.f21041c));
        while (hVar != null) {
            Thread thread = hVar.f21042a;
            if (thread != null) {
                hVar.f21042a = null;
                LockSupport.unpark(thread);
            }
            hVar = hVar.f21043b;
        }
        abstractC6264b.mo8593e();
        do {
            dVar = abstractC6264b.f21025b;
        } while (!f21022f.mo8599a(abstractC6264b, dVar, d.f21032d));
        d dVar2 = null;
        while (dVar != null) {
            d dVar3 = dVar.f21035c;
            dVar.f21035c = dVar2;
            dVar2 = dVar;
            dVar = dVar3;
        }
        while (dVar2 != null) {
            d dVar4 = dVar2.f21035c;
            Runnable runnable = dVar2.f21033a;
            if (runnable instanceof f) {
                ((f) runnable).getClass();
                throw null;
            }
            m8589n(runnable, dVar2.f21034b);
            dVar2 = dVar4;
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m8589n(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f21021e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    /* JADX INFO: renamed from: q */
    public static Object m8590q(Object obj) throws ExecutionException {
        if (obj instanceof b) {
            CancellationException cancellationException = ((b) obj).f21030b;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof c) {
            throw new ExecutionException(((c) obj).f21031a);
        }
        if (obj == f21023g) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: r */
    public static <V> V m8591r(Future<V> future) throws ExecutionException {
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

    /* JADX INFO: renamed from: a */
    public final void m8592a(StringBuilder sb2) {
        try {
            Object objM8591r = m8591r(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(objM8591r == this ? "this future" : String.valueOf(objM8591r));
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
        b bVar;
        Object obj = this.f21024a;
        if ((obj == null) | (obj instanceof f)) {
            if (f21020d) {
                bVar = new b(z10, new CancellationException("Future.cancel() was called."));
            } else {
                bVar = z10 ? b.f21027c : b.f21028d;
            }
            while (!f21022f.mo8600b(this, obj, bVar)) {
                obj = this.f21024a;
                if (!(obj instanceof f)) {
                }
            }
            m8588g(this);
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
        Object obj = this.f21024a;
        if ((obj != null) && (!(obj instanceof f))) {
            return (V) m8590q(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            h hVar = this.f21026c;
            h hVar2 = h.f21041c;
            if (hVar != hVar2) {
                h hVar3 = new h();
                z10 = true;
                while (true) {
                    a aVar = f21022f;
                    aVar.mo8602d(hVar3, hVar);
                    if (aVar.mo8601c(this, hVar, hVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                m8596t(hVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f21024a;
                            if ((obj2 != null) && (!(obj2 instanceof f))) {
                                return (V) m8590q(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m8596t(hVar3);
                        break;
                    }
                    hVar = this.f21026c;
                    if (hVar == hVar2) {
                    }
                }
            }
            return (V) m8590q(this.f21024a);
        }
        z10 = true;
        while (nanos > 0) {
            Object obj3 = this.f21024a;
            if ((obj3 != null ? z10 : false) && (!(obj3 instanceof f))) {
                return (V) m8590q(obj3);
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
        StringBuilder sbM3021g = C1787a.m3021g(j10, "Waited ", " ");
        sbM3021g.append(timeUnit.toString().toLowerCase(locale));
        String string3 = sbM3021g.toString();
        if (nanos + 1000 < 0) {
            String strM10d = C0002c.m10d(string3, " (plus ");
            long j11 = -nanos;
            long jConvert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
            long nanos2 = j11 - timeUnit.toNanos(jConvert);
            boolean z11 = (jConvert == 0 || nanos2 > 1000) ? z10 : false;
            if (jConvert > 0) {
                String strM10d2 = strM10d + jConvert + " " + lowerCase;
                if (z11) {
                    strM10d2 = C0002c.m10d(strM10d2, ",");
                }
                strM10d = C0002c.m10d(strM10d2, " ");
            }
            if (z11) {
                strM10d = strM10d + nanos2 + " nanoseconds ";
            }
            string3 = C0002c.m10d(strM10d, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(C0002c.m10d(string3, " but future completed as timeout expired"));
        }
        throw new TimeoutException(C2495e.m3980a(string3, " for ", string));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f21024a instanceof b;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f21024a;
        return (!(obj instanceof f)) & (obj != null);
    }

    @Override // p533Zf.InterfaceFutureC8297q
    /* JADX INFO: renamed from: o */
    public final void mo8594o(Runnable runnable, Executor executor) {
        executor.getClass();
        d dVar = this.f21025b;
        d dVar2 = d.f21032d;
        if (dVar != dVar2) {
            d dVar3 = new d(runnable, executor);
            do {
                dVar3.f21035c = dVar;
                if (f21022f.mo8599a(this, dVar, dVar3)) {
                    return;
                } else {
                    dVar = this.f21025b;
                }
            } while (dVar != dVar2);
        }
        m8589n(runnable, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: s */
    public String mo8595s() {
        Object obj = this.f21024a;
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

    /* JADX INFO: renamed from: t */
    public final void m8596t(h hVar) {
        hVar.f21042a = null;
        while (true) {
            h hVar2 = this.f21026c;
            if (hVar2 == h.f21041c) {
                return;
            }
            h hVar3 = null;
            while (hVar2 != null) {
                h hVar4 = hVar2.f21043b;
                if (hVar2.f21042a != null) {
                    hVar3 = hVar2;
                } else if (hVar3 != null) {
                    hVar3.f21043b = hVar4;
                    if (hVar3.f21042a == null) {
                    }
                } else if (!f21022f.mo8601c(this, hVar2, hVar4)) {
                }
                hVar2 = hVar4;
            }
            return;
        }
    }

    public final String toString() {
        String strMo8595s;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (this.f21024a instanceof b) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            m8592a(sb2);
        } else {
            try {
                strMo8595s = mo8595s();
            } catch (RuntimeException e10) {
                strMo8595s = "Exception thrown from implementation: " + e10.getClass();
            }
            if (strMo8595s != null && !strMo8595s.isEmpty()) {
                C6263a.m8587a(sb2, "PENDING, info=[", strMo8595s, "]");
            } else if (isDone()) {
                m8592a(sb2);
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
    /* JADX INFO: renamed from: u */
    public boolean m8597u(V v9) {
        if (v9 == null) {
            v9 = (V) f21023g;
        }
        if (!f21022f.mo8600b(this, null, v9)) {
            return false;
        }
        m8588g(this);
        return true;
    }

    /* JADX INFO: renamed from: v */
    public boolean mo8598v(Throwable th2) {
        th2.getClass();
        if (!f21022f.mo8600b(this, null, new c(th2))) {
            return false;
        }
        m8588g(this);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public void mo8593e() {
    }

    @Override // java.util.concurrent.Future
    public final V get() throws ExecutionException, InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f21024a;
            if ((obj2 != null) & (!(obj2 instanceof f))) {
                return (V) m8590q(obj2);
            }
            h hVar = this.f21026c;
            h hVar2 = h.f21041c;
            if (hVar != hVar2) {
                h hVar3 = new h();
                do {
                    a aVar = f21022f;
                    aVar.mo8602d(hVar3, hVar);
                    if (aVar.mo8601c(this, hVar, hVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f21024a;
                            } else {
                                m8596t(hVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof f))));
                        return (V) m8590q(obj);
                    }
                    hVar = this.f21026c;
                } while (hVar != hVar2);
            }
            return (V) m8590q(this.f21024a);
        }
        throw new InterruptedException();
    }
}
