package p446w0;

import F3.m;
import F9.f;
import H.W0;
import I.D;
import K.V0;
import Nj.K;
import O0.e;
import O0.h;
import O0.i;
import S.C2047a1;
import S.C2053c1;
import S.C2057e;
import S.C2064g0;
import S.C2076l;
import S.Y0;
import S.y1;
import V0.C2558y;
import Z2.C2748d;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.google.android.exoplayer2.util.Log;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p173i1.E;
import p173i1.M;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p447w1.v;
import p466x0.InterfaceC6723a0;
import p486y0.A;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p506z0.T;

/* JADX INFO: renamed from: w0.u1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6506u1 implements InterfaceC6475p4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C6506u1 f79794a = new C6506u1();

    /* JADX INFO: renamed from: w0.u1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f79795a = new a();

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(E e10, Continuation<? super Unit> continuation) {
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: w0.u1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C6482q4 f79796a;

        public b(C6482q4 c6482q4) {
            this.f79796a = c6482q4;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                C2057e.d dVar = C2057e.f18732b;
                e.b bVar = O0.c.a.f14349k;
                C6482q4 c6482q4 = this.f79796a;
                i.a aVar = i.a.f14365a;
                C2047a1 c2047a1A = Y0.a(dVar, bVar, interfaceC6988n2, 54);
                int iK = interfaceC6988n2.K();
                J0 j0Q = interfaceC6988n2.q();
                i iVarC = h.c(aVar, interfaceC6988n2);
                InterfaceC5563g.f66765I.getClass();
                o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
                H1.c(c2047a1A, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                InterfaceC5563g.a.b bVar2 = InterfaceC5563g.a.f66772g;
                if (interfaceC6988n2.g() || !l.c(interfaceC6988n2.A(), Integer.valueOf(iK))) {
                    f.d(iK, interfaceC6988n2, iK, bVar2);
                }
                H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                c6482q4.f79663g.invoke(C2053c1.f18727a, interfaceC6988n2, 6);
                interfaceC6988n2.u();
            } else {
                interfaceC6988n2.I();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: w0.u1$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.a<C2558y> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C6482q4 f79797a;

        public c(C6482q4 c6482q4) {
            this.f79797a = c6482q4;
        }

        @Override // p308oi.a
        public final C2558y invoke() {
            j6 j6Var = this.f79797a.f79666j;
            j6Var.getClass();
            return new C2558y(m.C(j6Var.f79288a, j6Var.f79289b, D.f6596c.a(0.0f)));
        }
    }

    @Override // p446w0.InterfaceC6475p4
    public final void a(final C6482q4 c6482q4, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994q;
        int i11 = 8;
        C6994q c6994qI = interfaceC6988n.i(2137486921);
        int i12 = (c6994qI.O(c6482q4) ? 4 : 2) | i10;
        if (c6994qI.s(i12 & 1, (i12 & 3) != 2)) {
            float f10 = c6482q4.f79664h;
            if (Float.isNaN(f10) || (Float.floatToRawIntBits(f10) & Log.LOG_LEVEL_OFF) >= 2139095040) {
                throw new IllegalArgumentException("The expandedHeight is expected to be specified and finite");
            }
            j6 j6Var = c6482q4.f79666j;
            boolean zO = c6994qI.O(j6Var) | c6994qI.O(null);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = C4.f.f(new c(c6482q4));
                c6994qI.t(objA);
            }
            D1 d1A = W0.a(((C2558y) ((D1) objA).getValue()).f23313a, U2.b(A.DefaultEffects, c6994qI), c6994qI);
            H0.h hVarC = H0.i.c(-1658896622, true, new b(c6482q4), c6994qI);
            c6994qI.P(690108113);
            c6994qI.Y(false);
            i.a aVar = i.a.f14365a;
            i iVarD1 = c6482q4.f79657a.d1(aVar);
            boolean zO2 = c6994qI.O(d1A);
            Object objA2 = c6994qI.A();
            if (zO2 || objA2 == c0912a) {
                objA2 = new C2064g0(d1A, i11);
                c6994qI.t(objA2);
            }
            i iVarA = S0.l.a(iVarD1, (p308oi.l) objA2);
            Object objA3 = c6994qI.A();
            if (objA3 == c0912a) {
                objA3 = new I.J0(10);
                c6994qI.t(objA3);
            }
            i iVarB = v.b(iVarA, false, (p308oi.l) objA3);
            Unit unit = Unit.f62964a;
            Object objA4 = c6994qI.A();
            if (objA4 == c0912a) {
                objA4 = a.f79795a;
                c6994qI.t(objA4);
            }
            i iVarB2 = M.b(iVarB, unit, (PointerInputEventHandler) objA4);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iK = c6994qI.K();
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarB2, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (c6994qI.f86139S || !l.c(c6994qI.A(), Integer.valueOf(iK))) {
                F9.b.b(iK, c6994qI, iK, bVar);
            }
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            i iVarG = Kf.f.g(y1.c(aVar, c6482q4.f79665i));
            T t9 = C6511v.f79860a;
            boolean z10 = (i12 & 14) == 4;
            Object objA5 = c6994qI.A();
            if (z10 || objA5 == c0912a) {
                objA5 = new InterfaceC6723a0() { // from class: w0.t1
                    @Override // p466x0.InterfaceC6723a0
                    public final float invoke() {
                        c6482q4.getClass();
                        return 0.0f;
                    }
                };
                c6994qI.t(objA5);
            }
            InterfaceC6723a0 interfaceC6723a0 = (InterfaceC6723a0) objA5;
            long j10 = j6Var.f79290c;
            C2057e.c cVar = C2057e.f18735e;
            Object objA6 = c6994qI.A();
            if (objA6 == c0912a) {
                objA6 = new V0(8);
                c6994qI.t(objA6);
            }
            C6511v.c(iVarG, interfaceC6723a0, j10, j6Var.f79291d, j6Var.f79293f, j6Var.f79292e, c6482q4.f79658b, c6482q4.f79659c, c6482q4.f79660d, (p308oi.a) objA6, cVar, c6482q4.f79661e, c6482q4.f79662f, hVarC, c6482q4.f79664h, c6994qI, 0);
            c6994q = c6994qI;
            c6994q.Y(true);
        } else {
            c6994q = c6994qI;
            c6994q.I();
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2748d(i10, 1, this, c6482q4);
        }
    }
}
