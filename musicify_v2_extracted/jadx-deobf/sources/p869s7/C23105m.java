package p869s7;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p151H0.C1853i;
import p195J3.C2448C;
import p195J3.C2505j;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p438V0.AbstractC7014v;
import p438V0.C7017y;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p807p0.C21298B0;
import p920w0.C23877B5;
import p920w0.C23995S5;
import p920w0.C24206u5;
import p984z0.C25520F;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: s7.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23105m {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m29398a(final InterfaceC4280i interfaceC4280i, final String value, final InterfaceC21233l onValueChange, C25665X c25665x, final C1852h c1852h, final int i10, C24206u5 c24206u5, long j10, int i11, final InterfaceC21233l onDone, InterfaceC25604n interfaceC25604n, final int i12, final int i13) {
        int i14;
        C25665X c25665x2;
        C1852h c1852h2;
        C24206u5 c24206u6;
        long j11;
        int i15;
        int i16;
        C25613q c25613q;
        C25665X c25665x3;
        int i17;
        long j12;
        C25613q c25613q2;
        final C25665X c25665x4;
        final C24206u5 c24206u7;
        final int i18;
        final long j13;
        C19981l.m26525g(value, "value");
        C19981l.m26525g(onValueChange, "onValueChange");
        C19981l.m26525g(onDone, "onDone");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1020919968);
        if ((i12 & 6) == 0) {
            i14 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i12;
        } else {
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= c25613qMo31819i.mo31809O(value) ? 32 : 16;
        }
        if ((i12 & C13449BR.showDescription) == 0) {
            i14 |= c25613qMo31819i.mo31797C(onValueChange) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            if ((i13 & 8) == 0) {
                c25665x2 = c25665x;
                int i19 = c25613qMo31819i.mo31809O(c25665x2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
                i14 |= i19;
            } else {
                c25665x2 = c25665x;
            }
            i14 |= i19;
        } else {
            c25665x2 = c25665x;
        }
        if ((i12 & 24576) == 0) {
            c1852h2 = c1852h;
            i14 |= c25613qMo31819i.mo31797C(c1852h2) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        } else {
            c1852h2 = c1852h;
        }
        if ((196608 & i12) == 0) {
            i14 |= c25613qMo31819i.mo31815e(i10) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i12) == 0) {
            if ((i13 & 64) == 0) {
                c24206u6 = c24206u5;
                int i20 = c25613qMo31819i.mo31809O(c24206u6) ? 1048576 : 524288;
                i14 |= i20;
            } else {
                c24206u6 = c24206u5;
            }
            i14 |= i20;
        } else {
            c24206u6 = c24206u5;
        }
        int i21 = 128 & i13;
        if (i21 != 0) {
            i14 |= 12582912;
            j11 = j10;
            i15 = 1;
        } else {
            j11 = j10;
            i15 = 1;
            if ((i12 & 12582912) == 0) {
                i14 |= c25613qMo31819i.mo31816f(j11) ? 8388608 : 4194304;
            }
        }
        int i22 = 256 & i13;
        if (i22 != 0) {
            i14 |= 100663296;
            i16 = i11;
        } else {
            i16 = i11;
            if ((i12 & 100663296) == 0) {
                i14 |= c25613qMo31819i.mo31815e(i16) ? 67108864 : 33554432;
            }
        }
        if ((i12 & C16311C.ENCODING_PCM_32BIT) == 0) {
            i14 |= c25613qMo31819i.mo31797C(onDone) ? 536870912 : 268435456;
        }
        if ((i14 & 306783379) == 306783378 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            i18 = i16;
            c25613q2 = c25613qMo31819i;
            c25665x4 = c25665x2;
            c24206u7 = c24206u6;
            j13 = j11;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i12 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                if ((i13 & 8) != 0) {
                    c25665x2 = (C25665X) c25613qMo31819i.mo31835y(C23995S5.f80362a);
                }
                if ((i13 & 64) != 0) {
                    c25613qMo31819i.mo31810P(137846211);
                    C23877B5 c23877b5 = C23877B5.f79771a;
                    long j14 = C7017y.f23608e;
                    long jM9469b = C7017y.m9469b(j14, 0.2f);
                    long j15 = C7017y.f23611h;
                    C24206u5 c24206u5M30264d = C23877B5.m30264d(C7017y.m9469b(j14, 0.8f), C7017y.m9469b(j14, 0.6f), C7017y.m9469b(j15, 0.4f), jM9469b, 0L, 0L, 0L, j15, j15, j15, 0L, 0L, 0L, 0L, 0L, 0L, 0L, c25613qMo31819i, 2147469260, 4095);
                    c25613q = c25613qMo31819i;
                    c25613q.m31917Y(false);
                    c24206u6 = c24206u5M30264d;
                } else {
                    c25613q = c25613qMo31819i;
                }
                long j16 = i21 != 0 ? C7017y.f23608e : j10;
                c25665x3 = c25665x2;
                i17 = i22 != 0 ? i15 : i16;
                j12 = j16;
            } else {
                c25613qMo31819i.mo31803I();
                c25665x3 = c25665x2;
                c24206u6 = c24206u6;
                j12 = j11;
                c25613q = c25613qMo31819i;
                i17 = i16;
            }
            c25613q.m31918Z();
            c25613q.mo31810P(1239738867);
            Object objMo31795A = c25613q.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = AbstractC7014v.a.m9465h(new Pair[]{new Pair(Float.valueOf(0.0f), new C7017y(C7017y.m9469b(C7017y.f23608e, 0.05f))), new Pair(Float.valueOf(1.0f), new C7017y(C7017y.m9469b(C7017y.f23605b, 0.05f)))}, 0.0f, 0.0f, 6);
                c25613q.mo31830t(objMo31795A);
            }
            AbstractC7014v abstractC7014v = (AbstractC7014v) objMo31795A;
            Object objM3855d = C2448C.m3855d(1239746035, c25613q, false);
            if (objM3855d == c26305a) {
                objM3855d = C2505j.m3997c(c25613q);
            }
            InterfaceC4709k interfaceC4709k = (InterfaceC4709k) objM3855d;
            c25613q.m31917Y(false);
            int i23 = i15;
            c25613q2 = c25613q;
            C25520F.m31681a(C21298B0.f69175a.mo31680b(c24206u6.f81662k), C1853i.m3073c(1908761248, true, new C23104l(interfaceC4280i, i17 == i23 ? i23 : 0, value, onDone, c25665x3, c24206u6, onValueChange, i17, abstractC7014v, interfaceC4709k, c1852h2, i10, j12), c25613q2), c25613q2, 56);
            c25665x4 = c25665x3;
            c24206u7 = c24206u6;
            i18 = i17;
            j13 = j12;
        }
        C25550S0 c25550s0M31919a0 = c25613q2.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: s7.g
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i12 | 1);
                    C1852h c1852h3 = c1852h;
                    InterfaceC21233l interfaceC21233l = onDone;
                    int i24 = i13;
                    C23105m.m29398a(interfaceC4280i, value, onValueChange, c25665x4, c1852h3, i10, c24206u7, j13, i18, interfaceC21233l, (InterfaceC25604n) obj, iM16738m, i24);
                    return Unit.f64582a;
                }
            };
        }
    }
}
