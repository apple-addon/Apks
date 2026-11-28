package p817pc;

import bi.C10083v;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p019Aj.C0143B;
import p151H0.C1852h;
import p295O1.C4294h;
import p480X2.C7607j;
import p480X2.InterfaceC7616s;
import p561b3.C9777t;
import p561b3.InterfaceC9778u;
import p651g3.C18637B;
import p651g3.C18660t;
import p797oc.C21181b;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p902ui.C23539j;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: pc.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21591W {
    /* JADX INFO: renamed from: a */
    public static final void m28286a(final List list, final float f10, InterfaceC7616s.a aVar, int i10, final Integer num, float f11, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i11) {
        int i12;
        final float f12;
        int i13;
        final InterfaceC7616s.a aVar2;
        final int i14;
        int iM29860h;
        final float f13;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1701160695);
        if ((i11 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(list) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31814d(f10) ? 32 : 16;
        }
        int i15 = i12 | C13449BR.showDescription;
        if ((i11 & 3072) == 0) {
            i15 = i12 | 1408;
        }
        if ((i11 & 24576) == 0) {
            i15 |= c25613qMo31819i.mo31809O(num) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        int i16 = 196608 | i15;
        if ((1572864 & i11) == 0) {
            i16 |= c25613qMo31819i.mo31797C(c1852h) ? 1048576 : 524288;
        }
        if ((599187 & i16) == 599186 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            aVar2 = aVar;
            i14 = i10;
            f13 = f11;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i11 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                f12 = 0;
                i13 = i16 & (-7169);
                aVar2 = InterfaceC7616s.a.f25880a;
                i14 = 1;
            } else {
                c25613qMo31819i.mo31803I();
                f12 = f11;
                i13 = i16 & (-7169);
                aVar2 = aVar;
                i14 = i10;
            }
            c25613qMo31819i.m31918Z();
            float f14 = C21181b.f69016j;
            float f15 = C21181b.f69019m;
            float f16 = f14 - f15;
            if (list == null) {
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    final float f17 = f12;
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: pc.P
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i11 | 1);
                            C1852h c1852h2 = c1852h;
                            C21591W.m28286a(list, f10, aVar2, i14, num, f17, c1852h2, (InterfaceC25604n) obj, iM16738m);
                            return Unit.f64582a;
                        }
                    };
                    return;
                }
                return;
            }
            float f18 = (float) 2;
            final float f19 = (f15 * f18) + f10;
            float fM6477c = C4294h.m6477c(((C4294h) c25613qMo31819i.mo31835y(C7607j.f25861a)).f14582a) - (f18 * f16);
            if (num != null) {
                iM29860h = num.intValue();
            } else {
                iM29860h = C23539j.m29860h((int) (fM6477c / f19), 1, 3);
                if (iM29860h < 1) {
                    iM29860h = 1;
                }
            }
            final int i17 = iM29860h;
            final ArrayList arrayListM14434S = C10083v.m14434S(list, i17);
            InterfaceC7616s interfaceC7616sM24789d = C18660t.m24789d(C18637B.m24775h(aVar2), f16, 0.0f, f16, 0.0f, 10);
            c25613qMo31819i.mo31810P(-276182897);
            boolean zMo31797C = c25613qMo31819i.mo31797C(arrayListM14434S) | ((3670016 & i13) == 1048576) | c25613qMo31819i.mo31815e(i17) | c25613qMo31819i.mo31814d(f19) | ((i13 & 458752) == 131072);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                InterfaceC21233l interfaceC21233l = new InterfaceC21233l() { // from class: pc.Q
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC9778u LazyColumn = (InterfaceC9778u) obj;
                        C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                        ArrayList arrayList = arrayListM14434S;
                        LazyColumn.mo14080a(arrayList.size(), new C0143B(arrayList, 2), new C1852h(-1708107944, new C21590V(arrayList, f12, arrayList, i17, c1852h, f19), true));
                        LazyColumn.mo14081b(Long.MIN_VALUE, C21597b.f70157a);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(interfaceC21233l);
                objMo31795A = interfaceC21233l;
            }
            c25613qMo31819i.m31917Y(false);
            C9777t.m14082a(interfaceC7616sM24789d, i14, (InterfaceC21233l) objMo31795A, c25613qMo31819i, 0);
            f13 = f12;
        }
        C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a1 != null) {
            c25550s0M31919a1.f87827d = new InterfaceC21237p() { // from class: pc.S
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    C1852h c1852h2 = c1852h;
                    C21591W.m28286a(list, f10, aVar2, i14, num, f13, c1852h2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
