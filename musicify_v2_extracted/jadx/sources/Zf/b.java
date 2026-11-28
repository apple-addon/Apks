package Zf;

import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b<V> extends p018ag.a implements q<V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f28387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Logger f28388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f28389f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f28390g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f28391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile d f28392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile k f28393c;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {
        public abstract boolean a(b<?> bVar, d dVar, d dVar2);

        public abstract boolean b(b<?> bVar, Object obj, Object obj2);

        public abstract boolean c(b<?> bVar, k kVar, k kVar2);

        public abstract d d(b<?> bVar, d dVar);

        public abstract k e(b bVar);

        public abstract void f(k kVar, k kVar2);

        public abstract void g(k kVar, Thread thread);
    }

    /* JADX INFO: renamed from: Zf.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0323b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0323b f28394c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final C0323b f28395d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f28396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final RuntimeException f28397b;

        static {
            if (b.f28387d) {
                f28395d = null;
                f28394c = null;
            } else {
                f28395d = new C0323b(false, null);
                f28394c = new C0323b(true, null);
            }
        }

        public C0323b(boolean z10, RuntimeException runtimeException) {
            this.f28396a = z10;
            this.f28397b = runtimeException;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f28398b = new c(new a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f28399a;

        /* JADX INFO: compiled from: MusicApp */
        public class a extends Throwable {
            @Override // java.lang.Throwable
            public final synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        public c(Throwable th2) {
            th2.getClass();
            this.f28399a = th2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<k, Thread> f28404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<k, k> f28405b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<b, k> f28406c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<b, d> f28407d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<b, Object> f28408e;

        public e(AtomicReferenceFieldUpdater<k, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<k, k> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<b, k> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<b, d> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<b, Object> atomicReferenceFieldUpdater5) {
            this.f28404a = atomicReferenceFieldUpdater;
            this.f28405b = atomicReferenceFieldUpdater2;
            this.f28406c = atomicReferenceFieldUpdater3;
            this.f28407d = atomicReferenceFieldUpdater4;
            this.f28408e = atomicReferenceFieldUpdater5;
        }

        @Override // Zf.b.a
        public final boolean a(b<?> bVar, d dVar, d dVar2) {
            AtomicReferenceFieldUpdater<b, d> atomicReferenceFieldUpdater;
            do {
                atomicReferenceFieldUpdater = this.f28407d;
                if (atomicReferenceFieldUpdater.compareAndSet(bVar, dVar, dVar2)) {
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(bVar) == dVar);
            return false;
        }

        @Override // Zf.b.a
        public final boolean b(b<?> bVar, Object obj, Object obj2) {
            AtomicReferenceFieldUpdater<b, Object> atomicReferenceFieldUpdater;
            do {
                atomicReferenceFieldUpdater = this.f28408e;
                if (atomicReferenceFieldUpdater.compareAndSet(bVar, obj, obj2)) {
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(bVar) == obj);
            return false;
        }

        @Override // Zf.b.a
        public final boolean c(b<?> bVar, k kVar, k kVar2) {
            AtomicReferenceFieldUpdater<b, k> atomicReferenceFieldUpdater;
            do {
                atomicReferenceFieldUpdater = this.f28406c;
                if (atomicReferenceFieldUpdater.compareAndSet(bVar, kVar, kVar2)) {
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(bVar) == kVar);
            return false;
        }

        @Override // Zf.b.a
        public final d d(b<?> bVar, d dVar) {
            return this.f28407d.getAndSet(bVar, dVar);
        }

        @Override // Zf.b.a
        public final k e(b bVar) {
            return this.f28406c.getAndSet(bVar, k.f28417c);
        }

        @Override // Zf.b.a
        public final void f(k kVar, k kVar2) {
            this.f28405b.lazySet(kVar, kVar2);
        }

        @Override // Zf.b.a
        public final void g(k kVar, Thread thread) {
            this.f28404a.lazySet(kVar, thread);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f<V> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b<V> f28409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final q<? extends V> f28410b;

        public f(b<V> bVar, q<? extends V> qVar) {
            this.f28409a = bVar;
            this.f28410b = qVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f28409a.f28391a != this) {
                return;
            }
            if (b.f28389f.b(this.f28409a, this, b.h(this.f28410b))) {
                b.e(this.f28409a);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends a {
        @Override // Zf.b.a
        public final boolean a(b<?> bVar, d dVar, d dVar2) {
            synchronized (bVar) {
                try {
                    if (bVar.f28392b != dVar) {
                        return false;
                    }
                    bVar.f28392b = dVar2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // Zf.b.a
        public final boolean b(b<?> bVar, Object obj, Object obj2) {
            synchronized (bVar) {
                try {
                    if (bVar.f28391a != obj) {
                        return false;
                    }
                    bVar.f28391a = obj2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // Zf.b.a
        public final boolean c(b<?> bVar, k kVar, k kVar2) {
            synchronized (bVar) {
                try {
                    if (bVar.f28393c != kVar) {
                        return false;
                    }
                    bVar.f28393c = kVar2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // Zf.b.a
        public final d d(b<?> bVar, d dVar) {
            d dVar2;
            synchronized (bVar) {
                dVar2 = bVar.f28392b;
                if (dVar2 != dVar) {
                    bVar.f28392b = dVar;
                }
            }
            return dVar2;
        }

        @Override // Zf.b.a
        public final k e(b bVar) {
            k kVar;
            k kVar2 = k.f28417c;
            synchronized (bVar) {
                kVar = bVar.f28393c;
                if (kVar != kVar2) {
                    bVar.f28393c = kVar2;
                }
            }
            return kVar;
        }

        @Override // Zf.b.a
        public final void f(k kVar, k kVar2) {
            kVar.f28419b = kVar2;
        }

        @Override // Zf.b.a
        public final void g(k kVar, Thread thread) {
            kVar.f28418a = thread;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface h<V> extends q<V> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class i<V> extends b<V> implements h<V> {
        @Override // Zf.b, java.util.concurrent.Future
        public final boolean isCancelled() {
            return this.f28391a instanceof C0323b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Unsafe f28411a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final long f28412b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final long f28413c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final long f28414d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final long f28415e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final long f28416f;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements PrivilegedExceptionAction<Unsafe> {
            public static Unsafe a() throws Exception {
                for (Field field : Unsafe.class.getDeclaredFields()) {
                    field.setAccessible(true);
                    Object obj = field.get(null);
                    if (Unsafe.class.isInstance(obj)) {
                        return (Unsafe) Unsafe.class.cast(obj);
                    }
                }
                throw new NoSuchFieldError("the Unsafe");
            }

            @Override // java.security.PrivilegedExceptionAction
            public final /* bridge */ /* synthetic */ Unsafe run() throws Exception {
                return a();
            }
        }

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (PrivilegedActionException e10) {
                    throw new RuntimeException("Could not initialize intrinsics", e10.getCause());
                }
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new a());
            }
            try {
                f28413c = unsafe.objectFieldOffset(b.class.getDeclaredField("c"));
                f28412b = unsafe.objectFieldOffset(b.class.getDeclaredField("b"));
                f28414d = unsafe.objectFieldOffset(b.class.getDeclaredField(CarrierLinkQueryParameters.ADAM_ID));
                f28415e = unsafe.objectFieldOffset(k.class.getDeclaredField(CarrierLinkQueryParameters.ADAM_ID));
                f28416f = unsafe.objectFieldOffset(k.class.getDeclaredField("b"));
                f28411a = unsafe;
            } catch (Exception e11) {
                Object obj = Tf.t.f21515a;
                if (!(e11 instanceof RuntimeException)) {
                    throw new RuntimeException(e11);
                }
                throw ((RuntimeException) e11);
            }
        }

        @Override // Zf.b.a
        public final boolean a(b<?> bVar, d dVar, d dVar2) {
            return Zf.d.a(f28411a, bVar, f28412b, dVar, dVar2);
        }

        @Override // Zf.b.a
        public final boolean b(b<?> bVar, Object obj, Object obj2) {
            return Zf.e.a(f28411a, bVar, f28414d, obj, obj2);
        }

        @Override // Zf.b.a
        public final boolean c(b<?> bVar, k kVar, k kVar2) {
            return Zf.c.a(f28411a, bVar, f28413c, kVar, kVar2);
        }

        @Override // Zf.b.a
        public final d d(b<?> bVar, d dVar) {
            d dVar2;
            do {
                dVar2 = bVar.f28392b;
                if (dVar == dVar2) {
                    break;
                }
            } while (!a(bVar, dVar2, dVar));
            return dVar2;
        }

        @Override // Zf.b.a
        public final k e(b bVar) {
            k kVar;
            k kVar2 = k.f28417c;
            do {
                kVar = bVar.f28393c;
                if (kVar2 == kVar) {
                    break;
                }
            } while (!c(bVar, kVar, kVar2));
            return kVar;
        }

        @Override // Zf.b.a
        public final void f(k kVar, k kVar2) {
            f28411a.putObject(kVar, f28416f, kVar2);
        }

        @Override // Zf.b.a
        public final void g(k kVar, Thread thread) {
            f28411a.putObject(kVar, f28415e, thread);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final k f28417c = new k();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile Thread f28418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile k f28419b;

        public k() {
            b.f28389f.g(this, Thread.currentThread());
        }
    }

    static {
        boolean z10;
        Throwable th2;
        a gVar;
        try {
            z10 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z10 = false;
        }
        f28387d = z10;
        f28388e = Logger.getLogger(b.class.getName());
        Throwable th3 = null;
        try {
            gVar = new j();
            th2 = null;
        } catch (Throwable th4) {
            th2 = th4;
            try {
                gVar = new e(AtomicReferenceFieldUpdater.newUpdater(k.class, Thread.class, CarrierLinkQueryParameters.ADAM_ID), AtomicReferenceFieldUpdater.newUpdater(k.class, k.class, "b"), AtomicReferenceFieldUpdater.newUpdater(b.class, k.class, "c"), AtomicReferenceFieldUpdater.newUpdater(b.class, d.class, "b"), AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, CarrierLinkQueryParameters.ADAM_ID));
            } catch (Throwable th5) {
                th3 = th5;
                gVar = new g();
            }
        }
        f28389f = gVar;
        if (th3 != null) {
            Logger logger = f28388e;
            Level level = Level.SEVERE;
            logger.log(level, "UnsafeAtomicHelper is broken!", th2);
            logger.log(level, "SafeAtomicHelper is broken!", th3);
        }
        f28390g = new Object();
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
    public static void e(b<?> bVar) {
        d dVar = null;
        while (true) {
            bVar.getClass();
            for (k kVarE = f28389f.e(bVar); kVarE != null; kVarE = kVarE.f28419b) {
                Thread thread = kVarE.f28418a;
                if (thread != null) {
                    kVarE.f28418a = null;
                    LockSupport.unpark(thread);
                }
            }
            bVar.c();
            d dVar2 = dVar;
            d dVarD = f28389f.d(bVar, d.f28400d);
            d dVar3 = dVar2;
            while (dVarD != null) {
                d dVar4 = dVarD.f28403c;
                dVarD.f28403c = dVar3;
                dVar3 = dVarD;
                dVarD = dVar4;
            }
            while (dVar3 != null) {
                dVar = dVar3.f28403c;
                Runnable runnable = dVar3.f28401a;
                Objects.requireNonNull(runnable);
                if (runnable instanceof f) {
                    f fVar = (f) runnable;
                    bVar = fVar.f28409a;
                    if (bVar.f28391a == fVar) {
                        if (f28389f.b(bVar, fVar, h(fVar.f28410b))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = dVar3.f28402b;
                    Objects.requireNonNull(executor);
                    f(runnable, executor);
                }
                dVar3 = dVar;
            }
            return;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            Level level = Level.SEVERE;
            String strValueOf = String.valueOf(runnable);
            String strValueOf2 = String.valueOf(executor);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + strValueOf.length() + 57);
            sb2.append("RuntimeException while executing runnable ");
            sb2.append(strValueOf);
            sb2.append(" with executor ");
            sb2.append(strValueOf2);
            f28388e.log(level, sb2.toString(), (Throwable) e10);
        }
    }

    public static Object g(Object obj) throws ExecutionException {
        if (obj instanceof C0323b) {
            RuntimeException runtimeException = ((C0323b) obj).f28397b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (obj instanceof c) {
            throw new ExecutionException(((c) obj).f28399a);
        }
        if (obj == f28390g) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object h(q<?> qVar) {
        Throwable thA;
        if (qVar instanceof h) {
            Object c0323b = ((b) qVar).f28391a;
            if (c0323b instanceof C0323b) {
                C0323b c0323b2 = (C0323b) c0323b;
                if (c0323b2.f28396a) {
                    c0323b = c0323b2.f28397b != null ? new C0323b(false, c0323b2.f28397b) : C0323b.f28395d;
                }
            }
            Objects.requireNonNull(c0323b);
            return c0323b;
        }
        if ((qVar instanceof p018ag.a) && (thA = ((p018ag.a) qVar).a()) != null) {
            return new c(thA);
        }
        boolean zIsCancelled = qVar.isCancelled();
        if ((!f28387d) && zIsCancelled) {
            C0323b c0323b3 = C0323b.f28395d;
            Objects.requireNonNull(c0323b3);
            return c0323b3;
        }
        try {
            Object objI = i(qVar);
            if (!zIsCancelled) {
                return objI == null ? f28390g : objI;
            }
            String strValueOf = String.valueOf(qVar);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 84);
            sb2.append("get() did not throw CancellationException, despite reporting isCancelled() == true: ");
            sb2.append(strValueOf);
            return new C0323b(false, new IllegalArgumentException(sb2.toString()));
        } catch (CancellationException e10) {
            if (zIsCancelled) {
                return new C0323b(false, e10);
            }
            String strValueOf2 = String.valueOf(qVar);
            StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 77);
            sb3.append("get() threw CancellationException, despite reporting isCancelled() == false: ");
            sb3.append(strValueOf2);
            return new c(new IllegalArgumentException(sb3.toString(), e10));
        } catch (ExecutionException e11) {
            if (!zIsCancelled) {
                return new c(e11.getCause());
            }
            String strValueOf3 = String.valueOf(qVar);
            StringBuilder sb4 = new StringBuilder(strValueOf3.length() + 84);
            sb4.append("get() did not throw CancellationException, despite reporting isCancelled() == true: ");
            sb4.append(strValueOf3);
            return new C0323b(false, new IllegalArgumentException(sb4.toString(), e11));
        } catch (Throwable th2) {
            return new c(th2);
        }
    }

    public static Object i(q qVar) throws ExecutionException {
        V v9;
        boolean z10 = false;
        while (true) {
            try {
                v9 = qVar.get();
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

    @Override // p018ag.a
    public final Throwable a() {
        if (!(this instanceof h)) {
            return null;
        }
        Object obj = this.f28391a;
        if (obj instanceof c) {
            return ((c) obj).f28399a;
        }
        return null;
    }

    public final void b(StringBuilder sb2) {
        try {
            Object objI = i(this);
            sb2.append("SUCCESS, result=[");
            d(sb2, objI);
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
    public boolean cancel(boolean z10) {
        C0323b c0323b;
        Object obj = this.f28391a;
        if (!(obj == null) && !(obj instanceof f)) {
            return false;
        }
        if (f28387d) {
            c0323b = new C0323b(z10, new CancellationException("Future.cancel() was called."));
        } else {
            c0323b = z10 ? C0323b.f28394c : C0323b.f28395d;
            Objects.requireNonNull(c0323b);
        }
        boolean z11 = false;
        while (true) {
            if (f28389f.b(this, obj, c0323b)) {
                e(this);
                if (obj instanceof f) {
                    q<? extends V> qVar = ((f) obj).f28410b;
                    if (qVar instanceof h) {
                        this = (b) qVar;
                        obj = this.f28391a;
                        if ((obj == null) | (obj instanceof f)) {
                            z11 = true;
                        }
                    } else {
                        qVar.cancel(z10);
                    }
                }
                return true;
            }
            obj = this.f28391a;
            if (!(obj instanceof f)) {
                return z11;
            }
        }
    }

    public final void d(StringBuilder sb2, Object obj) {
        if (obj == null) {
            sb2.append("null");
        } else {
            if (obj == this) {
                sb2.append("this future");
                return;
            }
            sb2.append(obj.getClass().getName());
            sb2.append("@");
            sb2.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    @Override // java.util.concurrent.Future
    public V get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        boolean z10;
        long j11;
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f28391a;
        if ((obj != null) && (!(obj instanceof f))) {
            return (V) g(obj);
        }
        long j12 = 0;
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            k kVar = this.f28393c;
            k kVar2 = k.f28417c;
            if (kVar != kVar2) {
                k kVar3 = new k();
                z10 = true;
                while (true) {
                    a aVar = f28389f;
                    aVar.f(kVar3, kVar);
                    if (aVar.c(this, kVar, kVar3)) {
                        j11 = j12;
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                k(kVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f28391a;
                            if ((obj2 != null) && (!(obj2 instanceof f))) {
                                return (V) g(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        k(kVar3);
                        break;
                    }
                    long j13 = j12;
                    kVar = this.f28393c;
                    if (kVar != kVar2) {
                        j12 = j13;
                    }
                }
            }
            Object obj3 = this.f28391a;
            Objects.requireNonNull(obj3);
            return (V) g(obj3);
        }
        z10 = true;
        j11 = 0;
        while (nanos > j11) {
            Object obj4 = this.f28391a;
            if ((obj4 != null ? z10 : false) && (!(obj4 instanceof f))) {
                return (V) g(obj4);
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
        String lowerCase2 = timeUnit.toString().toLowerCase(locale);
        StringBuilder sb2 = new StringBuilder(A.c.c(28, lowerCase2));
        sb2.append("Waited ");
        sb2.append(j10);
        sb2.append(" ");
        sb2.append(lowerCase2);
        String string3 = sb2.toString();
        if (nanos + 1000 < j11) {
            String strConcat = String.valueOf(string3).concat(" (plus ");
            long j14 = -nanos;
            long jConvert = timeUnit.convert(j14, TimeUnit.NANOSECONDS);
            long nanos2 = j14 - timeUnit.toNanos(jConvert);
            boolean z11 = (jConvert == j11 || nanos2 > 1000) ? z10 : false;
            if (jConvert > j11) {
                String strValueOf = String.valueOf(strConcat);
                StringBuilder sb3 = new StringBuilder(A.c.c(strValueOf.length() + 21, lowerCase));
                sb3.append(strValueOf);
                sb3.append(jConvert);
                sb3.append(" ");
                sb3.append(lowerCase);
                String string4 = sb3.toString();
                if (z11) {
                    string4 = String.valueOf(string4).concat(",");
                }
                strConcat = String.valueOf(string4).concat(" ");
            }
            if (z11) {
                String strValueOf2 = String.valueOf(strConcat);
                StringBuilder sb4 = new StringBuilder(strValueOf2.length() + 33);
                sb4.append(strValueOf2);
                sb4.append(nanos2);
                sb4.append(" nanoseconds ");
                strConcat = sb4.toString();
            }
            string3 = String.valueOf(strConcat).concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(String.valueOf(string3).concat(" but future completed as timeout expired"));
        }
        StringBuilder sb5 = new StringBuilder(A.c.c(A.c.c(5, string3), string));
        sb5.append(string3);
        sb5.append(" for ");
        sb5.append(string);
        throw new TimeoutException(sb5.toString());
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f28391a instanceof C0323b;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object obj = this.f28391a;
        return (!(obj instanceof f)) & (obj != null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String j() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        long delay = ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS);
        StringBuilder sb2 = new StringBuilder(41);
        sb2.append("remaining delay=[");
        sb2.append(delay);
        sb2.append(" ms]");
        return sb2.toString();
    }

    public final void k(k kVar) {
        kVar.f28418a = null;
        while (true) {
            k kVar2 = this.f28393c;
            if (kVar2 == k.f28417c) {
                return;
            }
            k kVar3 = null;
            while (kVar2 != null) {
                k kVar4 = kVar2.f28419b;
                if (kVar2.f28418a != null) {
                    kVar3 = kVar2;
                } else if (kVar3 != null) {
                    kVar3.f28419b = kVar4;
                    if (kVar3.f28418a == null) {
                    }
                } else if (!f28389f.c(this, kVar2, kVar4)) {
                }
                kVar2 = kVar4;
            }
            return;
        }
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
    public boolean l(V v9) {
        if (v9 == null) {
            v9 = (V) f28390g;
        }
        if (!f28389f.b(this, null, v9)) {
            return false;
        }
        e(this);
        return true;
    }

    public boolean m(Throwable th2) {
        th2.getClass();
        if (!f28389f.b(this, null, new c(th2))) {
            return false;
        }
        e(this);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    public boolean n(q<? extends V> qVar) {
        c cVar;
        qVar.getClass();
        Object obj = this.f28391a;
        if (obj != null) {
            if (obj instanceof C0323b) {
                qVar.cancel(((C0323b) obj).f28396a);
            }
        } else if (qVar.isDone()) {
            if (f28389f.b(this, null, h(qVar))) {
                e(this);
                return true;
            }
        } else {
            f fVar = new f(this, qVar);
            if (f28389f.b(this, null, fVar)) {
                try {
                    qVar.o(fVar, Zf.h.INSTANCE);
                    return true;
                } catch (Throwable th2) {
                    try {
                        cVar = new c(th2);
                    } catch (Throwable unused) {
                        cVar = c.f28398b;
                    }
                    f28389f.b(this, fVar, cVar);
                    return true;
                }
            }
            obj = this.f28391a;
            if (obj instanceof C0323b) {
                qVar.cancel(((C0323b) obj).f28396a);
            }
        }
        return false;
    }

    @Override // Zf.q
    public void o(Runnable runnable, Executor executor) {
        d dVar;
        F3.m.u(executor, "Executor was null.");
        if (!isDone() && (dVar = this.f28392b) != d.f28400d) {
            d dVar2 = new d(runnable, executor);
            do {
                dVar2.f28403c = dVar;
                if (f28389f.a(this, dVar, dVar2)) {
                    return;
                } else {
                    dVar = this.f28392b;
                }
            } while (dVar != d.f28400d);
        }
        f(runnable, executor);
    }

    public final String toString() {
        String string;
        StringBuilder sb2 = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb2.append(getClass().getSimpleName());
        } else {
            sb2.append(getClass().getName());
        }
        sb2.append('@');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            b(sb2);
        } else {
            int length = sb2.length();
            sb2.append("PENDING");
            Object obj = this.f28391a;
            if (obj instanceof f) {
                sb2.append(", setFuture=[");
                q<? extends V> qVar = ((f) obj).f28410b;
                try {
                    if (qVar == this) {
                        sb2.append("this future");
                    } else {
                        sb2.append(qVar);
                    }
                } catch (RuntimeException | StackOverflowError e10) {
                    sb2.append("Exception thrown from implementation: ");
                    sb2.append(e10.getClass());
                }
                sb2.append("]");
            } else {
                try {
                    string = j();
                    int i10 = Tf.i.f21494a;
                    if (string == null || string.isEmpty()) {
                        string = null;
                    }
                } catch (RuntimeException | StackOverflowError e11) {
                    String strValueOf = String.valueOf(e11.getClass());
                    StringBuilder sb3 = new StringBuilder(strValueOf.length() + 38);
                    sb3.append("Exception thrown from implementation: ");
                    sb3.append(strValueOf);
                    string = sb3.toString();
                }
                if (string != null) {
                    T1.a.a(sb2, ", info=[", string, "]");
                }
            }
            if (isDone()) {
                sb2.delete(length, sb2.length());
                b(sb2);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final d f28400d = new d();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Runnable f28401a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Executor f28402b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public d f28403c;

        public d(Runnable runnable, Executor executor) {
            this.f28401a = runnable;
            this.f28402b = executor;
        }

        public d() {
            this.f28401a = null;
            this.f28402b = null;
        }
    }

    public void c() {
    }

    @Override // java.util.concurrent.Future
    public V get() throws ExecutionException, InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f28391a;
            if ((obj2 != null) & (!(obj2 instanceof f))) {
                return (V) g(obj2);
            }
            k kVar = this.f28393c;
            k kVar2 = k.f28417c;
            if (kVar != kVar2) {
                k kVar3 = new k();
                do {
                    a aVar = f28389f;
                    aVar.f(kVar3, kVar);
                    if (aVar.c(this, kVar, kVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f28391a;
                            } else {
                                k(kVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof f))));
                        return (V) g(obj);
                    }
                    kVar = this.f28393c;
                } while (kVar != kVar2);
            }
            Object obj3 = this.f28391a;
            Objects.requireNonNull(obj3);
            return (V) g(obj3);
        }
        throw new InterruptedException();
    }
}
