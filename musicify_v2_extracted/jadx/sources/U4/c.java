package U4;

import Qj.InterfaceC1833h;
import T4.C2364n;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c<T> implements InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e<T> f22060a;

    public c(e<T> eVar) {
        this.f22060a = eVar;
    }

    @Override // Qj.InterfaceC1833h
    public final Object emit(Object obj, Continuation continuation) {
        this.f22060a.f22068e.setValue((C2364n) obj);
        return Unit.f62964a;
    }
}
