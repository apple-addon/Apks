package T1;

import Zf.q;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f20781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public d<T> f20782b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public f<Void> f20783c = new f<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f20784d;

        public final void a(Object obj) {
            this.f20784d = true;
            d<T> dVar = this.f20782b;
            if (dVar == null || !dVar.f20786b.u(obj)) {
                return;
            }
            this.f20781a = null;
            this.f20782b = null;
            this.f20783c = null;
        }

        public final void b() {
            this.f20784d = true;
            d<T> dVar = this.f20782b;
            if (dVar == null || !dVar.f20786b.cancel(true)) {
                return;
            }
            this.f20781a = null;
            this.f20782b = null;
            this.f20783c = null;
        }

        public final void c(Throwable th2) {
            this.f20784d = true;
            d<T> dVar = this.f20782b;
            if (dVar == null || !dVar.f20786b.v(th2)) {
                return;
            }
            this.f20781a = null;
            this.f20782b = null;
            this.f20783c = null;
        }

        public final void finalize() {
            f<Void> fVar;
            d<T> dVar = this.f20782b;
            if (dVar != null) {
                d.a aVar = dVar.f20786b;
                if (!aVar.isDone()) {
                    aVar.v(new b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f20781a));
                }
            }
            if (this.f20784d || (fVar = this.f20783c) == null) {
                return;
            }
            fVar.u(null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends Throwable {
        @Override // java.lang.Throwable
        public final synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* JADX INFO: renamed from: T1.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0208c<T> {
        Object g(a<T> aVar) throws Exception;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> implements q<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<a<T>> f20785a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a f20786b = new a();

        /* JADX INFO: compiled from: MusicApp */
        public class a extends T1.b<T> {
            public a() {
            }

            @Override // T1.b
            public final String s() {
                a<T> aVar = d.this.f20785a.get();
                if (aVar == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + aVar.f20781a + "]";
            }
        }

        public d(a<T> aVar) {
            this.f20785a = new WeakReference<>(aVar);
        }

        @Override // java.util.concurrent.Future
        public final boolean cancel(boolean z10) {
            a<T> aVar = this.f20785a.get();
            boolean zCancel = this.f20786b.cancel(z10);
            if (zCancel && aVar != null) {
                aVar.f20781a = null;
                aVar.f20782b = null;
                aVar.f20783c.u(null);
            }
            return zCancel;
        }

        @Override // java.util.concurrent.Future
        public final T get() throws ExecutionException, InterruptedException {
            return this.f20786b.get();
        }

        @Override // java.util.concurrent.Future
        public final boolean isCancelled() {
            return this.f20786b.f20761a instanceof T1.b.C0207b;
        }

        @Override // java.util.concurrent.Future
        public final boolean isDone() {
            return this.f20786b.isDone();
        }

        @Override // Zf.q
        public final void o(Runnable runnable, Executor executor) {
            this.f20786b.o(runnable, executor);
        }

        public final String toString() {
            return this.f20786b.toString();
        }

        @Override // java.util.concurrent.Future
        public final T get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return this.f20786b.get(j10, timeUnit);
        }
    }

    public static d a(InterfaceC0208c interfaceC0208c) {
        a aVar = new a();
        d<T> dVar = new d<>(aVar);
        aVar.f20782b = dVar;
        aVar.f20781a = interfaceC0208c.getClass();
        try {
            Object objG = interfaceC0208c.g(aVar);
            if (objG != null) {
                aVar.f20781a = objG;
                return dVar;
            }
        } catch (Exception e10) {
            dVar.f20786b.v(e10);
        }
        return dVar;
    }
}
