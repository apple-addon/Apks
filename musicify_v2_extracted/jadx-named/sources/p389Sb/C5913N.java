package p389Sb;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.model.AudioCapability;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.util.AudioDeviceCapabilities;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p112F3.C1255m;
import p151H0.C1852h;
import p151H0.C1853i;
import p212K.C2980U;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4302p;
import p295O1.C4303q;
import p295O1.InterfaceC4289c;
import p368Rb.C5057c;
import p377S.C5556S;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p757m1.C20534n0;
import p757m1.InterfaceC20458A;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p888u1.C23401f;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p984z0.C25506A0;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25617r0;
import p985z1.C25665X;
import p985z1.C25694y;

/* JADX INFO: renamed from: Sb.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5913N {
    /* JADX INFO: renamed from: a */
    public static final void m8342a(InterfaceC4280i interfaceC4280i, final EnumC5927P badgeType, final long j10, final C25665X c25665x, final InterfaceC21233l onClick, InterfaceC25604n interfaceC25604n, final int i10) {
        final InterfaceC4280i interfaceC4280i2;
        C19981l.m26525g(badgeType, "badgeType");
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(336946830);
        int i11 = i10 | 6;
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(badgeType) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31816f(j10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c25665x) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onClick) ? 16384 : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i11 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC4280i2 = interfaceC4280i;
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            c25613qMo31819i.mo31810P(-482968718);
            boolean z10 = ((57344 & i11) == 16384) | ((i11 & 112) == 32);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C5892K(onClick, 0, badgeType);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(aVar, false, null, null, (InterfaceC21222a) objMo31795A, 15);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4801c, c25613qMo31819i);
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
            C23984R1.m30322c(C23401f.m29694b(badgeType.m8351g(), c25613qMo31819i, 6), C4303q.m6520s(c25613qMo31819i, badgeType.m8350e()), C5589f1.m8212w(aVar, null, 3), j10, c25613qMo31819i, ((i11 << 3) & 7168) | C13449BR.showDescription, 0);
            Integer numM8352n = badgeType.m8352n();
            c25613qMo31819i.mo31810P(-312114896);
            if (numM8352n != null) {
                int iIntValue = numM8352n.intValue();
                C0953M.m1662c(C5589f1.m8208s(aVar, C5857F.f19707a), c25613qMo31819i);
                C23995S5.m30325b(C4303q.m6520s(c25613qMo31819i, iIntValue), null, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665x, c25613qMo31819i, i11 & 896, (i11 << 12) & 29360128, 131066);
                c25613qMo31819i = c25613qMo31819i;
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
            interfaceC4280i2 = aVar;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.L
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C25665X c25665x2 = c25665x;
                    InterfaceC21233l interfaceC21233l = onClick;
                    C5913N.m8342a(interfaceC4280i2, badgeType, j10, c25665x2, interfaceC21233l, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m8343b(final InterfaceC4280i interfaceC4280i, final C5920O badgeState, final long j10, final C25665X c25665x, final InterfaceC21233l onBadgeClick, InterfaceC25604n interfaceC25604n, final int i10) {
        C19981l.m26525g(badgeState, "badgeState");
        C19981l.m26525g(onBadgeClick, "onBadgeClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1870547512);
        int i11 = i10 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | (c25613qMo31819i.mo31809O(badgeState) ? 32 : 16) | (c25613qMo31819i.mo31816f(j10) ? 256 : 128) | (c25613qMo31819i.mo31809O(c25665x) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(onBadgeClick) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ);
        if ((i11 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            boolean z10 = badgeState.f19917c;
            boolean z11 = badgeState.f19916b;
            boolean z12 = badgeState.f19915a;
            if (z12 || z11 || z10) {
                C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14531l, c25613qMo31819i, 48);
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
                c25613qMo31819i.mo31810P(1532136332);
                if (z12) {
                    m8342a(null, EnumC5927P.DolbyAtmos, j10, c25665x, onBadgeClick, c25613qMo31819i, (i11 & 57344) | (i11 & 896) | 48 | (i11 & 7168));
                }
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.mo31810P(1532145604);
                if (z12 && (z10 || z11)) {
                    m8345d(null, c25665x, j10, c25613qMo31819i, ((i11 >> 6) & 112) | (i11 & 896), 1);
                    c25613qMo31819i = c25613qMo31819i;
                }
                c25613qMo31819i.m31917Y(false);
                if (z10) {
                    c25613qMo31819i.mo31810P(252096081);
                    m8342a(null, EnumC5927P.HiResLossless, j10, c25665x, onBadgeClick, c25613qMo31819i, (i11 & 896) | 48 | (i11 & 7168) | (i11 & 57344));
                    c25613qMo31819i.m31917Y(false);
                } else if (z11) {
                    c25613qMo31819i.mo31810P(252379638);
                    m8342a(null, EnumC5927P.Lossless, j10, c25665x, onBadgeClick, c25613qMo31819i, (i11 & 896) | 48 | (i11 & 7168) | (i11 & 57344));
                    c25613qMo31819i.m31917Y(false);
                } else {
                    c25613qMo31819i.mo31810P(252617005);
                    c25613qMo31819i.m31917Y(false);
                }
                c25613qMo31819i.m31917Y(true);
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(badgeState, j10, c25665x, onBadgeClick, i10) { // from class: Sb.I

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C5920O f19804b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ long f19805c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C25665X f19806d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC21233l f19807e;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C25665X c25665x2 = this.f19806d;
                    InterfaceC21233l interfaceC21233l = this.f19807e;
                    C5913N.m8343b(this.f19803a, this.f19804b, this.f19805c, c25665x2, interfaceC21233l, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m8344c(InterfaceC4280i.a aVar, final String str, final Integer num, final C25665X c25665x, final InterfaceC21233l onAudioBadgeClick, InterfaceC25604n interfaceC25604n, final int i10) {
        InterfaceC4280i.a aVar2;
        final int iMo6315H0;
        C5584e.e eVar;
        C25613q c25613q;
        final InterfaceC4280i.a aVar3;
        C19981l.m26525g(onAudioBadgeClick, "onAudioBadgeClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1915855712);
        int i11 = i10 | 6 | (c25613qMo31819i.mo31809O(str) ? 32 : 16) | (c25613qMo31819i.mo31809O(num) ? 256 : 128) | (c25613qMo31819i.mo31809O(c25665x) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(onAudioBadgeClick) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ);
        if ((i11 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            aVar3 = aVar;
            c25613q = c25613qMo31819i;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                aVar2 = InterfaceC4280i.a.f14547a;
            } else {
                c25613qMo31819i.mo31803I();
                aVar2 = aVar;
            }
            c25613qMo31819i.m31918Z();
            long jM2189c = C1255m.m2189c(C5057c.m7359b(c25613qMo31819i).f17210d.f66788b);
            InterfaceC4289c interfaceC4289c = (InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h);
            C25694y c25694y = c25665x.f88250b;
            if (!C4302p.m6501d(c25694y.f88340c) ? (iMo6315H0 = (int) interfaceC4289c.mo6315H0(c25665x.f88249a.f88199b)) < 1 : (iMo6315H0 = (int) interfaceC4289c.mo6315H0(c25694y.f88340c)) < 1) {
                iMo6315H0 = 1;
            }
            c25613qMo31819i.mo31810P(221723048);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C25506A0(1);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            final InterfaceC25617r0 interfaceC25617r0 = (InterfaceC25617r0) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            boolean zIsEnhancedAudioEnabled = MediaPlaybackPreferences.getInstance().isEnhancedAudioEnabled();
            c25613qMo31819i.mo31810P(221727917);
            boolean z10 = (i11 & 896) == 256;
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A2 == c26305a) {
                if (num == null) {
                    objMo31795A2 = new C5920O(false, false, false);
                } else {
                    boolean zM19267a = AudioDeviceCapabilities.m19267a(num, AudioCapability.DolbyAtmos);
                    boolean zM19267a2 = AudioDeviceCapabilities.m19267a(num, AudioCapability.Lossless);
                    boolean zM19267a3 = AudioDeviceCapabilities.m19267a(num, AudioCapability.HiResLossless);
                    objMo31795A2 = new C5920O(zM19267a, zM19267a2 && !zM19267a3, zM19267a3);
                }
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            C5920O c5920o = (C5920O) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            boolean z11 = zIsEnhancedAudioEnabled && (c5920o.f19915a || c5920o.f19916b || c5920o.f19917c);
            boolean z12 = (str == null || str.length() == 0 || !z11) ? false : true;
            boolean z13 = z12 && interfaceC25617r0.mo31950p() == 1;
            int i12 = c25694y.f88338a;
            if (i12 == 5) {
                eVar = C5584e.f18972a;
            } else if (i12 == 6) {
                eVar = C5584e.f18973b;
            } else {
                eVar = i12 == 3 ? C5584e.f18976e : C5584e.f18976e;
            }
            C5584e.e eVar2 = eVar;
            C5584e.c cVar = C5584e.f18976e;
            boolean z14 = z11;
            InterfaceC4280i interfaceC4280iM8212w = C5589f1.m8212w(C5589f1.m8194e(aVar2, 1.0f), C19981l.m26521c(eVar2, cVar) ? InterfaceC4274c.a.f14524e : InterfaceC4274c.a.f14523d, 2);
            c25613qMo31819i.mo31810P(221755609);
            boolean zMo31815e = c25613qMo31819i.mo31815e(iMo6315H0);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31815e || objMo31795A3 == c26305a) {
                objMo31795A3 = new InterfaceC21233l() { // from class: Sb.G
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC20458A coordinates = (InterfaceC20458A) obj;
                        C19981l.m26525g(coordinates, "coordinates");
                        int iMo26997a = ((int) (coordinates.mo26997a() & 4294967295L)) / iMo6315H0;
                        if (iMo26997a < 1) {
                            iMo26997a = 1;
                        }
                        interfaceC25617r0.mo31949f(iMo26997a);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM27074a = C20534n0.m27074a(interfaceC4280iM8212w, (InterfaceC21233l) objMo31795A3);
            C1852h c1852hM3073c = C1853i.m3073c(607740357, true, new C5906M(str, jM2189c, c25665x, z12, z13, z14, c5920o, onAudioBadgeClick), c25613qMo31819i);
            c25613q = c25613qMo31819i;
            C5556S.m8158b(interfaceC4280iM27074a, eVar2, cVar, null, 0, 2, c1852hM3073c, c25613q, 1769856, 24);
            aVar3 = aVar2;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, num, c25665x, onAudioBadgeClick, i10) { // from class: Sb.H

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f19782b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ Integer f19783c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C25665X f19784d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC21233l f19785e;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C25665X c25665x2 = this.f19784d;
                    InterfaceC21233l interfaceC21233l = this.f19785e;
                    C5913N.m8344c(this.f19781a, this.f19782b, this.f19783c, c25665x2, interfaceC21233l, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m8345d(InterfaceC4280i interfaceC4280i, final C25665X c25665x, final long j10, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        InterfaceC4280i interfaceC4280i2;
        int i12;
        C25665X c25665x2;
        C25613q c25613q;
        final InterfaceC4280i interfaceC4280i3;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(502137730);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            interfaceC4280i2 = interfaceC4280i;
        } else if ((i10 & 6) == 0) {
            interfaceC4280i2 = interfaceC4280i;
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i2) ? 4 : 2) | i10;
        } else {
            interfaceC4280i2 = interfaceC4280i;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            c25665x2 = c25665x;
            i12 |= c25613qMo31819i.mo31809O(c25665x2) ? 32 : 16;
        } else {
            c25665x2 = c25665x;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31816f(j10) ? 256 : 128;
        }
        if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
            interfaceC4280i3 = interfaceC4280i2;
        } else {
            InterfaceC4280i interfaceC4280i4 = i13 != 0 ? InterfaceC4280i.a.f14547a : interfaceC4280i2;
            c25613q = c25613qMo31819i;
            C23995S5.m30325b(C4303q.m6520s(c25613qMo31819i, R.string.collection_page_audio_badge_separator), interfaceC4280i4, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665x2, c25613q, ((i12 << 3) & 112) | (i12 & 896), (i12 << 18) & 29360128, 131064);
            interfaceC4280i3 = interfaceC4280i4;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.J
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C25665X c25665x3 = c25665x;
                    long j11 = j10;
                    C5913N.m8345d(interfaceC4280i3, c25665x3, j11, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }
}
