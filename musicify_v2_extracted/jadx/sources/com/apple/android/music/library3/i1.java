package com.apple.android.music.library3;

import Sb.C2298v;
import U.C2403c;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.EnumC4182x;
import kotlin.Unit;
import p268mh.C5525w;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i1 {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final C5525w c5525w, final p308oi.a onUpsellButtonClicked, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994q;
        kotlin.jvm.internal.l.g(onUpsellButtonClicked, "onUpsellButtonClicked");
        C6994q c6994qI = interfaceC6988n.i(40333614);
        int i11 = (c6994qI.O(c5525w) ? 4 : 2) | i10 | (c6994qI.C(onUpsellButtonClicked) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            p202ja.a1.f60659a.getClass();
            final InterfaceC7000t0 interfaceC7000t0B = p333q3.b.b(p202ja.a1.a(), "", c6994qI, 48);
            String str = (String) interfaceC7000t0B.getValue();
            c6994qI.P(1735169463);
            boolean zO = c6994qI.O(str);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = C4.f.h(Boolean.valueOf(((String) interfaceC7000t0B.getValue()).length() == 0 && C4153i.s() == EnumC4182x.NOT_CIP_ELIGIBLE));
                c6994qI.t(objA);
            }
            final InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
            c6994qI.Y(false);
            final String strS = O1.q.s(c6994qI, kotlin.jvm.internal.l.c(AccountStoreInterface.StoreFrontID.STOREFRONTID_US.getStoreFrontId(), D1.v.e().k()) ? R.string.library_upsell_body_us : R.string.library_upsell_body);
            final boolean zA = Rb.I.a(c6994qI);
            O0.i iVarK = O0.i.a.f14365a;
            if (c5525w != null) {
                iVarK = Gj.f.k(iVarK, c5525w, 0.0f, 6);
            }
            C2298v.f20504a.getClass();
            S.T0 t0E = C2298v.e(false, 0.0f, c6994qI, BR.showMoreOptionsButton, 2);
            c6994qI.P(1735196812);
            boolean zC = ((i11 & 112) == 32) | ((i11 & 14) == 4) | c6994qI.c(zA) | c6994qI.O(strS) | c6994qI.O(interfaceC7000t0) | c6994qI.O(interfaceC7000t0B);
            Object objA2 = c6994qI.A();
            if (zC || objA2 == c0912a) {
                p308oi.l lVar = new p308oi.l() { // from class: com.apple.android.music.library3.e1
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        U.E LazyColumn = (U.E) obj;
                        kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                        if (zA) {
                            U.E.f(LazyColumn, null, C3678c.f44570a, 3);
                        } else {
                            U.E.f(LazyColumn, null, new H0.h(473623038, new f1(c5525w), true), 3);
                        }
                        U.E.f(LazyColumn, null, new H0.h(-596306759, new g1(strS), true), 3);
                        U.E.f(LazyColumn, null, new H0.h(2004373666, new h1(interfaceC7000t0B, onUpsellButtonClicked, interfaceC7000t0), true), 3);
                        U.E.f(LazyColumn, null, C3678c.f44572c, 3);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(lVar);
                objA2 = lVar;
            }
            c6994qI.Y(false);
            c6994q = c6994qI;
            C2403c.a(iVarK, null, t0E, null, null, null, false, null, (p308oi.l) objA2, c6994q, 0, 506);
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new Ta.b0(c5525w, onUpsellButtonClicked, i10);
        }
    }
}
