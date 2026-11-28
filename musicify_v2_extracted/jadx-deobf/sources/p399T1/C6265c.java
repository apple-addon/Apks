package p399T1;

import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p533Zf.InterfaceFutureC8297q;

/* JADX INFO: renamed from: T1.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6265c {

    /* JADX INFO: renamed from: T1.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> {

        /* JADX INFO: renamed from: a */
        public Object f21044a;

        /* JADX INFO: renamed from: b */
        public d<T> f21045b;

        /* JADX INFO: renamed from: c */
        public C6268f<Void> f21046c = new C6268f<>();

        /* JADX INFO: renamed from: d */
        public boolean f21047d;

        /* JADX INFO: renamed from: a */
        public final void m8605a(Object obj) {
            this.f21047d = true;
            d<T> dVar = this.f21045b;
            if (dVar == null || !dVar.f21049b.m8597u(obj)) {
                return;
            }
            this.f21044a = null;
            this.f21045b = null;
            this.f21046c = null;
        }

        /* JADX INFO: renamed from: b */
        public final void m8606b() {
            this.f21047d = true;
            d<T> dVar = this.f21045b;
            if (dVar == null || !dVar.f21049b.cancel(true)) {
                return;
            }
            this.f21044a = null;
            this.f21045b = null;
            this.f21046c = null;
        }

        /* JADX INFO: renamed from: c */
        public final void m8607c(Throwable th2) {
            this.f21047d = true;
            d<T> dVar = this.f21045b;
            if (dVar == null || !dVar.f21049b.mo8598v(th2)) {
                return;
            }
            this.f21044a = null;
            this.f21045b = null;
            this.f21046c = null;
        }

        public final void finalize() {
            C6268f<Void> c6268f;
            d<T> dVar = this.f21045b;
            if (dVar != null) {
                d.a aVar = dVar.f21049b;
                if (!aVar.isDone()) {
                    aVar.mo8598v(new b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f21044a));
                }
            }
            if (this.f21047d || (c6268f = this.f21046c) == null) {
                return;
            }
            c6268f.m8597u(null);
        }
    }

    /* JADX INFO: renamed from: T1.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends Throwable {
        @Override // java.lang.Throwable
        public final synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* JADX INFO: renamed from: T1.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c<T> {
        /* JADX INFO: renamed from: g */
        Object mo833g(a<T> aVar) throws Exception;
    }

    /* JADX INFO: renamed from: T1.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> implements InterfaceFutureC8297q<T> {

        /* JADX INFO: renamed from: a */
        public final WeakReference<a<T>> f21048a;

        /* JADX INFO: renamed from: b */
        public final a f21049b = new a();

        /* JADX INFO: renamed from: T1.c$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends AbstractC6264b<T> {
            public a() {
            }

            @Override // p399T1.AbstractC6264b
            /* JADX INFO: renamed from: s */
            public final String mo8595s() {
                a<T> aVar = d.this.f21048a.get();
                if (aVar == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + aVar.f21044a + "]";
            }
        }

        public d(a<T> aVar) {
            this.f21048a = new WeakReference<>(aVar);
        }

        @Override // java.util.concurrent.Future
        public final boolean cancel(boolean z10) {
            a<T> aVar = this.f21048a.get();
            boolean zCancel = this.f21049b.cancel(z10);
            if (zCancel && aVar != null) {
                aVar.f21044a = null;
                aVar.f21045b = null;
                aVar.f21046c.m8597u(null);
            }
            return zCancel;
        }

        @Override // java.util.concurrent.Future
        public final T get() throws ExecutionException, InterruptedException {
            return this.f21049b.get();
        }

        @Override // java.util.concurrent.Future
        public final boolean isCancelled() {
            return this.f21049b.f21024a instanceof AbstractC6264b.b;
        }

        @Override // java.util.concurrent.Future
        public final boolean isDone() {
            return this.f21049b.isDone();
        }

        @Override // p533Zf.InterfaceFutureC8297q
        /* JADX INFO: renamed from: o */
        public final void mo8594o(Runnable runnable, Executor executor) {
            this.f21049b.mo8594o(runnable, executor);
        }

        public final String toString() {
            return this.f21049b.toString();
        }

        @Override // java.util.concurrent.Future
        public final T get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return this.f21049b.get(j10, timeUnit);
        }
    }

    /* JADX INFO: renamed from: a */
    public static d m8604a(c cVar) {
        a aVar = new a();
        d<T> dVar = new d<>(aVar);
        aVar.f21045b = dVar;
        aVar.f21044a = cVar.getClass();
        try {
            Object objMo833g = cVar.mo833g(aVar);
            if (objMo833g != null) {
                aVar.f21044a = objMo833g;
                return dVar;
            }
        } catch (Exception e10) {
            dVar.f21049b.mo8598v(e10);
        }
        return dVar;
    }
}
