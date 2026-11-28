package p389Sb;

import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.InterfaceC5577b1;
import p568bc.C9922g;
import p803oi.InterfaceC21238q;
import p888u1.C23401f;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.l3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6091l3 implements InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20567a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f20568b;

    public C6091l3(int i10, String str) {
        this.f20567a = i10;
        this.f20568b = str;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5577b1 interfaceC5577b1, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC5577b1 OutlinedButton = interfaceC5577b1;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(OutlinedButton, "$this$OutlinedButton");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            interfaceC25604n2.mo31810P(-1491224793);
            int i10 = this.f20567a;
            if (i10 != -1) {
                C23984R1.m30322c(C23401f.m29694b(i10, interfaceC25604n2, 6), null, C5550O0.m8152j(InterfaceC4280i.a.f14547a, 0.0f, 0.0f, C6105n3.f20597c, 0.0f, 11), 0L, interfaceC25604n2, C13449BR.textColorOverride, 8);
            }
            interfaceC25604n2.mo31804J();
            C23995S5.m30325b(this.f20568b, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36260n.m24823d(interfaceC25604n2), interfaceC25604n2, 0, 0, 131070);
        }
        return Unit.f64582a;
    }
}
