package Vb;

import Rb.C1872a;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.O0;
import S.Y0;
import Sb.C2214i5;
import V0.C2558y;
import android.graphics.Color;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.C4170q0;
import kotlin.Unit;
import p268mh.C5525w;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: renamed from: Vb.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2576h {
    public static final void a(final MediaEntity mediaEntity, final O0.i iVar, final String str, final String str2, final C2214i5 c2214i5, final C5525w c5525w, final p308oi.l lVar, final G5.f fVar, InterfaceC6988n interfaceC6988n, final int i10) {
        MediaEntity mediaEntity2;
        int i11;
        String str3;
        String str4;
        C2214i5 c2214i6;
        p308oi.l lVar2;
        G5.f fVar2;
        C6994q c6994qI = interfaceC6988n.i(455869497);
        if ((i10 & 6) == 0) {
            mediaEntity2 = mediaEntity;
            i11 = (c6994qI.C(mediaEntity2) ? 4 : 2) | i10;
        } else {
            mediaEntity2 = mediaEntity;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(iVar) ? 32 : 16;
        }
        int i12 = i11 | BR.showDescription;
        if ((i10 & 3072) == 0) {
            str3 = str;
            i12 |= c6994qI.O(str3) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            str3 = str;
        }
        if ((i10 & 24576) == 0) {
            str4 = str2;
            i12 |= c6994qI.O(str4) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        } else {
            str4 = str2;
        }
        if ((196608 & i10) == 0) {
            c2214i6 = c2214i5;
            i12 |= c6994qI.O(c2214i6) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        } else {
            c2214i6 = c2214i5;
        }
        if ((1572864 & i10) == 0) {
            i12 |= c6994qI.O(c5525w) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            lVar2 = lVar;
            i12 |= c6994qI.C(lVar2) ? 8388608 : 4194304;
        } else {
            lVar2 = lVar;
        }
        if ((100663296 & i10) == 0) {
            fVar2 = fVar;
            i12 |= c6994qI.C(fVar2) ? 67108864 : 33554432;
        } else {
            fVar2 = fVar;
        }
        if ((i12 & 38347923) == 38347922 && c6994qI.j()) {
            c6994qI.I();
        } else {
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            String title = mediaEntity2.getTitle();
            if (title == null) {
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    final String str5 = str3;
                    final String str6 = str4;
                    final C2214i5 c2214i7 = c2214i6;
                    final p308oi.l lVar3 = lVar2;
                    final G5.f fVar3 = fVar2;
                    s0A0.f85921d = new p308oi.p() { // from class: Vb.d
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                            MediaEntity mediaEntity3 = mediaEntity;
                            C5525w c5525w2 = c5525w;
                            p308oi.l lVar4 = lVar3;
                            G5.f fVar4 = fVar3;
                            C2576h.a(mediaEntity3, iVar, str5, str6, c2214i7, c5525w2, lVar4, fVar4, (InterfaceC6988n) obj, iM);
                            return Unit.f62964a;
                        }
                    };
                    return;
                }
                return;
            }
            String imageUrl = mediaEntity.getImageUrl();
            float imageAspectRatio = mediaEntity.getImageAspectRatio();
            boolean zIsVideo = mediaEntity.isVideo();
            boolean z10 = imageAspectRatio > 0.0f && Math.abs(imageAspectRatio - 1.0f) > 0.01f;
            boolean zIsFavorite = mediaEntity.isFavorite();
            boolean zIsExplicit = mediaEntity.isExplicit();
            int iC = C4170q0.c(mediaEntity);
            boolean zD = Rb.I.d(c6994qI);
            String artworkBGColor = mediaEntity.getArtworkBGColor();
            C2558y c2558y = artworkBGColor != null ? new C2558y(F3.m.c(com.apple.android.music.utils.F.o(artworkBGColor))) : null;
            O0.i iVarH = O0.h(O0.h(C2062f1.e(iVar, 1.0f), 0.0f, C2578i.f23941a, 1), ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b, 0.0f, 2);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14348j, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarH, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            p003a0.g gVar = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35685j;
            long jA = C1872a.a(C2558y.f23304b, c6994qI, 0);
            c6994qI.P(1996014164);
            boolean zF = c6994qI.f(jA);
            Object objA = c6994qI.A();
            if (zF || objA == c0912a) {
                int iL = F3.m.L(F3.m.A(C2558y.b(C2558y.f23307e, 0.04f), jA));
                com.apple.android.music.utils.F f10 = com.apple.android.music.utils.F.f51085a;
                float[] fArr = new float[3];
                Color.colorToHSV(iL, fArr);
                fArr[1] = fArr[1] * 0.4f;
                objA = new C2558y(F3.m.c(Color.HSVToColor(fArr)));
                c6994qI.t(objA);
            }
            long j10 = ((C2558y) objA).f23313a;
            c6994qI.Y(false);
            c6994qI.P(1996026438);
            boolean zF2 = c6994qI.f(j10);
            Object objA2 = c6994qI.A();
            if (zF2 || objA2 == c0912a) {
                long j11 = C2558y.f23311i;
                objA2 = new p446w0.N(j10, j11, j10, j11);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            p446w0.T.a(K.E.a(C2578i.f23944d, C2578i.f23945e, C2062f1.f(O0.i.a.f14365a, C2578i.f23942b), gVar), gVar, (p446w0.N) objA2, null, null, H0.i.c(38239887, true, new C2574g(gVar, c5525w, z10, imageAspectRatio, imageUrl, c2558y, zIsVideo, iC, c2214i5, zD, lVar, mediaEntity, fVar, str, title, zIsFavorite, zIsExplicit, str2), c6994qI), c6994qI, 196608, 24);
            c6994qI.Y(true);
        }
        S0 s0A1 = c6994qI.a0();
        if (s0A1 != null) {
            s0A1.f85921d = new p308oi.p() { // from class: Vb.e
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    MediaEntity mediaEntity3 = mediaEntity;
                    C5525w c5525w2 = c5525w;
                    p308oi.l lVar4 = lVar;
                    G5.f fVar4 = fVar;
                    C2576h.a(mediaEntity3, iVar, str, str2, c2214i5, c5525w2, lVar4, fVar4, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
