package p927w7;

import com.apple.android.music.R;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p438V0.C7017y;
import p559b1.C9743d;
import p568bc.C9923h;
import p803oi.InterfaceC21237p;
import p888u1.C23401f;
import p920w0.C23984R1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w7.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24328H implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f82199a;

    public C24328H(boolean z10) {
        this.f82199a = z10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            interfaceC25604n2.mo31810P(-1429444823);
            C9743d c9743dM29694b = C23401f.m29694b(R.drawable.ic_actionsheet_check, interfaceC25604n2, 54);
            interfaceC25604n2.mo31804J();
            C23984R1.m30322c(c9743dM29694b, C4303q.m6520s(interfaceC25604n2, R.string.playlist_menu_save), aVar, this.f82199a ? C7017y.f23605b : C7017y.m9469b(C9923h.f36289J, 0.6f), interfaceC25604n2, 0, 0);
        }
        return Unit.f64582a;
    }
}
