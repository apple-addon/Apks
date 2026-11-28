package p449Vb;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15493F;
import com.google.android.exoplayer2.C16311C;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import p089E1.C0953M;
import p112F3.C1255m;
import p195J3.C2533x;
import p212K.C3058w;
import p214K1.C3076h;
import p228Kf.C3300f;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p355Qj.InterfaceC4864g;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p389Sb.C5866G1;
import p389Sb.C5970V1;
import p438V0.AbstractC7014v;
import p438V0.C7017y;
import p539a0.C8364g;
import p568bc.C9921f;
import p568bc.C9922g;
import p568bc.C9927l;
import p709j7.EnumC19326a;
import p712ja.C19465u0;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p824q3.C21844b;
import p888u1.C23396a;
import p920w0.C23995S5;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Vb.F0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7096F0 {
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
    /* JADX INFO: renamed from: a */
    public static final void m9618a(final InterfaceC4280i interfaceC4280i, final String str, final String str2, final Map map, final Map map2, EnumC19326a enumC19326a, final InterfaceC21233l interfaceC21233l, InterfaceC25604n interfaceC25604n, final int i10) {
        String str3;
        Artwork artwork;
        String url;
        Artwork artwork2;
        String bgColor;
        Artwork artwork3;
        Artwork artwork4;
        String bgColor2;
        C7017y c7017y;
        String video;
        C4276e c4276e;
        C20956E.a aVar;
        InterfaceC21000g.a.c cVar;
        InterfaceC21000g.a.e eVar;
        InterfaceC21000g.a.b bVar;
        InterfaceC21000g.a.C26255a c26255a;
        InterfaceC21000g.a.d dVar;
        C5620q c5620q;
        InterfaceC21000g.a.c cVar2;
        InterfaceC21000g.a.d dVar2;
        C8364g c8364g;
        boolean z10;
        boolean z11;
        boolean z12;
        final EnumC19326a enumC19326a2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1700900110);
        int i11 = i10 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | (c25613qMo31819i.mo31809O(str) ? 32 : 16) | (c25613qMo31819i.mo31809O(str2) ? 256 : 128) | (c25613qMo31819i.mo31797C(map) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(map2) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | 196608 | (c25613qMo31819i.mo31797C(interfaceC21233l) ? 1048576 : 524288);
        if ((i11 & 599187) == 599186 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            enumC19326a2 = enumC19326a;
        } else {
            EnumC19326a enumC19326a3 = EnumC19326a.SPECIFIC_RECTANGLE;
            C25519E1 c25519e1 = C5068n.f17224c;
            EditorialVideo.Flavor flavor = ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36381m ? EditorialVideo.Flavor.WIDE_21x9 : EditorialVideo.Flavor.TALL_3x4;
            EditorialVideo editorialVideo = map2 != null ? (EditorialVideo) map2.get(flavor.getTitle()) : null;
            c25613qMo31819i.mo31810P(-2066057616);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                C19465u0.f62547a.getClass();
                objMo31795A = C19465u0.m25830l();
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC25623t0 interfaceC25623t0M28509b = C21844b.m28509b((InterfaceC4864g) objMo31795A, Boolean.TRUE, c25613qMo31819i, 48);
            if (!((Boolean) interfaceC25623t0M28509b.getValue()).booleanValue() || editorialVideo == null) {
                if (map == null || (artwork2 = (Artwork) map.get(flavor.getFallbackArt().getTitle())) == null || (url = artwork2.getUrl()) == null) {
                    if (map == null || (artwork = (Artwork) map.get(flavor.getFallbackArt().getTitle())) == null) {
                        str3 = null;
                    } else {
                        url = artwork.getUrl();
                    }
                }
                if (!((Boolean) interfaceC25623t0M28509b.getValue()).booleanValue() && editorialVideo != null) {
                    bgColor = editorialVideo.getPreviewFrameArtworkBGColor();
                } else if (map == null && (artwork4 = (Artwork) map.get(flavor.getFallbackArt().getTitle())) != null && (bgColor2 = artwork4.getBgColor()) != null) {
                    bgColor = bgColor2;
                } else if (map != null || (artwork3 = (Artwork) map.get(flavor.getFallbackArt().getTitle())) == null) {
                    bgColor = null;
                } else {
                    bgColor = artwork3.getBgColor();
                }
                if (bgColor != null) {
                    c7017y = new C7017y(C1255m.m2189c(C15493F.m19335o(bgColor)));
                } else {
                    c7017y = null;
                }
                if (((Boolean) interfaceC25623t0M28509b.getValue()).booleanValue() || editorialVideo == null) {
                    video = null;
                } else {
                    video = editorialVideo.getVideo();
                }
                C25519E1 c25519e2 = C5068n.f17227f;
                InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(interfaceC4280i, ((C9921f) c25613qMo31819i.mo31835y(c25519e2)).f36233i);
                c4276e = InterfaceC4274c.a.f14527h;
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
                int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM5179f, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                cVar = InterfaceC21000g.a.f68445f;
                C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
                eVar = InterfaceC21000g.a.f68444e;
                C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
                Integer numValueOf = Integer.valueOf(iHashCode);
                bVar = InterfaceC21000g.a.f68446g;
                C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
                c26255a = InterfaceC21000g.a.f68447h;
                C25528H1.m31691b(c25613qMo31819i, c26255a);
                dVar = InterfaceC21000g.a.f68443d;
                C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
                c5620q = C5620q.f19077a;
                C5866G1.m8330a(null, str3, null, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36380l, ((C9921f) c25613qMo31819i.mo31835y(c25519e2)).f36233i, false, enumC19326a3.m25649a(), c7017y, null, null, 0, null, c25613qMo31819i, 0, 0, 3877);
                c25613qMo31819i.mo31810P(-1967080367);
                if (video != null) {
                    int i12 = i11 << 3;
                    int i13 = (i12 & 7168) | (i12 & 896) | 24576 | (i11 & 3670016);
                    dVar2 = dVar;
                    cVar2 = cVar;
                    c8364g = null;
                    z10 = false;
                    C5970V1.m8369a(c5620q.m8229b(), video, str, str2, "PosterItem", null, interfaceC21233l, c25613qMo31819i, i13, 32);
                } else {
                    cVar2 = cVar;
                    dVar2 = dVar;
                    c8364g = null;
                    z10 = false;
                }
                c25613qMo31819i.m31917Y(z10);
                c25613qMo31819i.mo31810P(-1967067085);
                if (str != null) {
                    InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
                    InterfaceC4280i interfaceC4280iM4885a = C3058w.m4885a(C5589f1.m8194e(C5589f1.m8195f(aVar2, C0953M.m1665f(c25613qMo31819i, R.dimen.super_hero_gradient_height)), 1.0f), AbstractC7014v.a.m9465h(new Pair[]{new Pair(Float.valueOf(0.0f), new C7017y(C7017y.f23611h)), new Pair(Float.valueOf(0.5f), new C7017y(C23396a.m29690a(c25613qMo31819i, R.color.black_alpha_30))), new Pair(Float.valueOf(1.0f), new C7017y(C23396a.m29690a(c25613qMo31819i, R.color.black_alpha_40)))}, 0.0f, 0.0f, 14), c8364g, 6);
                    InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(c4276e, z10);
                    int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM4885a, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d2, cVar2, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
                    C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c2, dVar2, c25613qMo31819i);
                    z11 = true;
                    C23995S5.m30325b(str, C5550O0.m8148f(aVar2, C7098G0.f24068a), C7017y.f23608e, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 2, false, 3, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36266t.m24823d(c25613qMo31819i), c25613qMo31819i, (14 & (i11 >> 3)) | C13449BR.textColorOverride, 24960, 109560);
                    c25613qMo31819i = c25613qMo31819i;
                    c25613qMo31819i.m31917Y(true);
                    z12 = false;
                } else {
                    z11 = true;
                    z12 = z10;
                }
                c25613qMo31819i.m31917Y(z12);
                c25613qMo31819i.m31917Y(z11);
                enumC19326a2 = enumC19326a3;
            } else {
                url = editorialVideo.getPreviewFrameImageUrl();
            }
            str3 = url;
            if (!((Boolean) interfaceC25623t0M28509b.getValue()).booleanValue()) {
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
                c7017y = new C7017y(C1255m.m2189c(C15493F.m19335o(bgColor)));
            } else {
                c7017y = null;
            }
            if (((Boolean) interfaceC25623t0M28509b.getValue()).booleanValue()) {
                video = null;
            } else {
                video = null;
            }
            C25519E1 c25519e3 = C5068n.f17227f;
            InterfaceC4280i interfaceC4280iM5179f2 = C3300f.m5179f(interfaceC4280i, ((C9921f) c25613qMo31819i.mo31835y(c25519e3)).f36233i);
            c4276e = InterfaceC4274c.a.f14527h;
            InterfaceC20508a0 interfaceC20508a0M8225d3 = C5605l.m8225d(c4276e, false);
            int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM5179f2, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0M8225d3, cVar, c25613qMo31819i);
            eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613qMo31819i);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf2, bVar);
            c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613qMo31819i);
            c5620q = C5620q.f19077a;
            C5866G1.m8330a(null, str3, null, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36380l, ((C9921f) c25613qMo31819i.mo31835y(c25519e3)).f36233i, false, enumC19326a3.m25649a(), c7017y, null, null, 0, null, c25613qMo31819i, 0, 0, 3877);
            c25613qMo31819i.mo31810P(-1967080367);
            if (video != null) {
                int i14 = i11 << 3;
                int i15 = (i14 & 7168) | (i14 & 896) | 24576 | (i11 & 3670016);
                dVar2 = dVar;
                cVar2 = cVar;
                c8364g = null;
                z10 = false;
                C5970V1.m8369a(c5620q.m8229b(), video, str, str2, "PosterItem", null, interfaceC21233l, c25613qMo31819i, i15, 32);
            } else {
                cVar2 = cVar;
                dVar2 = dVar;
                c8364g = null;
                z10 = false;
            }
            c25613qMo31819i.m31917Y(z10);
            c25613qMo31819i.mo31810P(-1967067085);
            if (str != null) {
                InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
                InterfaceC4280i interfaceC4280iM4885a2 = C3058w.m4885a(C5589f1.m8194e(C5589f1.m8195f(aVar3, C0953M.m1665f(c25613qMo31819i, R.dimen.super_hero_gradient_height)), 1.0f), AbstractC7014v.a.m9465h(new Pair[]{new Pair(Float.valueOf(0.0f), new C7017y(C7017y.f23611h)), new Pair(Float.valueOf(0.5f), new C7017y(C23396a.m29690a(c25613qMo31819i, R.color.black_alpha_30))), new Pair(Float.valueOf(1.0f), new C7017y(C23396a.m29690a(c25613qMo31819i, R.color.black_alpha_40)))}, 0.0f, 0.0f, 14), c8364g, 6);
                InterfaceC20508a0 interfaceC20508a0M8225d4 = C5605l.m8225d(c4276e, z10);
                int iHashCode4 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM4885a2, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d4, cVar2, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T4, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode4, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c4, dVar2, c25613qMo31819i);
                z11 = true;
                C23995S5.m30325b(str, C5550O0.m8148f(aVar3, C7098G0.f24068a), C7017y.f23608e, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 2, false, 3, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36266t.m24823d(c25613qMo31819i), c25613qMo31819i, (14 & (i11 >> 3)) | C13449BR.textColorOverride, 24960, 109560);
                c25613qMo31819i = c25613qMo31819i;
                c25613qMo31819i.m31917Y(true);
                z12 = false;
            } else {
                z11 = true;
                z12 = z10;
            }
            c25613qMo31819i.m31917Y(z12);
            c25613qMo31819i.m31917Y(z11);
            enumC19326a2 = enumC19326a3;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, str2, map, map2, enumC19326a2, interfaceC21233l, i10) { // from class: Vb.E0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f24058b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ String f24059c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ Map f24060d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Map f24061e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ EnumC19326a f24062f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ InterfaceC21233l f24063g;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    EnumC19326a enumC19326a4 = this.f24062f;
                    InterfaceC21233l interfaceC21233l2 = this.f24063g;
                    C7096F0.m9618a(this.f24057a, this.f24058b, this.f24059c, this.f24060d, this.f24061e, enumC19326a4, interfaceC21233l2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
