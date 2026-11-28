package O;

import I.InterfaceC1274y;
import Nj.C1699g;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C implements InterfaceC1749f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC1274y<Float> f13712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final R0.a f13713b;

    public C() {
        throw null;
    }

    public C(InterfaceC1274y interfaceC1274y) {
        R0.a aVar = R0.f13848c;
        this.f13712a = interfaceC1274y;
        this.f13713b = aVar;
    }

    @Override // O.InterfaceC1749f0
    public final Object a(i1.a aVar, float f10, Continuation continuation) {
        return C1699g.f(this.f13713b, new B(f10, this, aVar, null), continuation);
    }
}
