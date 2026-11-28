package Sb;

import S.C2062f1;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p446w0.C6488r4;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.i3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2212i3 {
    public static final void a(final float f10, final p446w0.M4 sliderState, O0.i.a aVar, final C6488r4 c6488r4, final boolean z10, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        O0.i.a aVar2;
        final O0.i.a aVar3;
        kotlin.jvm.internal.l.g(sliderState, "sliderState");
        C6994q c6994qI = interfaceC6988n.i(-1014171344);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.d(f10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c6994qI.O(sliderState) : c6994qI.C(sliderState) ? 32 : 16;
        }
        int i12 = i11 | BR.showDescription;
        if ((i10 & 3072) == 0) {
            i12 |= c6994qI.O(c6488r4) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c6994qI.c(z10) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i12 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            aVar3 = aVar;
        } else {
            c6994qI.z0();
            if ((i10 & 1) == 0 || c6994qI.g0()) {
                aVar2 = O0.i.a.f14365a;
            } else {
                c6994qI.I();
                aVar2 = aVar;
            }
            c6994qI.Z();
            final long jA = c6488r4.a(z10, false);
            boolean z11 = true;
            final long jA2 = c6488r4.a(z10, true);
            O0.i iVarF = C2062f1.f(C2062f1.e(aVar2, 1.0f), f10);
            c6994qI.P(1033890440);
            boolean z12 = (i12 & 14) == 4;
            if ((i12 & 112) != 32 && ((i12 & 64) == 0 || !c6994qI.C(sliderState))) {
                z11 = false;
            }
            boolean zF = z12 | z11 | c6994qI.f(jA) | c6994qI.f(jA2);
            Object objA = c6994qI.A();
            if (zF || objA == InterfaceC6988n.a.f86081a) {
                p308oi.l lVar = new p308oi.l() { // from class: Sb.g3
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        X0.e Canvas = (X0.e) obj;
                        kotlin.jvm.internal.l.g(Canvas, "$this$Canvas");
                        float fC = sliderState.c();
                        boolean z13 = Canvas.getLayoutDirection() == O1.n.Rtl;
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.t() & 4294967295L)))) & 4294967295L);
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (Canvas.c() >> 32));
                        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.t() & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32);
                        long j10 = jFloatToRawIntBits;
                        long j11 = z13 ? jFloatToRawIntBits2 : j10;
                        if (!z13) {
                            j10 = jFloatToRawIntBits2;
                        }
                        float fA1 = Canvas.A1(f10);
                        Canvas.M(jA, j11, j10, fA1, (480 & 16) != 0 ? 0 : 1);
                        int i13 = (int) (j11 >> 32);
                        int i14 = (int) (j10 >> 32);
                        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(((Float.intBitsToFloat(i14) - Float.intBitsToFloat(i13)) * fC) + Float.intBitsToFloat(i13))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.t() & 4294967295L)))) & 4294967295L);
                        float fIntBitsToFloat2 = ((Float.intBitsToFloat(i14) - Float.intBitsToFloat(i13)) * 0.0f) + Float.intBitsToFloat(i13);
                        Canvas.M(jA2, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.t() & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32), jFloatToRawIntBits3, fA1, (480 & 16) != 0 ? 0 : 1);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(lVar);
                objA = lVar;
            }
            c6994qI.Y(false);
            H1.n.c(iVarF, (p308oi.l) objA, c6994qI, 0);
            aVar3 = aVar2;
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.h3
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    C6488r4 c6488r5 = c6488r4;
                    boolean z13 = z10;
                    C2212i3.a(f10, sliderState, aVar3, c6488r5, z13, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
