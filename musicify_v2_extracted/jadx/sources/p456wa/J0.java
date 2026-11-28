package p456wa;

import B3.h;
import F2.a;
import O0.c;
import O0.e;
import O0.i;
import S.C2076l;
import S.C2086q;
import S.D0;
import V0.C2541g;
import V0.C2558y;
import android.graphics.Bitmap;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amsuikit.ui.components.C4347d;
import com.google.android.exoplayer2.C;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.v;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p446w0.R1;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class J0 {
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object, java.util.Map] */
    public static final void a(i iVar, int i10, List list, InterfaceC6988n interfaceC6988n, int i11) {
        C6994q c6994qI = interfaceC6988n.i(819893986);
        if ((((c6994qI.e(i10) ? 32 : 16) | i11 | (c6994qI.C(list) ? 256 : 128)) & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            int i12 = i10 != -1 ? (i10 - 2015) % 10 : -1;
            List list2 = h.m(c6994qI) ? (List) P0.f81971b.get(Integer.valueOf(i12)) : (List) P0.f81970a.get(Integer.valueOf(i12));
            List list3 = list2;
            if (list3 != null && !list3.isEmpty()) {
                b(iVar, list2, (Bitmap) v.e0(0, list), (Bitmap) v.e0(1, list), (Bitmap) v.e0(2, list), (Bitmap) v.e0(3, list), (Bitmap) v.e0(4, list), (Bitmap) v.e0(5, list), (Bitmap) v.e0(6, list), (Bitmap) v.e0(7, list), c6994qI, 6);
            }
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C4347d(iVar, i10, list, i11);
        }
    }

    public static final void b(final i iVar, final List colors, final Bitmap bitmap, final Bitmap bitmap2, final Bitmap bitmap3, final Bitmap bitmap4, final Bitmap bitmap5, final Bitmap bitmap6, final Bitmap bitmap7, final Bitmap bitmap8, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994q;
        boolean z10;
        e eVar;
        i.a aVar;
        C2558y c2558y;
        i.a aVar2;
        C2558y c2558y2;
        e eVar2;
        float f10;
        l.g(colors, "colors");
        C6994q c6994qI = interfaceC6988n.i(1021777815);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(colors) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(bitmap) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(bitmap2) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(bitmap3) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.C(bitmap4) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.C(bitmap5) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c6994qI.C(bitmap6) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i11 |= c6994qI.C(bitmap7) ? 67108864 : 33554432;
        }
        if ((805306368 & i10) == 0) {
            i11 |= c6994qI.C(bitmap8) ? 536870912 : 268435456;
        }
        if ((i11 & 306783379) == 306783378 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            e eVar3 = c.a.f14339a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar3, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            C2086q c2086q = C2086q.f18836a;
            C2558y c2558y3 = (C2558y) v.e0(0, colors);
            c6994qI.P(489503335);
            i.a aVar4 = i.a.f14365a;
            if (bitmap == null || c2558y3 == null) {
                c6994q = c6994qI;
                z10 = false;
                eVar = eVar3;
                aVar = aVar4;
            } else {
                i iVarA = c2086q.a(aVar4, eVar3);
                float f11 = K0.f81932a;
                i iVarB = a.b(iVarA, f11, f11, null);
                eVar = eVar3;
                aVar = aVar4;
                z10 = false;
                R1.a(new C2541g(bitmap), iVarB, c2558y3.f23313a, c6994qI, 48);
                c6994q = c6994qI;
            }
            c6994q.Y(z10);
            c6994q.P(489516519);
            if (bitmap2 == null || c2558y3 == null) {
                c2558y = c2558y3;
                aVar2 = aVar;
            } else {
                i.a aVar5 = aVar;
                i iVarA2 = c2086q.a(aVar5, eVar);
                float f12 = K0.f81933b;
                i iVarB2 = a.b(iVarA2, f12, f12, null);
                C6994q c6994q2 = c6994q;
                c2558y = c2558y3;
                aVar2 = aVar5;
                R1.a(new C2541g(bitmap2), iVarB2, c2558y3.f23313a, c6994q2, 48);
                c6994q = c6994q2;
            }
            c6994q.Y(false);
            c6994q.P(489529703);
            if (bitmap3 != null && c2558y != null) {
                i iVarA3 = c2086q.a(aVar2, eVar);
                float f13 = K0.f81934c;
                C6994q c6994q3 = c6994q;
                R1.a(new C2541g(bitmap3), a.b(iVarA3, f13, f13, null), c2558y.f23313a, c6994q3, 48);
                c6994q = c6994q3;
            }
            c6994q.Y(false);
            C2558y c2558y4 = (C2558y) v.e0(1, colors);
            c6994q.P(489546155);
            e eVar4 = c.a.f14347i;
            if (bitmap4 == null || c2558y4 == null) {
                c2558y2 = c2558y4;
                eVar2 = eVar4;
                f10 = 0.0f;
            } else {
                i iVarC2 = D0.c(c2086q.a(aVar2, eVar4), 0.0f, K0.f81940i, 1);
                float f14 = K0.f81935d;
                i iVarB3 = a.b(iVarC2, f14, f14, null);
                C6994q c6994q4 = c6994q;
                c2558y2 = c2558y4;
                f10 = 0.0f;
                eVar2 = eVar4;
                R1.a(new C2541g(bitmap4), iVarB3, c2558y4.f23313a, c6994q4, 48);
                c6994q = c6994q4;
            }
            c6994q.Y(false);
            c6994q.P(489561548);
            if (bitmap5 != null && c2558y2 != null) {
                i iVarC3 = D0.c(c2086q.a(aVar2, eVar2), f10, K0.f81941j, 1);
                float f15 = K0.f81936e;
                C6994q c6994q5 = c6994q;
                R1.a(new C2541g(bitmap5), a.b(iVarC3, f15, f15, null), c2558y2.f23313a, c6994q5, 48);
                c6994q = c6994q5;
            }
            c6994q.Y(false);
            C2558y c2558y5 = (C2558y) v.e0(2, colors);
            c6994q.P(489579946);
            if (bitmap6 != null && c2558y5 != null) {
                i iVarC4 = D0.c(c2086q.a(aVar2, eVar), f10, K0.f81942k, 1);
                float f16 = K0.f81937f;
                C6994q c6994q6 = c6994q;
                R1.a(new C2541g(bitmap6), a.b(iVarC4, f16, f16, null), c2558y5.f23313a, c6994q6, 48);
                c6994q = c6994q6;
            }
            c6994q.Y(false);
            c6994q.P(489595963);
            if (bitmap7 != null) {
                i iVarA4 = c2086q.a(aVar2, eVar2);
                float f17 = K0.f81938g;
                C6994q c6994q7 = c6994q;
                R1.a(new C2541g(bitmap7), a.b(iVarA4, f17, f17, null), C2558y.f23307e, c6994q7, 3120);
                c6994q = c6994q7;
            }
            c6994q.Y(false);
            c6994q.P(489608762);
            if (bitmap8 != null) {
                i iVarA5 = c2086q.a(aVar2, eVar);
                float f18 = K0.f81939h;
                C6994q c6994q8 = c6994q;
                R1.a(new C2541g(bitmap8), a.b(iVarA5, f18, f18, null), C2558y.f23307e, c6994q8, 3120);
                c6994q = c6994q8;
            }
            c6994q.Y(false);
            c6994q.Y(true);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: wa.I0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    Bitmap bitmap9 = bitmap7;
                    Bitmap bitmap10 = bitmap8;
                    J0.b(iVar, colors, bitmap, bitmap2, bitmap3, bitmap4, bitmap5, bitmap6, bitmap9, bitmap10, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
