package A0;

import F.K;
import F.W;
import H0.j;
import com.apple.android.music.browse.i;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import p221k8.V;
import p242la.C5335f0;
import p506z0.AbstractC7007x;
import p506z0.C6953a;
import p506z0.C6964d1;
import p506z0.C6991o0;
import p506z0.C6993p0;
import p506z0.C6999t;
import p506z0.C7003v;
import p506z0.C7008x0;
import p506z0.InterfaceC6959c;
import p506z0.InterfaceC6961c1;
import p506z0.InterfaceC7005w;
import p506z0.L;
import p506z0.S0;
import p506z0.T0;
import p506z0.l1;
import p506z0.n1;
import p506z0.o1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f63a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f64b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class A extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A f65c;

        static {
            int i10 = 1;
            f65c = new A(0, i10, i10);
        }

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            oVar.f5959g.e((p308oi.a) aVar.b(0));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class B extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final B f66c;

        static {
            int i10 = 0;
            f66c = new B(i10, i10, 3);
        }

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            o1Var.O();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class C extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C f67c;

        static {
            int i10 = 1;
            f67c = new C(0, i10, i10);
        }

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            S0 s10 = (S0) aVar.b(0);
            K<S0, H0.k> k10 = oVar.f5961i;
            H0.k kVarD = k10 != null ? k10.d(s10) : null;
            if (kVarD != null) {
                ArrayList<B0.c<C6964d1>> arrayList = oVar.f5962j;
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    oVar.f5962j = arrayList;
                }
                arrayList.add(oVar.f5957e);
                oVar.f5957e = kVarD.f5948b;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class D extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final D f68c = new D(1, 0, 2);

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            int iA = aVar.a(0);
            int i10 = o1Var.f86107v;
            int iP = o1Var.P(o1Var.r(i10), o1Var.f86088b);
            int iG = o1Var.g(o1Var.r(i10 + 1), o1Var.f86088b);
            for (int iMax = Math.max(iP, iG - iA); iMax < iG; iMax++) {
                Object obj = o1Var.f86089c[o1Var.h(iMax)];
                if (obj instanceof C6964d1) {
                    oVar.e((C6964d1) obj);
                } else if (obj instanceof S0) {
                    ((S0) obj).d();
                }
            }
            if (!(iA > 0)) {
                C7003v.a("Check failed");
            }
            int i11 = o1Var.f86107v;
            int iP2 = o1Var.P(o1Var.r(i11), o1Var.f86088b);
            int iG2 = o1Var.g(o1Var.r(i11 + 1), o1Var.f86088b) - iA;
            if (iG2 < iP2) {
                C7003v.a("Check failed");
            }
            o1Var.L(iG2, iA, i11);
            int i12 = o1Var.f86095i;
            if (i12 >= iP2) {
                o1Var.f86095i = i12 - iA;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class E extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final E f69c = new E(1, 2);

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            Object objB = aVar.b(0);
            C6953a c6953a = (C6953a) aVar.b(1);
            int iA = aVar.a(0);
            if (objB instanceof C6964d1) {
                oVar.h((C6964d1) objB);
            }
            Object objM = o1Var.M(o1Var.c(c6953a), iA, objB);
            if (objM instanceof C6964d1) {
                oVar.e((C6964d1) objM);
            } else if (objM instanceof S0) {
                ((S0) objM).d();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class F extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final F f70c;

        static {
            int i10 = 1;
            f70c = new F(0, i10, i10);
        }

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            o1Var.V(aVar.b(0));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class G extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final G f71c = new G(0, 2, 1);

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            interfaceC6959c.a(aVar.b(0), (p308oi.p) aVar.b(1));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class H extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final H f72c = new H(1, 1);

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            Object objB = aVar.b(0);
            int iA = aVar.a(0);
            if (objB instanceof C6964d1) {
                oVar.h((C6964d1) objB);
            }
            Object objM = o1Var.M(o1Var.f86105t, iA, objB);
            if (objM instanceof C6964d1) {
                oVar.e((C6964d1) objM);
            } else if (objM instanceof S0) {
                ((S0) objM).d();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class I extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final I f73c = new I(1, 0, 2);

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            int iA = aVar.a(0);
            for (int i10 = 0; i10 < iA; i10++) {
                interfaceC6959c.l();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class J extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final J f74c;

        static {
            int i10 = 0;
            f74c = new J(i10, i10, 3);
        }

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            interfaceC6959c.k();
        }
    }

    /* JADX INFO: renamed from: A0.d$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0928a extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0928a f75c = new C0928a(1, 0, 2);

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            o1Var.a(aVar.a(0));
        }
    }

    /* JADX INFO: renamed from: A0.d$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0929b extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0929b f76c = new C0929b(0, 2, 1);

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            C6953a c6953a = (C6953a) aVar.b(0);
            Object objB = aVar.b(1);
            if (objB instanceof C6964d1) {
                oVar.h((C6964d1) objB);
            }
            if (o1Var.f86099n != 0) {
                C7003v.a("Can only append a slot if not current inserting");
            }
            int i10 = o1Var.f86095i;
            int i11 = o1Var.f86096j;
            int iC = o1Var.c(c6953a);
            int iG = o1Var.g(o1Var.r(iC + 1), o1Var.f86088b);
            o1Var.f86095i = iG;
            o1Var.f86096j = iG;
            o1Var.x(1, iC);
            if (i10 >= iG) {
                i10++;
                i11++;
            }
            o1Var.f86089c[iG] = objB;
            o1Var.f86095i = i10;
            o1Var.f86096j = i11;
        }
    }

    /* JADX INFO: renamed from: A0.d$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0930c extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0930c f77c = new C0930c(0, 2, 1);

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            j jVar = (j) aVar.b(1);
            int i10 = jVar != null ? jVar.f5946a : 0;
            a aVar2 = (a) aVar.b(0);
            if (i10 > 0) {
                interfaceC6959c = new C7008x0(interfaceC6959c, i10);
            }
            aVar2.h1(interfaceC6959c, o1Var, oVar, eVar != null ? new g(eVar, o1Var) : null);
        }
    }

    /* JADX INFO: renamed from: A0.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0002d extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0002d f78c = new C0002d(0, 2, 1);

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            int i10 = ((j) aVar.b(0)).f5946a;
            List list = (List) aVar.b(1);
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                Object obj = list.get(i11);
                int i12 = i10 + i11;
                interfaceC6959c.i(i12, obj);
                interfaceC6959c.e(i12, obj);
            }
        }
    }

    /* JADX INFO: renamed from: A0.d$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0931e extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0931e f79c = new C0931e(0, 4, 1);

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            C6993p0 c6993p0 = (C6993p0) aVar.b(2);
            C6993p0 c6993p1 = (C6993p0) aVar.b(3);
            AbstractC7007x abstractC7007x = (AbstractC7007x) aVar.b(1);
            C6991o0 c6991o0O = (C6991o0) aVar.b(0);
            if (c6991o0O == null && (c6991o0O = abstractC7007x.o(c6993p0)) == null) {
                C7003v.b("Could not resolve state for movable content");
                throw new p020ai.h();
            }
            if (o1Var.f86099n > 0 || o1Var.u(o1Var.f86105t + 1) != 1) {
                C7003v.a("Check failed");
            }
            int i10 = o1Var.f86105t;
            int i11 = o1Var.f86095i;
            int i12 = o1Var.f86096j;
            o1Var.a(1);
            o1Var.R();
            o1Var.d();
            o1 o1VarG = c6991o0O.f86086a.g();
            try {
                List listA = o1.a.a(o1VarG, 2, o1Var, false, true, true);
                o1VarG.e(true);
                o1Var.k();
                o1Var.j();
                o1Var.f86105t = i10;
                o1Var.f86095i = i11;
                o1Var.f86096j = i12;
                L l = c6993p1.f86113c;
                kotlin.jvm.internal.l.e(l, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeOwner");
                S0.a.a(o1Var, listA, (T0) l);
            } catch (Throwable th2) {
                o1VarG.e(false);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: A0.d$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0932f extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0932f f80c;

        static {
            int i10 = 0;
            f80c = new C0932f(i10, i10, 3);
        }

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            o1Var.n(o1Var.f86105t, new C6999t(oVar, o1Var));
        }
    }

    /* JADX INFO: renamed from: A0.d$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0933g extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0933g f81c = new C0933g(0, 2, 1);

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            int i10;
            j jVar = (j) aVar.b(0);
            int iC = o1Var.c((C6953a) aVar.b(1));
            if (!(o1Var.f86105t < iC)) {
                C7003v.a("Check failed");
            }
            V.c(o1Var, interfaceC6959c, iC);
            int i11 = o1Var.f86105t;
            int iG = o1Var.f86107v;
            while (iG >= 0 && !o1Var.y(iG)) {
                iG = o1Var.G(iG, o1Var.f86088b);
            }
            int iU = iG + 1;
            int iN = 0;
            while (iU < i11) {
                if (o1Var.v(i11, iU)) {
                    if (o1Var.y(iU)) {
                        iN = 0;
                    }
                    iU++;
                } else {
                    iN += o1Var.y(iU) ? 1 : o1Var.F(iU);
                    iU += o1Var.u(iU);
                }
            }
            while (true) {
                i10 = o1Var.f86105t;
                if (i10 >= iC) {
                    break;
                }
                if (o1Var.v(iC, i10)) {
                    int i12 = o1Var.f86105t;
                    if (i12 < o1Var.f86106u && (o1Var.f86088b[(o1Var.r(i12) * 5) + 1] & com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED) != 0) {
                        interfaceC6959c.j(o1Var.E(o1Var.f86105t));
                        iN = 0;
                    }
                    o1Var.R();
                } else {
                    iN += o1Var.N();
                }
            }
            if (i10 != iC) {
                C7003v.a("Check failed");
            }
            jVar.f5946a = iN;
        }
    }

    /* JADX INFO: renamed from: A0.d$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0934h extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0934h f82c;

        static {
            int i10 = 1;
            f82c = new C0934h(0, i10, i10);
        }

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            for (Object obj : (Object[]) aVar.b(0)) {
                interfaceC6959c.j(obj);
            }
        }
    }

    /* JADX INFO: renamed from: A0.d$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0935i extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0935i f83c = new C0935i(0, 2, 1);

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            ((p308oi.l) aVar.b(0)).invoke((InterfaceC7005w) aVar.b(1));
        }
    }

    /* JADX INFO: renamed from: A0.d$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0936j extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0936j f84c;

        static {
            int i10 = 0;
            f84c = new C0936j(i10, i10, 3);
        }

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            o1Var.j();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final k f85c;

        static {
            int i10 = 0;
            f85c = new k(i10, i10, 3);
        }

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            V.c(o1Var, interfaceC6959c, 0);
            o1Var.j();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final l f86c;

        static {
            int i10 = 1;
            f86c = new l(0, i10, i10);
        }

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            B0.c<C6964d1> cVarRemove;
            S0 s10 = (S0) aVar.b(0);
            K<S0, H0.k> k10 = oVar.f5961i;
            if (k10 == null || k10.d(s10) == null) {
                return;
            }
            ArrayList<B0.c<C6964d1>> arrayList = oVar.f5962j;
            if (arrayList != null && (cVarRemove = arrayList.remove(arrayList.size() - 1)) != null) {
                oVar.f5957e = cVarRemove;
            }
            k10.k(s10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final m f87c;

        static {
            int i10 = 1;
            f87c = new m(0, i10, i10);
        }

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            C6953a c6953a = (C6953a) aVar.b(0);
            c6953a.getClass();
            o1Var.l(o1Var.c(c6953a));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final n f88c;

        static {
            int i10 = 0;
            f88c = new n(i10, i10, 3);
        }

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            o1Var.l(0);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final o f89c = new o(1, 2);

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            Object objInvoke = ((p308oi.a) aVar.b(0)).invoke();
            C6953a c6953a = (C6953a) aVar.b(1);
            int iA = aVar.a(0);
            c6953a.getClass();
            o1Var.X(o1Var.c(c6953a), objInvoke);
            interfaceC6959c.e(iA, objInvoke);
            interfaceC6959c.j(objInvoke);
        }

        @Override // A0.d
        public final C6953a b(h.a aVar) {
            return (C6953a) aVar.b(1);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final p f90c = new p(0, 2, 1);

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            l1 l1Var = (l1) aVar.b(1);
            C6953a c6953a = (C6953a) aVar.b(0);
            o1Var.d();
            c6953a.getClass();
            o1Var.A(l1Var, l1Var.d(c6953a));
            o1Var.k();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class q extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final q f91c = new q(0, 3, 1);

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            g gVar;
            l1 l1Var = (l1) aVar.b(1);
            C6953a c6953a = (C6953a) aVar.b(0);
            c cVar = (c) aVar.b(2);
            o1 o1VarG = l1Var.g();
            if (eVar != null) {
                try {
                    gVar = new g(eVar, o1Var);
                } catch (Throwable th2) {
                    o1VarG.e(false);
                    throw th2;
                }
            } else {
                gVar = null;
            }
            if (!cVar.f62c.j1()) {
                C7003v.a("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
            }
            cVar.f61b.i1(interfaceC6959c, o1VarG, oVar, gVar);
            Unit unit = Unit.f62964a;
            o1VarG.e(true);
            o1Var.d();
            c6953a.getClass();
            o1Var.A(l1Var, l1Var.d(c6953a));
            o1Var.k();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final r f92c = new r(1, 0, 2);

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            C6953a c6953a;
            int iC;
            int iA = aVar.a(0);
            if (o1Var.f86099n != 0) {
                C7003v.a("Cannot move a group while inserting");
            }
            boolean z10 = true;
            if (!(iA >= 0)) {
                C7003v.a("Parameter offset is out of bounds");
            }
            if (iA == 0) {
                return;
            }
            int i10 = o1Var.f86105t;
            int i11 = o1Var.f86107v;
            int i12 = o1Var.f86106u;
            int i13 = i10;
            while (iA > 0) {
                i13 += o1Var.f86088b[(o1Var.r(i13) * 5) + 3];
                if (i13 > i12) {
                    C7003v.a("Parameter offset is out of bounds");
                }
                iA--;
            }
            int i14 = o1Var.f86088b[(o1Var.r(i13) * 5) + 3];
            int iG = o1Var.g(o1Var.r(o1Var.f86105t), o1Var.f86088b);
            int iG2 = o1Var.g(o1Var.r(i13), o1Var.f86088b);
            int i15 = i13 + i14;
            int iG3 = o1Var.g(o1Var.r(i15), o1Var.f86088b);
            int i16 = iG3 - iG2;
            o1Var.x(i16, Math.max(o1Var.f86105t - 1, 0));
            o1Var.w(i14);
            int[] iArr = o1Var.f86088b;
            int iR = o1Var.r(i15) * 5;
            C5335f0.f(o1Var.r(i10) * 5, iR, (i14 * 5) + iR, iArr, iArr);
            if (i16 > 0) {
                Object[] objArr = o1Var.f86089c;
                int iH = o1Var.h(iG2 + i16);
                System.arraycopy(objArr, iH, objArr, iG, o1Var.h(iG3 + i16) - iH);
            }
            int i17 = iG2 + i16;
            int i18 = i17 - iG;
            int i19 = o1Var.f86097k;
            int i20 = o1Var.l;
            int length = o1Var.f86089c.length;
            int i21 = o1Var.f86098m;
            int i22 = i10 + i14;
            int i23 = i10;
            while (i23 < i22) {
                boolean z11 = z10;
                int iR2 = o1Var.r(i23);
                int i24 = i23;
                iArr[(iR2 * 5) + 4] = o1.i(o1.i(o1Var.g(iR2, iArr) - i18, i21 < iR2 ? 0 : i19, i20, length), o1Var.f86097k, o1Var.l, o1Var.f86089c.length);
                i23 = i24 + 1;
                z10 = z11;
                i18 = i18;
                i19 = i19;
            }
            int i25 = i15 + i14;
            int iP = o1Var.p();
            int iB = n1.b(o1Var.f86090d, i15, iP);
            ArrayList arrayList = new ArrayList();
            if (iB >= 0) {
                while (iB < o1Var.f86090d.size() && (iC = o1Var.c((c6953a = o1Var.f86090d.get(iB)))) >= i15 && iC < i25) {
                    arrayList.add(c6953a);
                    o1Var.f86090d.remove(iB);
                }
            }
            int i26 = i10 - i15;
            int size = arrayList.size();
            for (int i27 = 0; i27 < size; i27++) {
                C6953a c6953a2 = (C6953a) arrayList.get(i27);
                int iC2 = o1Var.c(c6953a2) + i26;
                if (iC2 >= o1Var.f86093g) {
                    c6953a2.f85995a = -(iP - iC2);
                } else {
                    c6953a2.f85995a = iC2;
                }
                o1Var.f86090d.add(n1.b(o1Var.f86090d, iC2, iP), c6953a2);
            }
            if (o1Var.K(i15, i14)) {
                C7003v.a("Unexpectedly removed anchors");
            }
            o1Var.m(i11, o1Var.f86106u, i10);
            if (i16 > 0) {
                o1Var.L(i17, i16, i15 - 1);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class s extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final s f93c = new s(3, 0, 2);

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            interfaceC6959c.c(aVar.a(0), aVar.a(1), aVar.a(2));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class t extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final t f94c = new t(1, 1);

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            C6953a c6953a = (C6953a) aVar.b(0);
            int iA = aVar.a(0);
            interfaceC6959c.l();
            c6953a.getClass();
            interfaceC6959c.i(iA, o1Var.E(o1Var.c(c6953a)));
        }

        @Override // A0.d
        public final C6953a b(h.a aVar) {
            return (C6953a) aVar.b(0);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class u extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final u f95c = new u(0, 3, 1);

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            L l = (L) aVar.b(0);
            C6993p0 c6993p0 = (C6993p0) aVar.b(2);
            ((AbstractC7007x) aVar.b(1)).n(c6993p0, C7003v.c(l, c6993p0, o1Var, null), interfaceC6959c);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class v extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final v f96c;

        static {
            int i10 = 1;
            f96c = new v(0, i10, i10);
        }

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            oVar.h((C6964d1) aVar.b(0));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class w extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final w f97c;

        static {
            int i10 = 1;
            f97c = new w(0, i10, i10);
        }

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            S0 s10 = (S0) aVar.b(0);
            Set<InterfaceC6961c1> set = oVar.f5953a;
            if (set == null) {
                return;
            }
            H0.k kVar = new H0.k(set);
            K<S0, H0.k> kB = oVar.f5961i;
            if (kB == null) {
                kB = W.b();
                oVar.f5961i = kB;
            }
            kB.m(s10, kVar);
            oVar.f5957e.e(new C6964d1(kVar, -1));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class x extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final x f98c;

        static {
            int i10 = 0;
            f98c = new x(i10, i10, 3);
        }

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            o1Var.n(o1Var.f86105t, new i(oVar, 3));
            o1Var.J();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class y extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final y f99c;

        static {
            int i10 = 2;
            f99c = new y(i10, 0, i10);
        }

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            interfaceC6959c.d(aVar.a(0), aVar.a(1));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class z extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final z f100c;

        static {
            int i10 = 0;
            f100c = new z(i10, i10, 3);
        }

        @Override // A0.d
        public final void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar) {
            if (o1Var.f86099n != 0) {
                C7003v.a("Cannot reset when inserting");
            }
            o1Var.I();
            o1Var.f86105t = 0;
            o1Var.f86106u = o1Var.o() - o1Var.f86094h;
            o1Var.f86095i = 0;
            o1Var.f86096j = 0;
            o1Var.f86100o = 0;
        }
    }

    public d(int i10, int i11) {
        this.f63a = i10;
        this.f64b = i11;
    }

    public abstract void a(h.a aVar, InterfaceC6959c interfaceC6959c, o1 o1Var, H0.o oVar, e eVar);

    public C6953a b(h.a aVar) {
        return null;
    }

    public final String toString() {
        String strI = kotlin.jvm.internal.G.f62970a.b(getClass()).i();
        return strI == null ? "" : strI;
    }

    public /* synthetic */ d(int i10, int i11, int i12) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11);
    }
}
