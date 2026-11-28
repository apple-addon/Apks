package R1;

import Nj.C1699g;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.n implements p308oi.l<U0.d, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f16406a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar) {
        super(1);
        this.f16406a = iVar;
    }

    @Override // p308oi.l
    public final Unit invoke(U0.d dVar) {
        U0.d dVar2 = dVar;
        i iVar = this.f16406a;
        if (iVar.f14366H) {
            C1699g.c(iVar.f2(), null, null, new g(iVar, dVar2, null), 3);
        }
        return Unit.f62964a;
    }
}
