package p731k8;

import com.apple.android.music.R;
import com.apple.android.music.collection2.fragment.C11195e;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p151H0.C1853i;
import p212K.C2949E;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5559T0;
import p377S.C5589f1;
import p438V0.C7017y;
import p568bc.C9916a;
import p568bc.C9921f;
import p803oi.InterfaceC21222a;
import p920w0.C23878C;
import p920w0.C23941L;
import p984z0.C25519E1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.f2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19792f2 {
    /* JADX INFO: renamed from: a */
    public static final void m26306a(InterfaceC4280i.a aVar, String str, InterfaceC21222a onLinkClicked, InterfaceC25604n interfaceC25604n, int i10) {
        InterfaceC4280i.a aVar2;
        C19981l.m26525g(onLinkClicked, "onLinkClicked");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(926358368);
        int i11 = i10 | 6 | (c25613qMo31819i.mo31809O(str) ? 32 : 16) | (c25613qMo31819i.mo31797C(onLinkClicked) ? 256 : 128);
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            aVar2 = aVar;
        } else {
            aVar2 = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(C5589f1.m8197h(C5589f1.m8194e(aVar2, 1.0f), C19796g2.f63979a, 0.0f, 2), "ticket_link", c25613qMo31819i);
            float fM1665f = C0953M.m1665f(c25613qMo31819i, R.dimen.widget_border_stroke_width);
            C25519E1 c25519e1 = C5068n.f17225d;
            long j10 = ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36176P;
            C25519E1 c25519e2 = C5068n.f17227f;
            InterfaceC4280i interfaceC4280iM4782a = C2949E.m4782a(fM1665f, j10, interfaceC4280iM19296b, ((C9921f) c25613qMo31819i.mo31835y(c25519e2)).f36234j);
            C5559T0 c5559t0 = C23878C.f79777a;
            C23941L.m30292a(onLinkClicked, interfaceC4280iM4782a, false, ((C9921f) c25613qMo31819i.mo31835y(c25519e2)).f36234j, C23878C.m30270a(C7017y.m9469b(((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36202l, 0.04f), 0L, 0L, 0L, c25613qMo31819i, 14), null, null, null, null, C1853i.m3073c(-1972972720, true, new C19788e2(str), c25613qMo31819i), c25613qMo31819i, ((i11 >> 6) & 14) | C16311C.ENCODING_PCM_32BIT, 484);
            c25613qMo31819i = c25613qMo31819i;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C11195e(aVar2, str, onLinkClicked, i10, 2);
        }
    }
}
