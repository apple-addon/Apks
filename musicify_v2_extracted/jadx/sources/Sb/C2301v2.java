package Sb;

import S.C2062f1;
import S.C2076l;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5453k;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Sb.v2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2301v2 {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final String initials, final String str, float f10, O0.i.a aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        O0.i.a aVar2;
        float f11;
        kotlin.jvm.internal.l.g(initials, "initials");
        C6994q c6994qI = interfaceC6988n.i(-129021367);
        int i11 = (c6994qI.O(initials) ? 4 : 2) | i10 | (c6994qI.O(str) ? 32 : 16);
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.d(f10) ? 256 : 128;
        }
        int i12 = i11 | 3072;
        if ((i12 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            aVar2 = aVar;
            f11 = f10;
        } else {
            O0.i.a aVar3 = O0.i.a.f14365a;
            O0.i iVarD1 = C2062f1.n(Kf.f.f(aVar3, p003a0.h.f28635a), f10).d1(aVar3);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarD1, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(-1904490126);
            boolean z10 = (i12 & 112) == 32;
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z10 || objA == c0912a) {
                objA = C4.f.h(Boolean.FALSE);
                c6994qI.t(objA);
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
            c6994qI.Y(false);
            if (str == null || str.length() == 0 || ((Boolean) interfaceC7000t0.getValue()).booleanValue()) {
                aVar2 = aVar3;
                c6994qI.P(1090464242);
                int i13 = (i12 & 14) | ((i12 >> 3) & 112);
                f11 = f10;
                N1.b(initials, f11, null, c6994qI, i13);
                c6994qI.Y(false);
            } else {
                c6994qI.P(1090590877);
                O0.i iVarD = C2062f1.d(aVar3, 1.0f);
                String strA = p199j7.a.SPECIFIC_RECTANGLE.a();
                InterfaceC5453k.a.C0769a c0769a = InterfaceC5453k.a.f64979a;
                c6994qI.P(-1904472868);
                boolean zO = c6994qI.O(interfaceC7000t0);
                Object objA2 = c6994qI.A();
                if (zO || objA2 == c0912a) {
                    objA2 = new Ba.W(interfaceC7000t0, 1);
                    c6994qI.t(objA2);
                }
                c6994qI.Y(false);
                aVar2 = aVar3;
                F0.a(iVarD, 1.0f, str, strA, null, c0769a, null, null, 0, null, null, null, (p308oi.l) objA2, c6994qI, ((i12 << 3) & 896) | 196662, 0, 4048);
                c6994qI.Y(false);
                f11 = f10;
            }
            c6994qI.Y(true);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            final float f12 = f11;
            final O0.i.a aVar5 = aVar2;
            s0A0.f85921d = new p308oi.p() { // from class: Sb.u2
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    float f13 = f12;
                    O0.i.a aVar6 = aVar5;
                    C2301v2.a(initials, str, f13, aVar6, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
