package Sb;

import J3.C1344j;
import V0.C2558y;
import com.apple.android.music.R;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f6 {
    public static final void a(final O0.i iVar, final long j10, String str, final p308oi.a onClick, InterfaceC6988n interfaceC6988n, final int i10) {
        String strS;
        int i11;
        final String str2;
        kotlin.jvm.internal.l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(2144611513);
        int i12 = i10 | (c6994qI.O(iVar) ? 4 : 2) | (c6994qI.f(j10) ? 32 : 16) | 128 | (c6994qI.C(onClick) ? 2048 : 1024);
        if ((i12 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            str2 = str;
        } else {
            c6994qI.z0();
            if ((i10 & 1) == 0 || c6994qI.g0()) {
                strS = O1.q.s(c6994qI, R.string.ax_song_menu_options);
                i11 = i12 & (-897);
            } else {
                c6994qI.I();
                i11 = i12 & (-897);
                strS = str;
            }
            c6994qI.Z();
            c6994qI.P(2064347919);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C1344j.c(c6994qI);
            }
            Q.k kVar = (Q.k) objA;
            c6994qI.Y(false);
            c6994qI.P(2064350505);
            boolean z10 = (i11 & 7168) == 2048;
            Object objA2 = c6994qI.A();
            if (z10 || objA2 == c0912a) {
                objA2 = new c6(0, onClick);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            O0.i iVarB = K.U.b(iVar, kVar, null, false, null, (p308oi.a) objA2, 28);
            c6994qI.P(2064352255);
            boolean zO = c6994qI.O(strS);
            Object objA3 = c6994qI.A();
            if (zO || objA3 == c0912a) {
                objA3 = new d6(strS, 0);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            O0.i iVarB2 = p447w1.v.b(iVarB, false, (p308oi.l) objA3);
            p025b1.d dVarB = p371s0.e.f75170a;
            if (dVarB == null) {
                b1.d.a aVar = new b1.d.a("Filled.MoreVert", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i13 = p025b1.l.f34960a;
                V0.i0 i0Var = new V0.i0(C2558y.f23304b);
                p025b1.e eVar = new p025b1.e();
                eVar.f(12.0f, 8.0f);
                eVar.b(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                eVar.h(-0.9f, -2.0f, -2.0f, -2.0f);
                eVar.h(-2.0f, 0.9f, -2.0f, 2.0f);
                eVar.h(0.9f, 2.0f, 2.0f, 2.0f);
                eVar.a();
                eVar.f(12.0f, 10.0f);
                eVar.b(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                eVar.h(0.9f, 2.0f, 2.0f, 2.0f);
                eVar.h(2.0f, -0.9f, 2.0f, -2.0f);
                eVar.h(-0.9f, -2.0f, -2.0f, -2.0f);
                eVar.a();
                eVar.f(12.0f, 16.0f);
                eVar.b(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                eVar.h(0.9f, 2.0f, 2.0f, 2.0f);
                eVar.h(2.0f, -0.9f, 2.0f, -2.0f);
                eVar.h(-0.9f, -2.0f, -2.0f, -2.0f);
                eVar.a();
                b1.d.a.a(aVar, eVar.f34852a, i0Var);
                dVarB = aVar.b();
                p371s0.e.f75170a = dVarB;
            }
            p446w0.R1.c(dVarB, null, iVarB2, j10, c6994qI, ((i11 << 6) & 7168) | 48, 0);
            str2 = strS;
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(j10, str2, onClick, i10) { // from class: Sb.e6

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ long f20141b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f20142c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f20143d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    String str3 = this.f20142c;
                    p308oi.a aVar2 = this.f20143d;
                    f6.a(this.f20140a, this.f20141b, str3, aVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
