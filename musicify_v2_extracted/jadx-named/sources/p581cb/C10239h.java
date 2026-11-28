package p581cb;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0002c;
import p089E1.InterfaceC0965Z;
import p335Q.InterfaceC4709k;
import p368Rb.C5068n;
import p377S.C5559T0;
import p438V0.C7017y;
import p568bc.C9916a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p920w0.C23877B5;
import p920w0.C24206u5;
import p984z0.C25519E1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: cb.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C10239h implements InterfaceC21238q<InterfaceC21237p<? super InterfaceC25604n, ? super Integer, ? extends Unit>, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4709k f37577a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0<String> f37578b;

    public C10239h(InterfaceC4709k interfaceC4709k, InterfaceC25623t0<String> interfaceC25623t0) {
        this.f37577a = interfaceC4709k;
        this.f37578b = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC21237p<? super InterfaceC25604n, ? super Integer, ? extends Unit> interfaceC21237p, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC21237p<? super InterfaceC25604n, ? super Integer, ? extends Unit> innerTextField = interfaceC21237p;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(innerTextField, "innerTextField");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n2.mo31797C(innerTextField) ? 4 : 2;
        }
        int i10 = iIntValue;
        if ((i10 & 19) == 18 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C23877B5 c23877b5 = C23877B5.f79771a;
            String value = this.f37578b.getValue();
            C0002c c0002c = InterfaceC0965Z.a.f3110a;
            long j10 = C7017y.f23611h;
            C25519E1 c25519e1 = C5068n.f17225d;
            C24206u5 c24206u5M30264d = C23877B5.m30264d(0L, 0L, j10, j10, 0L, 0L, 0L, ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36170J, ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36167G, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, interfaceC25604n2, 2147477455, 4095);
            float f10 = 0;
            float f11 = 8;
            c23877b5.m30269b(value, innerTextField, true, true, c0002c, this.f37577a, false, null, null, null, null, null, null, c24206u5M30264d, new C5559T0(f10, f11, f10, f11), null, interfaceC25604n2, ((i10 << 3) & 112) | 224640, 100663296, 163776);
        }
        return Unit.f64582a;
    }
}
