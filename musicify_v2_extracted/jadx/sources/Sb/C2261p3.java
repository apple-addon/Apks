package Sb;

import K.C1565w;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.p3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2261p3 {
    public static final void a(O0.i iVar, final String text, p003a0.g gVar, long j10, long j11, InterfaceC6988n interfaceC6988n, final int i10) {
        long j12;
        int i11;
        O0.i iVar2;
        p003a0.g gVar2;
        long j13;
        C6994q c6994q;
        final long j14;
        final O0.i iVar3;
        final p003a0.g gVar3;
        final long j15;
        kotlin.jvm.internal.l.g(text, "text");
        C6994q c6994qI = interfaceC6988n.i(476775627);
        int i12 = i10 | 6 | (c6994qI.O(text) ? 32 : 16) | 9344;
        if ((i12 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            gVar3 = gVar;
            j15 = j10;
            j14 = j11;
            c6994q = c6994qI;
            iVar3 = iVar;
        } else {
            c6994qI.z0();
            if ((i10 & 1) == 0 || c6994qI.g0()) {
                O0.i.a aVar = O0.i.a.f14365a;
                p003a0.g gVar4 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35686k;
                p506z0.E1 e10 = Rb.n.f17009d;
                long j16 = ((p036bc.a) c6994qI.y(e10)).f35623J;
                j12 = ((p036bc.a) c6994qI.y(e10)).l;
                i11 = i12 & (-65409);
                iVar2 = aVar;
                gVar2 = gVar4;
                j13 = j16;
            } else {
                c6994qI.I();
                gVar2 = gVar;
                j13 = j10;
                j12 = j11;
                i11 = i12 & (-65409);
                iVar2 = iVar;
            }
            c6994qI.Z();
            c6994q = c6994qI;
            O0.i iVar4 = iVar2;
            long j17 = j12;
            p446w0.S5.b(text, S.O0.h(C1565w.b(iVar2, j13, gVar2), C2268q3.f20408a, 0.0f, 2), j17, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35690C.d(c6994qI), c6994q, (i11 >> 3) & 14, 24576, 114680);
            j14 = j17;
            iVar3 = iVar4;
            gVar3 = gVar2;
            j15 = j13;
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(text, gVar3, j15, j14, i10) { // from class: Sb.o3

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f20357b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p003a0.g f20358c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ long f20359d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ long f20360e;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    long j18 = this.f20359d;
                    long j19 = this.f20360e;
                    C2261p3.a(this.f20356a, this.f20357b, this.f20358c, j18, j19, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
