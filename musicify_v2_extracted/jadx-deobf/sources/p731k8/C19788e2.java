package p731k8;

import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.InterfaceC5577b1;
import p568bc.C9916a;
import p568bc.C9922g;
import p803oi.InterfaceC21238q;
import p888u1.C23401f;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p984z0.C25519E1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.e2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19788e2 implements InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f63965a;

    public C19788e2(String str) {
        this.f63965a = str;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5577b1 interfaceC5577b1, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC5577b1 Button = interfaceC5577b1;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(Button, "$this$Button");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n2.mo31809O(Button) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i interfaceC4280iMo8177a = Button.mo8177a(InterfaceC4280i.a.f14547a, 1.0f, true);
            C25519E1 c25519e1 = C5068n.f17225d;
            C23995S5.m30325b(this.f63965a, interfaceC4280iMo8177a, ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36267u.m24823d(interfaceC25604n2), interfaceC25604n2, 0, 0, 131064);
            C23984R1.m30322c(C23401f.m29694b(R.drawable.button_icon_arrowupward, interfaceC25604n2, 54), null, null, ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36216z, interfaceC25604n2, 48, 4);
        }
        return Unit.f64582a;
    }
}
