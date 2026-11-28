package p389Sb;

import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import p047C3.C0532k;
import p089E1.C0953M;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5589f1;
import p559b1.C9743d;
import p803oi.InterfaceC21237p;
import p841r0.C22898a;
import p888u1.C23401f;
import p920w0.C23984R1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5843D implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f19644a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f19645b;

    public C5843D(long j10, boolean z10) {
        this.f19644a = z10;
        this.f19645b = j10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8212w = C5589f1.m8212w(aVar, InterfaceC4274c.a.f14524e, 2);
            interfaceC25604n2.mo31810P(1315713652);
            boolean z10 = this.f19644a;
            C9743d c9743dM29694b = z10 ? C23401f.m29694b(R.drawable.navbar_close, interfaceC25604n2, 54) : C22898a.m29226a();
            interfaceC25604n2.mo31804J();
            C23984R1.m30322c(c9743dM29694b, z10 ? C0532k.m1026b(interfaceC25604n2, 2132699650, R.string.ax_close_button, interfaceC25604n2) : C0532k.m1026b(interfaceC25604n2, 2132784621, R.string.back, interfaceC25604n2), interfaceC4280iM8212w, this.f19645b, interfaceC25604n2, C13449BR.showDescription, 0);
            C0953M.m1662c(C5589f1.m8208s(aVar, 25), interfaceC25604n2);
        }
        return Unit.f64582a;
    }
}
