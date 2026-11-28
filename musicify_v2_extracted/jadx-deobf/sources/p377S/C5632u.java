package p377S;

import com.apple.android.music.playback.C13449BR;
import p151H0.C1852h;
import p294O0.C4276e;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p757m1.C20479K0;
import p757m1.InterfaceC20508a0;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: S.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5632u {
    /* JADX INFO: renamed from: a */
    public static final void m8234a(InterfaceC4280i interfaceC4280i, C4276e c4276e, C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        int i12;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(380139498);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(c4276e) ? 32 : 16;
        }
        int i15 = i12 | C13449BR.showDescription;
        if ((i10 & 3072) == 0) {
            i15 |= c25613qMo31819i.mo31797C(c1852h) ? 2048 : 1024;
        }
        if (c25613qMo31819i.mo31829s(i15 & 1, (i15 & 1171) != 1170)) {
            if (i13 != 0) {
                interfaceC4280i = InterfaceC4280i.a.f14547a;
            }
            if (i14 != 0) {
                c4276e = InterfaceC4274c.a.f14520a;
            }
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
            boolean zMo31809O = c25613qMo31819i.mo31809O(interfaceC20508a0M8225d) | ((i15 & 7168) == 2048);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C5623r(interfaceC20508a0M8225d, c1852h);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C20479K0.m27022a(interfaceC4280i, (InterfaceC21237p) objMo31795A, c25613qMo31819i, i15 & 14, 0);
        } else {
            c25613qMo31819i.mo31803I();
        }
        InterfaceC4280i interfaceC4280i2 = interfaceC4280i;
        C4276e c4276e2 = c4276e;
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C5626s(interfaceC4280i2, c4276e2, c1852h, i10, i11);
        }
    }
}
