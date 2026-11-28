package p449Vb;

import android.graphics.Color;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.C15582q0;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import mh.C20704w;
import p112F3.C1255m;
import p135G5.C1550f;
import p151H0.C1853i;
import p212K.C2949E;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5054I;
import p368Rb.C5055a;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p389Sb.C6072i5;
import p438V0.C7017y;
import p539a0.C8364g;
import p568bc.C9921f;
import p568bc.C9927l;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p920w0.C23955N;
import p920w0.C23996T;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Vb.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7135h {
    /* JADX INFO: renamed from: a */
    public static final void m9632a(final MediaEntity mediaEntity, final InterfaceC4280i interfaceC4280i, final String str, final String str2, final C6072i5 c6072i5, final C20704w c20704w, final InterfaceC21233l interfaceC21233l, final C1550f c1550f, InterfaceC25604n interfaceC25604n, final int i10) {
        MediaEntity mediaEntity2;
        int i11;
        String str3;
        String str4;
        C6072i5 c6072i6;
        InterfaceC21233l interfaceC21233l2;
        C1550f c1550f2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(455869497);
        if ((i10 & 6) == 0) {
            mediaEntity2 = mediaEntity;
            i11 = (c25613qMo31819i.mo31797C(mediaEntity2) ? 4 : 2) | i10;
        } else {
            mediaEntity2 = mediaEntity;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16;
        }
        int i12 = i11 | C13449BR.showDescription;
        if ((i10 & 3072) == 0) {
            str3 = str;
            i12 |= c25613qMo31819i.mo31809O(str3) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            str3 = str;
        }
        if ((i10 & 24576) == 0) {
            str4 = str2;
            i12 |= c25613qMo31819i.mo31809O(str4) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        } else {
            str4 = str2;
        }
        if ((196608 & i10) == 0) {
            c6072i6 = c6072i5;
            i12 |= c25613qMo31819i.mo31809O(c6072i6) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        } else {
            c6072i6 = c6072i5;
        }
        if ((1572864 & i10) == 0) {
            i12 |= c25613qMo31819i.mo31809O(c20704w) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            interfaceC21233l2 = interfaceC21233l;
            i12 |= c25613qMo31819i.mo31797C(interfaceC21233l2) ? 8388608 : 4194304;
        } else {
            interfaceC21233l2 = interfaceC21233l;
        }
        if ((100663296 & i10) == 0) {
            c1550f2 = c1550f;
            i12 |= c25613qMo31819i.mo31797C(c1550f2) ? 67108864 : 33554432;
        } else {
            c1550f2 = c1550f;
        }
        if ((i12 & 38347923) == 38347922 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            String title = mediaEntity2.getTitle();
            if (title == null) {
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    final String str5 = str3;
                    final String str6 = str4;
                    final C6072i5 c6072i7 = c6072i6;
                    final InterfaceC21233l interfaceC21233l3 = interfaceC21233l2;
                    final C1550f c1550f3 = c1550f2;
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Vb.d
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            MediaEntity mediaEntity3 = mediaEntity;
                            C20704w c20704w2 = c20704w;
                            InterfaceC21233l interfaceC21233l4 = interfaceC21233l3;
                            C1550f c1550f4 = c1550f3;
                            C7135h.m9632a(mediaEntity3, interfaceC4280i, str5, str6, c6072i7, c20704w2, interfaceC21233l4, c1550f4, (InterfaceC25604n) obj, iM16738m);
                            return Unit.f64582a;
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
            int iM19468c = C15582q0.m19468c(mediaEntity);
            boolean zM7348d = C5054I.m7348d(c25613qMo31819i);
            String artworkBGColor = mediaEntity.getArtworkBGColor();
            C7017y c7017y = artworkBGColor != null ? new C7017y(C1255m.m2189c(C15493F.m19335o(artworkBGColor))) : null;
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C5550O0.m8150h(C5589f1.m8194e(interfaceC4280i, 1.0f), 0.0f, C7137i.f24254a, 1), ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 2);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14529j, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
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
            C8364g c8364g = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36234j;
            long jM7350a = C5055a.m7350a(C7017y.f23605b, c25613qMo31819i, 0);
            c25613qMo31819i.mo31810P(1996014164);
            boolean zMo31816f = c25613qMo31819i.mo31816f(jM7350a);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31816f || objMo31795A == c26305a) {
                int iM2187L = C1255m.m2187L(C1255m.m2176A(C7017y.m9469b(C7017y.f23608e, 0.04f), jM7350a));
                C15493F c15493f = C15493F.f52463a;
                float[] fArr = new float[3];
                Color.colorToHSV(iM2187L, fArr);
                fArr[1] = fArr[1] * 0.4f;
                objMo31795A = new C7017y(C1255m.m2189c(Color.HSVToColor(fArr)));
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            long j10 = ((C7017y) objMo31795A).f23614a;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(1996026438);
            boolean zMo31816f2 = c25613qMo31819i.mo31816f(j10);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31816f2 || objMo31795A2 == c26305a) {
                long j11 = C7017y.f23612i;
                objMo31795A2 = new C23955N(j10, j11, j10, j11);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C23996T.m30327a(C2949E.m4782a(C7137i.f24257d, C7137i.f24258e, C5589f1.m8195f(InterfaceC4280i.a.f14547a, C7137i.f24255b), c8364g), c8364g, (C23955N) objMo31795A2, null, null, C1853i.m3073c(38239887, true, new C7133g(c8364g, c20704w, z10, imageAspectRatio, imageUrl, c7017y, zIsVideo, iM19468c, c6072i5, zM7348d, interfaceC21233l, mediaEntity, c1550f, str, title, zIsFavorite, zIsExplicit, str2), c25613qMo31819i), c25613qMo31819i, 196608, 24);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a1 != null) {
            c25550s0M31919a1.f87827d = new InterfaceC21237p() { // from class: Vb.e
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    MediaEntity mediaEntity3 = mediaEntity;
                    C20704w c20704w2 = c20704w;
                    InterfaceC21233l interfaceC21233l4 = interfaceC21233l;
                    C1550f c1550f4 = c1550f;
                    C7135h.m9632a(mediaEntity3, interfaceC4280i, str, str2, c6072i5, c20704w2, interfaceC21233l4, c1550f4, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
