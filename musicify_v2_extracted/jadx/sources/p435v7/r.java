package p435v7;

import B7.c;
import E1.M;
import F3.m;
import O0.h;
import O0.i;
import Rb.C1874c;
import Rb.C1875d;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2100x0;
import S.Y0;
import T.a;
import V0.C2558y;
import X6.f;
import com.apple.android.music.collection.mediaapi.viewmodel.C3348b;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p258m7.d;
import p268mh.C5525w;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p378s7.C6283b;
import p378s7.u;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r {
    public static final void a(F f10, C3348b buttonState, c callbacks, C5525w c5525w, InterfaceC6988n interfaceC6988n, int i10) {
        l.g(buttonState, "buttonState");
        l.g(callbacks, "callbacks");
        C6994q c6994qI = interfaceC6988n.i(1373826776);
        int i11 = i10 | (c6994qI.O(f10) ? 4 : 2) | (c6994qI.O(buttonState) ? 32 : 16) | (c6994qI.O(c5525w) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            C1875d c1875dB = C1874c.b(c6994qI);
            c6994qI.P(325598771);
            boolean zO = c6994qI.O(c1875dB);
            Object objA = c6994qI.A();
            d dVar = c1875dB.f16993c;
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                float f11 = C6283b.f75346g;
                boolean z10 = c1875dB.f16991a;
                float f12 = z10 ? 0.04f : 0.02f;
                float f13 = z10 ? 0.04f : 0.05f;
                float f14 = 0.02f + f12 + f13;
                long j10 = z10 ? C2558y.f23307e : C2558y.f23304b;
                C6283b c6283b = new C6283b(C2558y.b(j10, f12), C2558y.b(j10, f13), C2558y.b(j10, f14), z10 ? 17 : 16, m.c(dVar.f65124a), m.c(dVar.f65125b));
                c6994qI.t(c6283b);
                objA = c6283b;
            }
            c6994qI.Y(false);
            i.a aVar = i.a.f14365a;
            t tVar = f10.l;
            M.c(C2062f1.f(aVar, tVar.f77535a), c6994qI);
            b(null, (C6283b) objA, buttonState, callbacks, c5525w, m.c(dVar.f65124a), f10.f77437d, tVar.f77536b, c6994qI, (i11 << 3) & 65408);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new f(f10, buttonState, callbacks, c5525w, i10, 2);
        }
    }

    public static final void b(i.a aVar, final C6283b collectionActionButtonStyle, final C3348b buttonState, final c callbacks, final C5525w c5525w, final long j10, final C2057e.InterfaceC0196e interfaceC0196e, final float f10, InterfaceC6988n interfaceC6988n, final int i10) {
        i.a aVar2;
        final i.a aVar3;
        l.g(collectionActionButtonStyle, "collectionActionButtonStyle");
        l.g(buttonState, "buttonState");
        l.g(callbacks, "callbacks");
        C6994q c6994qI = interfaceC6988n.i(1764320635);
        int i11 = i10 | 6;
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(collectionActionButtonStyle) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(buttonState) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.O(callbacks) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.O(c5525w) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.f(j10) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.O(interfaceC0196e) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c6994qI.d(f10) ? 8388608 : 4194304;
        }
        int i12 = i11;
        if ((4793491 & i12) == 4793490 && c6994qI.j()) {
            c6994qI.I();
            aVar3 = aVar;
        } else {
            i.a aVar4 = i.a.f14365a;
            i iVarE = C2062f1.e(aVar4, 1.0f);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14349k, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarE, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar5 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar5);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(-403592444);
            if (l.c(interfaceC0196e, C2057e.f18735e)) {
                if (0.5f <= 0.0d) {
                    a.a("invalid weight; must be greater than zero");
                }
                M.c(new C2100x0(0.5f > Float.MAX_VALUE ? Float.MAX_VALUE : 0.5f, true), c6994qI);
            }
            c6994qI.Y(false);
            int i13 = (i12 >> 9) & 112;
            int i14 = i12 << 3;
            u.d(ExtensionsKt.b(aVar4, "com.apple.android.music:id/button_shuffle", c6994qI), c5525w, collectionActionButtonStyle, callbacks.f930d, c6994qI, (i14 & 896) | i13);
            M.c(C2062f1.s(aVar4, f10), c6994qI);
            float f11 = 0.5f;
            u.c((i12 >> 12) & 112, j10, ExtensionsKt.b(aVar4, "com.apple.android.music:id/button_play", c6994qI), callbacks.f929c, c6994qI);
            c6994qI.P(-403570119);
            if (buttonState.f39614d) {
                M.c(C2062f1.s(aVar4, f10), c6994qI);
                aVar2 = aVar4;
                u.a(null, ExtensionsKt.b(aVar4, "com.apple.android.music:id/collection_state_menu_item", c6994qI), c5525w, buttonState, collectionActionButtonStyle, callbacks.f931e, c6994qI, ((i12 >> 6) & 896) | (i14 & 7168) | (57344 & (i12 << 9)));
                c6994qI = c6994qI;
            } else {
                aVar2 = aVar4;
            }
            c6994qI.Y(false);
            if (f11 <= 0.0d) {
                a.a("invalid weight; must be greater than zero");
            }
            if (f11 > Float.MAX_VALUE) {
                f11 = Float.MAX_VALUE;
            }
            M.c(new C2100x0(f11, true), c6994qI);
            c6994qI.Y(true);
            aVar3 = aVar2;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: v7.q
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    C5525w c5525w2 = c5525w;
                    C2057e.InterfaceC0196e interfaceC0196e2 = interfaceC0196e;
                    float f12 = f10;
                    r.b(aVar3, collectionActionButtonStyle, buttonState, callbacks, c5525w2, j10, interfaceC0196e2, f12, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
