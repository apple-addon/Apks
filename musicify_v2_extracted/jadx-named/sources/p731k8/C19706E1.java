package p731k8;

import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p214K1.C3076h;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.InterfaceC5577b1;
import p568bc.C9922g;
import p710j8.C19329C;
import p803oi.InterfaceC21238q;
import p920w0.C23995S5;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.E1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19706E1 implements InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19329C f63563a;

    public C19706E1(C19329C c19329c) {
        this.f63563a = c19329c;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5577b1 interfaceC5577b1, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC5577b1 Button = interfaceC5577b1;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(Button, "$this$Button");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C23995S5.m30325b(C4303q.m6519r(R.string.nearby_location_update_btn, new Object[]{this.f63563a.f61818d}, interfaceC25604n2), null, 0L, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 2, false, 1, 0, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36259m.m24823d(interfaceC25604n2), interfaceC25604n2, 0, 24960, 109566);
        }
        return Unit.f64582a;
    }
}
