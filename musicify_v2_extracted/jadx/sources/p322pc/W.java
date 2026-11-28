package p322pc;

import H0.h;
import X2.j;
import X2.s;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p027b3.u;
import p042bi.v;
import p135g3.B;
import p135g3.t;
import p302oc.b;
import p308oi.l;
import p308oi.p;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class W {
    public static final void a(final List list, final float f10, s.a aVar, int i10, final Integer num, float f11, final h hVar, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        final float f12;
        int i13;
        final s.a aVar2;
        final int i14;
        int iH;
        final float f13;
        C6994q c6994qI = interfaceC6988n.i(1701160695);
        if ((i11 & 6) == 0) {
            i12 = (c6994qI.C(list) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c6994qI.d(f10) ? 32 : 16;
        }
        int i15 = i12 | BR.showDescription;
        if ((i11 & 3072) == 0) {
            i15 = i12 | 1408;
        }
        if ((i11 & 24576) == 0) {
            i15 |= c6994qI.O(num) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        int i16 = 196608 | i15;
        if ((1572864 & i11) == 0) {
            i16 |= c6994qI.C(hVar) ? 1048576 : 524288;
        }
        if ((599187 & i16) == 599186 && c6994qI.j()) {
            c6994qI.I();
            aVar2 = aVar;
            i14 = i10;
            f13 = f11;
        } else {
            c6994qI.z0();
            if ((i11 & 1) == 0 || c6994qI.g0()) {
                f12 = 0;
                i13 = i16 & (-7169);
                aVar2 = s.a.f25535a;
                i14 = 1;
            } else {
                c6994qI.I();
                f12 = f11;
                i13 = i16 & (-7169);
                aVar2 = aVar;
                i14 = i10;
            }
            c6994qI.Z();
            float f14 = b.f67341j;
            float f15 = b.f67343m;
            float f16 = f14 - f15;
            if (list == null) {
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    final float f17 = f12;
                    s0A0.f85921d = new p() { // from class: pc.P
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i11 | 1);
                            h hVar2 = hVar;
                            W.a(list, f10, aVar2, i14, num, f17, hVar2, (InterfaceC6988n) obj, iM);
                            return Unit.f62964a;
                        }
                    };
                    return;
                }
                return;
            }
            float f18 = (float) 2;
            final float f19 = (f15 * f18) + f10;
            float fC = O1.h.c(((O1.h) c6994qI.y(j.f25516a)).f14399a) - (f18 * f16);
            if (num != null) {
                iH = num.intValue();
            } else {
                iH = p425ui.j.h((int) (fC / f19), 1, 3);
                if (iH < 1) {
                    iH = 1;
                }
            }
            final int i17 = iH;
            final ArrayList arrayListS = v.S(list, i17);
            s sVarD = t.d(B.h(aVar2), f16, 0.0f, f16, 0.0f, 10);
            c6994qI.P(-276182897);
            boolean zC = c6994qI.C(arrayListS) | ((3670016 & i13) == 1048576) | c6994qI.e(i17) | c6994qI.d(f19) | ((i13 & 458752) == 131072);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                l lVar = new l() { // from class: pc.Q
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        u LazyColumn = (u) obj;
                        kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                        ArrayList arrayList = arrayListS;
                        LazyColumn.a(arrayList.size(), new Aj.B(arrayList, 2), new h(-1708107944, new V(arrayList, f12, arrayList, i17, hVar, f19), true));
                        LazyColumn.b(Long.MIN_VALUE, C5698b.f68468a);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(lVar);
                objA = lVar;
            }
            c6994qI.Y(false);
            p027b3.t.a(sVarD, i14, (l) objA, c6994qI, 0);
            f13 = f12;
        }
        S0 s0A1 = c6994qI.a0();
        if (s0A1 != null) {
            s0A1.f85921d = new p() { // from class: pc.S
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i11 | 1);
                    h hVar2 = hVar;
                    W.a(list, f10, aVar2, i14, num, f13, hVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
