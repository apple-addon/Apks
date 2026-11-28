package p930wa;

import android.graphics.Bitmap;
import bi.C10083v;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.util.List;
import kotlin.Unit;
import p025B3.C0236h;
import p111F2.C1236a;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5522D0;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p437V.C6945q;
import p438V0.C6981a0;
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

/* JADX INFO: renamed from: wa.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24623o {
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: a */
    public static final void m30669a(InterfaceC4280i interfaceC4280i, int i10, List list, InterfaceC25604n interfaceC25604n, int i11) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-75054078);
        if ((((c25613qMo31819i.mo31815e(i10) ? 32 : 16) | i11 | (c25613qMo31819i.mo31797C(list) ? 256 : 128)) & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            int i12 = i10 != -1 ? (i10 - 2015) % 10 : -1;
            List list2 = C0236h.m492m(c25613qMo31819i) ? (List) C24584P0.f83812b.get(Integer.valueOf(i12)) : (List) C24584P0.f83811a.get(Integer.valueOf(i12));
            List list3 = list2;
            if (list3 != null && !list3.isEmpty()) {
                m30670b(interfaceC4280i, list2, (Bitmap) C10083v.m14449e0(0, list), (Bitmap) C10083v.m14449e0(1, list), (Bitmap) C10083v.m14449e0(2, list), c25613qMo31819i, 6);
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6945q(interfaceC4280i, i10, list, i11, 2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m30670b(final InterfaceC4280i interfaceC4280i, final List list, final Bitmap bitmap, final Bitmap bitmap2, final Bitmap bitmap3, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        float f10;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1592193945);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(list) ? 32 : 16;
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
        if ((i11 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C5620q c5620q = C5620q.f19077a;
            C7017y c7017y = (C7017y) C10083v.m14449e0(0, list);
            c25613qMo31819i.mo31810P(-298319389);
            C4276e c4276e = InterfaceC4274c.a.f14522c;
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            if (bitmap != null && c7017y != null) {
                InterfaceC4280i interfaceC4280iMo8226a = c5620q.mo8226a(aVar2, c4276e);
                float f11 = C24625p.f83972a;
                C23984R1.m30320a(new C6992g(bitmap), C1236a.m2150b(interfaceC4280iMo8226a, f11, f11, null), c7017y.f23614a, c25613qMo31819i, 48);
            }
            c25613qMo31819i.m31917Y(false);
            C7017y c7017y2 = (C7017y) C10083v.m14449e0(1, list);
            c25613qMo31819i.mo31810P(-298302523);
            C6981a0.a aVar3 = C6981a0.f23513a;
            if (bitmap2 == null || c7017y2 == null) {
                f10 = 0.0f;
            } else {
                InterfaceC4280i interfaceC4280iM8129c = C5522D0.m8129c(c5620q.mo8226a(aVar2, c4276e), 0.0f, C24625p.f83974c, 1);
                float f12 = C24625p.f83973b;
                c25613qMo31819i = c25613qMo31819i;
                f10 = 0.0f;
                C23984R1.m30320a(new C6992g(bitmap2), C1236a.m2150b(interfaceC4280iM8129c, f12, f12, aVar3), c7017y2.f23614a, c25613qMo31819i, 48);
            }
            c25613qMo31819i.m31917Y(false);
            C7017y c7017y3 = (C7017y) C10083v.m14449e0(2, list);
            c25613qMo31819i.mo31810P(-298286550);
            if (bitmap3 != null && c7017y3 != null) {
                InterfaceC4280i interfaceC4280iM8129c2 = C5522D0.m8129c(c5620q.mo8226a(C5589f1.m8192c(aVar2, 1.0f), c4276e), C24625p.f83976e, f10, 2);
                float f13 = C24625p.f83975d;
                C23984R1.m30320a(new C6992g(bitmap3), C1236a.m2150b(interfaceC4280iM8129c2, f13, f13, aVar3), c7017y3.f23614a, c25613qMo31819i, 48);
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: wa.n
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    Bitmap bitmap4 = bitmap2;
                    Bitmap bitmap5 = bitmap3;
                    C24623o.m30670b(interfaceC4280i, list, bitmap, bitmap4, bitmap5, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
