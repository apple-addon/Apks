package Zf;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import p082de.AbstractC4927f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends AbstractC4927f {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<V> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q f28424a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final l<? super V> f28425b;

        public a(q qVar, l lVar) {
            this.f28424a = qVar;
            this.f28425b = lVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            Throwable thA;
            q qVar = this.f28424a;
            boolean z10 = qVar instanceof p018ag.a;
            l<? super V> lVar = this.f28425b;
            if (z10 && (thA = ((p018ag.a) qVar).a()) != null) {
                lVar.a(thA);
                return;
            }
            try {
                lVar.onSuccess((Object) m.i1(qVar));
            } catch (Error | RuntimeException e10) {
                lVar.a(e10);
            } catch (ExecutionException e11) {
                lVar.a(e11.getCause());
            }
        }

        public final String toString() {
            Tf.g.a aVar = new Tf.g.a(a.class.getSimpleName());
            Tf.g.a.C0226a c0226a = new Tf.g.a.C0226a();
            aVar.f21491c.f21493b = c0226a;
            aVar.f21491c = c0226a;
            c0226a.f21492a = this.f28425b;
            return aVar.toString();
        }
    }

    public static Zf.a.C0322a h1(f.a aVar, Tf.e eVar, Executor executor) {
        int i10 = Zf.a.l;
        Zf.a.C0322a c0322a = new Zf.a.C0322a();
        c0322a.f28384h = aVar;
        c0322a.f28385j = Throwable.class;
        c0322a.f28386k = eVar;
        executor.getClass();
        if (executor != h.INSTANCE) {
            executor = new s(executor, c0322a);
        }
        aVar.o(c0322a, executor);
        return c0322a;
    }

    public static <V> V i1(Future<V> future) throws ExecutionException {
        if (future.isDone()) {
            return (V) x.a(future);
        }
        throw new IllegalStateException(Bd.c.k("Future was expected to be done: %s", future));
    }

    public static o j1(Object obj) {
        return obj == null ? o.f28426b : new o(obj);
    }

    public static f.a k1(q qVar, Tf.e eVar, Executor executor) {
        int i10 = f.f28420k;
        f.a aVar = new f.a();
        qVar.getClass();
        aVar.f28421h = qVar;
        aVar.f28422j = eVar;
        executor.getClass();
        if (executor != h.INSTANCE) {
            executor = new s(executor, aVar);
        }
        qVar.o(aVar, executor);
        return aVar;
    }
}
