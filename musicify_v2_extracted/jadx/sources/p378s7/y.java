package p378s7;

import K.C1565w;
import Kf.f;
import O0.c;
import O0.i;
import Rb.n;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import V0.C2558y;
import V0.S;
import Y5.r;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.C4153i;
import com.google.android.exoplayer2.C;
import java.lang.reflect.Method;
import kotlin.Unit;
import p003a0.h;
import p036bc.a;
import p036bc.g;
import p042bi.o;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.l;
import p308oi.p;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class y {
    public static final void a(i iVar, final String str, final String str2, final float f10, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        final i iVar2 = iVar;
        C6994q c6994qI = interfaceC6988n.i(-1453462116);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(str) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(str2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.d(f10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.P(633634655);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                Method enclosingMethod = x.class.getEnclosingMethod();
                objA = enclosingMethod != null ? enclosingMethod.getName() : null;
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            if (str == null) {
                c6994qI.P(-1832033461);
                c6994qI.P(633639321);
                Object objA2 = c6994qI.A();
                if (objA2 == c0912a) {
                    objA2 = C4153i.f(str2 == null ? "" : str2);
                    c6994qI.t(objA2);
                }
                String str3 = (String) objA2;
                c6994qI.Y(false);
                i iVarN = C2062f1.n(iVar2, 30);
                E1 e10 = n.f17009d;
                i iVarA = C1565w.a(iVarN, new S(o.t(new C2558y(((a) c6994qI.y(e10)).f35627N), new C2558y(((a) c6994qI.y(e10)).f35628O)), null, (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(0.0f)) << 32), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L), 0), h.f28635a, 4);
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
                int iHashCode = Long.hashCode(c6994qI.f86140T);
                J0 j0T = c6994qI.T();
                i iVarC = O0.h.c(iVarA, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                E.a aVar = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
                H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
                H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
                S5.b(str3, C2086q.f18836a.a(C2062f1.w(i.a.f14365a, null, 3), c.a.f14343e), ((a) c6994qI.y(e10)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) c6994qI.y(n.f17010e)).f35716t.d(c6994qI), c6994qI, 6, 0, 131064);
                c6994qI = c6994qI;
                c6994qI.Y(true);
                c6994qI.Y(false);
                iVar2 = iVar;
            } else {
                c6994qI.P(-1831182170);
                iVar2 = iVar;
                i iVarN2 = C2062f1.n(iVar2, f10);
                p003a0.g gVar = h.f28635a;
                i iVarF = f.f(K.E.a(1, C2558y.f23307e, iVarN2, gVar), gVar);
                i6.g.a aVar2 = new i6.g.a((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b));
                aVar2.f59616c = str;
                p178i6.g gVarA = aVar2.a();
                c6994qI.P(633677496);
                Object objA3 = c6994qI.A();
                if (objA3 == c0912a) {
                    objA3 = new Pb.c(5);
                    c6994qI.t(objA3);
                }
                c6994qI.Y(false);
                r.a(gVarA, iVarF, null, null, (l) objA3, null, null, 0, c6994qI, 100663344, 0, 65272);
                c6994qI.Y(false);
            }
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: s7.w
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    String str4 = str2;
                    float f11 = f10;
                    y.a(iVar2, str, str4, f11, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
