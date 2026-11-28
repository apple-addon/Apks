package p420U1;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p438V0.C7009q;
import p438V0.InterfaceC6967M;
import p519Z1.C8048g;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: U1.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6566k extends AbstractC19983n implements InterfaceC21233l<InterfaceC6967M, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8048g f22084a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6566k(C8048g c8048g) {
        super(1);
        this.f22084a = c8048g;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(InterfaceC6967M interfaceC6967M) {
        InterfaceC6967M interfaceC6967M2 = interfaceC6967M;
        C8048g c8048g = this.f22084a;
        if (!Float.isNaN(c8048g.f28001f) || !Float.isNaN(c8048g.f28002g)) {
            interfaceC6967M2.mo9357y0(C7009q.m9456a(Float.isNaN(c8048g.f28001f) ? 0.5f : c8048g.f28001f, Float.isNaN(c8048g.f28002g) ? 0.5f : c8048g.f28002g));
        }
        if (!Float.isNaN(c8048g.f28003h)) {
            interfaceC6967M2.mo9343L0(c8048g.f28003h);
        }
        if (!Float.isNaN(c8048g.f28004i)) {
            interfaceC6967M2.mo9345N0(c8048g.f28004i);
        }
        if (!Float.isNaN(c8048g.f28005j)) {
            interfaceC6967M2.mo9348a1(c8048g.f28005j);
        }
        if (!Float.isNaN(c8048g.f28006k)) {
            interfaceC6967M2.mo9344L1(c8048g.f28006k);
        }
        if (!Float.isNaN(c8048g.f28007l)) {
            interfaceC6967M2.mo9340F(c8048g.f28007l);
        }
        if (!Float.isNaN(c8048g.f28008m)) {
            interfaceC6967M2.mo9347Q0(c8048g.f28008m);
        }
        if (!Float.isNaN(c8048g.f28009n) || !Float.isNaN(c8048g.f28010o)) {
            interfaceC6967M2.mo9355r0(Float.isNaN(c8048g.f28009n) ? 1.0f : c8048g.f28009n);
            interfaceC6967M2.mo9351f1(Float.isNaN(c8048g.f28010o) ? 1.0f : c8048g.f28010o);
        }
        if (!Float.isNaN(c8048g.f28011p)) {
            interfaceC6967M2.mo9354r(c8048g.f28011p);
        }
        return Unit.f64582a;
    }
}
