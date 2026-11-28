package com.apple.android.music.player2;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5642x0;
import p397T.C6218a;
import p568bc.C9916a;
import p568bc.C9922g;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: com.apple.android.music.player2.t0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13992t0 {
    /* JADX INFO: renamed from: a */
    public static final void m17557a(final InterfaceC4280i interfaceC4280i, final String title, final long j10, final long j11, InterfaceC25604n interfaceC25604n, final int i10) {
        C25665X c25665xM24823d;
        C19981l.m26525g(title, "title");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1248588822);
        int i11 = i10 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | (c25613qMo31819i.mo31809O(title) ? 32 : 16) | (c25613qMo31819i.mo31816f(j10) ? 256 : 128) | (c25613qMo31819i.mo31816f(j11) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            boolean zM1664e = C0953M.m1664e(c25613qMo31819i, R.bool.isWideViewportVideoPlayer);
            if (zM1664e) {
                c25613qMo31819i.mo31810P(1667962388);
                c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36250d.m24823d(c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(1668055636);
                c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36252f.m24823d(c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
            }
            C25665X c25665x = c25665xM24823d;
            long j12 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z;
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            int i12 = i11 >> 3;
            C23995S5.m30325b(title, new C5642x0(1.0f, true), j12, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665x, c25613qMo31819i, i12 & 14, 0, 131064);
            c25613qMo31819i = c25613qMo31819i;
            C13980n0.m17553a(zM1664e, j10, j11, c25613qMo31819i, i12 & 1008);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(title, j10, j11, i10) { // from class: com.apple.android.music.player2.s0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f48750b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ long f48751c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ long f48752d;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    long j13 = this.f48751c;
                    long j14 = this.f48752d;
                    C13992t0.m17557a(this.f48749a, this.f48750b, j13, j14, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
