package p446w0;

import H0.h;
import H0.i;
import K.E0;
import Sa.C2138l;
import Sa.C2139m;
import V0.C2558y;
import Wb.v;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p020ai.l;
import p308oi.p;
import p311p0.A0;
import p311p0.B0;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.P0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final E1 f78833a;

    static {
        l.b(new C2138l(6));
        f78833a = new E1(new C2139m(3));
    }

    public static final void a(final C6464o0 c6464o0, final T2 t9, final C6384c4 c6384c4, final n6 n6Var, final h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(904511636);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(c6464o0) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(t9) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(c6384c4) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.O(n6Var) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(hVar) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if (c6994qI.s(i11 & 1, (i11 & 9363) != 9362)) {
            c6994qI.z0();
            if ((i10 & 1) != 0 && !c6994qI.g0()) {
                c6994qI.I();
            }
            c6994qI.Z();
            D3 d3A = C3.a(0.0f, 7, 0L, false);
            long j10 = c6464o0.f79511a;
            boolean zF = c6994qI.f(j10);
            Object objA = c6994qI.A();
            if (zF || objA == InterfaceC6988n.a.f86081a) {
                objA = new A0(j10, C2558y.b(j10, 0.4f));
                c6994qI.t(objA);
            }
            F.b(new P0[]{C6478q0.f79637a.b(c6464o0), f78833a.b(t9), E0.f9438a.b(d3A), C6391d4.f79061a.b(c6384c4), B0.f67495a.b((A0) objA), o6.f79570a.b(n6Var)}, i.c(-1750539308, true, new Y1(n6Var, 0, hVar), c6994qI), c6994qI, 56);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.X1
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    h hVar2 = hVar;
                    Z1.a(c6464o0, t9, c6384c4, n6Var, hVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(C6464o0 c6464o0, C6384c4 c6384c4, n6 n6Var, h hVar, InterfaceC6988n interfaceC6988n, int i10) {
        C6464o0 c6464o1;
        h hVar2;
        n6 n6Var2;
        C6384c4 c6384c5;
        C6994q c6994qI = interfaceC6988n.i(-449719819);
        int i11 = (c6994qI.O(c6464o0) ? 4 : 2) | i10 | 144;
        if (c6994qI.s(i11 & 1, (i11 & 1171) != 1170)) {
            c6994qI.z0();
            if ((i10 & 1) == 0 || c6994qI.g0()) {
                c6384c4 = (C6384c4) c6994qI.y(C6391d4.f79061a);
                n6Var = (n6) c6994qI.y(o6.f79570a);
            } else {
                c6994qI.I();
            }
            int i12 = i11 & (-1009);
            C6384c4 c6384c6 = c6384c4;
            n6 n6Var3 = n6Var;
            c6994qI.Z();
            c6464o1 = c6464o0;
            a(c6464o1, (T2) c6994qI.y(f78833a), c6384c6, n6Var3, hVar, c6994qI, (i12 & 14) | 24576);
            hVar2 = hVar;
            c6384c5 = c6384c6;
            n6Var2 = n6Var3;
        } else {
            c6464o1 = c6464o0;
            hVar2 = hVar;
            c6994qI.I();
            n6Var2 = n6Var;
            c6384c5 = c6384c4;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new v(c6464o1, c6384c5, n6Var2, hVar2, i10);
        }
    }
}
