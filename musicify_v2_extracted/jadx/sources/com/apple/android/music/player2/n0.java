package com.apple.android.music.player2;

import F7.C1124c;
import S.O0;
import androidx.lifecycle.InterfaceC2919q;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class n0 {
    public static final void a(final boolean z10, final long j10, final long j11, InterfaceC6988n interfaceC6988n, final int i10) {
        O0.i.a aVar;
        InterfaceC6988n.a.C0912a c0912a;
        C6994q c6994qI = interfaceC6988n.i(1024698956);
        int i11 = (i10 & 6) == 0 ? (c6994qI.c(z10) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.f(j10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.f(j11) ? 256 : 128;
        }
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            androidx.lifecycle.g0 g0VarA = p393t3.a.a(c6994qI);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            FullScreenVideoViewModel fullScreenVideoViewModel = (FullScreenVideoViewModel) p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(FullScreenVideoViewModel.class), g0VarA, g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, c6994qI);
            List<MediaPlayerTrackInfo> languageTracks = fullScreenVideoViewModel.getLanguageTracks();
            boolean z11 = languageTracks == null || languageTracks.isEmpty();
            List<MediaPlayerTrackInfo> subtitleTracks = fullScreenVideoViewModel.getSubtitleTracks();
            boolean z12 = subtitleTracks == null || subtitleTracks.isEmpty();
            c6994qI.P(-2050279056);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a2 = InterfaceC6988n.a.f86081a;
            if (objA == c0912a2) {
                p169hi.a<EnumC3996m> aVarA = EnumC3996m.a();
                ArrayList arrayList = new ArrayList();
                for (EnumC3996m enumC3996m : aVarA) {
                    if (enumC3996m != EnumC3996m.OVERFLOW) {
                        arrayList.add(enumC3996m);
                    }
                }
                objA = Integer.valueOf(arrayList.size());
                c6994qI.t(objA);
            }
            int iIntValue = ((Number) objA).intValue();
            c6994qI.Y(false);
            O0.i.a aVar2 = O0.i.a.f14365a;
            if (z10 || iIntValue <= 2) {
                c6994qI.P(866136094);
                c6994qI.P(-2050270610);
                if (z11) {
                    aVar = aVar2;
                    c0912a = c0912a2;
                } else {
                    EnumC3996m enumC3996m2 = EnumC3996m.LANGUAGES;
                    int iE = enumC3996m2.e();
                    float f10 = H.f47262a;
                    H.a aVarA2 = H.a(o0.f47445a, 0.0f, j10, 0L, c6994qI, 58);
                    String strS = O1.q.s(c6994qI, enumC3996m2.getTitle());
                    O0.i iVarJ = O0.j(aVar2, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35810B, 0.0f, 0.0f, 0.0f, 14);
                    aVar = aVar2;
                    c6994qI.P(-2050251352);
                    boolean zC = c6994qI.C(fullScreenVideoViewModel);
                    Object objA2 = c6994qI.A();
                    if (zC || objA2 == c0912a2) {
                        objA2 = new C1124c(fullScreenVideoViewModel, 5);
                        c6994qI.t(objA2);
                    }
                    c6994qI.Y(false);
                    c0912a = c0912a2;
                    G.a(iVarJ, iE, aVarA2, (p308oi.a) objA2, false, strS, c6994qI, 48, 16);
                }
                c6994qI.Y(false);
                if (!z12) {
                    EnumC3996m enumC3996m3 = EnumC3996m.SUBTITLES;
                    int iE2 = enumC3996m3.e();
                    float f11 = H.f47262a;
                    H.a aVarA3 = H.a(o0.f47446b, 0.0f, j10, 0L, c6994qI, 58);
                    String strS2 = O1.q.s(c6994qI, enumC3996m3.getTitle());
                    O0.i iVarJ2 = O0.j(aVar, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35810B, 0.0f, 0.0f, 0.0f, 14);
                    c6994qI.P(-2050225560);
                    boolean zC2 = c6994qI.C(fullScreenVideoViewModel);
                    Object objA3 = c6994qI.A();
                    if (zC2 || objA3 == c0912a) {
                        objA3 = new I.A0(fullScreenVideoViewModel, 10);
                        c6994qI.t(objA3);
                    }
                    c6994qI.Y(false);
                    G.a(iVarJ2, iE2, aVarA3, (p308oi.a) objA3, false, strS2, c6994qI, 48, 16);
                }
                c6994qI.Y(false);
            } else {
                c6994qI.P(867718799);
                EnumC3996m enumC3996m4 = EnumC3996m.OVERFLOW;
                int iE3 = enumC3996m4.e();
                float f12 = H.f47262a;
                H.a aVarA4 = H.a(o0.f47447c, 0.0f, j10, j11, c6994qI, 50);
                String strS3 = O1.q.s(c6994qI, enumC3996m4.getTitle());
                boolean z13 = (z11 || z12) ? false : true;
                O0.i iVarJ3 = O0.j(aVar2, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35810B, 0.0f, 0.0f, 0.0f, 14);
                c6994qI.P(-2050197989);
                boolean zC3 = c6994qI.C(fullScreenVideoViewModel);
                Object objA4 = c6994qI.A();
                if (zC3 || objA4 == c0912a2) {
                    objA4 = new p035bb.b(fullScreenVideoViewModel, 1);
                    c6994qI.t(objA4);
                }
                c6994qI.Y(false);
                G.a(iVarJ3, iE3, aVarA4, (p308oi.a) objA4, z13, strS3, c6994qI, 48, 0);
                c6994qI.Y(false);
            }
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.player2.m0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    n0.a(z10, j10, j11, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
                    return Unit.f62964a;
                }
            };
        }
    }
}
