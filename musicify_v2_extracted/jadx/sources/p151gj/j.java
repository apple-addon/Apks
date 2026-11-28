package p151gj;

import Ei.C1089w;
import Ei.E;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1078k;
import Ei.U;
import Ei.V;
import Ei.l0;
import Ei.o0;
import kotlin.jvm.internal.l;
import p087dj.c;
import p087dj.f;
import p232kj.d;
import p426uj.AbstractC6333z;
import p426uj.H;
import p426uj.m0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j {
    static {
        c cVar = new c("kotlin.jvm.JvmInline");
        cVar.b();
        f fVarF = cVar.f56897a.f();
        c cVar2 = c.f56896c;
        c.a.a(fVarF).f56897a.c();
    }

    public static final boolean a(InterfaceC1069b interfaceC1069b) {
        l0<H> l0VarT;
        l.g(interfaceC1069b, "<this>");
        if (!(interfaceC1069b instanceof V)) {
            return false;
        }
        U uV = ((V) interfaceC1069b).V();
        l.f(uV, "getCorrespondingProperty(...)");
        if (uV.O() != null) {
            return false;
        }
        InterfaceC1078k interfaceC1078kD = uV.d();
        InterfaceC1072e interfaceC1072e = interfaceC1078kD instanceof InterfaceC1072e ? (InterfaceC1072e) interfaceC1078kD : null;
        if (interfaceC1072e == null || (l0VarT = interfaceC1072e.T()) == null) {
            return false;
        }
        f name = uV.getName();
        l.f(name, "getName(...)");
        return l0VarT.a(name);
    }

    public static final boolean b(InterfaceC1078k interfaceC1078k) {
        l.g(interfaceC1078k, "<this>");
        return (interfaceC1078k instanceof InterfaceC1072e) && (((InterfaceC1072e) interfaceC1078k).T() instanceof C1089w);
    }

    public static final boolean c(AbstractC6333z abstractC6333z) {
        l.g(abstractC6333z, "<this>");
        InterfaceC1075h interfaceC1075hD = abstractC6333z.n0().d();
        if (interfaceC1075hD != null) {
            return b(interfaceC1075hD);
        }
        return false;
    }

    public static final boolean d(InterfaceC1078k interfaceC1078k) {
        l.g(interfaceC1078k, "<this>");
        return (interfaceC1078k instanceof InterfaceC1072e) && (((InterfaceC1072e) interfaceC1078k).T() instanceof E);
    }

    public static final boolean e(o0 o0Var) {
        if (o0Var.O() != null) {
            return false;
        }
        InterfaceC1078k interfaceC1078kD = o0Var.d();
        f fVar = null;
        InterfaceC1072e interfaceC1072e = interfaceC1078kD instanceof InterfaceC1072e ? (InterfaceC1072e) interfaceC1078kD : null;
        if (interfaceC1072e != null) {
            int i10 = d.f62951a;
            l0<H> l0VarT = interfaceC1072e.T();
            C1089w c1089w = l0VarT instanceof C1089w ? (C1089w) l0VarT : null;
            if (c1089w != null) {
                fVar = c1089w.f3474a;
            }
        }
        return l.c(fVar, o0Var.getName());
    }

    public static final boolean f(InterfaceC1078k interfaceC1078k) {
        l.g(interfaceC1078k, "<this>");
        return b(interfaceC1078k) || d(interfaceC1078k);
    }

    public static final boolean g(AbstractC6333z abstractC6333z) {
        InterfaceC1075h interfaceC1075hD = abstractC6333z.n0().d();
        if (interfaceC1075hD != null) {
            return f(interfaceC1075hD);
        }
        return false;
    }

    public static final boolean h(AbstractC6333z abstractC6333z) {
        l.g(abstractC6333z, "<this>");
        InterfaceC1075h interfaceC1075hD = abstractC6333z.n0().d();
        return (interfaceC1075hD == null || !d(interfaceC1075hD) || m0.e(abstractC6333z)) ? false : true;
    }

    public static final H i(AbstractC6333z abstractC6333z) {
        l.g(abstractC6333z, "<this>");
        InterfaceC1075h interfaceC1075hD = abstractC6333z.n0().d();
        InterfaceC1072e interfaceC1072e = interfaceC1075hD instanceof InterfaceC1072e ? (InterfaceC1072e) interfaceC1075hD : null;
        if (interfaceC1072e != null) {
            int i10 = d.f62951a;
            l0<H> l0VarT = interfaceC1072e.T();
            C1089w c1089w = l0VarT instanceof C1089w ? (C1089w) l0VarT : null;
            if (c1089w != null) {
                return (H) c1089w.f3475b;
            }
        }
        return null;
    }
}
