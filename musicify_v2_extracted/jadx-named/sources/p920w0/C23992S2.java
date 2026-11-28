package p920w0;

import android.view.View;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.util.UUID;
import kotlin.Unit;
import p048C4.C0558f;
import p151H0.C1852h;
import p170I.C2044B0;
import p170I.C2098c;
import p234L0.C3411d;
import p292Nj.InterfaceC4052G;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p388Sa.C5770G;
import p389Sb.C5863F5;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: w0.S2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23992S2 {
    /* JADX INFO: renamed from: a */
    public static final void m30323a(final InterfaceC21222a interfaceC21222a, final long j10, final C23965O2 c23965o2, final C2098c c2098c, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10) {
        InterfaceC21222a interfaceC21222a2;
        int i11;
        C23965O2 c23965o3;
        final EnumC4300n enumC4300n;
        boolean z10;
        Object obj;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(766784632);
        if ((i10 & 6) == 0) {
            interfaceC21222a2 = interfaceC21222a;
            i11 = (c25613qMo31819i.mo31797C(interfaceC21222a2) ? 4 : 2) | i10;
        } else {
            interfaceC21222a2 = interfaceC21222a;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31816f(j10) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            c23965o3 = c23965o2;
            i11 |= c25613qMo31819i.mo31809O(c23965o3) ? 256 : 128;
        } else {
            c23965o3 = c23965o2;
        }
        if ((i10 & 3072) == 0) {
            i11 |= (i10 & 4096) == 0 ? c25613qMo31819i.mo31809O(c2098c) : c25613qMo31819i.mo31797C(c2098c) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 9363) != 9362)) {
            View view = (View) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30413f);
            InterfaceC4289c interfaceC4289c = (InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h);
            EnumC4300n enumC4300n2 = (EnumC4300n) c25613qMo31819i.mo31835y(C21471o0.f69657n);
            C25613q.b bVarMo31806L = c25613qMo31819i.mo31806L();
            InterfaceC25623t0 interfaceC25623t0M1095j = C0558f.m1095j(c1852h, c25613qMo31819i);
            Object[] objArr = new Object[0];
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C5770G(10);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            UUID uuid = (UUID) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A, c25613qMo31819i, 48);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                C25549S c25549s = C25555V.f87862a;
                objMo31795A2 = C2044B0.m3392f(c25613qMo31819i.mo31826p(), c25613qMo31819i);
            }
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) objMo31795A2;
            boolean zMo31809O = c25613qMo31819i.mo31809O(view) | c25613qMo31819i.mo31809O(interfaceC4289c);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A3 == c26305a) {
                DialogC24168p2 dialogC24168p2 = new DialogC24168p2(interfaceC21222a2, c23965o3, j10, view, enumC4300n2, interfaceC4289c, uuid, c2098c, interfaceC4052G);
                enumC4300n = enumC4300n2;
                z10 = true;
                C1852h c1852h2 = new C1852h(-1051373467, new C23985R2(interfaceC25623t0M1095j), true);
                C24160o2 c24160o2 = dialogC24168p2.f81404h;
                c24160o2.setParentCompositionContext(bVarMo31806L);
                c24160o2.f81359l.setValue(c1852h2);
                c24160o2.f81360x = true;
                c24160o2.m28172c();
                c25613qMo31819i.mo31830t(dialogC24168p2);
                obj = dialogC24168p2;
            } else {
                enumC4300n = enumC4300n2;
                z10 = true;
                obj = objMo31795A3;
            }
            final DialogC24168p2 dialogC24168p3 = (DialogC24168p2) obj;
            boolean zMo31797C = c25613qMo31819i.mo31797C(dialogC24168p3);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A4 == c26305a) {
                objMo31795A4 = new C5863F5(dialogC24168p3, 12);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            C25555V.m31750c(dialogC24168p3, (InterfaceC21233l) objMo31795A4, c25613qMo31819i);
            boolean zMo31797C2 = c25613qMo31819i.mo31797C(dialogC24168p3) | ((i11 & 14) == 4 ? z10 : false) | ((i11 & 896) == 256 ? z10 : false) | ((i11 & 112) == 32 ? z10 : false) | c25613qMo31819i.mo31815e(enumC4300n.ordinal());
            Object objMo31795A5 = c25613qMo31819i.mo31795A();
            if (zMo31797C2 || objMo31795A5 == c26305a) {
                InterfaceC21222a interfaceC21222a3 = new InterfaceC21222a() { // from class: w0.P2
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        dialogC24168p3.m30420c(interfaceC21222a, c23965o2, j10, enumC4300n);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(interfaceC21222a3);
                objMo31795A5 = interfaceC21222a3;
            }
            c25613qMo31819i.mo31798D((InterfaceC21222a) objMo31795A5);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.Q2
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h3 = c1852h;
                    C23992S2.m30323a(interfaceC21222a, j10, c23965o2, c2098c, c1852h3, (InterfaceC25604n) obj2, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
