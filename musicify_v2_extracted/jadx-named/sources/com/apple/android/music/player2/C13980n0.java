package com.apple.android.music.player2;

import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bb.C9908b;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import p116F7.C1320c;
import p170I.C2042A0;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5550O0;
import p568bc.C9927l;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p865s3.AbstractC23015a;
import p876t3.C23264a;
import p876t3.C23265b;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.player2.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13980n0 {
    /* JADX INFO: renamed from: a */
    public static final void m17553a(final boolean z10, final long j10, final long j11, InterfaceC25604n interfaceC25604n, final int i10) {
        InterfaceC4280i.a aVar;
        InterfaceC25604n.a.C26305a c26305a;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1024698956);
        int i11 = (i10 & 6) == 0 ? (c25613qMo31819i.mo31813c(z10) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31816f(j10) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31816f(j11) ? 256 : 128;
        }
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC9169g0 interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            FullScreenVideoViewModel fullScreenVideoViewModel = (FullScreenVideoViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(FullScreenVideoViewModel.class), interfaceC9169g0M29555a, interfaceC9169g0M29555a instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, c25613qMo31819i);
            List<MediaPlayerTrackInfo> languageTracks = fullScreenVideoViewModel.getLanguageTracks();
            boolean z11 = languageTracks == null || languageTracks.isEmpty();
            List<MediaPlayerTrackInfo> subtitleTracks = fullScreenVideoViewModel.getSubtitleTracks();
            boolean z12 = subtitleTracks == null || subtitleTracks.isEmpty();
            c25613qMo31819i.mo31810P(-2050279056);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a2 = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a2) {
                InterfaceC18961a<EnumC13977m> interfaceC18961aM17551a = EnumC13977m.m17551a();
                ArrayList arrayList = new ArrayList();
                for (EnumC13977m enumC13977m : interfaceC18961aM17551a) {
                    if (enumC13977m != EnumC13977m.OVERFLOW) {
                        arrayList.add(enumC13977m);
                    }
                }
                objMo31795A = Integer.valueOf(arrayList.size());
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            int iIntValue = ((Number) objMo31795A).intValue();
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            if (z10 || iIntValue <= 2) {
                c25613qMo31819i.mo31810P(866136094);
                c25613qMo31819i.mo31810P(-2050270610);
                if (z11) {
                    aVar = aVar2;
                    c26305a = c26305a2;
                } else {
                    EnumC13977m enumC13977m2 = EnumC13977m.LANGUAGES;
                    int iM17552e = enumC13977m2.m17552e();
                    float f10 = C13935H.f48542a;
                    C13935H.a aVarM17544a = C13935H.m17544a(C13982o0.f48731a, 0.0f, j10, 0L, c25613qMo31819i, 58);
                    String strM6520s = C4303q.m6520s(c25613qMo31819i, enumC13977m2.getTitle());
                    InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(aVar2, ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36363B, 0.0f, 0.0f, 0.0f, 14);
                    aVar = aVar2;
                    c25613qMo31819i.mo31810P(-2050251352);
                    boolean zMo31797C = c25613qMo31819i.mo31797C(fullScreenVideoViewModel);
                    Object objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (zMo31797C || objMo31795A2 == c26305a2) {
                        objMo31795A2 = new C1320c(fullScreenVideoViewModel, 5);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    c25613qMo31819i.m31917Y(false);
                    c26305a = c26305a2;
                    C13934G.m17541a(interfaceC4280iM8152j, iM17552e, aVarM17544a, (InterfaceC21222a) objMo31795A2, false, strM6520s, c25613qMo31819i, 48, 16);
                }
                c25613qMo31819i.m31917Y(false);
                if (!z12) {
                    EnumC13977m enumC13977m3 = EnumC13977m.SUBTITLES;
                    int iM17552e2 = enumC13977m3.m17552e();
                    float f11 = C13935H.f48542a;
                    C13935H.a aVarM17544a2 = C13935H.m17544a(C13982o0.f48732b, 0.0f, j10, 0L, c25613qMo31819i, 58);
                    String strM6520s2 = C4303q.m6520s(c25613qMo31819i, enumC13977m3.getTitle());
                    InterfaceC4280i interfaceC4280iM8152j2 = C5550O0.m8152j(aVar, ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36363B, 0.0f, 0.0f, 0.0f, 14);
                    c25613qMo31819i.mo31810P(-2050225560);
                    boolean zMo31797C2 = c25613qMo31819i.mo31797C(fullScreenVideoViewModel);
                    Object objMo31795A3 = c25613qMo31819i.mo31795A();
                    if (zMo31797C2 || objMo31795A3 == c26305a) {
                        objMo31795A3 = new C2042A0(fullScreenVideoViewModel, 10);
                        c25613qMo31819i.mo31830t(objMo31795A3);
                    }
                    c25613qMo31819i.m31917Y(false);
                    C13934G.m17541a(interfaceC4280iM8152j2, iM17552e2, aVarM17544a2, (InterfaceC21222a) objMo31795A3, false, strM6520s2, c25613qMo31819i, 48, 16);
                }
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(867718799);
                EnumC13977m enumC13977m4 = EnumC13977m.OVERFLOW;
                int iM17552e3 = enumC13977m4.m17552e();
                float f12 = C13935H.f48542a;
                C13935H.a aVarM17544a3 = C13935H.m17544a(C13982o0.f48733c, 0.0f, j10, j11, c25613qMo31819i, 50);
                String strM6520s3 = C4303q.m6520s(c25613qMo31819i, enumC13977m4.getTitle());
                boolean z13 = (z11 || z12) ? false : true;
                InterfaceC4280i interfaceC4280iM8152j3 = C5550O0.m8152j(aVar2, ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36363B, 0.0f, 0.0f, 0.0f, 14);
                c25613qMo31819i.mo31810P(-2050197989);
                boolean zMo31797C3 = c25613qMo31819i.mo31797C(fullScreenVideoViewModel);
                Object objMo31795A4 = c25613qMo31819i.mo31795A();
                if (zMo31797C3 || objMo31795A4 == c26305a2) {
                    objMo31795A4 = new C9908b(fullScreenVideoViewModel, 1);
                    c25613qMo31819i.mo31830t(objMo31795A4);
                }
                c25613qMo31819i.m31917Y(false);
                C13934G.m17541a(interfaceC4280iM8152j3, iM17552e3, aVarM17544a3, (InterfaceC21222a) objMo31795A4, z13, strM6520s3, c25613qMo31819i, 48, 0);
                c25613qMo31819i.m31917Y(false);
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.player2.m0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    C13980n0.m17553a(z10, j10, j11, (InterfaceC25604n) obj, C13017o.m16738m(i10 | 1));
                    return Unit.f64582a;
                }
            };
        }
    }
}
