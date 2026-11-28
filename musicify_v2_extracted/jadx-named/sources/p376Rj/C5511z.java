package p376Rj;

import gi.InterfaceC18776d;
import kotlin.coroutines.Continuation;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Rj.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5511z<T> implements Continuation<T>, InterfaceC18776d {

    /* JADX INFO: renamed from: a */
    public final Continuation<T> f18785a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18310e f18786b;

    /* JADX WARN: Multi-variable type inference failed */
    public C5511z(Continuation<? super T> continuation, InterfaceC18310e interfaceC18310e) {
        this.f18785a = continuation;
        this.f18786b = interfaceC18310e;
    }

    @Override // gi.InterfaceC18776d
    public final InterfaceC18776d getCallerFrame() {
        Continuation<T> continuation = this.f18785a;
        if (continuation instanceof InterfaceC18776d) {
            return (InterfaceC18776d) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final InterfaceC18310e getContext() {
        return this.f18786b;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        this.f18785a.resumeWith(obj);
    }
}
