package p355Qj;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Qj.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4878n<T> implements InterfaceC4866h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f16339a;

    public C4878n(Object obj) {
        this.f16339a = obj;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Collection] */
    @Override // p355Qj.InterfaceC4866h
    public final Object emit(T t9, Continuation<? super Unit> continuation) {
        this.f16339a.add(t9);
        return Unit.f64582a;
    }
}
