package Sb;

import J3.C1344j;
import S.C2062f1;
import V0.C2558y;
import kotlin.Unit;
import p446w0.C6464o0;
import p446w0.C6478q0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.m3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2240m3 {
    public static final void a(final O0.i iVar, final String text, int i10, final long j10, p308oi.a aVar, InterfaceC6988n interfaceC6988n, final int i11) {
        final int i12;
        C6994q c6994q;
        final p308oi.a aVar2 = aVar;
        kotlin.jvm.internal.l.g(text, "text");
        C6994q c6994qI = interfaceC6988n.i(-2100709766);
        int i13 = i11 | (c6994qI.O(text) ? 32 : 16) | 3072 | (c6994qI.f(j10) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.C(aVar2) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE);
        if ((74899 & i13) == 74898 && c6994qI.j()) {
            c6994qI.I();
            i12 = i10;
            c6994q = c6994qI;
        } else {
            float f10 = C2247n3.f20334a;
            O0.i iVarB = C2062f1.b(iVar, 0.0f, f10, 1);
            p003a0.g gVarA = p003a0.h.a(f10 / 2);
            S.T0 t9 = p446w0.C.f78010a;
            long j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z;
            long j12 = C2558y.f23311i;
            C6464o0 c6464o0 = (C6464o0) c6994qI.y(C6478q0.f79637a);
            p446w0.B b10 = c6464o0.f79509Y;
            if (b10 == null) {
                long j13 = C2558y.f23310h;
                b10 = new p446w0.B(j13, C6478q0.d(c6464o0, p486y0.C.f84185c), j13, C2558y.b(C6478q0.d(c6464o0, p486y0.C.f84183a), p486y0.C.f84184b));
                c6464o0.f79509Y = b10;
            }
            p446w0.B bA = b10.a(j10, j11, j12, j12);
            S.T0 t0A = S.O0.a(C2247n3.f20335b, 2);
            c6994qI.P(-1438208226);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C1344j.c(c6994qI);
            }
            Q.k kVar = (Q.k) objA;
            c6994qI.Y(false);
            c6994qI.P(-1438206328);
            boolean z10 = (i13 & 458752) == 131072;
            Object objA2 = c6994qI.A();
            if (z10 || objA2 == c0912a) {
                aVar2 = aVar;
                objA2 = new C2219j3(0, aVar2);
                c6994qI.t(objA2);
            } else {
                aVar2 = aVar;
            }
            p308oi.a aVar3 = (p308oi.a) objA2;
            c6994qI.Y(false);
            i12 = i10;
            c6994q = c6994qI;
            p446w0.L.b(aVar3, iVarB, false, gVarA, bA, null, t0A, kVar, H0.i.c(124648684, true, new C2233l3(i12, text), c6994qI), c6994q, 918552576);
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(text, i12, j10, aVar2, i11) { // from class: Sb.k3

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f20282b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ int f20283c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ long f20284d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f20285e;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(391);
                    long j14 = this.f20284d;
                    p308oi.a aVar4 = this.f20285e;
                    C2240m3.a(this.f20281a, this.f20282b, this.f20283c, j14, aVar4, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
