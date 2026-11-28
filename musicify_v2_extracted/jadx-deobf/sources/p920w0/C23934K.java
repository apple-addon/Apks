package p920w0;

import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import p151H0.C1853i;
import p349Qd.C4787b;
import p377S.C5559T0;
import p377S.InterfaceC5577b1;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23934K implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f80092a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5559T0 f80093b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit> f80094c;

    public C23934K(long j10, C5559T0 c5559t0, InterfaceC21238q interfaceC21238q) {
        this.f80092a = j10;
        this.f80093b = c5559t0;
        this.f80094c = interfaceC21238q;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            C4787b.m7060d(this.f80092a, ((C24156n6) interfaceC25604n2.mo31835y(C24164o6.f81381a)).f81265m, C1853i.m3073c(417635459, true, new C23927J(this.f80093b, this.f80094c), interfaceC25604n2), interfaceC25604n2, C13449BR.showDescription);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
