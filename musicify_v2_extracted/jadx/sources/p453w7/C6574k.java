package p453w7;

import E1.M;
import K.C1565w;
import O0.c;
import O0.e;
import O0.h;
import O0.i;
import Rb.n;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.O0;
import S.Y0;
import S.r1;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.ui.modal.L;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.a;
import p036bc.g;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p507z1.X;

/* JADX INFO: renamed from: w7.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6574k {
    /* JADX WARN: Code duplicated, block: B:21:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:23:? A[RETURN, SYNTHETIC] */
    public static final void a(final boolean z10, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994q;
        S0 s0A0;
        C6994q c6994qI = interfaceC6988n.i(-124899573);
        if (((i10 | (c6994qI.c(z10) ? 4 : 2)) & 3) != 2 || !c6994qI.j()) {
            if (z10) {
                Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
                C2057e.c cVar = C2057e.f18735e;
                e.b bVar = c.a.f14349k;
                i.a aVar = i.a.f14365a;
                i iVarE = C2062f1.e(O0.h(aVar, 0.0f, L.f50714c, 1), 1.0f);
                C2047a1 c2047a1A = Y0.a(cVar, bVar, c6994qI, 54);
                int iHashCode = Long.hashCode(c6994qI.f86140T);
                J0 j0T = c6994qI.T();
                i iVarC = h.c(iVarE, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                E.a aVar2 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
                H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
                H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
                String string = context.getString(R.string.pledit_betabadge);
                l.f(string, "getString(...)");
                E1 e10 = n.f17010e;
                X xA = X.a(((g) c6994qI.y(e10)).f35708k.d(c6994qI), 0L, ExtensionsKt.g(c6994qI), null, null, 0L, null, 0, 0L, null, null, 0, 16777213);
                E1 e11 = n.f17009d;
                S5.b(string, C2062f1.w(O0.g(C1565w.b(aVar, ((a) c6994qI.y(e11)).f35614A, p003a0.h.a(6)).d1(new r1()), M.f(c6994qI, R.dimen.smaller_margin_6), M.f(c6994qI, R.dimen.smaller_margin_2)), null, 3), ((a) c6994qI.y(e11)).f35624K, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, xA, c6994qI, 0, 0, 130040);
                String string2 = context.getString(R.string.pledit_betabadge_message);
                l.f(string2, "getString(...)");
                S5.b(string2, O0.j(C2062f1.v(aVar, null, 3).d1(new r1()), 4, 0.0f, 0.0f, 0.0f, 14), ((a) c6994qI.y(e11)).f35615B, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) c6994qI.y(e10)).f35689B.d(c6994qI), c6994qI, 0, 0, 131064);
                c6994q = c6994qI;
                c6994q.Y(true);
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p(z10, i10) { // from class: w7.j

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ boolean f80493a;

                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(1);
                        C6574k.a(this.f80493a, (InterfaceC6988n) obj, iM);
                        return Unit.f62964a;
                    }
                };
            }
        }
        c6994qI.I();
        c6994q = c6994qI;
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(z10, i10) { // from class: w7.j

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ boolean f80493a;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    C6574k.a(this.f80493a, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
