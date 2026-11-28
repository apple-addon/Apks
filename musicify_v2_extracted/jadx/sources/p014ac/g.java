package p014ac;

import O0.i;
import Rb.C1872a;
import Rb.n;
import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.p;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g {
    public static final void a(i.a aVar, final String text, X x10, long j10, InterfaceC6988n interfaceC6988n, final int i10) {
        i.a aVar2;
        long jF;
        int i11;
        X x11;
        C6994q c6994q;
        final i.a aVar3;
        final long j11;
        final X x12;
        l.g(text, "text");
        C6994q c6994qI = interfaceC6988n.i(2068604171);
        int i12 = i10 | 6 | (c6994qI.O(text) ? 32 : 16) | 1152;
        if ((i12 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            x12 = x10;
            j11 = j10;
            c6994q = c6994qI;
            aVar3 = aVar;
        } else {
            c6994qI.z0();
            if ((i10 & 1) == 0 || c6994qI.g0()) {
                aVar2 = i.a.f14365a;
                X xD = ((p036bc.g) c6994qI.y(n.f17010e)).l.d(c6994qI);
                jF = C1872a.f(c6994qI);
                i11 = i12 & (-8065);
                x11 = xD;
            } else {
                c6994qI.I();
                i11 = i12 & (-8065);
                aVar2 = aVar;
                x11 = x10;
                jF = j10;
            }
            c6994qI.Z();
            int i13 = ((i11 >> 3) & 14) | 48;
            c6994q = c6994qI;
            aVar3 = aVar2;
            long j12 = jF;
            S5.b(text, aVar3, j12, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x11, c6994q, i13, 0, 131064);
            j11 = j12;
            x12 = x11;
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(text, x12, j11, i10) { // from class: ac.f

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f28985b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ X f28986c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ long f28987d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    X x13 = this.f28986c;
                    long j13 = this.f28987d;
                    g.a(this.f28984a, this.f28985b, x13, j13, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
