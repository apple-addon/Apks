package Qj;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Qj.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1835j implements InterfaceC1832g<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f16125a;

    public C1835j(Object obj) {
        this.f16125a = obj;
    }

    @Override // Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h<? super Object> interfaceC1833h, Continuation<? super Unit> continuation) {
        Object objEmit = interfaceC1833h.emit(this.f16125a, continuation);
        return objEmit == p129fi.a.COROUTINE_SUSPENDED ? objEmit : Unit.f62964a;
    }
}
