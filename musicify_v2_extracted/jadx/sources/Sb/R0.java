package Sb;

import S.C2062f1;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class R0 {
    public static final void a(final O0.i iVar, final String text, final C2332z5 c2332z5, final p308oi.a aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994q;
        kotlin.jvm.internal.l.g(text, "text");
        C6994q c6994qI = interfaceC6988n.i(-1654962183);
        int i11 = i10 | (c6994qI.O(iVar) ? 4 : 2) | (c6994qI.O(text) ? 32 : 16) | (c6994qI.O(c2332z5) ? 256 : 128) | (c6994qI.C(aVar) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            c6994qI.z0();
            if ((i10 & 1) != 0 && !c6994qI.g0()) {
                c6994qI.I();
            }
            c6994qI.Z();
            p036bc.s sVar = c2332z5.f20611a;
            p507z1.X xD = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35715s.d(c6994qI);
            c6994qI.P(343757927);
            int i12 = ExtensionsKt.n(c6994qI) ? 2 : 1;
            c6994qI.Y(false);
            X5 x10 = new X5(text, sVar.f35858a, xD, i12);
            p036bc.s sVar2 = c2332z5.f20614d;
            O0.i iVarE = p493y7.E.e(C2062f1.e(C2062f1.h(iVar, p493y7.G.f84907a, 0.0f, 2), 1.0f), c2332z5, aVar, c6994qI, (i11 >> 3) & 1008);
            boolean zN = ExtensionsKt.n(c6994qI);
            float f10 = p493y7.G.f84911e;
            if (zN) {
                f10 += p493y7.G.f84912f;
            }
            c6994q = c6994qI;
            W5.b(S.O0.g(iVarE, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b, f10), null, false, sVar2.f35858a, x10, null, false, c6994q, BR.showDescription, 98);
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(text, c2332z5, aVar, i10) { // from class: Sb.Q0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f19710b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ C2332z5 f19711c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f19712d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    C2332z5 c2332z6 = this.f19711c;
                    p308oi.a aVar2 = this.f19712d;
                    R0.a(this.f19709a, this.f19710b, c2332z6, aVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
