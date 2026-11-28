package p757m1;

import ai.InterfaceC8527d;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import p151H0.C1852h;
import p170I.C2044B0;
import p294O0.C4279h;
import p294O0.InterfaceC4280i;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p795oa.C21165u;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: m1.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20480L {
    @InterfaceC8527d
    /* JADX INFO: renamed from: a */
    public static final void m27024a(InterfaceC4280i interfaceC4280i, C1852h c1852h, InterfaceC20508a0 interfaceC20508a0, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1663319424);
        int i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(interfaceC20508a0) ? 256 : 128);
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            int iHashCode = Integer.hashCode(c25613qMo31819i.m31805K());
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            C20956E.a aVar = C20956E.f68133v0;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.f68439I.getClass();
            C25528H1.m31692c(interfaceC20508a0, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31811a(Unit.f64582a, new C21165u(C20472H.f66482a, 1));
            }
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C2044B0.m3393g(6, c1852h, c25613qMo31819i, true);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C20474I(interfaceC4280i, c1852h, interfaceC20508a0, i10);
        }
    }
}
