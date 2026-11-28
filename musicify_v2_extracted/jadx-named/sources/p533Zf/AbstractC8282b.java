package p533Zf;

import ag.AbstractC8514a;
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
import p000A.C0002c;
import p112F3.C1255m;
import p399T1.C6263a;
import p413Tf.C6467i;
import p413Tf.C6478t;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: Zf.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC8282b<V> extends AbstractC8514a implements InterfaceFutureC8297q<V> {

    /* JADX INFO: renamed from: d */
    public static final boolean f28794d;

    /* JADX INFO: renamed from: e */
    public static final Logger f28795e;

    /* JADX INFO: renamed from: f */
    public static final a f28796f;

    /* JADX INFO: renamed from: g */
    public static final Object f28797g;

    /* JADX INFO: renamed from: a */
    public volatile Object f28798a;

    /* JADX INFO: renamed from: b */
    public volatile d f28799b;

    /* JADX INFO: renamed from: c */
    public volatile k f28800c;

    /* JADX INFO: renamed from: Zf.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public abstract boolean mo10836a(AbstractC8282b<?> abstractC8282b, d dVar, d dVar2);

        /* JADX INFO: renamed from: b */
        public abstract boolean mo10837b(AbstractC8282b<?> abstractC8282b, Object obj, Object obj2);

        /* JADX INFO: renamed from: c */
        public abstract boolean mo10838c(AbstractC8282b<?> abstractC8282b, k kVar, k kVar2);

        /* JADX INFO: renamed from: d */
        public abstract d mo10839d(AbstractC8282b<?> abstractC8282b, d dVar);

        /* JADX INFO: renamed from: e */
        public abstract k mo10840e(AbstractC8282b abstractC8282b);

        /* JADX INFO: renamed from: f */
        public abstract void mo10841f(k kVar, k kVar2);

        /* JADX INFO: renamed from: g */
        public abstract void mo10842g(k kVar, Thread thread);
    }

    /* JADX INFO: renamed from: Zf.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: c */
        public static final b f28801c;

        /* JADX INFO: renamed from: d */
        public static final b f28802d;

        /* JADX INFO: renamed from: a */
        public final boolean f28803a;

        /* JADX INFO: renamed from: b */
        public final RuntimeException f28804b;

        static {
            if (AbstractC8282b.f28794d) {
                f28802d = null;
                f28801c = null;
            } else {
                f28802d = new b(false, null);
                f28801c = new b(true, null);
            }
        }

        public b(boolean z10, RuntimeException runtimeException) {
            this.f28803a = z10;
            this.f28804b = runtimeException;
        }
    }

    /* JADX INFO: renamed from: Zf.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: b */
        public static final c f28805b = new c(new a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a */
        public final Throwable f28806a;

        /* JADX INFO: renamed from: Zf.b$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends Throwable {
            @Override // java.lang.Throwable
            public final synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        public c(Throwable th2) {
            th2.getClass();
            this.f28806a = th2;
        }
    }

    /* JADX INFO: renamed from: Zf.b$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends a {

        /* JADX INFO: renamed from: a */
        public final AtomicReferenceFieldUpdater<k, Thread> f28811a;

        /* JADX INFO: renamed from: b */
        public final AtomicReferenceFieldUpdater<k, k> f28812b;

        /* JADX INFO: renamed from: c */
        public final AtomicReferenceFieldUpdater<AbstractC8282b, k> f28813c;

        /* JADX INFO: renamed from: d */
        public final AtomicReferenceFieldUpdater<AbstractC8282b, d> f28814d;

        /* JADX INFO: renamed from: e */
        public final AtomicReferenceFieldUpdater<AbstractC8282b, Object> f28815e;

        public e(AtomicReferenceFieldUpdater<k, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<k, k> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<AbstractC8282b, k> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<AbstractC8282b, d> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<AbstractC8282b, Object> atomicReferenceFieldUpdater5) {
            this.f28811a = atomicReferenceFieldUpdater;
            this.f28812b = atomicReferenceFieldUpdater2;
            this.f28813c = atomicReferenceFieldUpdater3;
            this.f28814d = atomicReferenceFieldUpdater4;
            this.f28815e = atomicReferenceFieldUpdater5;
        }

        @Override // p533Zf.AbstractC8282b.a
        /* JADX INFO: renamed from: a */
        public final boolean mo10836a(AbstractC8282b<?> abstractC8282b, d dVar, d dVar2) {
            AtomicReferenceFieldUpdater<AbstractC8282b, d> atomicReferenceFieldUpdater;
            do {
                atomicReferenceFieldUpdater = this.f28814d;
                if (atomicReferenceFieldUpdater.compareAndSet(abstractC8282b, dVar, dVar2)) {
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(abstractC8282b) == dVar);
            return false;
        }

        @Override // p533Zf.AbstractC8282b.a
        /* JADX INFO: renamed from: b */
        public final boolean mo10837b(AbstractC8282b<?> abstractC8282b, Object obj, Object obj2) {
            AtomicReferenceFieldUpdater<AbstractC8282b, Object> atomicReferenceFieldUpdater;
            do {
                atomicReferenceFieldUpdater = this.f28815e;
                if (atomicReferenceFieldUpdater.compareAndSet(abstractC8282b, obj, obj2)) {
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(abstractC8282b) == obj);
            return false;
        }

        @Override // p533Zf.AbstractC8282b.a
        /* JADX INFO: renamed from: c */
        public final boolean mo10838c(AbstractC8282b<?> abstractC8282b, k kVar, k kVar2) {
            AtomicReferenceFieldUpdater<AbstractC8282b, k> atomicReferenceFieldUpdater;
            do {
                atomicReferenceFieldUpdater = this.f28813c;
                if (atomicReferenceFieldUpdater.compareAndSet(abstractC8282b, kVar, kVar2)) {
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(abstractC8282b) == kVar);
            return false;
        }

        @Override // p533Zf.AbstractC8282b.a
        /* JADX INFO: renamed from: d */
        public final d mo10839d(AbstractC8282b<?> abstractC8282b, d dVar) {
            return this.f28814d.getAndSet(abstractC8282b, dVar);
        }

        @Override // p533Zf.AbstractC8282b.a
        /* JADX INFO: renamed from: e */
        public final k mo10840e(AbstractC8282b abstractC8282b) {
            return this.f28813c.getAndSet(abstractC8282b, k.f28824c);
        }

        @Override // p533Zf.AbstractC8282b.a
        /* JADX INFO: renamed from: f */
        public final void mo10841f(k kVar, k kVar2) {
            this.f28812b.lazySet(kVar, kVar2);
        }

        @Override // p533Zf.AbstractC8282b.a
        /* JADX INFO: renamed from: g */
        public final void mo10842g(k kVar, Thread thread) {
            this.f28811a.lazySet(kVar, thread);
        }
    }

    /* JADX INFO: renamed from: Zf.b$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f<V> implements Runnable {

        /* JADX INFO: renamed from: a */
        public final AbstractC8282b<V> f28816a;

        /* JADX INFO: renamed from: b */
        public final InterfaceFutureC8297q<? extends V> f28817b;

        public f(AbstractC8282b<V> abstractC8282b, InterfaceFutureC8297q<? extends V> interfaceFutureC8297q) {
            this.f28816a = abstractC8282b;
            this.f28817b = interfaceFutureC8297q;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f28816a.f28798a != this) {
                return;
            }
            if (AbstractC8282b.f28796f.mo10837b(this.f28816a, this, AbstractC8282b.m10827h(this.f28817b))) {
                AbstractC8282b.m10824e(this.f28816a);
            }
        }
    }

    /* JADX INFO: renamed from: Zf.b$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends a {
        @Override // p533Zf.AbstractC8282b.a
        /* JADX INFO: renamed from: a */
        public final boolean mo10836a(AbstractC8282b<?> abstractC8282b, d dVar, d dVar2) {
            synchronized (abstractC8282b) {
                try {
                    if (abstractC8282b.f28799b != dVar) {
                        return false;
                    }
                    abstractC8282b.f28799b = dVar2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p533Zf.AbstractC8282b.a
        /* JADX INFO: renamed from: b */
        public final boolean mo10837b(AbstractC8282b<?> abstractC8282b, Object obj, Object obj2) {
            synchronized (abstractC8282b) {
                try {
                    if (abstractC8282b.f28798a != obj) {
                        return false;
                    }
                    abstractC8282b.f28798a = obj2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p533Zf.AbstractC8282b.a
        /* JADX INFO: renamed from: c */
        public final boolean mo10838c(AbstractC8282b<?> abstractC8282b, k kVar, k kVar2) {
            synchronized (abstractC8282b) {
                try {
                    if (abstractC8282b.f28800c != kVar) {
                        return false;
                    }
                    abstractC8282b.f28800c = kVar2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p533Zf.AbstractC8282b.a
        /* JADX INFO: renamed from: d */
        public final d mo10839d(AbstractC8282b<?> abstractC8282b, d dVar) {
            d dVar2;
            synchronized (abstractC8282b) {
                dVar2 = abstractC8282b.f28799b;
                if (dVar2 != dVar) {
                    abstractC8282b.f28799b = dVar;
                }
            }
            return dVar2;
        }

        @Override // p533Zf.AbstractC8282b.a
        /* JADX INFO: renamed from: e */
        public final k mo10840e(AbstractC8282b abstractC8282b) {
            k kVar;
            k kVar2 = k.f28824c;
            synchronized (abstractC8282b) {
                kVar = abstractC8282b.f28800c;
                if (kVar != kVar2) {
                    abstractC8282b.f28800c = kVar2;
                }
            }
            return kVar;
        }

        @Override // p533Zf.AbstractC8282b.a
        /* JADX INFO: renamed from: f */
        public final void mo10841f(k kVar, k kVar2) {
            kVar.f28826b = kVar2;
        }

        @Override // p533Zf.AbstractC8282b.a
        /* JADX INFO: renamed from: g */
        public final void mo10842g(k kVar, Thread thread) {
            kVar.f28825a = thread;
        }
    }

    /* JADX INFO: renamed from: Zf.b$h */
    /* JADX INFO: compiled from: MusicApp */
    public interface h<V> extends InterfaceFutureC8297q<V> {
    }

    /* JADX INFO: renamed from: Zf.b$i */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class i<V> extends AbstractC8282b<V> implements h<V> {
        @Override // p533Zf.AbstractC8282b, java.util.concurrent.Future
        public final boolean isCancelled() {
            return this.f28798a instanceof b;
        }
    }

    /* JADX INFO: renamed from: Zf.b$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends a {

        /* JADX INFO: renamed from: a */
        public static final Unsafe f28818a;

        /* JADX INFO: renamed from: b */
        public static final long f28819b;

        /* JADX INFO: renamed from: c */
        public static final long f28820c;

        /* JADX INFO: renamed from: d */
        public static final long f28821d;

        /* JADX INFO: renamed from: e */
        public static final long f28822e;

        /* JADX INFO: renamed from: f */
        public static final long f28823f;

        /* JADX INFO: renamed from: Zf.b$j$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements PrivilegedExceptionAction<Unsafe> {
            /* JADX INFO: renamed from: a */
            public static Unsafe m10843a() throws Exception {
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
                return m10843a();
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
                f28820c = unsafe.objectFieldOffset(AbstractC8282b.class.getDeclaredField("c"));
                f28819b = unsafe.objectFieldOffset(AbstractC8282b.class.getDeclaredField("b"));
                f28821d = unsafe.objectFieldOffset(AbstractC8282b.class.getDeclaredField(CarrierLinkQueryParameters.ADAM_ID));
                f28822e = unsafe.objectFieldOffset(k.class.getDeclaredField(CarrierLinkQueryParameters.ADAM_ID));
                f28823f = unsafe.objectFieldOffset(k.class.getDeclaredField("b"));
                f28818a = unsafe;
            } catch (Exception e11) {
                Object obj = C6478t.f21781a;
                if (!(e11 instanceof RuntimeException)) {
                    throw new RuntimeException(e11);
                }
                throw ((RuntimeException) e11);
            }
        }

        @Override // p533Zf.AbstractC8282b.a
        /* JADX INFO: renamed from: a */
        public final boolean mo10836a(AbstractC8282b<?> abstractC8282b, d dVar, d dVar2) {
            return C8284d.m10845a(f28818a, abstractC8282b, f28819b, dVar, dVar2);
        }

        @Override // p533Zf.AbstractC8282b.a
        /* JADX INFO: renamed from: b */
        public final boolean mo10837b(AbstractC8282b<?> abstractC8282b, Object obj, Object obj2) {
            return C8285e.m10846a(f28818a, abstractC8282b, f28821d, obj, obj2);
        }

        @Override // p533Zf.AbstractC8282b.a
        /* JADX INFO: renamed from: c */
        public final boolean mo10838c(AbstractC8282b<?> abstractC8282b, k kVar, k kVar2) {
            return C8283c.m10844a(f28818a, abstractC8282b, f28820c, kVar, kVar2);
        }

        @Override // p533Zf.AbstractC8282b.a
        /* JADX INFO: renamed from: d */
        public final d mo10839d(AbstractC8282b<?> abstractC8282b, d dVar) {
            d dVar2;
            do {
                dVar2 = abstractC8282b.f28799b;
                if (dVar == dVar2) {
                    break;
                }
            } while (!mo10836a(abstractC8282b, dVar2, dVar));
            return dVar2;
        }

        @Override // p533Zf.AbstractC8282b.a
        /* JADX INFO: renamed from: e */
        public final k mo10840e(AbstractC8282b abstractC8282b) {
            k kVar;
            k kVar2 = k.f28824c;
            do {
                kVar = abstractC8282b.f28800c;
                if (kVar2 == kVar) {
                    break;
                }
            } while (!mo10838c(abstractC8282b, kVar, kVar2));
            return kVar;
        }

        @Override // p533Zf.AbstractC8282b.a
        /* JADX INFO: renamed from: f */
        public final void mo10841f(k kVar, k kVar2) {
            f28818a.putObject(kVar, f28823f, kVar2);
        }

        @Override // p533Zf.AbstractC8282b.a
        /* JADX INFO: renamed from: g */
        public final void mo10842g(k kVar, Thread thread) {
            f28818a.putObject(kVar, f28822e, thread);
        }
    }

    /* JADX INFO: renamed from: Zf.b$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class k {

        /* JADX INFO: renamed from: c */
        public static final k f28824c = new k();

        /* JADX INFO: renamed from: a */
        public volatile Thread f28825a;

        /* JADX INFO: renamed from: b */
        public volatile k f28826b;

        public k() {
            AbstractC8282b.f28796f.mo10842g(this, Thread.currentThread());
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
        f28794d = z10;
        f28795e = Logger.getLogger(AbstractC8282b.class.getName());
        Throwable th3 = null;
        try {
            gVar = new j();
            th2 = null;
        } catch (Throwable th4) {
            th2 = th4;
            try {
                gVar = new e(AtomicReferenceFieldUpdater.newUpdater(k.class, Thread.class, CarrierLinkQueryParameters.ADAM_ID), AtomicReferenceFieldUpdater.newUpdater(k.class, k.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC8282b.class, k.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractC8282b.class, d.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC8282b.class, Object.class, CarrierLinkQueryParameters.ADAM_ID));
            } catch (Throwable th5) {
                th3 = th5;
                gVar = new g();
            }
        }
        f28796f = gVar;
        if (th3 != null) {
            Logger logger = f28795e;
            Level level = Level.SEVERE;
            logger.log(level, "UnsafeAtomicHelper is broken!", th2);
            logger.log(level, "SafeAtomicHelper is broken!", th3);
        }
        f28797g = new Object();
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
    /* JADX INFO: renamed from: e */
    public static void m10824e(AbstractC8282b<?> abstractC8282b) {
        d dVar = null;
        while (true) {
            abstractC8282b.getClass();
            for (k kVarMo10840e = f28796f.mo10840e(abstractC8282b); kVarMo10840e != null; kVarMo10840e = kVarMo10840e.f28826b) {
                Thread thread = kVarMo10840e.f28825a;
                if (thread != null) {
                    kVarMo10840e.f28825a = null;
                    LockSupport.unpark(thread);
                }
            }
            abstractC8282b.mo10822c();
            d dVar2 = dVar;
            d dVarMo10839d = f28796f.mo10839d(abstractC8282b, d.f28807d);
            d dVar3 = dVar2;
            while (dVarMo10839d != null) {
                d dVar4 = dVarMo10839d.f28810c;
                dVarMo10839d.f28810c = dVar3;
                dVar3 = dVarMo10839d;
                dVarMo10839d = dVar4;
            }
            while (dVar3 != null) {
                dVar = dVar3.f28810c;
                Runnable runnable = dVar3.f28808a;
                Objects.requireNonNull(runnable);
                if (runnable instanceof f) {
                    f fVar = (f) runnable;
                    abstractC8282b = fVar.f28816a;
                    if (abstractC8282b.f28798a == fVar) {
                        if (f28796f.mo10837b(abstractC8282b, fVar, m10827h(fVar.f28817b))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = dVar3.f28809b;
                    Objects.requireNonNull(executor);
                    m10825f(runnable, executor);
                }
                dVar3 = dVar;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m10825f(Runnable runnable, Executor executor) {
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
            f28795e.log(level, sb2.toString(), (Throwable) e10);
        }
    }

    /* JADX INFO: renamed from: g */
    public static Object m10826g(Object obj) throws ExecutionException {
        if (obj instanceof b) {
            RuntimeException runtimeException = ((b) obj).f28804b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (obj instanceof c) {
            throw new ExecutionException(((c) obj).f28806a);
        }
        if (obj == f28797g) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public static Object m10827h(InterfaceFutureC8297q<?> interfaceFutureC8297q) {
        Throwable thMo10829a;
        if (interfaceFutureC8297q instanceof h) {
            Object bVar = ((AbstractC8282b) interfaceFutureC8297q).f28798a;
            if (bVar instanceof b) {
                b bVar2 = (b) bVar;
                if (bVar2.f28803a) {
                    bVar = bVar2.f28804b != null ? new b(false, bVar2.f28804b) : b.f28802d;
                }
            }
            Objects.requireNonNull(bVar);
            return bVar;
        }
        if ((interfaceFutureC8297q instanceof AbstractC8514a) && (thMo10829a = ((AbstractC8514a) interfaceFutureC8297q).mo10829a()) != null) {
            return new c(thMo10829a);
        }
        boolean zIsCancelled = interfaceFutureC8297q.isCancelled();
        if ((!f28794d) && zIsCancelled) {
            b bVar3 = b.f28802d;
            Objects.requireNonNull(bVar3);
            return bVar3;
        }
        try {
            Object objM10828i = m10828i(interfaceFutureC8297q);
            if (!zIsCancelled) {
                return objM10828i == null ? f28797g : objM10828i;
            }
            String strValueOf = String.valueOf(interfaceFutureC8297q);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 84);
            sb2.append("get() did not throw CancellationException, despite reporting isCancelled() == true: ");
            sb2.append(strValueOf);
            return new b(false, new IllegalArgumentException(sb2.toString()));
        } catch (CancellationException e10) {
            if (zIsCancelled) {
                return new b(false, e10);
            }
            String strValueOf2 = String.valueOf(interfaceFutureC8297q);
            StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 77);
            sb3.append("get() threw CancellationException, despite reporting isCancelled() == false: ");
            sb3.append(strValueOf2);
            return new c(new IllegalArgumentException(sb3.toString(), e10));
        } catch (ExecutionException e11) {
            if (!zIsCancelled) {
                return new c(e11.getCause());
            }
            String strValueOf3 = String.valueOf(interfaceFutureC8297q);
            StringBuilder sb4 = new StringBuilder(strValueOf3.length() + 84);
            sb4.append("get() did not throw CancellationException, despite reporting isCancelled() == true: ");
            sb4.append(strValueOf3);
            return new b(false, new IllegalArgumentException(sb4.toString(), e11));
        } catch (Throwable th2) {
            return new c(th2);
        }
    }

    /* JADX INFO: renamed from: i */
    public static Object m10828i(InterfaceFutureC8297q interfaceFutureC8297q) throws ExecutionException {
        V v9;
        boolean z10 = false;
        while (true) {
            try {
                v9 = interfaceFutureC8297q.get();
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

    @Override // ag.AbstractC8514a
    /* JADX INFO: renamed from: a */
    public final Throwable mo10829a() {
        if (!(this instanceof h)) {
            return null;
        }
        Object obj = this.f28798a;
        if (obj instanceof c) {
            return ((c) obj).f28806a;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final void m10830b(StringBuilder sb2) {
        try {
            Object objM10828i = m10828i(this);
            sb2.append("SUCCESS, result=[");
            m10831d(sb2, objM10828i);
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
        b bVar;
        Object obj = this.f28798a;
        if (!(obj == null) && !(obj instanceof f)) {
            return false;
        }
        if (f28794d) {
            bVar = new b(z10, new CancellationException("Future.cancel() was called."));
        } else {
            bVar = z10 ? b.f28801c : b.f28802d;
            Objects.requireNonNull(bVar);
        }
        boolean z11 = false;
        while (true) {
            if (f28796f.mo10837b(this, obj, bVar)) {
                m10824e(this);
                if (obj instanceof f) {
                    InterfaceFutureC8297q<? extends V> interfaceFutureC8297q = ((f) obj).f28817b;
                    if (interfaceFutureC8297q instanceof h) {
                        this = (AbstractC8282b) interfaceFutureC8297q;
                        obj = this.f28798a;
                        if ((obj == null) | (obj instanceof f)) {
                            z11 = true;
                        }
                    } else {
                        interfaceFutureC8297q.cancel(z10);
                    }
                }
                return true;
            }
            obj = this.f28798a;
            if (!(obj instanceof f)) {
                return z11;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m10831d(StringBuilder sb2, Object obj) {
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
        Object obj = this.f28798a;
        if ((obj != null) && (!(obj instanceof f))) {
            return (V) m10826g(obj);
        }
        long j12 = 0;
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            k kVar = this.f28800c;
            k kVar2 = k.f28824c;
            if (kVar != kVar2) {
                k kVar3 = new k();
                z10 = true;
                while (true) {
                    a aVar = f28796f;
                    aVar.mo10841f(kVar3, kVar);
                    if (aVar.mo10838c(this, kVar, kVar3)) {
                        j11 = j12;
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                m10832k(kVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f28798a;
                            if ((obj2 != null) && (!(obj2 instanceof f))) {
                                return (V) m10826g(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m10832k(kVar3);
                        break;
                    }
                    long j13 = j12;
                    kVar = this.f28800c;
                    if (kVar != kVar2) {
                        j12 = j13;
                    }
                }
            }
            Object obj3 = this.f28798a;
            Objects.requireNonNull(obj3);
            return (V) m10826g(obj3);
        }
        z10 = true;
        j11 = 0;
        while (nanos > j11) {
            Object obj4 = this.f28798a;
            if ((obj4 != null ? z10 : false) && (!(obj4 instanceof f))) {
                return (V) m10826g(obj4);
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
        StringBuilder sb2 = new StringBuilder(C0002c.m9c(28, lowerCase2));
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
                StringBuilder sb3 = new StringBuilder(C0002c.m9c(strValueOf.length() + 21, lowerCase));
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
        StringBuilder sb5 = new StringBuilder(C0002c.m9c(C0002c.m9c(5, string3), string));
        sb5.append(string3);
        sb5.append(" for ");
        sb5.append(string);
        throw new TimeoutException(sb5.toString());
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f28798a instanceof b;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object obj = this.f28798a;
        return (!(obj instanceof f)) & (obj != null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public String mo10823j() {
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

    /* JADX INFO: renamed from: k */
    public final void m10832k(k kVar) {
        kVar.f28825a = null;
        while (true) {
            k kVar2 = this.f28800c;
            if (kVar2 == k.f28824c) {
                return;
            }
            k kVar3 = null;
            while (kVar2 != null) {
                k kVar4 = kVar2.f28826b;
                if (kVar2.f28825a != null) {
                    kVar3 = kVar2;
                } else if (kVar3 != null) {
                    kVar3.f28826b = kVar4;
                    if (kVar3.f28825a == null) {
                    }
                } else if (!f28796f.mo10838c(this, kVar2, kVar4)) {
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
    /* JADX INFO: renamed from: l */
    public boolean m10833l(V v9) {
        if (v9 == null) {
            v9 = (V) f28797g;
        }
        if (!f28796f.mo10837b(this, null, v9)) {
            return false;
        }
        m10824e(this);
        return true;
    }

    /* JADX INFO: renamed from: m */
    public boolean m10834m(Throwable th2) {
        th2.getClass();
        if (!f28796f.mo10837b(this, null, new c(th2))) {
            return false;
        }
        m10824e(this);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    /* JADX INFO: renamed from: n */
    public boolean m10835n(InterfaceFutureC8297q<? extends V> interfaceFutureC8297q) {
        c cVar;
        interfaceFutureC8297q.getClass();
        Object obj = this.f28798a;
        if (obj != null) {
            if (obj instanceof b) {
                interfaceFutureC8297q.cancel(((b) obj).f28803a);
            }
        } else if (interfaceFutureC8297q.isDone()) {
            if (f28796f.mo10837b(this, null, m10827h(interfaceFutureC8297q))) {
                m10824e(this);
                return true;
            }
        } else {
            f fVar = new f(this, interfaceFutureC8297q);
            if (f28796f.mo10837b(this, null, fVar)) {
                try {
                    interfaceFutureC8297q.mo8594o(fVar, EnumC8288h.INSTANCE);
                    return true;
                } catch (Throwable th2) {
                    try {
                        cVar = new c(th2);
                    } catch (Throwable unused) {
                        cVar = c.f28805b;
                    }
                    f28796f.mo10837b(this, fVar, cVar);
                    return true;
                }
            }
            obj = this.f28798a;
            if (obj instanceof b) {
                interfaceFutureC8297q.cancel(((b) obj).f28803a);
            }
        }
        return false;
    }

    @Override // p533Zf.InterfaceFutureC8297q
    /* JADX INFO: renamed from: o */
    public void mo8594o(Runnable runnable, Executor executor) {
        d dVar;
        C1255m.m2207u(executor, "Executor was null.");
        if (!isDone() && (dVar = this.f28799b) != d.f28807d) {
            d dVar2 = new d(runnable, executor);
            do {
                dVar2.f28810c = dVar;
                if (f28796f.mo10836a(this, dVar, dVar2)) {
                    return;
                } else {
                    dVar = this.f28799b;
                }
            } while (dVar != d.f28807d);
        }
        m10825f(runnable, executor);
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
            m10830b(sb2);
        } else {
            int length = sb2.length();
            sb2.append("PENDING");
            Object obj = this.f28798a;
            if (obj instanceof f) {
                sb2.append(", setFuture=[");
                InterfaceFutureC8297q<? extends V> interfaceFutureC8297q = ((f) obj).f28817b;
                try {
                    if (interfaceFutureC8297q == this) {
                        sb2.append("this future");
                    } else {
                        sb2.append(interfaceFutureC8297q);
                    }
                } catch (RuntimeException | StackOverflowError e10) {
                    sb2.append("Exception thrown from implementation: ");
                    sb2.append(e10.getClass());
                }
                sb2.append("]");
            } else {
                try {
                    string = mo10823j();
                    int i10 = C6467i.f21760a;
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
                    C6263a.m8587a(sb2, ", info=[", string, "]");
                }
            }
            if (isDone()) {
                sb2.delete(length, sb2.length());
                m10830b(sb2);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: Zf.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: d */
        public static final d f28807d = new d();

        /* JADX INFO: renamed from: a */
        public final Runnable f28808a;

        /* JADX INFO: renamed from: b */
        public final Executor f28809b;

        /* JADX INFO: renamed from: c */
        public d f28810c;

        public d(Runnable runnable, Executor executor) {
            this.f28808a = runnable;
            this.f28809b = executor;
        }

        public d() {
            this.f28808a = null;
            this.f28809b = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public void mo10822c() {
    }

    @Override // java.util.concurrent.Future
    public V get() throws ExecutionException, InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f28798a;
            if ((obj2 != null) & (!(obj2 instanceof f))) {
                return (V) m10826g(obj2);
            }
            k kVar = this.f28800c;
            k kVar2 = k.f28824c;
            if (kVar != kVar2) {
                k kVar3 = new k();
                do {
                    a aVar = f28796f;
                    aVar.mo10841f(kVar3, kVar);
                    if (aVar.mo10838c(this, kVar, kVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f28798a;
                            } else {
                                m10832k(kVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof f))));
                        return (V) m10826g(obj);
                    }
                    kVar = this.f28800c;
                } while (kVar != kVar2);
            }
            Object obj3 = this.f28798a;
            Objects.requireNonNull(obj3);
            return (V) m10826g(obj3);
        }
        throw new InterruptedException();
    }
}
