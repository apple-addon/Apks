package p930wa;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5641x;
import p377S.C5647z;
import p389Sb.C6000Z3;
import p480X2.C7591B;
import p568bc.C9916a;
import p568bc.C9921f;
import p568bc.C9927l;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C23962O;
import p920w0.C23996T;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: wa.N0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24580N0 {
    /* JADX INFO: renamed from: a */
    public static final void m30661a(int i10, int i11, String str, ArrayList arrayList, List list, InterfaceC21222a onShareButtonClicked, InterfaceC25604n interfaceC25604n) {
        int i12;
        C19981l.m26525g(onShareButtonClicked, "onShareButtonClicked");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1754364948);
        if ((i11 & 48) == 0) {
            i12 = (c25613qMo31819i.mo31797C(arrayList) ? 32 : 16) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31815e(i10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31797C(list) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c25613qMo31819i.mo31797C(onShareButtonClicked) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i12 & 9361) == 9360 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C23996T.m30327a(C5550O0.m8150h(InterfaceC4280i.a.f14547a, ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 2), ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36233i, C23962O.m30311a(((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36215y, 0L, c25613qMo31819i, 0, 14), null, null, C1853i.m3073c(-2021425734, true, new C24578M0(i10, list, onShareButtonClicked, arrayList), c25613qMo31819i), c25613qMo31819i, 196608, 24);
            c25613qMo31819i = c25613qMo31819i;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C7591B(i10, i11, str, arrayList, list, onShareButtonClicked);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m30662b(final int i10, final int i11, final String str, final ArrayList arrayList, final List list, final InterfaceC21222a onShareButtonClicked, InterfaceC25604n interfaceC25604n) {
        C19981l.m26525g(onShareButtonClicked, "onShareButtonClicked");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(48894716);
        int i12 = i11 | (c25613qMo31819i.mo31809O(str) ? 4 : 2) | (c25613qMo31819i.mo31815e(i10) ? 32 : 16) | (c25613qMo31819i.mo31797C(arrayList) ? 256 : 128) | (c25613qMo31819i.mo31797C(list) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(onShareButtonClicked) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ);
        if ((i12 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-674702935);
            if (str != null) {
                C6000Z3.m8386a(C5550O0.m8150h(aVar, ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 2), str, null, false, null, c25613qMo31819i, ((i12 << 3) & 112) | 24576, 44);
            }
            c25613qMo31819i.m31917Y(false);
            m30661a(i10, (57344 & i12) | (i12 & 14) | ((i12 >> 3) & 112) | ((i12 << 3) & 896) | (i12 & 7168), str, arrayList, list, onShareButtonClicked, c25613qMo31819i);
            c25613qMo31819i = c25613qMo31819i;
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(i10, i11, str, arrayList, list, onShareButtonClicked) { // from class: wa.L0

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f83784a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ int f83785b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ ArrayList f83786c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ List f83787d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC21222a f83788e;

                {
                    this.f83784a = str;
                    this.f83786c = arrayList;
                    this.f83787d = list;
                    this.f83788e = onShareButtonClicked;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    ArrayList arrayList2 = this.f83786c;
                    List list2 = this.f83787d;
                    InterfaceC21222a interfaceC21222a = this.f83788e;
                    String str2 = this.f83784a;
                    C24580N0.m30662b(this.f83785b, iM16738m, str2, arrayList2, list2, interfaceC21222a, (InterfaceC25604n) obj);
                    return Unit.f64582a;
                }
            };
        }
    }
}
