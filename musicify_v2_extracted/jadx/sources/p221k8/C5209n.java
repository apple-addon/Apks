package p221k8;

import H0.h;
import Nj.K;
import O0.i;
import Rb.n;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import S.InterfaceC2050b1;
import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.g;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p308oi.q;
import p446w0.S5;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p507z1.X;

/* JADX INFO: renamed from: k8.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5209n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f62447a = new h(-35139154, a.f62451a, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f62448b = new h(929045702, b.f62452a, false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f62449c = new h(-1833594257, c.f62453a, false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f62450d = new h(810579721, d.f62454a, false);

    /* JADX INFO: renamed from: k8.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f62451a = new a();

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: k8.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f62452a = new b();

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2050b1 Button = interfaceC2050b1;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(Button, "$this$Button");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                S5.b(O1.q.s(interfaceC6988n2, R.string.location_prompt_confirm), null, 0L, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, ((g) interfaceC6988n2.y(n.f17010e)).f35711o.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 130046);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: k8.n$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f62453a = new c();

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2050b1 Button = interfaceC2050b1;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(Button, "$this$Button");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                S5.b(O1.q.s(interfaceC6988n2, R.string.location_prompt_dismiss), null, 0L, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, ((g) interfaceC6988n2.y(n.f17010e)).f35711o.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 130046);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: k8.n$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f62454a = new d();

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                i iVarE = C2062f1.e(i.a.f14365a, 1.0f);
                C2103z c2103zA = C2099x.a(C2057e.g(8), O0.c.a.f14350m, interfaceC6988n2, 6);
                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                J0 j0Q = interfaceC6988n2.q();
                i iVarC = O0.h.c(iVarE, interfaceC6988n2);
                InterfaceC5563g.f66765I.getClass();
                E.a aVar = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n2.k() == null) {
                    K.g();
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
                String strS = O1.q.s(interfaceC6988n2, R.string.location_prompt_title);
                E1 e10 = n.f17010e;
                X xD = ((g) interfaceC6988n2.y(e10)).f35707j.d(interfaceC6988n2);
                E1 e11 = n.f17009d;
                S5.b(strS, null, ((p036bc.a) interfaceC6988n2.y(e11)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, interfaceC6988n2, 0, 0, 131066);
                S5.b(O1.q.s(interfaceC6988n2, R.string.location_prompt_subtitle), null, ((p036bc.a) interfaceC6988n2.y(e11)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) interfaceC6988n2.y(e10)).f35716t.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 131066);
                interfaceC6988n2.u();
            }
            return Unit.f62964a;
        }
    }
}
