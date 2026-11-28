package p485X8;

import eightbitlab.com.blurview.BlurTarget;
import kotlin.Unit;
import p151H0.C1853i;
import p568bc.C9920e;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: X8.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C7714c implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BlurTarget f26328a;

    public C7714c(BlurTarget blurTarget) {
        this.f26328a = blurTarget;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C9920e.m14195b(false, C1853i.m3073c(1365126553, true, new C7712b(this.f26328a), interfaceC25604n2), interfaceC25604n2, 48, 1);
        }
        return Unit.f64582a;
    }
}
