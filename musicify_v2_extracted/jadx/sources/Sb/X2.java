package Sb;

import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class X2 {
    public static final void a(O0.i.a aVar, final String title, String str, InterfaceC6988n interfaceC6988n, final int i10) {
        final String str2;
        C6994q c6994q;
        final O0.i.a aVar2;
        kotlin.jvm.internal.l.g(title, "title");
        C6994q c6994qI = interfaceC6988n.i(1702419637);
        int i11 = i10 | 6 | (c6994qI.O(title) ? 32 : 16) | (c6994qI.O(str) ? 256 : 128);
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            str2 = str;
            c6994q = c6994qI;
            aVar2 = aVar;
        } else {
            O0.i.a aVar3 = O0.i.a.f14365a;
            O0.i iVarE = C2062f1.e(S.O0.j(aVar3, E1.M.f(c6994qI, R.dimen.default_padding), 0.0f, E1.M.f(c6994qI, R.dimen.default_padding), E1.M.f(c6994qI, R.dimen.default_padding), 2), 1.0f);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarE, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            p506z0.E1 e10 = Rb.n.f17010e;
            p507z1.X xD = ((p036bc.g) c6994qI.y(e10)).f35716t.d(c6994qI);
            p506z0.E1 e11 = Rb.n.f17009d;
            p446w0.S5.b(title, null, ((p036bc.a) c6994qI.y(e11)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, c6994qI, (i11 >> 3) & 14, 0, 131066);
            c6994qI.P(439879213);
            if (str == null) {
                c6994q = c6994qI;
                str2 = str;
            } else {
                str2 = str;
                p446w0.S5.b(str2, null, ((p036bc.a) c6994qI.y(e11)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(e10)).f35716t.d(c6994qI), c6994qI, 0, 0, 131066);
                c6994q = c6994qI;
            }
            c6994q.Y(false);
            c6994q.Y(true);
            aVar2 = aVar3;
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(title, str2, i10) { // from class: Sb.W2

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f19919b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f19920c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    String str3 = this.f19919b;
                    String str4 = this.f19920c;
                    X2.a(this.f19918a, str3, str4, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
