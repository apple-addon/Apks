package p672hb;

import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p568bc.C9916a;
import p568bc.C9922g;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: hb.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C18903g implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f60710a;

    public C18903g(String str) {
        this.f60710a = str;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            String str = this.f60710a;
            if (str != null && str.length() != 0) {
                C25665X c25665xM24823d = ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36256j.m24823d(interfaceC25604n2);
                long j10 = ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36161A;
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                float f10 = C18897a.f60686h;
                C23995S5.m30325b(this.f60710a, C5550O0.m8151i(aVar, f10, C18897a.f60684f, f10, C18897a.f60685g), j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d, interfaceC25604n2, 0, 0, 131064);
            }
        }
        return Unit.f64582a;
    }
}
