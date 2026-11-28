package Sb;

import V0.C2558y;
import kotlin.Unit;
import p446w0.C6391d4;
import p446w0.C6464o0;
import p446w0.C6478q0;
import p486y0.C6888h;
import p486y0.C6900u;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.l1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2231l1 {
    public static final void a(final boolean z10, final long j10, final p308oi.a onClick, O0.i.a aVar, boolean z11, final S.T0 t9, final H0.h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        boolean z12;
        O0.i.a aVar2;
        V0.f0 f0VarB;
        p446w0.B bD;
        p446w0.F fB;
        final O0.i.a aVar3;
        final boolean z13;
        p446w0.B b10;
        kotlin.jvm.internal.l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(1786441642);
        int i11 = i10 | (c6994qI.c(z10) ? 4 : 2) | (c6994qI.f(j10) ? 32 : 16) | (c6994qI.C(onClick) ? 256 : 128) | 224256 | (c6994qI.O(t9) ? 1048576 : 524288) | 12582912;
        if ((38347923 & i11) == 38347922 && c6994qI.j()) {
            c6994qI.I();
            aVar3 = aVar;
            z13 = z11;
        } else {
            c6994qI.z0();
            if ((i10 & 1) == 0 || c6994qI.g0()) {
                z12 = true;
                aVar2 = O0.i.a.f14365a;
            } else {
                c6994qI.I();
                aVar2 = aVar;
                z12 = z11;
            }
            c6994qI.Z();
            if (z10) {
                c6994qI.P(186925163);
                S.T0 t10 = p446w0.C.f78010a;
                f0VarB = C6391d4.b(C6888h.f84546b, c6994qI);
                c6994qI.Y(false);
            } else {
                c6994qI.P(186985334);
                S.T0 t11 = p446w0.C.f78010a;
                f0VarB = C6391d4.b(C6888h.f84546b, c6994qI);
                c6994qI.Y(false);
            }
            V0.f0 f0Var = f0VarB;
            if (z10) {
                c6994qI.P(187065469);
                C6464o0 c6464o0 = (C6464o0) c6994qI.y(C6478q0.f79637a);
                p446w0.B b11 = c6464o0.f79508X;
                if (b11 == null) {
                    p446w0.B b12 = new p446w0.B(C6478q0.d(c6464o0, C6900u.f84739a), C6478q0.d(c6464o0, C6900u.f84745g), C2558y.b(C6478q0.d(c6464o0, C6900u.f84741c), 0.12f), C2558y.b(C6478q0.d(c6464o0, C6900u.f84742d), 0.38f));
                    c6464o0.f79508X = b12;
                    b10 = b12;
                } else {
                    b10 = b11;
                }
                bD = p446w0.B.b(b10, j10, 0L, 14);
                c6994qI.Y(false);
            } else {
                c6994qI.P(187170249);
                bD = p446w0.C.d((C6464o0) c6994qI.y(C6478q0.f79637a));
                c6994qI.Y(false);
            }
            p446w0.B b13 = bD;
            if (z10) {
                c6994qI.P(187264799);
                fB = new p446w0.F(C6900u.f84740b, C6900u.f84746h, C6900u.f84743e, C6900u.f84744f, 0);
                c6994qI.Y(false);
            } else {
                c6994qI.P(187336874);
                fB = p446w0.C.b(0.0f, 31);
                c6994qI.Y(false);
            }
            int i12 = ((i11 << 3) & 29360128) | ((i11 >> 6) & 1022) | 1572864 | 905969664;
            O0.i.a aVar4 = aVar2;
            boolean z14 = z12;
            p446w0.L.a(onClick, aVar4, z14, f0Var, b13, fB, null, t9, null, hVar, c6994qI, i12, 0);
            aVar3 = aVar4;
            z13 = z14;
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(z10, j10, onClick, aVar3, z13, t9, hVar, i10) { // from class: Sb.k1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ boolean f20273a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ long f20274b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f20275c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ O0.i.a f20276d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ boolean f20277e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ S.T0 f20278f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ H0.h f20279g;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(100663297);
                    H0.h hVar2 = this.f20279g;
                    C2231l1.a(this.f20273a, this.f20274b, this.f20275c, this.f20276d, this.f20277e, this.f20278f, hVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
