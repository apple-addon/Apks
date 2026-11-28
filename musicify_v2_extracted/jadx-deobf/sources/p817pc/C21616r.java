package p817pc;

import kotlin.Unit;
import mc.InterfaceC20626a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: pc.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21616r implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ float f70216a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC20626a f70217b;

    public C21616r(float f10, InterfaceC20626a interfaceC20626a) {
        this.f70216a = f10;
        this.f70217b = interfaceC20626a;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C21578I.m28281a(this.f70216a, this.f70217b, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
