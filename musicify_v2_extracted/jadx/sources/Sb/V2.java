package Sb;

import I.C1239g;
import I.C1251m;
import V0.C2541g;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.playback.BR;
import p252m1.InterfaceC5453k;
import p312p1.C5675o0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class V2 {
    public static final void a(R2 r10, int i10, InterfaceC5453k interfaceC5453k, O0.i iVar, p308oi.a aVar, InterfaceC6988n interfaceC6988n, int i11) {
        int i12;
        C6994q c6994qI = interfaceC6988n.i(-729838865);
        if ((i11 & 6) == 0) {
            i12 = (c6994qI.O(r10) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c6994qI.e(i10) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i12 |= c6994qI.O(interfaceC5453k) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c6994qI.O(iVar) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c6994qI.C(aVar) ? 16384 : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i12 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
        } else {
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            c6994qI.P(107544267);
            boolean z10 = (i12 & 57344) == 16384;
            Object objA = c6994qI.A();
            if (z10 || objA == c0912a) {
                objA = new S2(0, aVar);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            O0.i iVarA = V0.L.a(iVar, (p308oi.l) objA);
            if (r10 instanceof R2.b) {
                c6994qI.P(-960925540);
                c6994qI.P(107550504);
                C2541g c2541g = ((R2.b) r10).f19745a;
                boolean zO = c6994qI.O(c2541g);
                Object objA2 = c6994qI.A();
                if (zO || objA2 == c0912a) {
                    objA2 = new Z0.a(c2541g);
                    c6994qI.t(objA2);
                }
                c6994qI.Y(false);
                K.A0.a((Z0.a) objA2, null, iVarA, null, interfaceC5453k, 0.0f, null, c6994qI, 56 | ((i12 << 6) & 57344), 104);
                c6994qI.Y(false);
            } else if (r10.equals(R2.c.f19747a)) {
                c6994qI.P(-960673200);
                K.A0.a(p411u1.c.a(i10, c6994qI, (i12 >> 3) & 14), null, iVarA, null, interfaceC5453k, 0.0f, null, c6994qI, 56 | ((i12 << 6) & 57344), 104);
                c6994qI.Y(false);
            } else {
                if (!r10.equals(R2.a.f19744a)) {
                    throw J3.A.a(107546173, c6994qI, false);
                }
                c6994qI.P(107571401);
                E1.M.c(iVar, c6994qI);
                c6994qI.Y(false);
            }
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new T2(r10, i10, interfaceC5453k, iVar, aVar, i11);
        }
    }

    public static final R2 b(String str, float f10, float f11, float f12, String str2, InterfaceC6988n interfaceC6988n) {
        InterfaceC7000t0 interfaceC7000t0;
        interfaceC6988n.P(2139888171);
        String strA = com.apple.android.music.common.coil.a.PNG.a();
        Context context = (Context) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29972b);
        O1.c cVar = (O1.c) interfaceC6988n.y(C5675o0.f67966h);
        int iX0 = cVar.x0(f10);
        int iX1 = cVar.x0(f11);
        if (str == null || Gj.A.Q(str)) {
            R2.c cVar2 = R2.c.f19747a;
            interfaceC6988n.J();
            return cVar2;
        }
        if (iX0 <= 0 || iX1 <= 0) {
            R2.a aVar = R2.a.f19744a;
            interfaceC6988n.J();
            return aVar;
        }
        interfaceC6988n.P(1654393131);
        boolean zO = interfaceC6988n.O(str) | interfaceC6988n.e(iX0) | interfaceC6988n.e(iX1) | interfaceC6988n.O(str2) | interfaceC6988n.O(strA);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (zO || objA == obj) {
            objA = C4.f.h(R2.a.f19744a);
            interfaceC6988n.t(objA);
        }
        InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) objA;
        interfaceC6988n.J();
        Object[] objArr = {str, Integer.valueOf(iX0), Integer.valueOf(iX1), Float.valueOf(f12), str2, strA};
        interfaceC6988n.P(1654406317);
        boolean zC = interfaceC6988n.C(context) | interfaceC6988n.O(str) | interfaceC6988n.O(str2) | interfaceC6988n.O(strA) | interfaceC6988n.e(iX0) | interfaceC6988n.e(iX1) | interfaceC6988n.O(interfaceC7000t1);
        Object objA2 = interfaceC6988n.A();
        if (zC || objA2 == obj) {
            interfaceC7000t0 = interfaceC7000t1;
            Object u9 = new U2(context, str, f12, str2, strA, iX0, iX1, interfaceC7000t0, null);
            interfaceC6988n.t(u9);
            objA2 = u9;
        } else {
            interfaceC7000t0 = interfaceC7000t1;
        }
        interfaceC6988n.J();
        p506z0.V.h(objArr, (p308oi.p) objA2, interfaceC6988n);
        R2 r10 = (R2) interfaceC7000t0.getValue();
        interfaceC6988n.J();
        return r10;
    }

    public static final p506z0.D1 c(R2 artwork, String str, InterfaceC6988n interfaceC6988n) {
        kotlin.jvm.internal.l.g(artwork, "artwork");
        interfaceC6988n.P(899376556);
        float f10 = artwork instanceof R2.a ? 0.0f : 1.0f;
        R2.b bVar = artwork instanceof R2.b ? (R2.b) artwork : null;
        p506z0.D1 d1B = C1239g.b(f10, (bVar == null || !bVar.f19746b) ? C1251m.f(100, 0, null, 6) : C1251m.d(), str, interfaceC6988n, 3072, 20);
        interfaceC6988n.J();
        return d1B;
    }
}
