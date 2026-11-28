package p912v7;

import com.apple.android.music.collection.mediaapi.viewmodel.C11148b;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p029B7.C0258c;
import p089E1.C0953M;
import p112F3.C1255m;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5057c;
import p368Rb.C5058d;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5642x0;
import p397T.C6218a;
import p438V0.C7017y;
import p484X6.C7681f;
import p763m7.C20585d;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p869s7.C23094b;
import p869s7.C23113u;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: v7.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23703r {
    /* JADX INFO: renamed from: a */
    public static final void m30064a(C23681F c23681f, C11148b buttonState, C0258c callbacks, C20704w c20704w, InterfaceC25604n interfaceC25604n, int i10) {
        C19981l.m26525g(buttonState, "buttonState");
        C19981l.m26525g(callbacks, "callbacks");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1373826776);
        int i11 = i10 | (c25613qMo31819i.mo31809O(c23681f) ? 4 : 2) | (c25613qMo31819i.mo31809O(buttonState) ? 32 : 16) | (c25613qMo31819i.mo31809O(c20704w) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C5058d c5058dM7359b = C5057c.m7359b(c25613qMo31819i);
            c25613qMo31819i.mo31810P(325598771);
            boolean zMo31809O = c25613qMo31819i.mo31809O(c5058dM7359b);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            C20585d c20585d = c5058dM7359b.f17209c;
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                float f10 = C23094b.f77074g;
                boolean z10 = c5058dM7359b.f17207a;
                float f11 = z10 ? 0.04f : 0.02f;
                float f12 = z10 ? 0.04f : 0.05f;
                float f13 = 0.02f + f11 + f12;
                long j10 = z10 ? C7017y.f23608e : C7017y.f23605b;
                C23094b c23094b = new C23094b(C7017y.m9469b(j10, f11), C7017y.m9469b(j10, f12), C7017y.m9469b(j10, f13), z10 ? 17 : 16, C1255m.m2189c(c20585d.f66776a), C1255m.m2189c(c20585d.f66777b));
                c25613qMo31819i.mo31830t(c23094b);
                objMo31795A = c23094b;
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            C23705t c23705t = c23681f.f79202l;
            C0953M.m1662c(C5589f1.m8195f(aVar, c23705t.f79294a), c25613qMo31819i);
            m30065b(null, (C23094b) objMo31795A, buttonState, callbacks, c20704w, C1255m.m2189c(c20585d.f66776a), c23681f.f79194d, c23705t.f79295b, c25613qMo31819i, (i11 << 3) & 65408);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C7681f(c23681f, buttonState, callbacks, c20704w, i10, 2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m30065b(InterfaceC4280i.a aVar, final C23094b collectionActionButtonStyle, final C11148b buttonState, final C0258c callbacks, final C20704w c20704w, final long j10, final C5584e.e eVar, final float f10, InterfaceC25604n interfaceC25604n, final int i10) {
        InterfaceC4280i.a aVar2;
        final InterfaceC4280i.a aVar3;
        C19981l.m26525g(collectionActionButtonStyle, "collectionActionButtonStyle");
        C19981l.m26525g(buttonState, "buttonState");
        C19981l.m26525g(callbacks, "callbacks");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1764320635);
        int i11 = i10 | 6;
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(collectionActionButtonStyle) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(buttonState) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31809O(callbacks) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c20704w) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31816f(j10) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O(eVar) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31814d(f10) ? 8388608 : 4194304;
        }
        int i12 = i11;
        if ((4793491 & i12) == 4793490 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            aVar3 = aVar;
        } else {
            InterfaceC4280i.a aVar4 = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar4, 1.0f);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8194e, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar5 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar5);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-403592444);
            if (C19981l.m26521c(eVar, C5584e.f18976e)) {
                if (0.5f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                C0953M.m1662c(new C5642x0(0.5f > Float.MAX_VALUE ? Float.MAX_VALUE : 0.5f, true), c25613qMo31819i);
            }
            c25613qMo31819i.m31917Y(false);
            int i13 = (i12 >> 9) & 112;
            int i14 = i12 << 3;
            C23113u.m29402d(ExtensionsKt.m19296b(aVar4, "com.apple.android.music:id/button_shuffle", c25613qMo31819i), c20704w, collectionActionButtonStyle, callbacks.f912d, c25613qMo31819i, (i14 & 896) | i13);
            C0953M.m1662c(C5589f1.m8208s(aVar4, f10), c25613qMo31819i);
            float f11 = 0.5f;
            C23113u.m29401c((i12 >> 12) & 112, j10, ExtensionsKt.m19296b(aVar4, "com.apple.android.music:id/button_play", c25613qMo31819i), callbacks.f911c, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-403570119);
            if (buttonState.f40792d) {
                C0953M.m1662c(C5589f1.m8208s(aVar4, f10), c25613qMo31819i);
                aVar2 = aVar4;
                C23113u.m29399a(null, ExtensionsKt.m19296b(aVar4, "com.apple.android.music:id/collection_state_menu_item", c25613qMo31819i), c20704w, buttonState, collectionActionButtonStyle, callbacks.f913e, c25613qMo31819i, ((i12 >> 6) & 896) | (i14 & 7168) | (57344 & (i12 << 9)));
                c25613qMo31819i = c25613qMo31819i;
            } else {
                aVar2 = aVar4;
            }
            c25613qMo31819i.m31917Y(false);
            if (f11 <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            if (f11 > Float.MAX_VALUE) {
                f11 = Float.MAX_VALUE;
            }
            C0953M.m1662c(new C5642x0(f11, true), c25613qMo31819i);
            c25613qMo31819i.m31917Y(true);
            aVar3 = aVar2;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: v7.q
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C20704w c20704w2 = c20704w;
                    C5584e.e eVar2 = eVar;
                    float f12 = f10;
                    C23703r.m30065b(aVar3, collectionActionButtonStyle, buttonState, callbacks, c20704w2, j10, eVar2, f12, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
