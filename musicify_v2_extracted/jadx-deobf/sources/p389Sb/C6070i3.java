package p389Sb;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p152H1.C1878n;
import p294O0.InterfaceC4280i;
import p295O1.EnumC4300n;
import p377S.C5589f1;
import p478X0.InterfaceC7568e;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p920w0.C23953M4;
import p920w0.C24184r4;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.i3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6070i3 {
    /* JADX INFO: renamed from: a */
    public static final void m8409a(final float f10, final C23953M4 sliderState, InterfaceC4280i.a aVar, final C24184r4 c24184r4, final boolean z10, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        InterfaceC4280i.a aVar2;
        final InterfaceC4280i.a aVar3;
        C19981l.m26525g(sliderState, "sliderState");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1014171344);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31814d(f10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c25613qMo31819i.mo31809O(sliderState) : c25613qMo31819i.mo31797C(sliderState) ? 32 : 16;
        }
        int i12 = i11 | C13449BR.showDescription;
        if ((i10 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31809O(c24184r4) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c25613qMo31819i.mo31813c(z10) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i12 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            aVar3 = aVar;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                aVar2 = InterfaceC4280i.a.f14547a;
            } else {
                c25613qMo31819i.mo31803I();
                aVar2 = aVar;
            }
            c25613qMo31819i.m31918Z();
            final long jM30431a = c24184r4.m30431a(z10, false);
            boolean z11 = true;
            final long jM30431a2 = c24184r4.m30431a(z10, true);
            InterfaceC4280i interfaceC4280iM8195f = C5589f1.m8195f(C5589f1.m8194e(aVar2, 1.0f), f10);
            c25613qMo31819i.mo31810P(1033890440);
            boolean z12 = (i12 & 14) == 4;
            if ((i12 & 112) != 32 && ((i12 & 64) == 0 || !c25613qMo31819i.mo31797C(sliderState))) {
                z11 = false;
            }
            boolean zMo31816f = z12 | z11 | c25613qMo31819i.mo31816f(jM30431a) | c25613qMo31819i.mo31816f(jM30431a2);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31816f || objMo31795A == InterfaceC25604n.a.f87992a) {
                InterfaceC21233l interfaceC21233l = new InterfaceC21233l() { // from class: Sb.g3
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC7568e Canvas = (InterfaceC7568e) obj;
                        C19981l.m26525g(Canvas, "$this$Canvas");
                        float fM30297c = sliderState.m30297c();
                        boolean z13 = Canvas.getLayoutDirection() == EnumC4300n.Rtl;
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo10052t() & 4294967295L)))) & 4294967295L);
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (Canvas.mo10050c() >> 32));
                        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo10052t() & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32);
                        long j10 = jFloatToRawIntBits;
                        long j11 = z13 ? jFloatToRawIntBits2 : j10;
                        if (!z13) {
                            j10 = jFloatToRawIntBits2;
                        }
                        float fMo6312A1 = Canvas.mo6312A1(f10);
                        Canvas.mo10005M(jM30431a, j11, j10, fMo6312A1, (480 & 16) != 0 ? 0 : 1);
                        int i13 = (int) (j11 >> 32);
                        int i14 = (int) (j10 >> 32);
                        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(((Float.intBitsToFloat(i14) - Float.intBitsToFloat(i13)) * fM30297c) + Float.intBitsToFloat(i13))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo10052t() & 4294967295L)))) & 4294967295L);
                        float fIntBitsToFloat2 = ((Float.intBitsToFloat(i14) - Float.intBitsToFloat(i13)) * 0.0f) + Float.intBitsToFloat(i13);
                        Canvas.mo10005M(jM30431a2, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo10052t() & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32), jFloatToRawIntBits3, fMo6312A1, (480 & 16) != 0 ? 0 : 1);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(interfaceC21233l);
                objMo31795A = interfaceC21233l;
            }
            c25613qMo31819i.m31917Y(false);
            C1878n.m3120c(interfaceC4280iM8195f, (InterfaceC21233l) objMo31795A, c25613qMo31819i, 0);
            aVar3 = aVar2;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.h3
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C24184r4 c24184r5 = c24184r4;
                    boolean z13 = z10;
                    C6070i3.m8409a(f10, sliderState, aVar3, c24184r5, z13, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
