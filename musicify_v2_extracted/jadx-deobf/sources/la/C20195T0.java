package la;

import ai.C8537n;
import android.content.res.Configuration;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import bi.C10085x;
import com.apple.android.music.R;
import com.apple.android.music.common.coil.EnumC11823a;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20689h;
import mh.C20704w;
import mh.C20707z;
import mh.InterfaceC20697p;
import p035Bd.C0354c;
import p064Ck.C0652A;
import p089E1.C0953M;
import p135G5.C1548d;
import p135G5.C1549e;
import p135G5.C1550f;
import p149Gj.C1708A;
import p149Gj.C1715f;
import p151H0.C1853i;
import p170I.C2084W;
import p170I.C2106e1;
import p195J3.C2533x;
import p212K.C3058w;
import p228Kf.C3300f;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p295O1.C4303q;
import p295O1.InterfaceC4289c;
import p368Rb.C5054I;
import p368Rb.C5055a;
import p368Rb.C5068n;
import p377S.C5522D0;
import p377S.C5540J0;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p377S.C5632u;
import p377S.C5641x;
import p377S.C5647z;
import p378S0.C5662l;
import p389Sb.C5858F0;
import p389Sb.C5970V1;
import p389Sb.C5971V2;
import p389Sb.EnumC5922O1;
import p389Sb.InterfaceC5943R2;
import p438V0.AbstractC6987d0;
import p438V0.C6966L;
import p438V0.C6981a0;
import p438V0.C7017y;
import p438V0.InterfaceC6967M;
import p498Y0.C7880e;
import p498Y0.InterfaceC7884i;
import p539a0.C8365h;
import p568bc.C9927l;
import p709j7.EnumC19326a;
import p731k8.C19716I;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20527k;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p888u1.C23398c;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: la.T0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20195T0 {

    /* JADX INFO: renamed from: a */
    public static final C20254j2 f65374a = new C20254j2(18);

    /* JADX INFO: renamed from: b */
    public static final C20254j2 f65375b = new C20254j2(16);

    /* JADX INFO: renamed from: la.T0$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f65376a;

        static {
            int[] iArr = new int[EnumC20250i2.values().length];
            try {
                iArr[EnumC20250i2.Portrait.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC20250i2.Landscape.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f65376a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m26697a(long j10, C20292v0 c20292v0, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        final long j11 = j10;
        final C20292v0 c20292v1 = c20292v0;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-632925257);
        if ((i10 & 6) == 0) {
            i11 = i10 | (c25613qMo31819i.mo31816f(j11) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c20292v1) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            long jM9469b = C7017y.m9469b(C7017y.f23608e, 0.15f);
            long jM9469b2 = C7017y.m9469b(j11, 0.15f);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar, 1.0f);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18976e, InterfaceC4274c.a.f14530k, c25613qMo31819i, 54);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8194e, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c25613qMo31819i.mo31810P(1744394977);
            int i12 = i11 & 112;
            boolean z10 = i12 == 32;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (z10 || objMo31795A == c26305a) {
                objMo31795A = new C1548d(c20292v1, 7);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            String strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.ax_artist_information_button);
            float f10 = C20242g2.f65609a;
            int i13 = (i11 << 9) & 7168;
            int i14 = i13 | 196656;
            C20286t0.m26770a((InterfaceC21222a) objMo31795A, R.drawable.artist_headerbutton_info, strM6520s, j11, jM9469b, f10, null, c20292v1.f65841l, c25613qMo31819i, i14, 64);
            float f11 = C20242g2.f65611c;
            C0953M.m1662c(C5589f1.m8208s(aVar, f11), c25613qMo31819i);
            c25613qMo31819i.mo31810P(1744410625);
            boolean z11 = i12 == 32;
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z11 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C1549e(c20292v0, 8);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C20286t0.m26770a((InterfaceC21222a) objMo31795A2, R.drawable.artist_headerbutton_play, C4303q.m6520s(c25613qMo31819i, R.string.play_button), j10, jM9469b2, C20242g2.f65610b, null, false, c25613qMo31819i, i14, 192);
            C0953M.m1662c(C5589f1.m8208s(aVar, f11), c25613qMo31819i);
            c25613qMo31819i.mo31810P(1744424261);
            boolean z12 = i12 == 32;
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (z12 || objMo31795A3 == c26305a) {
                c20292v1 = c20292v0;
                objMo31795A3 = new C1550f(c20292v1, 10);
                c25613qMo31819i.mo31830t(objMo31795A3);
            } else {
                c20292v1 = c20292v0;
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A3;
            c25613qMo31819i.m31917Y(false);
            boolean z13 = c20292v1.f65840k;
            int i15 = z13 ? R.drawable.ic_navbar_favorite_selected : R.drawable.ic_navbar_favorite;
            String strM3471c = z13 ? C2084W.m3471c(c25613qMo31819i, -1757230214, R.string.undo_favorite_button, c25613qMo31819i, false) : C2084W.m3471c(c25613qMo31819i, -1757148033, R.string.favorite_button, c25613qMo31819i, false);
            int i16 = i15;
            j11 = j10;
            C20286t0.m26770a(interfaceC21222a, i16, strM3471c, j11, jM9469b, f10, null, c20292v1.f65842m, c25613qMo31819i, i13 | 196608, 64);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: la.J0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C20195T0.m26697a(j11, c20292v1, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m26698b(final C20292v0 c20292v0, final EnumC20250i2 enumC20250i2, InterfaceC4280i.a aVar, final float f10, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        EnumC20250i2 enumC20250i3;
        float f11;
        String str;
        final InterfaceC4280i.a aVar2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(839545906);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(c20292v0) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            enumC20250i3 = enumC20250i2;
            i11 |= c25613qMo31819i.mo31809O(enumC20250i3) ? 32 : 16;
        } else {
            enumC20250i3 = enumC20250i2;
        }
        int i12 = i11 | C13449BR.showDescription;
        if ((i10 & 3072) == 0) {
            f11 = f10;
            i12 |= c25613qMo31819i.mo31814d(f11) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            f11 = f10;
        }
        if ((i12 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            aVar2 = aVar;
        } else {
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            String str2 = c20292v0.f65831b;
            boolean z10 = ((str2 == null || C1708A.m2860Q(str2)) && ((str = c20292v0.f65833d) == null || C1708A.m2860Q(str))) ? false : true;
            c25613qMo31819i.mo31810P(302345740);
            long jM7350a = z10 ? C5055a.m7350a(0L, c25613qMo31819i, 1) : C7017y.f23611h;
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8211v = C5589f1.m8211v(C5589f1.m8194e(aVar3, 1.0f), InterfaceC4274c.a.f14529j, 2);
            c25613qMo31819i.mo31810P(302380345);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C2106e1(7);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(interfaceC4280iM8211v, (InterfaceC21233l) objMo31795A);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM9336a, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar4 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar4);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            int i13 = i12 & 14;
            int i14 = i12 << 3;
            m26699c(c20292v0, jM7350a, enumC20250i3, C5589f1.m8194e(C3058w.m4886b(aVar3, jM7350a, C6981a0.f23513a), 1.0f), f11, c25613qMo31819i, i13 | (i14 & 896) | (i14 & 57344));
            c25613qMo31819i.m31917Y(true);
            aVar2 = aVar3;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: la.L0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC4280i.a aVar5 = aVar2;
                    float f12 = f10;
                    C20195T0.m26698b(c20292v0, enumC20250i2, aVar5, f12, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m26699c(final C20292v0 c20292v0, final long j10, final EnumC20250i2 enumC20250i2, final InterfaceC4280i interfaceC4280i, final float f10, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C20254j2 c20254j2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-298290113);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(c20292v0) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31816f(j10) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(enumC20250i2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31814d(f10) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i11 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            String str = c20292v0.f65831b;
            boolean z10 = str == null || C1708A.m2860Q(str);
            String str2 = c20292v0.f65833d;
            boolean z11 = str2 == null || C1708A.m2860Q(str2);
            if (z10 && z11) {
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: la.E0
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            InterfaceC4280i interfaceC4280i2 = interfaceC4280i;
                            float f11 = f10;
                            C20195T0.m26699c(c20292v0, j10, enumC20250i2, interfaceC4280i2, f11, (InterfaceC25604n) obj, iM16738m);
                            return Unit.f64582a;
                        }
                    };
                    return;
                }
                return;
            }
            int i12 = a.f65376a[enumC20250i2.ordinal()];
            if (i12 == 1) {
                c20254j2 = f65374a;
            } else {
                if (i12 != 2) {
                    throw new C8537n();
                }
                c20254j2 = f65375b;
            }
            C5632u.m8234a(C5589f1.m8210u(C5589f1.m8194e(interfaceC4280i, 1.0f), InterfaceC4274c.a.f14529j, true), null, C1853i.m3073c(625120789, true, new C20192S0(c20254j2, f10, c20292v0, j10), c25613qMo31819i), c25613qMo31819i, 3072, 6);
        }
        C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a1 != null) {
            c25550s0M31919a1.f87827d = new InterfaceC21237p() { // from class: la.K0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC4280i interfaceC4280i2 = interfaceC4280i;
                    float f11 = f10;
                    C20195T0.m26699c(c20292v0, j10, enumC20250i2, interfaceC4280i2, f11, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m26700d(final C20292v0 c20292v0, InterfaceC4280i.a aVar, InterfaceC25604n interfaceC25604n, final int i10) {
        String str;
        final InterfaceC4280i.a aVar2;
        long j10;
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1483248731);
        int i12 = i10 | (c25613qMo31819i.mo31809O(c20292v0) ? 4 : 2) | 48;
        if ((i12 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            aVar2 = aVar;
        } else {
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            long jM7351b = C5055a.m7351b(c25613qMo31819i);
            String str2 = c20292v0.f65834e;
            boolean z10 = str2 == null || C1708A.m2860Q(str2);
            String str3 = c20292v0.f65831b;
            boolean z11 = str3 == null || C1708A.m2860Q(str3);
            C20704w c20704wM2927m = C1715f.m2927m(c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar3, 1.0f);
            C4276e c4276e = InterfaceC4274c.a.f14520a;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8194e, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar4 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar4);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iMo8226a = C5620q.f19077a.mo8226a(C5589f1.m8194e(aVar3, 1.0f), InterfaceC4274c.a.f14521b);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14533n, c25613qMo31819i, 48);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iMo8226a, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar4);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            C0953M.m1662c(C5589f1.m8195f(aVar3, C20170K1.f65237a), c25613qMo31819i);
            c25613qMo31819i.mo31810P(-205565075);
            String str4 = c20292v0.f65843n;
            if (z11) {
                str = str4;
                aVar2 = aVar3;
                j10 = jM7351b;
                i11 = 1;
            } else {
                InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(C5589f1.m8203n(aVar3, C20170K1.f65238b), C8365h.f29043a);
                InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(c4276e, false);
                int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM5179f, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar4);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode3, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613qMo31819i);
                str = str4;
                aVar2 = aVar3;
                j10 = jM7351b;
                i11 = 1;
                C5858F0.m8328a(C5589f1.m8193d(aVar3, 1.0f), 0.0f, c20292v0.f65831b, null, null, InterfaceC20527k.a.f66630a, null, null, 0, null, C23398c.m29691a(c20292v0.f65835f, c25613qMo31819i, 0), null, null, c25613qMo31819i, 196614, 8, 7130);
                c25613qMo31819i = c25613qMo31819i;
                c25613qMo31819i.m31917Y(true);
                C0953M.m1662c(C5589f1.m8195f(aVar2, str != null ? C20170K1.f65240d : C20170K1.f65239c), c25613qMo31819i);
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-205536157);
            if (str != null) {
                C20286t0.m26772c(null, str, c20704wM2927m, c20292v0.f65844o, c25613qMo31819i, 0);
                C0953M.m1662c(C5589f1.m8195f(aVar2, C20170K1.f65241e), c25613qMo31819i);
            }
            c25613qMo31819i.m31917Y(false);
            if (z10) {
                String str5 = c20292v0.f65836g;
                if (str5 == null || C1708A.m2860Q(str5)) {
                    c25613qMo31819i.mo31810P(-2075357056);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    c25613qMo31819i.mo31810P(-2075432975);
                    C20286t0.m26771b(0, null, str5, c25613qMo31819i);
                    c25613qMo31819i.m31917Y(false);
                }
            } else {
                c25613qMo31819i.mo31810P(-2076262504);
                InterfaceC4280i interfaceC4280iM8197h = C5589f1.m8197h(C5589f1.m8208s(aVar2, C20242g2.f65612d), 0.0f, C20242g2.f65613e, i11);
                InterfaceC20527k.a.e eVar2 = InterfaceC20527k.a.f66631b;
                C25613q c25613q = c25613qMo31819i;
                C5858F0.m8328a(interfaceC4280iM8197h, 3.0f, c20292v0.f65834e, EnumC19326a.BOUNDED_BOX.m25649a(), EnumC11823a.PNG.m16011a(), eVar2, null, null, 0, null, null, null, null, c25613q, 221238, 0, 8128);
                c25613qMo31819i = c25613q;
                c25613qMo31819i.m31917Y(false);
            }
            C0953M.m1662c(C5589f1.m8195f(aVar2, C20170K1.f65242f), c25613qMo31819i);
            m26697a(j10, c20292v0, c25613qMo31819i, (i12 << 3) & 112);
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(aVar2, i10) { // from class: la.H0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC4280i.a f65188b;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C20195T0.m26700d(this.f65187a, this.f65188b, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m26701e(final MediaEntity mediaEntity, final String str, final String str2, final boolean z10, final boolean z11, final String str3, final InterfaceC21222a interfaceC21222a, final InterfaceC21222a interfaceC21222a2, final InterfaceC21222a interfaceC21222a3, final InterfaceC21222a interfaceC21222a4, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        String str4;
        boolean z12;
        boolean z13;
        String str5;
        InterfaceC21222a interfaceC21222a5;
        InterfaceC21222a interfaceC21222a6;
        InterfaceC21222a interfaceC21222a7;
        InterfaceC21222a interfaceC21222a8;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1284858221);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(mediaEntity) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(str) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            str4 = str2;
            i11 |= c25613qMo31819i.mo31809O(str4) ? 256 : 128;
        } else {
            str4 = str2;
        }
        if ((i10 & 3072) == 0) {
            z12 = z10;
            i11 |= c25613qMo31819i.mo31813c(z12) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            z12 = z10;
        }
        if ((i10 & 24576) == 0) {
            z13 = z11;
            i11 |= c25613qMo31819i.mo31813c(z13) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        } else {
            z13 = z11;
        }
        if ((196608 & i10) == 0) {
            str5 = str3;
            i11 |= c25613qMo31819i.mo31809O(str5) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        } else {
            str5 = str3;
        }
        if ((1572864 & i10) == 0) {
            interfaceC21222a5 = interfaceC21222a;
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a5) ? 1048576 : 524288;
        } else {
            interfaceC21222a5 = interfaceC21222a;
        }
        if ((12582912 & i10) == 0) {
            interfaceC21222a6 = interfaceC21222a2;
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a6) ? 8388608 : 4194304;
        } else {
            interfaceC21222a6 = interfaceC21222a2;
        }
        if ((100663296 & i10) == 0) {
            interfaceC21222a7 = interfaceC21222a3;
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a7) ? 67108864 : 33554432;
        } else {
            interfaceC21222a7 = interfaceC21222a3;
        }
        if ((805306368 & i10) == 0) {
            interfaceC21222a8 = interfaceC21222a4;
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a8) ? 536870912 : 268435456;
        } else {
            interfaceC21222a8 = interfaceC21222a4;
        }
        if ((i11 & 306783379) == 306783378 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0 && !c25613qMo31819i.m31925g0()) {
                c25613qMo31819i.mo31803I();
            }
            c25613qMo31819i.m31918Z();
            m26700d(new C20292v0(mediaEntity != null ? mediaEntity.getId() : null, str, null, null, str4, mediaEntity != null ? mediaEntity.getTitle() : null, interfaceC21222a5, interfaceC21222a6, interfaceC21222a7, z12, mediaEntity != null && C20236f0.m26712C(mediaEntity), z13, str5, interfaceC21222a8, 12), null, c25613qMo31819i, 0);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: la.F0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC21222a interfaceC21222a9 = interfaceC21222a3;
                    InterfaceC21222a interfaceC21222a10 = interfaceC21222a4;
                    C20195T0.m26701e(mediaEntity, str, str2, z10, z11, str3, interfaceC21222a, interfaceC21222a2, interfaceC21222a9, interfaceC21222a10, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m26702f(final C20704w c20704w, final float f10, final float f11, final float f12, final long j10, InterfaceC25604n interfaceC25604n, final int i10) {
        float f13;
        float f14;
        C20704w c20704w2;
        float fSqrt;
        long j11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(680306655);
        int i11 = i10 | (c25613qMo31819i.mo31809O(c20704w) ? 4 : 2) | (c25613qMo31819i.mo31814d(f10) ? 32 : 16) | (c25613qMo31819i.mo31814d(f11) ? 256 : 128) | (c25613qMo31819i.mo31814d(f12) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31816f(j10) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ);
        if ((i11 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            f14 = f11;
            f13 = f12;
            j11 = j10;
            c20704w2 = c20704w;
        } else {
            if (!C5054I.m7349e(c25613qMo31819i)) {
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p(f10, f11, f12, j10, i10) { // from class: la.O0

                        /* JADX INFO: renamed from: b */
                        public final /* synthetic */ float f65329b;

                        /* JADX INFO: renamed from: c */
                        public final /* synthetic */ float f65330c;

                        /* JADX INFO: renamed from: d */
                        public final /* synthetic */ float f65331d;

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ long f65332e;

                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(1);
                            C20704w c20704w3 = this.f65328a;
                            float f15 = this.f65331d;
                            long j12 = this.f65332e;
                            C20195T0.m26702f(c20704w3, this.f65329b, this.f65330c, f15, j12, (InterfaceC25604n) obj, iM16738m);
                            return Unit.f64582a;
                        }
                    };
                    return;
                }
                return;
            }
            InterfaceC4289c interfaceC4289c = (InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h);
            float f15 = ((Configuration) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30408a)).screenHeightDp;
            float f16 = f10 * 2.0f;
            float fMo6312A1 = interfaceC4289c.mo6312A1(f16);
            float fMo6312A2 = interfaceC4289c.mo6312A1(f11);
            float f17 = C20274p0.f65756a;
            float f18 = fMo6312A1 * 0.4f;
            float f19 = (fMo6312A2 / 2.0f) / 2.0f;
            float f20 = (f18 * f18) - (f19 * f19);
            float fMo6323r1 = interfaceC4289c.mo6323r1(f20 > 0.0f ? (float) Math.sqrt(f20) : 0.0f);
            C4292f c4292f = new C4292f(((C4292f) C13017o.m16736k(new C4292f(f15), new C4292f(f12 + C20246h2.f65638b))).f14580a - fMo6323r1);
            float f21 = 0;
            C4292f c4292f2 = new C4292f(f21);
            if (c4292f.compareTo(c4292f2) < 0) {
                c4292f = c4292f2;
            }
            float f22 = c4292f.f14580a;
            if (C4292f.m6471a(f22, f21) <= 0) {
                C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a1 != null) {
                    c25550s0M31919a1.f87827d = new InterfaceC21237p(f10, f11, f12, j10, i10) { // from class: la.P0

                        /* JADX INFO: renamed from: b */
                        public final /* synthetic */ float f65335b;

                        /* JADX INFO: renamed from: c */
                        public final /* synthetic */ float f65336c;

                        /* JADX INFO: renamed from: d */
                        public final /* synthetic */ float f65337d;

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ long f65338e;

                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(1);
                            C20704w c20704w3 = this.f65334a;
                            float f23 = this.f65337d;
                            long j12 = this.f65338e;
                            C20195T0.m26702f(c20704w3, this.f65335b, this.f65336c, f23, j12, (InterfaceC25604n) obj, iM16738m);
                            return Unit.f64582a;
                        }
                    };
                    return;
                }
                return;
            }
            f13 = f12;
            f14 = f11;
            c20704w2 = c20704w;
            C4292f c4292f3 = (C4292f) C13017o.m16736k(new C4292f(f13), new C4292f(f15));
            c25613qMo31819i.mo31810P(-1332417730);
            int i12 = i11 & 112;
            boolean zMo31809O = c25613qMo31819i.mo31809O(interfaceC4289c) | (i12 == 32) | c25613qMo31819i.mo31814d(fMo6323r1) | c25613qMo31819i.mo31814d(f22);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                float fMo6312A3 = interfaceC4289c.mo6312A1(f22);
                Pair[] pairArr = (Pair[]) C20246h2.f65637a.toArray(new Pair[0]);
                objMo31795A = C20274p0.m26762e((Pair[]) Arrays.copyOf(pairArr, pairArr.length), fMo6312A3 > 0.0f ? (-interfaceC4289c.mo6312A1(fMo6323r1)) / fMo6312A3 : 0.0f, fMo6312A3 > 0.0f ? interfaceC4289c.mo6312A1(f16) / fMo6312A3 : 0.0f);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            AbstractC6987d0 abstractC6987d0 = (AbstractC6987d0) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1332361910);
            boolean zMo31809O2 = c25613qMo31819i.mo31809O(interfaceC4289c);
            float f23 = c4292f3.f14580a;
            boolean zMo31814d = zMo31809O2 | c25613qMo31819i.mo31814d(f23) | (i12 == 32) | ((i11 & 896) == 256);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31814d || objMo31795A2 == c26305a) {
                List<Pair<Float, C7017y>> list = C20246h2.f65637a;
                float fMo6312A4 = interfaceC4289c.mo6312A1(f23);
                float fMo6312A5 = interfaceC4289c.mo6312A1(f14);
                float fMo6312A6 = interfaceC4289c.mo6312A1(f16);
                if (fMo6312A6 <= 0.0f) {
                    fSqrt = 0.0f;
                } else {
                    float f24 = (fMo6312A5 / 2.0f) / 2.0f;
                    fSqrt = ((float) Math.sqrt((f24 * f24) + (fMo6312A4 * fMo6312A4))) / fMo6312A6;
                }
                float fM26763f = C20274p0.m26763f(fSqrt, list);
                List<Pair<Float, C7017y>> list2 = C20219b.f65492a;
                objMo31795A2 = C20274p0.m26764g(interfaceC4289c.mo6312A1(339.19998f * fM26763f));
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC20697p interfaceC20697p = (InterfaceC20697p) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1332334215);
            boolean z10 = (57344 & i11) == 16384;
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A3 == c26305a) {
                List<Pair<Float, C7017y>> list3 = C20219b.f65492a;
                j11 = j10;
                objMo31795A3 = C7017y.m9470c(j11, C7017y.f23611h) ? C10085x.f36819a : C0354c.m568l(new C20707z(C7017y.m9469b(j11, 0.65f)));
                c25613qMo31819i.mo31830t(objMo31795A3);
            } else {
                j11 = j10;
            }
            List list4 = (List) objMo31795A3;
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8195f = C5589f1.m8195f(C5522D0.m8129c(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), 0.0f, fMo6323r1, 1), f22);
            c25613qMo31819i.mo31810P(-1332309150);
            boolean zMo31797C = c25613qMo31819i.mo31797C(interfaceC20697p) | c25613qMo31819i.mo31797C(list4) | c25613qMo31819i.mo31809O(abstractC6987d0);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A4 == c26305a) {
                objMo31795A4 = new C19716I(interfaceC20697p, list4, abstractC6987d0, 1);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            c25613qMo31819i.m31917Y(false);
            C5605l.m8222a(C20689h.m27240b(interfaceC4280iM8195f, c20704w2, null, (InterfaceC21233l) objMo31795A4, 2), c25613qMo31819i, 0);
        }
        C25550S0 c25550s0M31919a2 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a2 != null) {
            final C20704w c20704w3 = c20704w2;
            final long j12 = j11;
            final float f25 = f14;
            final float f26 = f13;
            c25550s0M31919a2.f87827d = new InterfaceC21237p(f10, f25, f26, j12, i10) { // from class: la.Q0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ float f65347b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ float f65348c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ float f65349d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ long f65350e;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C20704w c20704w4 = this.f65346a;
                    float f27 = this.f65349d;
                    long j13 = this.f65350e;
                    C20195T0.m26702f(c20704w4, this.f65347b, this.f65348c, f27, j13, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m26703g(final float f10, final int i10, final MediaEntity mediaEntity, final String str, final EnumC20250i2 orientation, final C20266m2 c20266m2, InterfaceC25604n interfaceC25604n) {
        int i11;
        float f11;
        C19981l.m26525g(orientation, "orientation");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1379428401);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(mediaEntity) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c20266m2) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(orientation) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31809O(str) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            f11 = f10;
            i11 |= c25613qMo31819i.mo31814d(f11) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        } else {
            f11 = f10;
        }
        if ((i11 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            String id2 = mediaEntity != null ? mediaEntity.getId() : null;
            Attributes attributes = mediaEntity != null ? mediaEntity.getAttributes() : null;
            Map<String, Relationship> views = mediaEntity != null ? mediaEntity.getViews() : null;
            c25613qMo31819i.mo31810P(-59979471);
            boolean zMo31809O = ((i11 & 112) == 32) | c25613qMo31819i.mo31809O(id2) | c25613qMo31819i.mo31809O(attributes) | c25613qMo31819i.mo31809O(views) | ((i11 & 7168) == 2048);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                String title = null;
                String id3 = mediaEntity != null ? mediaEntity.getId() : null;
                if (mediaEntity != null) {
                    title = mediaEntity.getTitle();
                }
                C20292v0 c20292v0 = new C20292v0(id3, c20266m2.f65714a, c20266m2.f65715b, str, null, title, null, null, null, false, mediaEntity != null && C20236f0.m26712C(mediaEntity), false, null, null, 30608);
                c25613qMo31819i.mo31830t(c20292v0);
                objMo31795A = c20292v0;
            }
            c25613qMo31819i.m31917Y(false);
            m26698b((C20292v0) objMo31795A, orientation, null, f11, c25613qMo31819i, (i11 >> 3) & 7280);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: la.I0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C20266m2 c20266m3 = c20266m2;
                    String str2 = str;
                    C20195T0.m26703g(f10, iM16738m, mediaEntity, str2, orientation, c20266m3, (InterfaceC25604n) obj);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m26704h(final C20704w c20704w, final C20292v0 c20292v0, final float f10, final EnumC20250i2 orientation, InterfaceC25604n interfaceC25604n, final int i10) {
        C20254j2 c20254j2;
        float f11;
        InterfaceC21000g.a.d dVar;
        InterfaceC4280i.a aVar;
        InterfaceC21000g.a.e eVar;
        C19981l.m26525g(orientation, "orientation");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1757355896);
        int i11 = i10 | (c25613qMo31819i.mo31809O(c20704w) ? 4 : 2) | (c25613qMo31819i.mo31809O(c20292v0) ? 32 : 16) | (c25613qMo31819i.mo31814d(f10) ? 256 : 128);
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            String str = c20292v0.f65834e;
            boolean z10 = str == null || C1708A.m2860Q(str);
            long jM7351b = C5055a.m7351b(c25613qMo31819i);
            int[] iArr = a.f65376a;
            int i12 = iArr[orientation.ordinal()];
            if (i12 == 1) {
                c20254j2 = f65374a;
            } else {
                if (i12 != 2) {
                    throw new C8537n();
                }
                c20254j2 = f65375b;
            }
            C20254j2 c20254j3 = c20254j2;
            int i13 = iArr[orientation.ordinal()];
            if (i13 == 1) {
                f11 = C20242g2.f65614f + f10 + C20242g2.f65610b;
            } else {
                if (i13 != 2) {
                    throw new C8537n();
                }
                f11 = f10 - C20242g2.f65616h;
            }
            C4292f c4292f = new C4292f(f11);
            C4292f c4292f2 = new C4292f(C20242g2.f65617i);
            if (c4292f.compareTo(c4292f2) < 0) {
                c4292f = c4292f2;
            }
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8195f = C5589f1.m8195f(C5589f1.m8194e(aVar2, 1.0f), c4292f.f14580a);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18975d, InterfaceC4274c.a.f14533n, c25613qMo31819i, 54);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8195f, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar2 = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar2, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar2 = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar2, c25613qMo31819i);
            c25613qMo31819i.mo31810P(334748460);
            String str2 = c20292v0.f65843n;
            if (str2 != null) {
                aVar = aVar2;
                dVar = dVar2;
                eVar = eVar2;
                C20286t0.m26772c(null, str2, c20704w, c20292v0.f65844o, c25613qMo31819i, (i11 << 6) & 896);
                C0953M.m1662c(C5589f1.m8195f(aVar, c20254j3.f65664a), c25613qMo31819i);
            } else {
                dVar = dVar2;
                aVar = aVar2;
                eVar = eVar2;
            }
            c25613qMo31819i.m31917Y(false);
            if (z10) {
                String str3 = c20292v0.f65836g;
                if (str3 == null || C1708A.m2860Q(str3)) {
                    c25613qMo31819i.mo31810P(1788691128);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    c25613qMo31819i.mo31810P(1788405711);
                    InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(aVar, ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 2);
                    InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                    int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar3);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
                    C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
                    C20286t0.m26771b(0, null, str3, c25613qMo31819i);
                    c25613qMo31819i.m31917Y(true);
                    c25613qMo31819i.m31917Y(false);
                }
            } else {
                c25613qMo31819i.mo31810P(1787623240);
                InterfaceC4280i interfaceC4280iM8197h = C5589f1.m8197h(C5589f1.m8208s(aVar, C20242g2.f65612d), 0.0f, C20242g2.f65613e, 1);
                InterfaceC20527k.a.e eVar3 = InterfaceC20527k.a.f66631b;
                C5858F0.m8328a(interfaceC4280iM8197h, 3.0f, c20292v0.f65834e, EnumC19326a.BOUNDED_BOX.m25649a(), EnumC11823a.PNG.m16011a(), eVar3, null, null, 0, null, null, null, null, c25613qMo31819i, 221238, 0, 8128);
                c25613qMo31819i = c25613qMo31819i;
                c25613qMo31819i.m31917Y(false);
            }
            C0953M.m1662c(C5589f1.m8195f(aVar, C20242g2.f65615g), c25613qMo31819i);
            m26697a(jM7351b, c20292v0, c25613qMo31819i, i11 & 112);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(c20292v0, f10, orientation, i10) { // from class: la.G0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C20292v0 f65176b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ float f65177c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ EnumC20250i2 f65178d;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(3073);
                    C20195T0.m26704h(this.f65175a, this.f65176b, this.f65177c, this.f65178d, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m26705i(C20292v0 c20292v0, final String str, final float f10, final float f11, final float f12, final C20704w c20704w, final InterfaceC5943R2 interfaceC5943R2, final InterfaceC21222a interfaceC21222a, final InterfaceC21233l interfaceC21233l, float f13, final C7880e c7880e, final C7880e c7880e2, final InterfaceC21222a interfaceC21222a2, final boolean z10, final InterfaceC20527k interfaceC20527k, final float f14, InterfaceC25604n interfaceC25604n, final int i10) {
        C20704w c20704w2;
        InterfaceC4280i interfaceC4280iM2925k;
        C20292v0 c20292v1;
        InterfaceC4280i.a aVar;
        boolean z11;
        C25613q c25613q;
        int i11;
        float f15;
        int i12;
        boolean z12;
        float f16 = f13;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1174425074);
        int i13 = i10 | (c25613qMo31819i.mo31809O(c20292v0) ? 4 : 2) | (c25613qMo31819i.mo31809O(str) ? 32 : 16) | (c25613qMo31819i.mo31814d(f10) ? 256 : 128) | (c25613qMo31819i.mo31814d(f11) ? 2048 : 1024);
        boolean zMo31814d = c25613qMo31819i.mo31814d(f12);
        int i14 = C16311C.ROLE_FLAG_EASY_TO_READ;
        int i15 = i13 | (zMo31814d ? 16384 : 8192);
        boolean zMo31809O = c25613qMo31819i.mo31809O(c20704w);
        int i16 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        int i17 = i15 | (zMo31809O ? 131072 : 65536) | (c25613qMo31819i.mo31809O(interfaceC5943R2) ? 1048576 : 524288) | (c25613qMo31819i.mo31797C(interfaceC21222a) ? 8388608 : 4194304) | (c25613qMo31819i.mo31797C(interfaceC21233l) ? 67108864 : 33554432) | (c25613qMo31819i.mo31814d(f16) ? 536870912 : 268435456);
        int i18 = 72 | (c25613qMo31819i.mo31797C(c7880e) ? 4 : 2) | (c25613qMo31819i.mo31797C(c7880e2) ? 32 : 16) | (c25613qMo31819i.mo31797C(interfaceC21222a2) ? 256 : 128) | (c25613qMo31819i.mo31813c(z10) ? 2048 : 1024);
        if (c25613qMo31819i.mo31809O(interfaceC20527k)) {
            i14 = 16384;
        }
        int i19 = i18 | i14;
        if (c25613qMo31819i.mo31814d(f14)) {
            i16 = 131072;
        }
        int i20 = i19 | i16;
        if ((i17 & 306783379) == 306783378 && (74899 & i20) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
            c20292v1 = c20292v0;
        } else {
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar2, 1.0f);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8194e, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8195f = C5589f1.m8195f(C5589f1.m8194e(aVar2, 1.0f), f10);
            c25613qMo31819i.mo31810P(145348081);
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (z10) {
                c25613qMo31819i.mo31810P(145350721);
                boolean z13 = ((i20 & 14) == 4 || c25613qMo31819i.mo31797C(c7880e)) | ((i20 & 896) == 256) | ((i20 & 112) == 32 || c25613qMo31819i.mo31797C(c7880e2));
                Object objMo31795A = c25613qMo31819i.mo31795A();
                if (z13 || objMo31795A == c26305a) {
                    objMo31795A = new C0652A(c7880e, interfaceC21222a2, c7880e2, 1);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                c20704w2 = c20704w;
                interfaceC4280iM2925k = C1715f.m2925k(C5662l.m8257b(aVar2, (InterfaceC21233l) objMo31795A), c20704w2, 0.0f, 6);
            } else {
                c20704w2 = c20704w;
                interfaceC4280iM2925k = aVar2;
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iMo6436d1 = interfaceC4280iM8195f.mo6436d1(interfaceC4280iM2925k);
            if (str != null) {
                c25613qMo31819i.mo31810P(212076671);
                InterfaceC4280i interfaceC4280iM5180g = C3300f.m5180g(interfaceC4280iMo6436d1);
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM5180g, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar3);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
                f16 = f13;
                InterfaceC4280i interfaceC4280iM8136a = C5540J0.m8136a(C5589f1.m8195f(aVar2, f16), 2.0f, true);
                c25613qMo31819i.mo31810P(1060367845);
                boolean z14 = (i20 & 458752) == 131072;
                Object objMo31795A2 = c25613qMo31819i.mo31795A();
                if (z14 || objMo31795A2 == c26305a) {
                    objMo31795A2 = new InterfaceC21233l() { // from class: la.M0
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                            C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                            C20274p0.m26769l(graphicsLayer, f14);
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                c25613qMo31819i.m31917Y(false);
                c20292v1 = c20292v0;
                aVar = aVar2;
                i11 = i20;
                f15 = 1.0f;
                C5970V1.m8369a(C6966L.m9336a(interfaceC4280iM8136a, (InterfaceC21233l) objMo31795A2), str, c20292v1.f65836g, c20292v1.f65830a, "EditorialHero", EnumC5922O1.PlainTexture, interfaceC21233l, c25613qMo31819i, (i17 & 112) | 221184 | ((i17 >> 6) & 3670016), 0);
                i12 = 6;
                C5971V2.m8371a(interfaceC5943R2, c20292v1.f65835f, interfaceC20527k, C5589f1.m8193d(aVar, 1.0f), interfaceC21222a, c25613qMo31819i, ((i17 >> 18) & 14) | 3072 | ((i11 >> 6) & 896) | ((i17 >> 9) & 57344));
                c25613q = c25613qMo31819i;
                z12 = true;
                c25613q.m31917Y(true);
                z11 = false;
                c25613q.m31917Y(false);
            } else {
                c20292v1 = c20292v0;
                f16 = f13;
                aVar = aVar2;
                z11 = false;
                c25613q = c25613qMo31819i;
                i11 = i20;
                f15 = 1.0f;
                i12 = 6;
                z12 = true;
                c25613q.mo31810P(214946837);
                C5971V2.m8371a(interfaceC5943R2, c20292v1.f65835f, interfaceC20527k, interfaceC4280iMo6436d1, interfaceC21222a, c25613q, ((i17 >> 18) & 14) | ((i11 >> 6) & 896) | ((i17 >> 9) & 57344));
                c25613q.m31917Y(false);
            }
            c25613q.mo31810P(145501988);
            if (z10) {
                InterfaceC4280i interfaceC4280iM2925k2 = C1715f.m2925k(C5589f1.m8194e(aVar, f15), c20704w2, 0.0f, i12);
                InterfaceC7884i interfaceC7884i = C7880e.f26895y;
                int i21 = i17 >> 3;
                C20274p0.m26761d(c7880e2, f10, f11, f12, interfaceC4280iM2925k2, c25613q, ((i11 >> 3) & 14) | 8 | (i21 & 112) | (i21 & 896) | (i21 & 7168));
            }
            c25613q.m31917Y(z11);
            c25613q.m31917Y(z12);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            final C20292v0 c20292v2 = c20292v1;
            final float f17 = f16;
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, f10, f11, f12, c20704w, interfaceC5943R2, interfaceC21222a, interfaceC21233l, f17, c7880e, c7880e2, interfaceC21222a2, z10, interfaceC20527k, f14, i10) { // from class: la.N0

                /* JADX INFO: renamed from: H */
                public final /* synthetic */ boolean f65289H;

                /* JADX INFO: renamed from: L */
                public final /* synthetic */ InterfaceC20527k f65290L;

                /* JADX INFO: renamed from: M */
                public final /* synthetic */ float f65291M;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f65293b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ float f65294c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ float f65295d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ float f65296e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ C20704w f65297f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ InterfaceC5943R2 f65298g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ InterfaceC21222a f65299h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ InterfaceC21233l f65300j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ float f65301k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ C7880e f65302l;

                /* JADX INFO: renamed from: x */
                public final /* synthetic */ C7880e f65303x;

                /* JADX INFO: renamed from: y */
                public final /* synthetic */ InterfaceC21222a f65304y;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C20704w c20704w3 = this.f65297f;
                    InterfaceC5943R2 interfaceC5943R3 = this.f65298g;
                    InterfaceC20527k interfaceC20527k2 = this.f65290L;
                    float f18 = this.f65291M;
                    C20195T0.m26705i(this.f65292a, this.f65293b, this.f65294c, this.f65295d, this.f65296e, c20704w3, interfaceC5943R3, this.f65299h, this.f65300j, this.f65301k, this.f65302l, this.f65303x, this.f65304y, this.f65289H, interfaceC20527k2, f18, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
