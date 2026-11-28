package p533Zf;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
import p075D9.C0835l;
import p196J4.AbstractServiceC2732k3;
import p196J4.C2767q2;

/* JADX INFO: renamed from: Zf.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableFutureC8303w<V> extends AbstractC8289i.a<V> implements RunnableFuture<V> {

    /* JADX INFO: renamed from: h */
    public volatile AbstractRunnableC8296p<?> f28845h;

    /* JADX INFO: renamed from: Zf.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends AbstractRunnableC8296p<InterfaceFutureC8297q<V>> {

        /* JADX INFO: renamed from: c */
        public final C0835l f28846c;

        public a(C0835l c0835l) {
            this.f28846c = c0835l;
        }

        @Override // p533Zf.AbstractRunnableC8296p
        /* JADX INFO: renamed from: a */
        public final void mo10851a(Throwable th2) {
            RunnableFutureC8303w.this.m10834m(th2);
        }

        @Override // p533Zf.AbstractRunnableC8296p
        /* JADX INFO: renamed from: b */
        public final void mo10852b(Object obj) {
            RunnableFutureC8303w.this.m10835n((InterfaceFutureC8297q) obj);
        }

        @Override // p533Zf.AbstractRunnableC8296p
        /* JADX INFO: renamed from: c */
        public final boolean mo10853c() {
            return RunnableFutureC8303w.this.isDone();
        }

        @Override // p533Zf.AbstractRunnableC8296p
        /* JADX INFO: renamed from: d */
        public final Object mo10854d() throws Exception {
            C0835l c0835l = this.f28846c;
            return ((AbstractServiceC2732k3.a) c0835l.f2819a).m4483a((C2767q2) c0835l.f2820b);
        }

        @Override // p533Zf.AbstractRunnableC8296p
        /* JADX INFO: renamed from: e */
        public final String mo10855e() {
            return this.f28846c.toString();
        }
    }

    /* JADX INFO: renamed from: Zf.w$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b extends AbstractRunnableC8296p<V> {

        /* JADX INFO: renamed from: c */
        public final Callable<V> f28848c;

        public b(Callable<V> callable) {
            callable.getClass();
            this.f28848c = callable;
        }

        @Override // p533Zf.AbstractRunnableC8296p
        /* JADX INFO: renamed from: a */
        public final void mo10851a(Throwable th2) {
            RunnableFutureC8303w.this.m10834m(th2);
        }

        @Override // p533Zf.AbstractRunnableC8296p
        /* JADX INFO: renamed from: b */
        public final void mo10852b(V v9) {
            RunnableFutureC8303w.this.m10833l(v9);
        }

        @Override // p533Zf.AbstractRunnableC8296p
        /* JADX INFO: renamed from: c */
        public final boolean mo10853c() {
            return RunnableFutureC8303w.this.isDone();
        }

        @Override // p533Zf.AbstractRunnableC8296p
        /* JADX INFO: renamed from: d */
        public final V mo10854d() throws Exception {
            return this.f28848c.call();
        }

        @Override // p533Zf.AbstractRunnableC8296p
        /* JADX INFO: renamed from: e */
        public final String mo10855e() {
            return this.f28848c.toString();
        }
    }

    public RunnableFutureC8303w(Callable<V> callable) {
        this.f28845h = new b(callable);
    }

    @Override // p533Zf.AbstractC8282b
    /* JADX INFO: renamed from: c */
    public final void mo10822c() {
        AbstractRunnableC8296p<?> abstractRunnableC8296p;
        Object obj = this.f28798a;
        if (((obj instanceof AbstractC8282b.b) && ((AbstractC8282b.b) obj).f28803a) && (abstractRunnableC8296p = this.f28845h) != null) {
            AbstractRunnableC8296p.b bVar = AbstractRunnableC8296p.f28837b;
            AbstractRunnableC8296p.b bVar2 = AbstractRunnableC8296p.f28836a;
            Runnable runnable = abstractRunnableC8296p.get();
            if (runnable instanceof Thread) {
                AbstractRunnableC8296p.a aVar = new AbstractRunnableC8296p.a(abstractRunnableC8296p);
                AbstractRunnableC8296p.a.m10857a(aVar, Thread.currentThread());
                if (abstractRunnableC8296p.compareAndSet(runnable, aVar)) {
                    try {
                        ((Thread) runnable).interrupt();
                        if (abstractRunnableC8296p.getAndSet(bVar2) == bVar) {
                            LockSupport.unpark((Thread) runnable);
                        }
                    } catch (Throwable th2) {
                        if (abstractRunnableC8296p.getAndSet(bVar2) == bVar) {
                            LockSupport.unpark((Thread) runnable);
                        }
                        throw th2;
                    }
                }
            }
        }
        this.f28845h = null;
    }

    @Override // p533Zf.AbstractC8282b
    /* JADX INFO: renamed from: j */
    public final String mo10823j() {
        AbstractRunnableC8296p<?> abstractRunnableC8296p = this.f28845h;
        if (abstractRunnableC8296p == null) {
            return super.mo10823j();
        }
        String strValueOf = String.valueOf(abstractRunnableC8296p);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 7);
        sb2.append("task=[");
        sb2.append(strValueOf);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        AbstractRunnableC8296p<?> abstractRunnableC8296p = this.f28845h;
        if (abstractRunnableC8296p != null) {
            abstractRunnableC8296p.run();
        }
        this.f28845h = null;
    }
}
