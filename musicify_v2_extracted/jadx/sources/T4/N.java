package T4;

import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N<T> implements InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.H<Object, Object> f20873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D f20874b;

    public N(androidx.paging.H<Object, Object> h3, D d10) {
        this.f20873a = h3;
        this.f20874b = d10;
    }

    @Override // Qj.InterfaceC1833h
    public final Object emit(Object obj, Continuation continuation) throws Throwable {
        Object objB = androidx.paging.H.b(this.f20873a, this.f20874b, (C2374y) obj, continuation);
        return objB == p129fi.a.COROUTINE_SUSPENDED ? objB : Unit.f62964a;
    }
}
