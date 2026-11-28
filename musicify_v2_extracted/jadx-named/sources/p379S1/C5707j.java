package p379S1;

import android.view.View;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.playback.C13449BR;
import java.util.UUID;
import p048C4.C0558f;
import p151H0.C1852h;
import p234L0.C3411d;
import p294O0.C4279h;
import p294O0.InterfaceC4280i;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: S1.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5707j {
    /* JADX INFO: renamed from: a */
    public static final void m8286a(InterfaceC21222a interfaceC21222a, C5684H c5684h, C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(826668973);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(interfaceC21222a) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c5684h) ? 32 : 16;
        }
        int i12 = i11;
        if (c25613qMo31819i.mo31829s(i12 & 1, (i12 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            View view = (View) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30413f);
            InterfaceC4289c interfaceC4289c = (InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h);
            EnumC4300n enumC4300n = (EnumC4300n) c25613qMo31819i.mo31835y(C21471o0.f69657n);
            C25613q.b bVarMo31806L = c25613qMo31819i.mo31806L();
            InterfaceC25623t0 interfaceC25623t0M1095j = C0558f.m1095j(c1852h, c25613qMo31819i);
            Object[] objArr = new Object[0];
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C5704g.f19293a;
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            UUID uuid = (UUID) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A, c25613qMo31819i, 48);
            boolean zMo31809O = c25613qMo31819i.mo31809O(view) | c25613qMo31819i.mo31809O(interfaceC4289c);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A2 == c26305a) {
                DialogC5686J dialogC5686J = new DialogC5686J(interfaceC21222a, c5684h, view, enumC4300n, interfaceC4289c, uuid);
                C1852h c1852h2 = new C1852h(346960332, new C5703f(interfaceC25623t0M1095j), true);
                C5683G c5683g = dialogC5686J.f19236g;
                c5683g.setParentCompositionContext(bVarMo31806L);
                c5683g.f19221l.setValue(c1852h2);
                c5683g.f19219L = true;
                c5683g.m28172c();
                c25613qMo31819i.mo31830t(dialogC5686J);
                objMo31795A2 = dialogC5686J;
            }
            DialogC5686J dialogC5686J2 = (DialogC5686J) objMo31795A2;
            boolean zMo31797C = c25613qMo31819i.mo31797C(dialogC5686J2);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A3 == c26305a) {
                objMo31795A3 = new C5699b(dialogC5686J2);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            C25555V.m31750c(dialogC5686J2, (InterfaceC21233l) objMo31795A3, c25613qMo31819i);
            boolean zMo31797C2 = c25613qMo31819i.mo31797C(dialogC5686J2) | ((i12 & 14) == 4) | ((i12 & 112) == 32) | c25613qMo31819i.mo31815e(enumC4300n.ordinal());
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31797C2 || objMo31795A4 == c26305a) {
                objMo31795A4 = new C5700c(dialogC5686J2, interfaceC21222a, c5684h, enumC4300n);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            c25613qMo31819i.mo31798D((InterfaceC21222a) objMo31795A4);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C5701d(interfaceC21222a, c5684h, c1852h, i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m8287b(InterfaceC4280i interfaceC4280i, InterfaceC21237p interfaceC21237p, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1090521195);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21237p) ? 32 : 16;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 19) != 18)) {
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = C5705h.f19294a;
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC20508a0 interfaceC20508a0 = (InterfaceC20508a0) objMo31795A;
            int i12 = ((i11 << 3) & 112) | ((i11 >> 3) & 14) | C13449BR.showDescription;
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            int i13 = ((i12 << 6) & 896) | 6;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            interfaceC21237p.invoke(c25613qMo31819i, Integer.valueOf((i13 >> 6) & 14));
            c25613qMo31819i.m31917Y(true);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C5706i(interfaceC4280i, interfaceC21237p, i10);
        }
    }
}
