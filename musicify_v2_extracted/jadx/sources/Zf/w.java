package Zf;

import J4.AbstractServiceC1423k3;
import J4.C1452q2;
import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w<V> extends i.a<V> implements RunnableFuture<V> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile p<?> f28438h;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends p<q<V>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final D9.l f28439c;

        public a(D9.l lVar) {
            this.f28439c = lVar;
        }

        @Override // Zf.p
        public final void a(Throwable th2) {
            w.this.m(th2);
        }

        @Override // Zf.p
        public final void b(Object obj) {
            w.this.n((q) obj);
        }

        @Override // Zf.p
        public final boolean c() {
            return w.this.isDone();
        }

        @Override // Zf.p
        public final Object d() throws Exception {
            D9.l lVar = this.f28439c;
            return ((AbstractServiceC1423k3.a) lVar.f2817a).a((C1452q2) lVar.f2818b);
        }

        @Override // Zf.p
        public final String e() {
            return this.f28439c.toString();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b extends p<V> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Callable<V> f28441c;

        public b(Callable<V> callable) {
            callable.getClass();
            this.f28441c = callable;
        }

        @Override // Zf.p
        public final void a(Throwable th2) {
            w.this.m(th2);
        }

        @Override // Zf.p
        public final void b(V v9) {
            w.this.l(v9);
        }

        @Override // Zf.p
        public final boolean c() {
            return w.this.isDone();
        }

        @Override // Zf.p
        public final V d() throws Exception {
            return this.f28441c.call();
        }

        @Override // Zf.p
        public final String e() {
            return this.f28441c.toString();
        }
    }

    public w(Callable<V> callable) {
        this.f28438h = new b(callable);
    }

    @Override // Zf.b
    public final void c() {
        p<?> pVar;
        Object obj = this.f28391a;
        if (((obj instanceof Zf.b.C0323b) && ((Zf.b.C0323b) obj).f28396a) && (pVar = this.f28438h) != null) {
            p.b bVar = p.f28430b;
            p.b bVar2 = p.f28429a;
            Runnable runnable = pVar.get();
            if (runnable instanceof Thread) {
                p.a aVar = new p.a(pVar);
                p.a.a(aVar, Thread.currentThread());
                if (pVar.compareAndSet(runnable, aVar)) {
                    try {
                        ((Thread) runnable).interrupt();
                        if (pVar.getAndSet(bVar2) == bVar) {
                            LockSupport.unpark((Thread) runnable);
                        }
                    } catch (Throwable th2) {
                        if (pVar.getAndSet(bVar2) == bVar) {
                            LockSupport.unpark((Thread) runnable);
                        }
                        throw th2;
                    }
                }
            }
        }
        this.f28438h = null;
    }

    @Override // Zf.b
    public final String j() {
        p<?> pVar = this.f28438h;
        if (pVar == null) {
            return super.j();
        }
        String strValueOf = String.valueOf(pVar);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 7);
        sb2.append("task=[");
        sb2.append(strValueOf);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        p<?> pVar = this.f28438h;
        if (pVar != null) {
            pVar.run();
        }
        this.f28438h = null;
    }
}
