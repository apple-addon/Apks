package U1;

import V0.C2551q;
import V0.M;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends kotlin.jvm.internal.n implements p308oi.l<M, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Z1.g f21807a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Z1.g gVar) {
        super(1);
        this.f21807a = gVar;
    }

    @Override // p308oi.l
    public final Unit invoke(M m10) {
        M m11 = m10;
        Z1.g gVar = this.f21807a;
        if (!Float.isNaN(gVar.f27610f) || !Float.isNaN(gVar.f27611g)) {
            m11.y0(C2551q.a(Float.isNaN(gVar.f27610f) ? 0.5f : gVar.f27610f, Float.isNaN(gVar.f27611g) ? 0.5f : gVar.f27611g));
        }
        if (!Float.isNaN(gVar.f27612h)) {
            m11.L0(gVar.f27612h);
        }
        if (!Float.isNaN(gVar.f27613i)) {
            m11.N0(gVar.f27613i);
        }
        if (!Float.isNaN(gVar.f27614j)) {
            m11.a1(gVar.f27614j);
        }
        if (!Float.isNaN(gVar.f27615k)) {
            m11.L1(gVar.f27615k);
        }
        if (!Float.isNaN(gVar.l)) {
            m11.F(gVar.l);
        }
        if (!Float.isNaN(gVar.f27616m)) {
            m11.Q0(gVar.f27616m);
        }
        if (!Float.isNaN(gVar.f27617n) || !Float.isNaN(gVar.f27618o)) {
            m11.r0(Float.isNaN(gVar.f27617n) ? 1.0f : gVar.f27617n);
            m11.f1(Float.isNaN(gVar.f27618o) ? 1.0f : gVar.f27618o);
        }
        if (!Float.isNaN(gVar.f27619p)) {
            m11.r(gVar.f27619p);
        }
        return Unit.f62964a;
    }
}
