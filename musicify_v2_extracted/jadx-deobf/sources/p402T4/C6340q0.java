package p402T4;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p334Pj.C4677c;
import p334Pj.InterfaceC4697w;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: T4.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6340q0<T> implements InterfaceC6338p0<T>, InterfaceC4052G, InterfaceC4697w<T> {

    /* JADX INFO: renamed from: a */
    public final C4677c f21323a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4052G f21324b;

    public C6340q0(InterfaceC4052G scope, C4677c c4677c) {
        C19981l.m26525g(scope, "scope");
        this.f21323a = c4677c;
        this.f21324b = scope;
    }

    @Override // p334Pj.InterfaceC4697w
    /* JADX INFO: renamed from: H */
    public final boolean mo6941H(Throwable th2) {
        return this.f21323a.m6952h(null, false);
    }

    @Override // p334Pj.InterfaceC4697w
    /* JADX INFO: renamed from: I */
    public final Object mo6942I(T t9, Continuation<? super Unit> continuation) {
        return this.f21323a.mo6942I(t9, continuation);
    }

    @Override // p334Pj.InterfaceC4697w
    /* JADX INFO: renamed from: e */
    public final Object mo6950e(T t9) {
        return this.f21323a.mo6950e(t9);
    }

    @Override // p292Nj.InterfaceC4052G
    public final InterfaceC18310e getCoroutineContext() {
        return this.f21324b.getCoroutineContext();
    }
}
