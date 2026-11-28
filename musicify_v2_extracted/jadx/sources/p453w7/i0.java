package p453w7;

import K.C1565w;
import Kf.f;
import O0.c;
import O0.h;
import O0.i;
import Rb.n;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import V0.C2558y;
import V0.a0;
import Y5.r;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p178i6.g;
import p252m1.InterfaceC5434a0;
import p277n7.a;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p446w0.C6500t2;
import p446w0.N1;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f80492a = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        Method enclosingMethod = a.class.getEnclosingMethod();
        if (enclosingMethod != null) {
            enclosingMethod.getName();
        }
    }

    public static final void a(final i modifier, final p277n7.a.C0776a c0776a, final boolean z10, final p308oi.a onClickCamera, InterfaceC6988n interfaceC6988n, final int i10) {
        boolean z11;
        l.g(modifier, "modifier");
        l.g(onClickCamera, "onClickCamera");
        C6994q c6994qI = interfaceC6988n.i(1472374915);
        int i11 = i10 | (c6994qI.O(modifier) ? 4 : 2) | (c6994qI.C(c0776a) ? 32 : 16) | (c6994qI.c(z10) ? 256 : 128) | (c6994qI.C(onClickCamera) ? 2048 : 1024);
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            i.a aVar = i.a.f14365a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(aVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            C2086q c2086q = C2086q.f18836a;
            c6994qI.P(-1475126154);
            List<String> list = c0776a.f65772i;
            if (list == null) {
                z11 = false;
            } else if (list.size() > 1) {
                c6994qI.P(-476208150);
                Z.b(i11 & 14, modifier, list, c6994qI);
                c6994qI.Y(false);
                z11 = false;
            } else {
                c6994qI.P(-476080554);
                i iVarN = C2062f1.n(modifier, BR.horizontalMargin);
                g.a aVar3 = new g.a(context);
                aVar3.f59616c = list.get(0);
                r.b(aVar3.a(), null, iVarN, null, null, c6994qI, 48, 4088);
                if (!z10 && c0776a.f65773j) {
                    i iVarA = c2086q.a(C1565w.b(C2062f1.n(f.f(aVar, p003a0.h.f28635a), 64), C2558y.b(((p036bc.a) c6994qI.y(n.f17009d)).l, 0.2f), a0.f23213a), c.a.f14343e);
                    c6994qI.P(1370136141);
                    boolean z12 = (i11 & 7168) == 2048;
                    Object objA = c6994qI.A();
                    if (z12 || objA == InterfaceC6988n.a.f86081a) {
                        objA = new C6500t2(1, onClickCamera);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    N1.b((p308oi.a) objA, iVarA, false, null, null, C6567d.f80470a, c6994qI, 1572864, 60);
                    c6994qI = c6994qI;
                }
                z11 = false;
                c6994qI.Y(false);
            }
            c6994qI.Y(z11);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(c0776a, z10, onClickCamera, i10) { // from class: w7.h0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ a.C0776a f80489b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f80490c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f80491d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    a.C0776a c0776a2 = this.f80489b;
                    boolean z13 = this.f80490c;
                    p308oi.a aVar4 = this.f80491d;
                    i0.a(this.f80488a, c0776a2, z13, aVar4, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
