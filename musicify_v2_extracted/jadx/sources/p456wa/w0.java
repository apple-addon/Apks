package p456wa;

import O0.c;
import O0.h;
import O0.i;
import Rb.n;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import S.O0;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p036bc.a;
import p036bc.g;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class w0 {
    public static final void a(final int i10, final i iVar, final String str, String str2, InterfaceC6988n interfaceC6988n) {
        C6994q c6994q;
        int i11;
        boolean z10;
        C6994q c6994q2;
        final String str3;
        C6994q c6994qI = interfaceC6988n.i(-646774177);
        int i12 = i10 | (c6994qI.O(iVar) ? 4 : 2) | (c6994qI.O(str) ? 32 : 16) | (c6994qI.O(str2) ? 256 : 128);
        if ((i12 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            str3 = str2;
            c6994q2 = c6994qI;
        } else {
            i iVarE = C2062f1.e(iVar, 1.0f);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarE, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(-1177245604);
            if (str != null) {
                i11 = i12;
                z10 = false;
                S5.b(str, null, ((a) c6994qI.y(n.f17009d)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) c6994qI.y(n.f17010e)).f35699b.d(c6994qI), c6994qI, (i12 >> 3) & 14, 0, 131066);
                c6994q = c6994qI;
            } else {
                c6994q = c6994qI;
                i11 = i12;
                z10 = false;
            }
            c6994q.Y(z10);
            c6994q.P(-1177237625);
            if (str2 != null) {
                i iVarJ = O0.j(i.a.f14365a, 0.0f, x0.f82193a, 0.0f, 0.0f, 13);
                X xD = ((g) c6994q.y(n.f17010e)).f35716t.d(c6994q);
                C6994q c6994q3 = c6994q;
                str3 = str2;
                S5.b(str3, iVarJ, ((a) c6994q.y(n.f17009d)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, c6994q3, ((i11 >> 6) & 14) | 48, 0, 131064);
                c6994q2 = c6994q3;
            } else {
                c6994q2 = c6994q;
                str3 = str2;
            }
            c6994q2.Y(z10);
            c6994q2.Y(true);
        }
        S0 s0A0 = c6994q2.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(i10, iVar, str, str3) { // from class: wa.v0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ i f82184a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f82185b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f82186c;

                {
                    this.f82184a = iVar;
                    this.f82185b = str;
                    this.f82186c = str3;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    String str4 = this.f82185b;
                    String str5 = this.f82186c;
                    w0.a(iM, this.f82184a, str4, str5, (InterfaceC6988n) obj);
                    return Unit.f62964a;
                }
            };
        }
    }
}
