package p533Zf;

import ag.AbstractC8514a;
import de.AbstractC18125f;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import p035Bd.C0354c;
import p413Tf.C6465g;
import p413Tf.InterfaceC6463e;

/* JADX INFO: renamed from: Zf.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8293m extends AbstractC18125f {

    /* JADX INFO: renamed from: Zf.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<V> implements Runnable {

        /* JADX INFO: renamed from: a */
        public final InterfaceFutureC8297q f28831a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC8292l<? super V> f28832b;

        public a(InterfaceFutureC8297q interfaceFutureC8297q, InterfaceC8292l interfaceC8292l) {
            this.f28831a = interfaceFutureC8297q;
            this.f28832b = interfaceC8292l;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            Throwable thMo10829a;
            InterfaceFutureC8297q interfaceFutureC8297q = this.f28831a;
            boolean z10 = interfaceFutureC8297q instanceof AbstractC8514a;
            InterfaceC8292l<? super V> interfaceC8292l = this.f28832b;
            if (z10 && (thMo10829a = ((AbstractC8514a) interfaceFutureC8297q).mo10829a()) != null) {
                interfaceC8292l.mo4236a(thMo10829a);
                return;
            }
            try {
                interfaceC8292l.onSuccess((Object) C8293m.m10848i1(interfaceFutureC8297q));
            } catch (Error | RuntimeException e10) {
                interfaceC8292l.mo4236a(e10);
            } catch (ExecutionException e11) {
                interfaceC8292l.mo4236a(e11.getCause());
            }
        }

        public final String toString() {
            C6465g.a aVar = new C6465g.a(a.class.getSimpleName());
            C6465g.a.C26037a c26037a = new C6465g.a.C26037a();
            aVar.f21757c.f21759b = c26037a;
            aVar.f21757c = c26037a;
            c26037a.f21758a = this.f28832b;
            return aVar.toString();
        }
    }

    /* JADX INFO: renamed from: h1 */
    public static AbstractRunnableC8281a.a m10847h1(AbstractRunnableC8286f.a aVar, InterfaceC6463e interfaceC6463e, Executor executor) {
        int i10 = AbstractRunnableC8281a.f28790l;
        AbstractRunnableC8281a.a aVar2 = new AbstractRunnableC8281a.a();
        aVar2.f28791h = aVar;
        aVar2.f28792j = Throwable.class;
        aVar2.f28793k = interfaceC6463e;
        executor.getClass();
        if (executor != EnumC8288h.INSTANCE) {
            executor = new ExecutorC8299s(executor, aVar2);
        }
        aVar.mo8594o(aVar2, executor);
        return aVar2;
    }

    /* JADX INFO: renamed from: i1 */
    public static <V> V m10848i1(Future<V> future) throws ExecutionException {
        if (future.isDone()) {
            return (V) C8304x.m10858a(future);
        }
        throw new IllegalStateException(C0354c.m567k("Future was expected to be done: %s", future));
    }

    /* JADX INFO: renamed from: j1 */
    public static C8295o m10849j1(Object obj) {
        return obj == null ? C8295o.f28833b : new C8295o(obj);
    }

    /* JADX INFO: renamed from: k1 */
    public static AbstractRunnableC8286f.a m10850k1(InterfaceFutureC8297q interfaceFutureC8297q, InterfaceC6463e interfaceC6463e, Executor executor) {
        int i10 = AbstractRunnableC8286f.f28827k;
        AbstractRunnableC8286f.a aVar = new AbstractRunnableC8286f.a();
        interfaceFutureC8297q.getClass();
        aVar.f28828h = interfaceFutureC8297q;
        aVar.f28829j = interfaceC6463e;
        executor.getClass();
        if (executor != EnumC8288h.INSTANCE) {
            executor = new ExecutorC8299s(executor, aVar);
        }
        interfaceFutureC8297q.mo8594o(aVar, executor);
        return aVar;
    }
}
