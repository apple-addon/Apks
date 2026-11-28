package Vb;

import J3.C1366x;
import K.C1565w;
import Qj.InterfaceC1832g;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.O0;
import Sb.G1;
import Sb.V1;
import V0.AbstractC2555v;
import V0.C2558y;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.playback.BR;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import p202ja.C5143u0;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class F0 {
    /* JADX WARN: Code duplicated, block: B:61:0x0118 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x011a  */
    /* JADX WARN: Code duplicated, block: B:68:0x0133 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x0135  */
    /* JADX WARN: Code duplicated, block: B:72:0x014a  */
    /* JADX WARN: Code duplicated, block: B:74:0x014d  */
    /* JADX WARN: Code duplicated, block: B:75:0x015d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0172  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:87:0x020e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0240  */
    /* JADX WARN: Code duplicated, block: B:91:0x0258  */
    /* JADX WARN: Code duplicated, block: B:93:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:95:0x02da  */
    /* JADX WARN: Code duplicated, block: B:97:0x034c  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final O0.i iVar, final String str, final String str2, final Map map, final Map map2, p199j7.a aVar, final p308oi.l lVar, InterfaceC6988n interfaceC6988n, final int i10) {
        String str3;
        Artwork artwork;
        String url;
        Artwork artwork2;
        String bgColor;
        Artwork artwork3;
        Artwork artwork4;
        String bgColor2;
        C2558y c2558y;
        String video;
        O0.e eVar;
        o1.E.a aVar2;
        InterfaceC5563g.a.c cVar;
        InterfaceC5563g.a.e eVar2;
        InterfaceC5563g.a.b bVar;
        InterfaceC5563g.a.C0784a c0784a;
        InterfaceC5563g.a.d dVar;
        C2086q c2086q;
        InterfaceC5563g.a.c cVar2;
        InterfaceC5563g.a.d dVar2;
        p003a0.g gVar;
        boolean z10;
        boolean z11;
        boolean z12;
        final p199j7.a aVar3;
        C6994q c6994qI = interfaceC6988n.i(-1700900110);
        int i11 = i10 | (c6994qI.O(iVar) ? 4 : 2) | (c6994qI.O(str) ? 32 : 16) | (c6994qI.O(str2) ? 256 : 128) | (c6994qI.C(map) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(map2) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) | 196608 | (c6994qI.C(lVar) ? 1048576 : 524288);
        if ((i11 & 599187) == 599186 && c6994qI.j()) {
            c6994qI.I();
            aVar3 = aVar;
        } else {
            p199j7.a aVar4 = p199j7.a.SPECIFIC_RECTANGLE;
            E1 e10 = Rb.n.f17008c;
            EditorialVideo.Flavor flavor = ((p036bc.l) c6994qI.y(e10)).f35827m ? EditorialVideo.Flavor.WIDE_21x9 : EditorialVideo.Flavor.TALL_3x4;
            EditorialVideo editorialVideo = map2 != null ? (EditorialVideo) map2.get(flavor.getTitle()) : null;
            c6994qI.P(-2066057616);
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                C5143u0.f60961a.getClass();
                objA = C5143u0.l();
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            InterfaceC7000t0 interfaceC7000t0B = p333q3.b.b((InterfaceC1832g) objA, Boolean.TRUE, c6994qI, 48);
            if (!((Boolean) interfaceC7000t0B.getValue()).booleanValue() || editorialVideo == null) {
                if (map == null || (artwork2 = (Artwork) map.get(flavor.getFallbackArt().getTitle())) == null || (url = artwork2.getUrl()) == null) {
                    if (map == null || (artwork = (Artwork) map.get(flavor.getFallbackArt().getTitle())) == null) {
                        str3 = null;
                    } else {
                        url = artwork.getUrl();
                    }
                }
                if (!((Boolean) interfaceC7000t0B.getValue()).booleanValue() && editorialVideo != null) {
                    bgColor = editorialVideo.getPreviewFrameArtworkBGColor();
                } else if (map == null && (artwork4 = (Artwork) map.get(flavor.getFallbackArt().getTitle())) != null && (bgColor2 = artwork4.getBgColor()) != null) {
                    bgColor = bgColor2;
                } else if (map != null || (artwork3 = (Artwork) map.get(flavor.getFallbackArt().getTitle())) == null) {
                    bgColor = null;
                } else {
                    bgColor = artwork3.getBgColor();
                }
                if (bgColor != null) {
                    c2558y = new C2558y(F3.m.c(com.apple.android.music.utils.F.o(bgColor)));
                } else {
                    c2558y = null;
                }
                if (((Boolean) interfaceC7000t0B.getValue()).booleanValue() || editorialVideo == null) {
                    video = null;
                } else {
                    video = editorialVideo.getVideo();
                }
                E1 e11 = Rb.n.f17011f;
                O0.i iVarF = Kf.f.f(iVar, ((p036bc.f) c6994qI.y(e11)).f35684i);
                eVar = O0.c.a.f14346h;
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar, false);
                int iHashCode = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T = c6994qI.T();
                O0.i iVarC = O0.h.c(iVarF, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar2 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                cVar = InterfaceC5563g.a.f66771f;
                H1.c(interfaceC5434a0D, cVar, c6994qI);
                eVar2 = InterfaceC5563g.a.f66770e;
                H1.c(j0T, eVar2, c6994qI);
                Integer numValueOf = Integer.valueOf(iHashCode);
                bVar = InterfaceC5563g.a.f66772g;
                H1.a(c6994qI, numValueOf, bVar);
                c0784a = InterfaceC5563g.a.f66773h;
                H1.b(c6994qI, c0784a);
                dVar = InterfaceC5563g.a.f66769d;
                H1.c(iVarC, dVar, c6994qI);
                c2086q = C2086q.f18836a;
                G1.a(null, str3, null, ((p036bc.l) c6994qI.y(e10)).l, ((p036bc.f) c6994qI.y(e11)).f35684i, false, aVar4.a(), c2558y, null, null, 0, null, c6994qI, 0, 0, 3877);
                c6994qI.P(-1967080367);
                if (video != null) {
                    int i12 = i11 << 3;
                    int i13 = (i12 & 7168) | (i12 & 896) | 24576 | (i11 & 3670016);
                    dVar2 = dVar;
                    cVar2 = cVar;
                    gVar = null;
                    z10 = false;
                    V1.a(c2086q.b(), video, str, str2, "PosterItem", null, lVar, c6994qI, i13, 32);
                } else {
                    cVar2 = cVar;
                    dVar2 = dVar;
                    gVar = null;
                    z10 = false;
                }
                c6994qI.Y(z10);
                c6994qI.P(-1967067085);
                if (str != null) {
                    O0.i.a aVar5 = O0.i.a.f14365a;
                    O0.i iVarA = C1565w.a(C2062f1.e(C2062f1.f(aVar5, E1.M.f(c6994qI, R.dimen.super_hero_gradient_height)), 1.0f), AbstractC2555v.a.h(new Pair[]{new Pair(Float.valueOf(0.0f), new C2558y(C2558y.f23310h)), new Pair(Float.valueOf(0.5f), new C2558y(p411u1.a.a(c6994qI, R.color.black_alpha_30))), new Pair(Float.valueOf(1.0f), new C2558y(p411u1.a.a(c6994qI, R.color.black_alpha_40)))}, 0.0f, 0.0f, 14), gVar, 6);
                    InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(eVar, z10);
                    int iHashCode2 = Long.hashCode(c6994qI.f86140T);
                    p506z0.J0 j0T2 = c6994qI.T();
                    O0.i iVarC2 = O0.h.c(iVarA, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar2);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(interfaceC5434a0D2, cVar2, c6994qI);
                    H1.c(j0T2, eVar2, c6994qI);
                    C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
                    H1.c(iVarC2, dVar2, c6994qI);
                    z11 = true;
                    S5.b(str, O0.f(aVar5, G0.f23760a), C2558y.f23307e, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 2, false, 3, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35716t.d(c6994qI), c6994qI, (14 & (i11 >> 3)) | BR.textColorOverride, 24960, 109560);
                    c6994qI = c6994qI;
                    c6994qI.Y(true);
                    z12 = false;
                } else {
                    z11 = true;
                    z12 = z10;
                }
                c6994qI.Y(z12);
                c6994qI.Y(z11);
                aVar3 = aVar4;
            } else {
                url = editorialVideo.getPreviewFrameImageUrl();
            }
            str3 = url;
            if (!((Boolean) interfaceC7000t0B.getValue()).booleanValue()) {
                if (map == null) {
                    if (map != null) {
                        bgColor = null;
                    } else {
                        bgColor = null;
                    }
                } else if (map != null) {
                    bgColor = null;
                } else {
                    bgColor = null;
                }
            } else if (map == null) {
                if (map != null) {
                    bgColor = null;
                } else {
                    bgColor = null;
                }
            } else if (map != null) {
                bgColor = null;
            } else {
                bgColor = null;
            }
            if (bgColor != null) {
                c2558y = new C2558y(F3.m.c(com.apple.android.music.utils.F.o(bgColor)));
            } else {
                c2558y = null;
            }
            if (((Boolean) interfaceC7000t0B.getValue()).booleanValue()) {
                video = null;
            } else {
                video = null;
            }
            E1 e12 = Rb.n.f17011f;
            O0.i iVarF2 = Kf.f.f(iVar, ((p036bc.f) c6994qI.y(e12)).f35684i);
            eVar = O0.c.a.f14346h;
            InterfaceC5434a0 interfaceC5434a0D3 = C2076l.d(eVar, false);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T3 = c6994qI.T();
            O0.i iVarC3 = O0.h.c(iVarF2, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D3, cVar, c6994qI);
            eVar2 = InterfaceC5563g.a.f66770e;
            H1.c(j0T3, eVar2, c6994qI);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf2, bVar);
            c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC3, dVar, c6994qI);
            c2086q = C2086q.f18836a;
            G1.a(null, str3, null, ((p036bc.l) c6994qI.y(e10)).l, ((p036bc.f) c6994qI.y(e12)).f35684i, false, aVar4.a(), c2558y, null, null, 0, null, c6994qI, 0, 0, 3877);
            c6994qI.P(-1967080367);
            if (video != null) {
                int i14 = i11 << 3;
                int i15 = (i14 & 7168) | (i14 & 896) | 24576 | (i11 & 3670016);
                dVar2 = dVar;
                cVar2 = cVar;
                gVar = null;
                z10 = false;
                V1.a(c2086q.b(), video, str, str2, "PosterItem", null, lVar, c6994qI, i15, 32);
            } else {
                cVar2 = cVar;
                dVar2 = dVar;
                gVar = null;
                z10 = false;
            }
            c6994qI.Y(z10);
            c6994qI.P(-1967067085);
            if (str != null) {
                O0.i.a aVar6 = O0.i.a.f14365a;
                O0.i iVarA2 = C1565w.a(C2062f1.e(C2062f1.f(aVar6, E1.M.f(c6994qI, R.dimen.super_hero_gradient_height)), 1.0f), AbstractC2555v.a.h(new Pair[]{new Pair(Float.valueOf(0.0f), new C2558y(C2558y.f23310h)), new Pair(Float.valueOf(0.5f), new C2558y(p411u1.a.a(c6994qI, R.color.black_alpha_30))), new Pair(Float.valueOf(1.0f), new C2558y(p411u1.a.a(c6994qI, R.color.black_alpha_40)))}, 0.0f, 0.0f, 14), gVar, 6);
                InterfaceC5434a0 interfaceC5434a0D4 = C2076l.d(eVar, z10);
                int iHashCode4 = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T4 = c6994qI.T();
                O0.i iVarC4 = O0.h.c(iVarA2, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D4, cVar2, c6994qI);
                H1.c(j0T4, eVar2, c6994qI);
                C1366x.f(iHashCode4, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC4, dVar2, c6994qI);
                z11 = true;
                S5.b(str, O0.f(aVar6, G0.f23760a), C2558y.f23307e, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 2, false, 3, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35716t.d(c6994qI), c6994qI, (14 & (i11 >> 3)) | BR.textColorOverride, 24960, 109560);
                c6994qI = c6994qI;
                c6994qI.Y(true);
                z12 = false;
            } else {
                z11 = true;
                z12 = z10;
            }
            c6994qI.Y(z12);
            c6994qI.Y(z11);
            aVar3 = aVar4;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(str, str2, map, map2, aVar3, lVar, i10) { // from class: Vb.E0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f23750b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f23751c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Map f23752d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Map f23753e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ p199j7.a f23754f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f23755g;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    p199j7.a aVar7 = this.f23754f;
                    p308oi.l lVar2 = this.f23755g;
                    F0.a(this.f23749a, this.f23750b, this.f23751c, this.f23752d, this.f23753e, aVar7, lVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
