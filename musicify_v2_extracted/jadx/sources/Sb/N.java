package Sb;

import Rb.C1874c;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import com.apple.android.music.R;
import com.apple.android.music.model.AudioCapability;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.util.AudioDeviceCapabilities;
import kotlin.Unit;
import p252m1.C5460n0;
import p291o1.InterfaceC5563g;
import p312p1.C5675o0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6996r0;
import p507z1.C7036y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class N {
    public static final void a(O0.i iVar, final P badgeType, final long j10, final p507z1.X x10, final p308oi.l onClick, InterfaceC6988n interfaceC6988n, final int i10) {
        final O0.i iVar2;
        kotlin.jvm.internal.l.g(badgeType, "badgeType");
        kotlin.jvm.internal.l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(336946830);
        int i11 = i10 | 6;
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(badgeType) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.f(j10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.O(x10) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(onClick) ? 16384 : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            iVar2 = iVar;
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            c6994qI.P(-482968718);
            boolean z10 = ((57344 & i11) == 16384) | ((i11 & 112) == 32);
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new K(onClick, 0, badgeType);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            O0.i iVarC = K.U.c(aVar, false, null, null, (p308oi.a) objA, 15);
            C2047a1 c2047a1A = S.Y0.a(C2057e.f18731a, O0.c.a.f14349k, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC2 = O0.h.c(iVarC, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
            p446w0.R1.c(p411u1.f.b(badgeType.g(), c6994qI, 6), O1.q.s(c6994qI, badgeType.e()), C2062f1.w(aVar, null, 3), j10, c6994qI, ((i11 << 3) & 7168) | BR.showDescription, 0);
            Integer numN = badgeType.n();
            c6994qI.P(-312114896);
            if (numN != null) {
                int iIntValue = numN.intValue();
                E1.M.c(C2062f1.s(aVar, F.f19456a), c6994qI);
                p446w0.S5.b(O1.q.s(c6994qI, iIntValue), null, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x10, c6994qI, i11 & 896, (i11 << 12) & 29360128, 131066);
                c6994qI = c6994qI;
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
            iVar2 = aVar;
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.L
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    p507z1.X x11 = x10;
                    p308oi.l lVar = onClick;
                    N.a(iVar2, badgeType, j10, x11, lVar, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final O0.i iVar, final O badgeState, final long j10, final p507z1.X x10, final p308oi.l onBadgeClick, InterfaceC6988n interfaceC6988n, final int i10) {
        kotlin.jvm.internal.l.g(badgeState, "badgeState");
        kotlin.jvm.internal.l.g(onBadgeClick, "onBadgeClick");
        C6994q c6994qI = interfaceC6988n.i(-1870547512);
        int i11 = i10 | (c6994qI.O(iVar) ? 4 : 2) | (c6994qI.O(badgeState) ? 32 : 16) | (c6994qI.f(j10) ? 256 : 128) | (c6994qI.O(x10) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(onBadgeClick) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ);
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
        } else {
            boolean z10 = badgeState.f19663c;
            boolean z11 = badgeState.f19662b;
            boolean z12 = badgeState.f19661a;
            if (z12 || z11 || z10) {
                C2047a1 c2047a1A = S.Y0.a(C2057e.f18731a, O0.c.a.l, c6994qI, 48);
                int iHashCode = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T = c6994qI.T();
                O0.i iVarC = O0.h.c(iVar, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                o1.E.a aVar = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                p506z0.H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
                p506z0.H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
                p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
                c6994qI.P(1532136332);
                if (z12) {
                    a(null, P.DolbyAtmos, j10, x10, onBadgeClick, c6994qI, (i11 & 57344) | (i11 & 896) | 48 | (i11 & 7168));
                }
                c6994qI.Y(false);
                c6994qI.P(1532145604);
                if (z12 && (z10 || z11)) {
                    d(null, x10, j10, c6994qI, ((i11 >> 6) & 112) | (i11 & 896), 1);
                    c6994qI = c6994qI;
                }
                c6994qI.Y(false);
                if (z10) {
                    c6994qI.P(252096081);
                    a(null, P.HiResLossless, j10, x10, onBadgeClick, c6994qI, (i11 & 896) | 48 | (i11 & 7168) | (i11 & 57344));
                    c6994qI.Y(false);
                } else if (z11) {
                    c6994qI.P(252379638);
                    a(null, P.Lossless, j10, x10, onBadgeClick, c6994qI, (i11 & 896) | 48 | (i11 & 7168) | (i11 & 57344));
                    c6994qI.Y(false);
                } else {
                    c6994qI.P(252617005);
                    c6994qI.Y(false);
                }
                c6994qI.Y(true);
            }
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(badgeState, j10, x10, onBadgeClick, i10) { // from class: Sb.I

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ O f19551b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ long f19552c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ p507z1.X f19553d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f19554e;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    p507z1.X x11 = this.f19553d;
                    p308oi.l lVar = this.f19554e;
                    N.b(this.f19550a, this.f19551b, this.f19552c, x11, lVar, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(O0.i.a aVar, final String str, final Integer num, final p507z1.X x10, final p308oi.l onAudioBadgeClick, InterfaceC6988n interfaceC6988n, final int i10) {
        O0.i.a aVar2;
        final int iH0;
        C2057e.InterfaceC0196e interfaceC0196e;
        C6994q c6994q;
        final O0.i.a aVar3;
        kotlin.jvm.internal.l.g(onAudioBadgeClick, "onAudioBadgeClick");
        C6994q c6994qI = interfaceC6988n.i(1915855712);
        int i11 = i10 | 6 | (c6994qI.O(str) ? 32 : 16) | (c6994qI.O(num) ? 256 : 128) | (c6994qI.O(x10) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(onAudioBadgeClick) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ);
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            aVar3 = aVar;
            c6994q = c6994qI;
        } else {
            c6994qI.z0();
            if ((i10 & 1) == 0 || c6994qI.g0()) {
                aVar2 = O0.i.a.f14365a;
            } else {
                c6994qI.I();
                aVar2 = aVar;
            }
            c6994qI.Z();
            long jC = F3.m.c(C1874c.b(c6994qI).f16994d.f65136b);
            O1.c cVar = (O1.c) c6994qI.y(C5675o0.f67966h);
            C7036y c7036y = x10.f86332b;
            if (!O1.p.d(c7036y.f86422c) ? (iH0 = (int) cVar.H0(x10.f86331a.f86282b)) < 1 : (iH0 = (int) cVar.H0(c7036y.f86422c)) < 1) {
                iH0 = 1;
            }
            c6994qI.P(221723048);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new p506z0.A0(1);
                c6994qI.t(objA);
            }
            final InterfaceC6996r0 interfaceC6996r0 = (InterfaceC6996r0) objA;
            c6994qI.Y(false);
            boolean zIsEnhancedAudioEnabled = MediaPlaybackPreferences.getInstance().isEnhancedAudioEnabled();
            c6994qI.P(221727917);
            boolean z10 = (i11 & 896) == 256;
            Object objA2 = c6994qI.A();
            if (z10 || objA2 == c0912a) {
                if (num == null) {
                    objA2 = new O(false, false, false);
                } else {
                    boolean zA = AudioDeviceCapabilities.a(num, AudioCapability.DolbyAtmos);
                    boolean zA2 = AudioDeviceCapabilities.a(num, AudioCapability.Lossless);
                    boolean zA3 = AudioDeviceCapabilities.a(num, AudioCapability.HiResLossless);
                    objA2 = new O(zA, zA2 && !zA3, zA3);
                }
                c6994qI.t(objA2);
            }
            O o10 = (O) objA2;
            c6994qI.Y(false);
            boolean z11 = zIsEnhancedAudioEnabled && (o10.f19661a || o10.f19662b || o10.f19663c);
            boolean z12 = (str == null || str.length() == 0 || !z11) ? false : true;
            boolean z13 = z12 && interfaceC6996r0.p() == 1;
            int i12 = c7036y.f86420a;
            if (i12 == 5) {
                interfaceC0196e = C2057e.f18731a;
            } else if (i12 == 6) {
                interfaceC0196e = C2057e.f18732b;
            } else {
                interfaceC0196e = i12 == 3 ? C2057e.f18735e : C2057e.f18735e;
            }
            C2057e.InterfaceC0196e interfaceC0196e2 = interfaceC0196e;
            C2057e.c cVar2 = C2057e.f18735e;
            boolean z14 = z11;
            O0.i iVarW = C2062f1.w(C2062f1.e(aVar2, 1.0f), kotlin.jvm.internal.l.c(interfaceC0196e2, cVar2) ? O0.c.a.f14343e : O0.c.a.f14342d, 2);
            c6994qI.P(221755609);
            boolean zE = c6994qI.e(iH0);
            Object objA3 = c6994qI.A();
            if (zE || objA3 == c0912a) {
                objA3 = new p308oi.l() { // from class: Sb.G
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        p252m1.A coordinates = (p252m1.A) obj;
                        kotlin.jvm.internal.l.g(coordinates, "coordinates");
                        int iA = ((int) (coordinates.a() & 4294967295L)) / iH0;
                        if (iA < 1) {
                            iA = 1;
                        }
                        interfaceC6996r0.f(iA);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            O0.i iVarA = C5460n0.a(iVarW, (p308oi.l) objA3);
            H0.h hVarC = H0.i.c(607740357, true, new M(str, jC, x10, z12, z13, z14, o10, onAudioBadgeClick), c6994qI);
            c6994q = c6994qI;
            S.S.b(iVarA, interfaceC0196e2, cVar2, null, 0, 2, hVarC, c6994q, 1769856, 24);
            aVar3 = aVar2;
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(str, num, x10, onAudioBadgeClick, i10) { // from class: Sb.H

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f19529b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Integer f19530c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ p507z1.X f19531d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f19532e;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    p507z1.X x11 = this.f19531d;
                    p308oi.l lVar = this.f19532e;
                    N.c(this.f19528a, this.f19529b, this.f19530c, x11, lVar, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void d(O0.i iVar, final p507z1.X x10, final long j10, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        O0.i iVar2;
        int i12;
        p507z1.X x11;
        C6994q c6994q;
        final O0.i iVar3;
        C6994q c6994qI = interfaceC6988n.i(502137730);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            iVar2 = iVar;
        } else if ((i10 & 6) == 0) {
            iVar2 = iVar;
            i12 = (c6994qI.O(iVar2) ? 4 : 2) | i10;
        } else {
            iVar2 = iVar;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            x11 = x10;
            i12 |= c6994qI.O(x11) ? 32 : 16;
        } else {
            x11 = x10;
        }
        if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.f(j10) ? 256 : 128;
        }
        if ((i12 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
            iVar3 = iVar2;
        } else {
            O0.i iVar4 = i13 != 0 ? O0.i.a.f14365a : iVar2;
            c6994q = c6994qI;
            p446w0.S5.b(O1.q.s(c6994qI, R.string.collection_page_audio_badge_separator), iVar4, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x11, c6994q, ((i12 << 3) & 112) | (i12 & 896), (i12 << 18) & 29360128, 131064);
            iVar3 = iVar4;
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.J
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    p507z1.X x12 = x10;
                    long j11 = j10;
                    N.d(iVar3, x12, j11, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }
}
