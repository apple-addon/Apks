package com.apple.android.music.library3;

import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.EnumC15595x;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p048C4.C0558f;
import p067D1.C0767v;
import p149Gj.C1715f;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5054I;
import p377S.C5559T0;
import p389Sb.C6157v;
import p408Ta.C6400b0;
import p418U.C6517c;
import p418U.InterfaceC6502E;
import p712ja.C19418a1;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p824q3.C21844b;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.library3.i1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12991i1 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m16710a(final C20704w c20704w, final InterfaceC21222a onUpsellButtonClicked, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613q;
        C19981l.m26525g(onUpsellButtonClicked, "onUpsellButtonClicked");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(40333614);
        int i11 = (c25613qMo31819i.mo31809O(c20704w) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(onUpsellButtonClicked) ? 32 : 16);
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            C19418a1.f62237a.getClass();
            final InterfaceC25623t0 interfaceC25623t0M28509b = C21844b.m28509b(C19418a1.m25760a(), "", c25613qMo31819i, 48);
            String str = (String) interfaceC25623t0M28509b.getValue();
            c25613qMo31819i.mo31810P(1735169463);
            boolean zMo31809O = c25613qMo31819i.mo31809O(str);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = C0558f.m1093h(Boolean.valueOf(((String) interfaceC25623t0M28509b.getValue()).length() == 0 && C15564i.m19436s() == EnumC15595x.NOT_CIP_ELIGIBLE));
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            final InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            final String strM6520s = C4303q.m6520s(c25613qMo31819i, C19981l.m26521c(AccountStoreInterface.StoreFrontID.STOREFRONTID_US.getStoreFrontId(), C0767v.m1394e().m26799k()) ? R.string.library_upsell_body_us : R.string.library_upsell_body);
            final boolean zM7345a = C5054I.m7345a(c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM2925k = InterfaceC4280i.a.f14547a;
            if (c20704w != null) {
                interfaceC4280iM2925k = C1715f.m2925k(interfaceC4280iM2925k, c20704w, 0.0f, 6);
            }
            C6157v.f20766a.getClass();
            C5559T0 c5559t0M8445e = C6157v.m8445e(false, 0.0f, c25613qMo31819i, C13449BR.showMoreOptionsButton, 2);
            c25613qMo31819i.mo31810P(1735196812);
            boolean zMo31813c = ((i11 & 112) == 32) | ((i11 & 14) == 4) | c25613qMo31819i.mo31813c(zM7345a) | c25613qMo31819i.mo31809O(strM6520s) | c25613qMo31819i.mo31809O(interfaceC25623t0) | c25613qMo31819i.mo31809O(interfaceC25623t0M28509b);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31813c || objMo31795A2 == c26305a) {
                InterfaceC21233l interfaceC21233l = new InterfaceC21233l() { // from class: com.apple.android.music.library3.e1
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC6502E LazyColumn = (InterfaceC6502E) obj;
                        C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                        if (zM7345a) {
                            InterfaceC6502E.m8744f(LazyColumn, null, C12971c.f45800a, 3);
                        } else {
                            InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(473623038, new C12982f1(c20704w), true), 3);
                        }
                        InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(-596306759, new C12985g1(strM6520s), true), 3);
                        InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(2004373666, new C12988h1(interfaceC25623t0M28509b, onUpsellButtonClicked, interfaceC25623t0), true), 3);
                        InterfaceC6502E.m8744f(LazyColumn, null, C12971c.f45802c, 3);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(interfaceC21233l);
                objMo31795A2 = interfaceC21233l;
            }
            c25613qMo31819i.m31917Y(false);
            c25613q = c25613qMo31819i;
            C6517c.m8768a(interfaceC4280iM2925k, null, c5559t0M8445e, null, null, null, false, null, (InterfaceC21233l) objMo31795A2, c25613q, 0, 506);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6400b0(c20704w, onUpsellButtonClicked, i10);
        }
    }
}
