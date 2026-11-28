package p389Sb;

import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5589f1;
import p438V0.C7017y;
import p568bc.C9916a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p920w0.C23953M4;
import p920w0.C24184r4;
import p920w0.C24233y4;
import p984z0.C25519E1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.e3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6039e3 implements InterfaceC21238q<C23953M4, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f20396a;

    public C6039e3(boolean z10) {
        this.f20396a = z10;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(C23953M4 c23953m4, InterfaceC25604n interfaceC25604n, Integer num) {
        C23953M4 sliderState = c23953m4;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(sliderState, "sliderState");
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? interfaceC25604n2.mo31809O(sliderState) : interfaceC25604n2.mo31797C(sliderState) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            int i10 = iIntValue;
            C24233y4 c24233y4 = C24233y4.f81821a;
            InterfaceC4280i interfaceC4280iM8195f = C5589f1.m8195f(InterfaceC4280i.a.f14547a, 3);
            float f10 = 0;
            C25519E1 c25519e1 = C5068n.f17225d;
            long j10 = ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36170J;
            long j11 = ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36170J;
            long jM9469b = C7017y.m9469b(((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36170J, 0.4f);
            long j12 = C7017y.f23611h;
            C24184r4 c24184r4M30449e = C24233y4.m30449e(j10, j11, j12, jM9469b, j12, j12, ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36163C, 0L, ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36165E, 0L, interfaceC25604n2, 640);
            interfaceC25604n2.mo31810P(681223746);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C6031d3(0);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            c24233y4.m30453b(sliderState, interfaceC4280iM8195f, this.f20396a, c24184r4M30449e, (InterfaceC21237p) objMo31795A, null, f10, 0.0f, interfaceC25604n2, 102260792 | (i10 & 14), C13449BR.hasVariation);
        }
        return Unit.f64582a;
    }
}
