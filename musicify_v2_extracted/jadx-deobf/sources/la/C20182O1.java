package la;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import p089E1.C0953M;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5055a;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5641x;
import p377S.C5647z;
import p389Sb.C5866G1;
import p438V0.C7017y;
import p488Xb.C7782f;
import p568bc.C9921f;
import p568bc.C9922g;
import p709j7.EnumC19326a;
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

/* JADX INFO: renamed from: la.O1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20182O1 {
    /* JADX INFO: renamed from: a */
    public static final void m26696a(final InterfaceC4280i interfaceC4280i, final String str, final String str2, final String str3, final C7017y c7017y, float f10, final EnumC19326a enumC19326a, int i10, final boolean z10, final boolean z11, final int i11, InterfaceC25604n interfaceC25604n, final int i12, final int i13) {
        float f11;
        int i14;
        int i15;
        C25613q c25613q;
        int i16;
        final float f12;
        final int i17;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1412757269);
        int i18 = i12 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | (c25613qMo31819i.mo31809O(str) ? 32 : 16) | (c25613qMo31819i.mo31809O(str2) ? 256 : 128) | (c25613qMo31819i.mo31809O(str3) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | 24576 | (c25613qMo31819i.mo31809O(c7017y) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE);
        int i19 = i13 & 64;
        if (i19 != 0) {
            i14 = i18 | 1572864;
            f11 = f10;
        } else {
            f11 = f10;
            i14 = i18 | (c25613qMo31819i.mo31814d(f11) ? 1048576 : 524288);
        }
        int i20 = i13 & 256;
        if (i20 != 0) {
            i15 = i14 | 100663296;
        } else {
            i15 = i14 | (c25613qMo31819i.mo31815e(i10) ? 67108864 : 33554432);
        }
        int i21 = i15 | (c25613qMo31819i.mo31813c(z10) ? 536870912 : 268435456);
        int i22 = (c25613qMo31819i.mo31813c(z11) ? 4 : 2) | (c25613qMo31819i.mo31815e(i11) ? 32 : 16);
        if ((i21 & 306783379) == 306783378 && (i22 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            i17 = i10;
            c25613q = c25613qMo31819i;
            f12 = f11;
        } else {
            float f13 = i19 != 0 ? 1.7777778f : f11;
            int i23 = i20 != 0 ? 1 : i10;
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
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
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            int i24 = i21 >> 6;
            float f14 = f13;
            C5866G1.m8330a(null, str3, null, f14, ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36231g, false, enumC19326a.m25649a(), c7017y, null, null, i11, null, c25613qMo31819i, (i24 & 1008) | ((i21 >> 9) & 7168) | ((i21 << 6) & 29360128), (i22 >> 3) & 14, 2849);
            c25613q = c25613qMo31819i;
            c25613q.mo31810P(902303225);
            if (str != null) {
                InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(InterfaceC4280i.a.f14547a, 0.0f, C0953M.m1665f(c25613q, R.dimen.standard_swoosh_title_margin_top), 0.0f, 0.0f, 13);
                long jM7355f = C5055a.m7355f(c25613q);
                C25665X c25665xM24823d = ((C9922g) c25613q.mo31835y(C5068n.f17226e)).f36243G.m24823d(c25613q);
                long jM7353d = C5055a.m7353d(c25613q);
                int i25 = i23;
                C7782f.m10248a(interfaceC4280iM8152j, str, c25665xM24823d, i25, 0, jM7355f, C5055a.m7354e(c25613q), jM7353d, z11, z10, null, c25613q, (i21 & 112) | ((i21 >> 15) & 7168) | ((i22 << 24) & 234881024) | (i21 & 1879048192), 1040);
                i16 = i25;
                c25613q = c25613q;
            } else {
                i16 = i23;
            }
            c25613q.m31917Y(false);
            c25613q.mo31810P(902321861);
            if (str2 != null) {
                C25613q c25613q2 = c25613q;
                C23995S5.m30325b(str2, null, C5055a.m7356g(0L, c25613q, 1), 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((C9922g) c25613q.mo31835y(C5068n.f17226e)).f36269w.m24823d(c25613q), c25613q2, i24 & 14, 24960, 110586);
                c25613q = c25613q2;
            }
            c25613q.m31917Y(false);
            c25613q.m31917Y(true);
            f12 = f14;
            i17 = i16;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, str2, str3, c7017y, f12, enumC19326a, i17, z10, z11, i11, i12, i13) { // from class: la.N1

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f65306b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ String f65307c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ String f65308d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ C7017y f65309e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ float f65310f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ EnumC19326a f65311g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ int f65312h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ boolean f65313j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ boolean f65314k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ int f65315l;

                /* JADX INFO: renamed from: x */
                public final /* synthetic */ int f65316x;

                {
                    this.f65316x = i13;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(12582913);
                    int i26 = this.f65315l;
                    int i27 = this.f65316x;
                    C20182O1.m26696a(this.f65305a, this.f65306b, this.f65307c, this.f65308d, this.f65309e, this.f65310f, this.f65311g, this.f65312h, this.f65313j, this.f65314k, i26, (InterfaceC25604n) obj, iM16738m, i27);
                    return Unit.f64582a;
                }
            };
        }
    }
}
