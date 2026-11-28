package Sb;

import V0.C2558y;
import kotlin.Unit;
import p446w0.C6464o0;
import p446w0.C6478q0;
import p486y0.C6901v;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2217j1 {
    public static final void a(final boolean z10, final long j10, final p308oi.a onClick, O0.i.a aVar, boolean z11, final H0.h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        p446w0.H1 h1A;
        final boolean z12;
        C6994q c6994q;
        final O0.i.a aVar2;
        kotlin.jvm.internal.l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(-729977701);
        int i11 = i10 | (c6994qI.c(z10) ? 4 : 2) | (c6994qI.f(j10) ? 32 : 16) | (c6994qI.C(onClick) ? 256 : 128) | 27648;
        if ((74899 & i11) == 74898 && c6994qI.j()) {
            c6994qI.I();
            aVar2 = aVar;
            c6994q = c6994qI;
            z12 = z11;
        } else {
            O0.i.a aVar3 = O0.i.a.f14365a;
            if (z10) {
                c6994qI.P(-1673783332);
                C6464o0 c6464o0 = (C6464o0) c6994qI.y(C6478q0.f79637a);
                p446w0.H1 h3 = c6464o0.f79524g0;
                if (h3 == null) {
                    h3 = new p446w0.H1(C6478q0.d(c6464o0, C6901v.f84747a), C6478q0.d(c6464o0, C6901v.f84752f), C2558y.b(C6478q0.d(c6464o0, C6901v.f84748b), C6901v.f84749c), C2558y.b(C6478q0.d(c6464o0, C6901v.f84750d), C6901v.f84751e));
                    c6464o0.f79524g0 = h3;
                }
                h1A = p446w0.H1.a(h3, j10, 0L, 0L, 14);
                c6994qI.Y(false);
            } else {
                c6994qI.P(-1673670740);
                h1A = p446w0.I1.a(c6994qI);
                c6994qI.Y(false);
            }
            p446w0.N1.a(onClick, null, h1A, hVar, c6994qI, ((i11 >> 6) & 1022) | 1572864);
            z12 = true;
            c6994q = c6994qI;
            aVar2 = aVar3;
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(z10, j10, onClick, aVar2, z12, hVar, i10) { // from class: Sb.i1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ boolean f20203a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ long f20204b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f20205c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ O0.i.a f20206d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ boolean f20207e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ H0.h f20208f;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(196609);
                    H0.h hVar2 = this.f20208f;
                    C2217j1.a(this.f20203a, this.f20204b, this.f20205c, this.f20206d, this.f20207e, hVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
