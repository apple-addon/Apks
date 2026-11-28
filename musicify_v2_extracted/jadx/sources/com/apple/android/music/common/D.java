package com.apple.android.music.common;

import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p506z0.H1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f40431a = new H0.h(-190026892, a.f40433a, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H0.h f40432b = new H0.h(1231046498, b.f40434a, false);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f40433a = new a();

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                O0.i iVarD = C2062f1.d(O0.i.a.f14365a, 1.0f);
                C2103z c2103zA = C2099x.a(C2057e.f18737g, O0.c.a.f14350m, interfaceC6988n2, 6);
                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                p506z0.J0 j0Q = interfaceC6988n2.q();
                O0.i iVarC = O0.h.c(iVarD, interfaceC6988n2);
                InterfaceC5563g.f66765I.getClass();
                o1.E.a aVar = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n2.k() == null) {
                    Nj.K.g();
                    throw null;
                }
                interfaceC6988n2.G();
                if (interfaceC6988n2.g()) {
                    interfaceC6988n2.H(aVar);
                } else {
                    interfaceC6988n2.r();
                }
                H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                Ba.j0 j0Var = Ba.j0.f1143a;
                j0Var.b(interfaceC6988n2, 6);
                j0Var.a(interfaceC6988n2, 6);
                interfaceC6988n2.u();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f40434a = new b();

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                p036bc.e.b(false, D.f40431a, interfaceC6988n2, 48, 1);
            }
            return Unit.f62964a;
        }
    }
}
