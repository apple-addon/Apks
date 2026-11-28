package Qj;

import Rj.C2043a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U implements InterfaceC1833h<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F f16027a;

    public U(kotlin.jvm.internal.F f10) {
        this.f16027a = f10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Qj.InterfaceC1833h
    public final Object emit(Object obj, Continuation<? super Unit> continuation) {
        this.f16027a.f62969a = obj;
        throw new C2043a(this);
    }
}
