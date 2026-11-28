package T4;

import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: T4.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2363m<T> implements InterfaceC1833h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pj.w<T> f21018a;

    /* JADX WARN: Multi-variable type inference failed */
    public C2363m(Pj.w<? super T> channel) {
        kotlin.jvm.internal.l.g(channel, "channel");
        this.f21018a = channel;
    }

    @Override // Qj.InterfaceC1833h
    public final Object emit(T t9, Continuation<? super Unit> continuation) {
        Object objI = this.f21018a.I(t9, continuation);
        return objI == p129fi.a.COROUTINE_SUSPENDED ? objI : Unit.f62964a;
    }
}
