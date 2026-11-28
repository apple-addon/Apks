package p032Ba;

import kotlin.Unit;
import p803oi.InterfaceC21237p;
import p888u1.C23401f;
import p920w0.C23984R1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Ba.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C0295S implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0280C.d f1027a;

    public C0295S(C0280C.d dVar) {
        this.f1027a = dVar;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C0280C.d dVar = this.f1027a;
            C23984R1.m30322c(C23401f.m29694b(dVar.f985b, interfaceC25604n2, 6), dVar.f984a, null, 0L, interfaceC25604n2, 0, 12);
        }
        return Unit.f64582a;
    }
}
