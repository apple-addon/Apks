package p251m0;

import Qj.InterfaceC1833h;
import U0.d;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p129fi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x<T> implements InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f64811a;

    public x(q qVar) {
        this.f64811a = qVar;
    }

    @Override // Qj.InterfaceC1833h
    public final Object emit(Object obj, Continuation continuation) {
        d dVar = (d) obj;
        q qVar = this.f64811a;
        if (dVar == null) {
            qVar.f64745f.a();
            return Unit.f62964a;
        }
        qVar.f64745f.b();
        Unit unit = Unit.f62964a;
        a aVar = a.COROUTINE_SUSPENDED;
        return unit;
    }
}
