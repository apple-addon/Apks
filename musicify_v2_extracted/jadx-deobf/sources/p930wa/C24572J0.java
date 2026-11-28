package p930wa;

import android.graphics.Bitmap;
import bi.C10083v;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amsuikit.p588ui.components.C16239d;
import com.google.android.exoplayer2.C16311C;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p111F2.C1236a;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5522D0;
import p377S.C5605l;
import p377S.C5620q;
import p438V0.C6992g;
import p438V0.C7017y;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p920w0.C23984R1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: wa.J0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24572J0 {
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: a */
    public static final void m30657a(InterfaceC4280i interfaceC4280i, int i10, List list, InterfaceC25604n interfaceC25604n, int i11) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(819893986);
        if ((((c25613qMo31819i.mo31815e(i10) ? 32 : 16) | i11 | (c25613qMo31819i.mo31797C(list) ? 256 : 128)) & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            int i12 = i10 != -1 ? (i10 - 2015) % 10 : -1;
            List list2 = C0236h.m492m(c25613qMo31819i) ? (List) C24584P0.f83812b.get(Integer.valueOf(i12)) : (List) C24584P0.f83811a.get(Integer.valueOf(i12));
            List list3 = list2;
            if (list3 != null && !list3.isEmpty()) {
                m30658b(interfaceC4280i, list2, (Bitmap) C10083v.m14449e0(0, list), (Bitmap) C10083v.m14449e0(1, list), (Bitmap) C10083v.m14449e0(2, list), (Bitmap) C10083v.m14449e0(3, list), (Bitmap) C10083v.m14449e0(4, list), (Bitmap) C10083v.m14449e0(5, list), (Bitmap) C10083v.m14449e0(6, list), (Bitmap) C10083v.m14449e0(7, list), c25613qMo31819i, 6);
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C16239d(interfaceC4280i, i10, list, i11);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m30658b(final InterfaceC4280i interfaceC4280i, final List colors, final Bitmap bitmap, final Bitmap bitmap2, final Bitmap bitmap3, final Bitmap bitmap4, final Bitmap bitmap5, final Bitmap bitmap6, final Bitmap bitmap7, final Bitmap bitmap8, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613q;
        boolean z10;
        C4276e c4276e;
        InterfaceC4280i.a aVar;
        C7017y c7017y;
        InterfaceC4280i.a aVar2;
        C7017y c7017y2;
        C4276e c4276e2;
        float f10;
        C19981l.m26525g(colors, "colors");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1021777815);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(colors) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(bitmap) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(bitmap2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(bitmap3) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(bitmap4) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(bitmap5) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(bitmap6) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(bitmap7) ? 67108864 : 33554432;
        }
        if ((805306368 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(bitmap8) ? 536870912 : 268435456;
        }
        if ((i11 & 306783379) == 306783378 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            C4276e c4276e3 = InterfaceC4274c.a.f14520a;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e3, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C5620q c5620q = C5620q.f19077a;
            C7017y c7017y3 = (C7017y) C10083v.m14449e0(0, colors);
            c25613qMo31819i.mo31810P(489503335);
            InterfaceC4280i.a aVar4 = InterfaceC4280i.a.f14547a;
            if (bitmap == null || c7017y3 == null) {
                c25613q = c25613qMo31819i;
                z10 = false;
                c4276e = c4276e3;
                aVar = aVar4;
            } else {
                InterfaceC4280i interfaceC4280iMo8226a = c5620q.mo8226a(aVar4, c4276e3);
                float f11 = C24574K0.f83773a;
                InterfaceC4280i interfaceC4280iM2150b = C1236a.m2150b(interfaceC4280iMo8226a, f11, f11, null);
                c4276e = c4276e3;
                aVar = aVar4;
                z10 = false;
                C23984R1.m30320a(new C6992g(bitmap), interfaceC4280iM2150b, c7017y3.f23614a, c25613qMo31819i, 48);
                c25613q = c25613qMo31819i;
            }
            c25613q.m31917Y(z10);
            c25613q.mo31810P(489516519);
            if (bitmap2 == null || c7017y3 == null) {
                c7017y = c7017y3;
                aVar2 = aVar;
            } else {
                InterfaceC4280i.a aVar5 = aVar;
                InterfaceC4280i interfaceC4280iMo8226a2 = c5620q.mo8226a(aVar5, c4276e);
                float f12 = C24574K0.f83774b;
                InterfaceC4280i interfaceC4280iM2150b2 = C1236a.m2150b(interfaceC4280iMo8226a2, f12, f12, null);
                C25613q c25613q2 = c25613q;
                c7017y = c7017y3;
                aVar2 = aVar5;
                C23984R1.m30320a(new C6992g(bitmap2), interfaceC4280iM2150b2, c7017y3.f23614a, c25613q2, 48);
                c25613q = c25613q2;
            }
            c25613q.m31917Y(false);
            c25613q.mo31810P(489529703);
            if (bitmap3 != null && c7017y != null) {
                InterfaceC4280i interfaceC4280iMo8226a3 = c5620q.mo8226a(aVar2, c4276e);
                float f13 = C24574K0.f83775c;
                C25613q c25613q3 = c25613q;
                C23984R1.m30320a(new C6992g(bitmap3), C1236a.m2150b(interfaceC4280iMo8226a3, f13, f13, null), c7017y.f23614a, c25613q3, 48);
                c25613q = c25613q3;
            }
            c25613q.m31917Y(false);
            C7017y c7017y4 = (C7017y) C10083v.m14449e0(1, colors);
            c25613q.mo31810P(489546155);
            C4276e c4276e4 = InterfaceC4274c.a.f14528i;
            if (bitmap4 == null || c7017y4 == null) {
                c7017y2 = c7017y4;
                c4276e2 = c4276e4;
                f10 = 0.0f;
            } else {
                InterfaceC4280i interfaceC4280iM8129c = C5522D0.m8129c(c5620q.mo8226a(aVar2, c4276e4), 0.0f, C24574K0.f83781i, 1);
                float f14 = C24574K0.f83776d;
                InterfaceC4280i interfaceC4280iM2150b3 = C1236a.m2150b(interfaceC4280iM8129c, f14, f14, null);
                C25613q c25613q4 = c25613q;
                c7017y2 = c7017y4;
                f10 = 0.0f;
                c4276e2 = c4276e4;
                C23984R1.m30320a(new C6992g(bitmap4), interfaceC4280iM2150b3, c7017y4.f23614a, c25613q4, 48);
                c25613q = c25613q4;
            }
            c25613q.m31917Y(false);
            c25613q.mo31810P(489561548);
            if (bitmap5 != null && c7017y2 != null) {
                InterfaceC4280i interfaceC4280iM8129c2 = C5522D0.m8129c(c5620q.mo8226a(aVar2, c4276e2), f10, C24574K0.f83782j, 1);
                float f15 = C24574K0.f83777e;
                C25613q c25613q5 = c25613q;
                C23984R1.m30320a(new C6992g(bitmap5), C1236a.m2150b(interfaceC4280iM8129c2, f15, f15, null), c7017y2.f23614a, c25613q5, 48);
                c25613q = c25613q5;
            }
            c25613q.m31917Y(false);
            C7017y c7017y5 = (C7017y) C10083v.m14449e0(2, colors);
            c25613q.mo31810P(489579946);
            if (bitmap6 != null && c7017y5 != null) {
                InterfaceC4280i interfaceC4280iM8129c3 = C5522D0.m8129c(c5620q.mo8226a(aVar2, c4276e), f10, C24574K0.f83783k, 1);
                float f16 = C24574K0.f83778f;
                C25613q c25613q6 = c25613q;
                C23984R1.m30320a(new C6992g(bitmap6), C1236a.m2150b(interfaceC4280iM8129c3, f16, f16, null), c7017y5.f23614a, c25613q6, 48);
                c25613q = c25613q6;
            }
            c25613q.m31917Y(false);
            c25613q.mo31810P(489595963);
            if (bitmap7 != null) {
                InterfaceC4280i interfaceC4280iMo8226a4 = c5620q.mo8226a(aVar2, c4276e2);
                float f17 = C24574K0.f83779g;
                C25613q c25613q7 = c25613q;
                C23984R1.m30320a(new C6992g(bitmap7), C1236a.m2150b(interfaceC4280iMo8226a4, f17, f17, null), C7017y.f23608e, c25613q7, 3120);
                c25613q = c25613q7;
            }
            c25613q.m31917Y(false);
            c25613q.mo31810P(489608762);
            if (bitmap8 != null) {
                InterfaceC4280i interfaceC4280iMo8226a5 = c5620q.mo8226a(aVar2, c4276e);
                float f18 = C24574K0.f83780h;
                C25613q c25613q8 = c25613q;
                C23984R1.m30320a(new C6992g(bitmap8), C1236a.m2150b(interfaceC4280iMo8226a5, f18, f18, null), C7017y.f23608e, c25613q8, 3120);
                c25613q = c25613q8;
            }
            c25613q.m31917Y(false);
            c25613q.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: wa.I0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    Bitmap bitmap9 = bitmap7;
                    Bitmap bitmap10 = bitmap8;
                    C24572J0.m30658b(interfaceC4280i, colors, bitmap, bitmap2, bitmap3, bitmap4, bitmap5, bitmap6, bitmap9, bitmap10, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
