package p011a9;

import E1.M;
import O0.i;
import Rb.n;
import S.C2062f1;
import S.O0;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.a;
import p036bc.g;
import p308oi.p;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class u {
    public static final void a(final int i10, i.a aVar, final String text, InterfaceC6988n interfaceC6988n) {
        C6994q c6994q;
        final i.a aVar2;
        l.g(text, "text");
        C6994q c6994qI = interfaceC6988n.i(-732546810);
        int i11 = (c6994qI.O(text) ? 4 : 2) | i10 | 48;
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
            aVar2 = aVar;
        } else {
            i.a aVar3 = i.a.f14365a;
            c6994q = c6994qI;
            S5.b(text, O0.g(C2062f1.e(aVar3, 1.0f), M.f(c6994qI, R.dimen.default_padding), M.f(c6994qI, R.dimen.padding_8)), ((a) c6994qI.y(n.f17009d)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) c6994qI.y(n.f17010e)).f35716t.d(c6994qI), c6994q, i11 & 14, 0, 131064);
            aVar2 = aVar3;
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(text, aVar2, i10) { // from class: a9.t

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f28924a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ i.a f28925b;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    String str = this.f28924a;
                    u.a(iM, this.f28925b, str, (InterfaceC6988n) obj);
                    return Unit.f62964a;
                }
            };
        }
    }
}
