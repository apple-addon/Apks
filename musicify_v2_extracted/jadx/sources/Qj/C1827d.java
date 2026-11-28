package Qj;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Qj.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1827d<T> extends Rj.g<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p150gi.i f16086d;

    /* JADX WARN: Multi-variable type inference failed */
    public C1827d(p308oi.p<? super Pj.t<? super T>, ? super Continuation<? super Unit>, ? extends Object> pVar, p108ei.e eVar, int i10, Pj.a aVar) {
        super(eVar, i10, aVar);
        this.f16086d = (p150gi.i) pVar;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [gi.i, oi.p] */
    @Override // Rj.g
    public Object f(Pj.t<? super T> tVar, Continuation<? super Unit> continuation) {
        Object objInvoke = this.f16086d.invoke(tVar, continuation);
        return objInvoke == p129fi.a.COROUTINE_SUSPENDED ? objInvoke : Unit.f62964a;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
    @Override // Rj.g
    public Rj.g<T> g(p108ei.e eVar, int i10, Pj.a aVar) {
        return new C1827d(this.f16086d, eVar, i10, aVar);
    }

    @Override // Rj.g
    public final String toString() {
        return "block[" + this.f16086d + "] -> " + super.toString();
    }
}
