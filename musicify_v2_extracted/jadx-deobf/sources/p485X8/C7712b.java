package p485X8;

import eightbitlab.com.blurview.BlurTarget;
import kotlin.Unit;
import p368Rb.C5068n;
import p803oi.InterfaceC21237p;
import p984z0.C25520F;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: X8.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C7712b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BlurTarget f26326a;

    public C7712b(BlurTarget blurTarget) {
        this.f26326a = blurTarget;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C25520F.m31681a(C5068n.f17222a.mo31680b(this.f26326a), C7710a.f26322a, interfaceC25604n2, 56);
        }
        return Unit.f64582a;
    }
}
