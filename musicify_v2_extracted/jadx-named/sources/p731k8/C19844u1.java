package p731k8;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amsuikit.pageview.C16007b;
import kotlin.jvm.internal.C19981l;
import p273N.C3775e;
import p294O0.InterfaceC4280i;
import p389Sb.C5833B3;
import p418U.C6517c;
import p803oi.InterfaceC21233l;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.u1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19844u1 {
    /* JADX INFO: renamed from: a */
    public static final void m26328a(InterfaceC21233l onUpdateSelection, C5833B3 c5833b3, InterfaceC25604n interfaceC25604n, int i10) {
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        C19981l.m26525g(onUpdateSelection, "onUpdateSelection");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1267763445);
        int i11 = (c25613qMo31819i.mo31797C(onUpdateSelection) ? 32 : 16) | i10 | (c25613qMo31819i.mo31809O(c5833b3) ? 256 : 128);
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(aVar, "concert_hub_location_search_results", c25613qMo31819i);
            c25613qMo31819i.mo31810P(1192692478);
            boolean z10 = ((i11 & 896) == 256) | ((i11 & 112) == 32);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C16007b(c5833b3, 1, onUpdateSelection);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C6517c.m8768a(interfaceC4280iM19296b, null, null, null, null, null, false, null, (InterfaceC21233l) objMo31795A, c25613qMo31819i, 0, 510);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C3775e(i10, 2, onUpdateSelection, c5833b3);
        }
    }
}
