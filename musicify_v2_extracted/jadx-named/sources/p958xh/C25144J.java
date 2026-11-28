package p958xh;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: xh.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25144J extends AbstractC19983n implements InterfaceC21233l<Float, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4052G f85806a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25151Q<Object> f85807b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25144J(InterfaceC4052G interfaceC4052G, C25151Q<Object> c25151q) {
        super(1);
        this.f85806a = interfaceC4052G;
        this.f85807b = c25151q;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(Float f10) {
        C4101g.m6221c(this.f85806a, null, null, new C25143I(this.f85807b, f10.floatValue(), null), 3);
        return Unit.f64582a;
    }
}
