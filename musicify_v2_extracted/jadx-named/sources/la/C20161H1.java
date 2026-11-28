package la;

import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p151H0.C1852h;
import p803oi.InterfaceC21239r;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: la.H1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20161H1 {

    /* JADX INFO: renamed from: a */
    public static final C1852h f65189a = new C1852h(485765919, a.f65190a, false);

    /* JADX INFO: renamed from: la.H1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21239r<C20704w, C20223c, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f65190a = new a();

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
                C20274p0.m26759b(hazeState, geometry, interfaceC25604n2, i10 & 126);
            }
            return Unit.f64582a;
        }
    }
}
