package la;

import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p803oi.InterfaceC21239r;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: la.m1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20265m1 implements InterfaceC21239r<C20704w, C20223c, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ float f65713a;

    public C20265m1(float f10) {
        this.f65713a = f10;
    }

    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(C20704w c20704w, C20223c c20223c, InterfaceC25604n interfaceC25604n, Integer num) {
        int i10;
        C20704w hazeState = c20704w;
        C20223c geometry = c20223c;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(hazeState, "hazeState");
        C19981l.m26525g(geometry, "geometry");
        if ((iIntValue & 6) == 0) {
            i10 = (interfaceC25604n2.mo31809O(hazeState) ? 4 : 2) | iIntValue;
        } else {
            i10 = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i10 |= interfaceC25604n2.mo31809O(geometry) ? 32 : 16;
        }
        if ((i10 & C13449BR.forceLyricsButtonEnabled) == 146 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C20274p0.m26759b(hazeState, new C20223c(geometry.f65509a, geometry.f65510b, geometry.f65511c, geometry.f65512d, this.f65713a), interfaceC25604n2, i10 & 14);
        }
        return Unit.f64582a;
    }
}
