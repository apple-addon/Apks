package p920w0;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import p048C4.C0558f;
import p150H.C1780W0;
import p152H1.C1878n;
import p170I.C2110g;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5550O0;
import p377S.C5589f1;
import p438V0.C7017y;
import p794o9.C21139b;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p963y0.C25229H;
import p963y0.EnumC25222A;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.z3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24239z3 {

    /* JADX INFO: renamed from: a */
    public static final float f81854a;

    /* JADX INFO: renamed from: b */
    public static final float f81855b = 12;

    /* JADX INFO: renamed from: c */
    public static final float f81856c;

    static {
        float f10 = 2;
        f81854a = f10;
        f81856c = f10;
    }

    /* JADX INFO: renamed from: a */
    public static final void m30455a(final boolean z10, InterfaceC4280i interfaceC4280i, boolean z11, final C24225x3 c24225x3, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        int i13;
        final boolean z12;
        boolean z13;
        long j10;
        Object objM1095j;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(408580840);
        int i14 = i10 | (c25613qMo31819i.mo31813c(z10) ? 4 : 2);
        int i15 = i11 & 4;
        if (i15 != 0) {
            i12 = i14 | C13449BR.showDescription;
        } else {
            i12 = i14 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 256 : 128);
        }
        int i16 = i11 & 8;
        if (i16 != 0) {
            i13 = i12 | 3072;
        } else {
            i13 = i12 | (c25613qMo31819i.mo31813c(z11) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        }
        int i17 = i13 | (c25613qMo31819i.mo31809O(c24225x3) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | 196608;
        if (c25613qMo31819i.mo31829s(i17 & 1, (74899 & i17) != 74898)) {
            c25613qMo31819i.m31941z0();
            int i18 = i10 & 1;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            if (i18 == 0 || c25613qMo31819i.m31925g0()) {
                if (i15 != 0) {
                    interfaceC4280i = aVar;
                }
                z13 = i16 == 0 ? z11 : true;
            } else {
                c25613qMo31819i.mo31803I();
                z13 = z11;
            }
            c25613qMo31819i.m31918Z();
            InterfaceC25516D1 interfaceC25516D1M3486a = C2110g.m3486a(z10 ? f81855b / 2 : 0, C24006U2.m30346b(EnumC25222A.FastSpatial, c25613qMo31819i), null, c25613qMo31819i, 0, 12);
            if (z13 && z10) {
                j10 = c24225x3.f81784a;
            } else if (!z13 || z10) {
                j10 = (z13 || !z10) ? c24225x3.f81787d : c24225x3.f81786c;
            } else {
                j10 = c24225x3.f81785b;
            }
            if (z13) {
                c25613qMo31819i.mo31810P(1194696477);
                objM1095j = C1780W0.m3012a(j10, C24006U2.m30346b(EnumC25222A.DefaultEffects, c25613qMo31819i), c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(1194874138);
                objM1095j = C0558f.m1095j(new C7017y(j10), c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
            }
            InterfaceC4280i interfaceC4280iM8200k = C5589f1.m8200k(C5550O0.m8148f(C5589f1.m8212w(interfaceC4280i.mo6436d1(aVar).mo6436d1(aVar), InterfaceC4274c.a.f14524e, 2), f81854a), C25229H.f86134a);
            boolean zMo31809O = c25613qMo31819i.mo31809O(objM1095j) | c25613qMo31819i.mo31809O(interfaceC25516D1M3486a);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C21139b(objM1095j, 1, interfaceC25516D1M3486a);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C1878n.m3120c(interfaceC4280iM8200k, (InterfaceC21233l) objMo31795A, c25613qMo31819i, 0);
            z12 = z13;
        } else {
            c25613qMo31819i.mo31803I();
            z12 = z11;
        }
        final InterfaceC4280i interfaceC4280i2 = interfaceC4280i;
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(z10, interfaceC4280i2, z12, c24225x3, i10, i11) { // from class: w0.y3

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ boolean f81816a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC4280i f81817b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ boolean f81818c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C24225x3 f81819d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ int f81820e;

                {
                    this.f81820e = i11;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(49);
                    C24225x3 c24225x4 = this.f81819d;
                    int i19 = this.f81820e;
                    C24239z3.m30455a(this.f81816a, this.f81817b, this.f81818c, c24225x4, (InterfaceC25604n) obj, iM16738m, i19);
                    return Unit.f64582a;
                }
            };
        }
    }
}
