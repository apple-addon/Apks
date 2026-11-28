package p221k8;

import Nj.K;
import O0.c;
import O0.h;
import O0.i;
import Rb.C1878g;
import Rb.n;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import S.T0;
import Sa.b0;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.profiles.A;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p446w0.B;
import p446w0.C;
import p446w0.C6456n;
import p446w0.C6464o0;
import p446w0.C6478q0;
import p446w0.L;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: renamed from: k8.l1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5205l1 {

    /* JADX INFO: renamed from: k8.l1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f62425a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f62426b;

        public a(p308oi.a aVar, Context context) {
            this.f62425a = context;
            this.f62426b = aVar;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                i.a aVar = i.a.f14365a;
                i iVarE = C2062f1.e(aVar, 1.0f);
                C2103z c2103zA = C2099x.a(C2057e.g(8), c.a.f14350m, interfaceC6988n2, 6);
                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                J0 j0Q = interfaceC6988n2.q();
                i iVarC = h.c(iVarE, interfaceC6988n2);
                InterfaceC5563g.f66765I.getClass();
                E.a aVar2 = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n2.k() == null) {
                    K.g();
                    throw null;
                }
                interfaceC6988n2.G();
                if (interfaceC6988n2.g()) {
                    interfaceC6988n2.H(aVar2);
                } else {
                    interfaceC6988n2.r();
                }
                H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                interfaceC6988n2.P(733959880);
                Context context = this.f62425a;
                boolean zC = interfaceC6988n2.C(context);
                p308oi.a<Unit> aVar3 = this.f62426b;
                boolean zO = interfaceC6988n2.O(aVar3) | zC;
                Object objA = interfaceC6988n2.A();
                if (zO || objA == InterfaceC6988n.a.f86081a) {
                    objA = new b0(context, 1, aVar3);
                    interfaceC6988n2.t(objA);
                }
                p308oi.a aVar4 = (p308oi.a) objA;
                interfaceC6988n2.J();
                i iVarE2 = C2062f1.e(aVar, 1.0f);
                T0 t9 = C.f78010a;
                E1 e10 = C6478q0.f79637a;
                B bC = C.c((C6464o0) interfaceC6988n2.y(e10));
                E1 e11 = n.f17009d;
                L.a(aVar4, iVarE2, false, null, B.b(bC, ((p036bc.a) interfaceC6988n2.y(e11)).f35623J, 0L, 14), null, null, null, null, C5209n.f62448b, interfaceC6988n2, 805306416, 492);
                L.a(aVar3, C2062f1.e(aVar, 1.0f), false, null, B.b(C.c((C6464o0) interfaceC6988n2.y(e10)), ((p036bc.a) interfaceC6988n2.y(e11)).f35666y, ((p036bc.a) interfaceC6988n2.y(e11)).f35667z, 12), null, null, null, null, C5209n.f62449c, interfaceC6988n2, 805306416, 492);
                interfaceC6988n2.u();
            }
            return Unit.f62964a;
        }
    }

    public static final void a(p308oi.a<Unit> onDismiss, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994q;
        l.g(onDismiss, "onDismiss");
        C6994q c6994qI = interfaceC6988n.i(452188406);
        if ((i10 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            i iVarB = ExtensionsKt.b(i.a.f14365a, "concert_hub_location_prompt", c6994qI);
            c6994qI.P(1654269418);
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new C1878g(6);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            c6994q = c6994qI;
            C6456n.a((p308oi.a) objA, C5209n.f62447a, iVarB, H0.i.c(303148396, true, new a(onDismiss, context), c6994qI), null, C5209n.f62450d, null, 0L, 0L, 0L, 0L, 0.0f, null, c6994q, 1575990, 0, 16304);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new A(i10, 1, onDismiss);
        }
    }
}
