package p869s7;

import com.apple.android.music.R;
import kotlin.Unit;
import p295O1.C4303q;
import p803oi.InterfaceC21237p;
import p888u1.C23401f;
import p920w0.C23984R1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: s7.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23112t implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23094b f77169a;

    public C23112t(C23094b c23094b) {
        this.f77169a = c23094b;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C23984R1.m30322c(C23401f.m29694b(R.drawable.button_icon_shuffle, interfaceC25604n2, 54), C4303q.m6520s(interfaceC25604n2, R.string.play_shuffled), null, this.f77169a.f77080e, interfaceC25604n2, 0, 4);
        }
        return Unit.f64582a;
    }
}
