package p731k8;

import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p212K.C3018i1;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p568bc.C9927l;
import p710j8.C19327A;
import p710j8.C19328B;
import p710j8.C19329C;
import p710j8.C19361x;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: k8.z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19858z0 {
    /* JADX WARN: Code duplicated, block: B:64:0x016d  */
    /* JADX INFO: renamed from: a */
    public static final void m26332a(final InterfaceC21233l onDatesUpdated, final InterfaceC21233l onGenresUpdated, final C19329C c19329c, final C19361x c19361x, final Set genreFilterState, final MediaEntity[] mediaEntityArr, final InterfaceC25623t0 showDateBottomSheetState, final InterfaceC21222a showGenresBottomSheet, final InterfaceC21222a dismissGenresBottomSheet, final InterfaceC21222a onShowLocationPicker, final InterfaceC21233l onPositioned, InterfaceC25604n interfaceC25604n, final int i10) {
        boolean z10;
        C19328B c19328b;
        C19981l.m26525g(onDatesUpdated, "onDatesUpdated");
        C19981l.m26525g(onGenresUpdated, "onGenresUpdated");
        C19981l.m26525g(genreFilterState, "genreFilterState");
        C19981l.m26525g(showDateBottomSheetState, "showDateBottomSheetState");
        C19981l.m26525g(showGenresBottomSheet, "showGenresBottomSheet");
        C19981l.m26525g(dismissGenresBottomSheet, "dismissGenresBottomSheet");
        C19981l.m26525g(onShowLocationPicker, "onShowLocationPicker");
        C19981l.m26525g(onPositioned, "onPositioned");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(153539680);
        int i11 = i10 | (c25613qMo31819i.mo31797C(onDatesUpdated) ? 4 : 2) | (c25613qMo31819i.mo31797C(onGenresUpdated) ? 32 : 16) | (c25613qMo31819i.mo31809O(c19329c) ? 256 : 128) | (c25613qMo31819i.mo31809O(c19361x) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(genreFilterState) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31797C(mediaEntityArr) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31809O(showDateBottomSheetState) ? 1048576 : 524288) | (c25613qMo31819i.mo31797C(showGenresBottomSheet) ? 8388608 : 4194304) | (c25613qMo31819i.mo31797C(dismissGenresBottomSheet) ? 67108864 : 33554432) | (c25613qMo31819i.mo31797C(onShowLocationPicker) ? 536870912 : 268435456);
        if ((i11 & 306783379) == 306783378 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            boolean z11 = c19329c != null;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(aVar, "concert_hub_filter_row", c25613qMo31819i);
            C25519E1 c25519e1 = C5068n.f17224c;
            InterfaceC4280i interfaceC4280iM4848a = C3018i1.m4848a(C5550O0.m8152j(interfaceC4280iM19296b, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36370b, 0.0f, 0.0f, C19693A0.f63505a, 6), C3018i1.m4849b(c25613qMo31819i), 14);
            C5584e.k kVar = C5584e.f18972a;
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.m8186g(C19693A0.f63506b), InterfaceC4274c.a.f14530k, c25613qMo31819i, 54);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4848a, c25613qMo31819i);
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
            if (z11) {
                if ((c19329c == null || (c19328b = c19329c.f61815a) == null) ? false : c19328b.f61813c) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            String strM6520s = c19329c != null ? c19329c.f61817c : null;
            c25613qMo31819i.mo31810P(-505047721);
            if (strM6520s == null) {
                strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.location);
            }
            c25613qMo31819i.m31917Y(false);
            C19783d1.m26305a(strM6520s, z11, onShowLocationPicker, z10, onPositioned, c25613qMo31819i, ((i11 >> 21) & 896) | 24576);
            Integer num = c19361x != null ? c19361x.f61926b : null;
            c25613qMo31819i.mo31810P(-505035150);
            String strM6520s2 = num == null ? null : C4303q.m6520s(c25613qMo31819i, num.intValue());
            c25613qMo31819i.m31917Y(false);
            if (strM6520s2 == null) {
                strM6520s2 = c19361x != null ? c19361x.f61927c : null;
            }
            c25613qMo31819i.mo31810P(-505035827);
            if (strM6520s2 == null) {
                strM6520s2 = C4303q.m6520s(c25613qMo31819i, R.string.dates);
            }
            c25613qMo31819i.m31917Y(false);
            String str = strM6520s2;
            boolean z12 = z11;
            C19828p0.m26322d(showDateBottomSheetState, str, z12, onDatesUpdated, c19361x, c25613qMo31819i, ((i11 >> 18) & 14) | ((i11 << 9) & 7168) | ((i11 << 3) & 57344));
            C19327A c19327a = (C19327A) C10083v.m14447c0(genreFilterState);
            String strM6520s3 = c19327a != null ? c19327a.f61810b : null;
            Set set = genreFilterState;
            if (set.size() > 1) {
                strM6520s3 = strM6520s3 + " +" + (set.size() - 1);
            }
            c25613qMo31819i.mo31810P(-505025350);
            if (strM6520s3 == null) {
                strM6520s3 = C4303q.m6520s(c25613qMo31819i, R.string.genres);
            }
            c25613qMo31819i.m31917Y(false);
            int i12 = i11 >> 6;
            C19729M0.m26282a(strM6520s3, z12, genreFilterState, onGenresUpdated, mediaEntityArr, showGenresBottomSheet, dismissGenresBottomSheet, c25613qMo31819i, (i12 & 3670016) | (i12 & 896) | ((i11 << 6) & 7168) | ((i11 >> 3) & 57344) | (458752 & i12));
            c25613qMo31819i = c25613qMo31819i;
            C0953M.m1662c(C5589f1.m8208s(aVar, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36370b), c25613qMo31819i);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(onGenresUpdated, c19329c, c19361x, genreFilterState, mediaEntityArr, showDateBottomSheetState, showGenresBottomSheet, dismissGenresBottomSheet, onShowLocationPicker, onPositioned, i10) { // from class: k8.y0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC21233l f64176b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C19329C f64177c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C19361x f64178d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Set f64179e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ MediaEntity[] f64180f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ InterfaceC25623t0 f64181g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ InterfaceC21222a f64182h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ InterfaceC21222a f64183j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ InterfaceC21222a f64184k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ InterfaceC21233l f64185l;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21222a interfaceC21222a = this.f64184k;
                    InterfaceC21233l interfaceC21233l = this.f64185l;
                    C19858z0.m26332a(this.f64175a, this.f64176b, this.f64177c, this.f64178d, this.f64179e, this.f64180f, this.f64181g, this.f64182h, this.f64183j, interfaceC21222a, interfaceC21233l, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
