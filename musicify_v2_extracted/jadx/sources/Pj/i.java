package Pj;

import Nj.AbstractC1687a;
import Nj.C1723s0;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class i<E> extends AbstractC1687a<Unit> implements h<E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f15544d;

    public i(p108ei.e eVar, c cVar) {
        super(eVar, true);
        this.f15544d = cVar;
    }

    @Override // Pj.v
    public final Yj.c A() {
        return this.f15544d.A();
    }

    @Override // Pj.v
    public final Object B() {
        return this.f15544d.B();
    }

    @Override // Pj.w
    public final void D(r.b bVar) {
        this.f15544d.D(bVar);
    }

    @Override // Pj.v
    public final Object F(Continuation<? super E> continuation) {
        return this.f15544d.F(continuation);
    }

    @Override // Pj.w
    public final boolean H(Throwable th2) {
        return this.f15544d.h(th2, false);
    }

    @Override // Pj.w
    public final Object I(E e10, Continuation<? super Unit> continuation) {
        return this.f15544d.I(e10, continuation);
    }

    @Override // Pj.w
    public final boolean J() {
        return this.f15544d.J();
    }

    @Override // Nj.C1733x0
    public final void Q(CancellationException cancellationException) {
        this.f15544d.h(cancellationException, true);
        P(cancellationException);
    }

    @Override // Nj.C1733x0, Nj.InterfaceC1721r0
    public final void a(CancellationException cancellationException) {
        if (e0()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new C1723s0(T(), null, this);
        }
        Q(cancellationException);
    }

    @Override // Pj.w
    public final Object e(E e10) {
        return this.f15544d.e(e10);
    }

    @Override // Pj.v
    public final j<E> iterator() {
        c cVar = this.f15544d;
        cVar.getClass();
        return new c.a();
    }

    @Override // Pj.v
    public final Object s(Rj.n.a aVar) throws Throwable {
        c cVar = this.f15544d;
        cVar.getClass();
        Object objC = c.C(cVar, aVar);
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        return objC;
    }

    @Override // Pj.v
    public final Yj.c y() {
        return this.f15544d.y();
    }
}
