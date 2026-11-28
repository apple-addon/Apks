package p033b9;

import E1.M;
import K.U;
import O0.i;
import Rb.n;
import S.O0;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import p036bc.g;
import p308oi.a;
import p308oi.p;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class P {
    public static final void a(final String str, final a<Unit> aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-976336644);
        int i11 = i10 | (c6994qI.O(str) ? 4 : 2) | (c6994qI.C(aVar) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            c6994q = c6994qI;
            S5.b(str, O0.f(U.c(i.a.f14365a, false, null, null, aVar, 15), M.f(c6994qI, R.dimen.default_padding)), ((p036bc.a) c6994qI.y(n.f17009d)).f35623J, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) c6994qI.y(n.f17010e)).f35710n.d(c6994qI), c6994q, i11 & 14, 0, 131064);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(str, aVar, i10) { // from class: b9.O

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f35441a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ a f35442b;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    P.a(this.f35441a, this.f35442b, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
