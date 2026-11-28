package p293O;

import kotlin.coroutines.Continuation;
import p170I.InterfaceC2164y;
import p292Nj.C4101g;

/* JADX INFO: renamed from: O.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4147C implements InterfaceC4210f0 {

    /* JADX INFO: renamed from: a */
    public InterfaceC2164y<Float> f13886a;

    /* JADX INFO: renamed from: b */
    public final C4177R0.a f13887b;

    public C4147C() {
        throw null;
    }

    public C4147C(InterfaceC2164y interfaceC2164y) {
        C4177R0.a aVar = C4177R0.f14024c;
        this.f13886a = interfaceC2164y;
        this.f13887b = aVar;
    }

    @Override // p293O.InterfaceC4210f0
    /* JADX INFO: renamed from: a */
    public final Object mo6309a(C4220i1.a aVar, float f10, Continuation continuation) {
        return C4101g.m6224f(this.f13887b, new C4144B(f10, this, aVar, null), continuation);
    }
}
