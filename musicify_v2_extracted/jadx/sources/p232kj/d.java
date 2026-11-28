package p232kj;

import Bd.c;
import Bi.m;
import Ei.D;
import Ei.I;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1076i;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1079l;
import Ei.T;
import Ei.U;
import Ei.n0;
import Fi.b;
import Fj.i;
import Fj.s;
import Fj.t;
import java.util.Collection;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.F;
import p042bi.n;
import p042bi.v;
import p087dj.f;
import p151gj.h;
import p308oi.l;
import vj.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f62951a = 0;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C5267k implements l<n0, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f62952a = new a(1, n0.class, "declaresDefaultValue", "declaresDefaultValue()Z", 0);

        @Override // p308oi.l
        public final Boolean invoke(n0 n0Var) {
            n0 p8 = n0Var;
            kotlin.jvm.internal.l.g(p8, "p0");
            return Boolean.valueOf(p8.z0());
        }
    }

    static {
        f.o("value");
    }

    public static final boolean a(n0 n0Var) {
        kotlin.jvm.internal.l.g(n0Var, "<this>");
        Boolean boolD = Dj.a.d(c.l(n0Var), p232kj.a.f62949a, a.f62952a);
        kotlin.jvm.internal.l.f(boolD, "ifAny(...)");
        return boolD.booleanValue();
    }

    public static InterfaceC1069b b(InterfaceC1069b interfaceC1069b, l lVar) {
        kotlin.jvm.internal.l.g(interfaceC1069b, "<this>");
        return (InterfaceC1069b) Dj.a.b(c.l(interfaceC1069b), new C4.f(7), new e(new F(), lVar));
    }

    public static final p087dj.c c(InterfaceC1079l interfaceC1079l) {
        kotlin.jvm.internal.l.g(interfaceC1079l, "<this>");
        p087dj.d dVarH = h(interfaceC1079l);
        if (!dVarH.d()) {
            dVarH = null;
        }
        if (dVarH != null) {
            return dVarH.g();
        }
        return null;
    }

    public static final InterfaceC1072e d(b bVar) {
        kotlin.jvm.internal.l.g(bVar, "<this>");
        InterfaceC1075h interfaceC1075hD = bVar.getType().n0().d();
        if (interfaceC1075hD instanceof InterfaceC1072e) {
            return (InterfaceC1072e) interfaceC1075hD;
        }
        return null;
    }

    public static final m e(InterfaceC1078k interfaceC1078k) {
        kotlin.jvm.internal.l.g(interfaceC1078k, "<this>");
        return j(interfaceC1078k).j();
    }

    public static final p087dj.b f(InterfaceC1075h interfaceC1075h) {
        InterfaceC1078k interfaceC1078kD;
        p087dj.b bVarF;
        if (interfaceC1075h == null || (interfaceC1078kD = interfaceC1075h.d()) == null) {
            return null;
        }
        if (interfaceC1078kD instanceof I) {
            p087dj.c cVarC = ((I) interfaceC1078kD).c();
            f name = interfaceC1075h.getName();
            kotlin.jvm.internal.l.f(name, "getName(...)");
            return new p087dj.b(cVarC, name);
        }
        if (!(interfaceC1078kD instanceof InterfaceC1076i) || (bVarF = f((InterfaceC1075h) interfaceC1078kD)) == null) {
            return null;
        }
        f name2 = interfaceC1075h.getName();
        kotlin.jvm.internal.l.f(name2, "getName(...)");
        return bVarF.d(name2);
    }

    public static final p087dj.c g(InterfaceC1078k interfaceC1078k) {
        kotlin.jvm.internal.l.g(interfaceC1078k, "<this>");
        p087dj.c cVarH = h.h(interfaceC1078k);
        return cVarH != null ? cVarH : h.g(interfaceC1078k.d()).a(interfaceC1078k.getName()).g();
    }

    public static final p087dj.d h(InterfaceC1078k interfaceC1078k) {
        kotlin.jvm.internal.l.g(interfaceC1078k, "<this>");
        p087dj.d dVarG = h.g(interfaceC1078k);
        kotlin.jvm.internal.l.f(dVarG, "getFqName(...)");
        return dVarG;
    }

    public static final g.a i(D d10) {
        kotlin.jvm.internal.l.g(d10, "<this>");
        return g.a.f77905a;
    }

    public static final D j(InterfaceC1078k interfaceC1078k) {
        kotlin.jvm.internal.l.g(interfaceC1078k, "<this>");
        D d10 = h.d(interfaceC1078k);
        kotlin.jvm.internal.l.f(d10, "getContainingModule(...)");
        return d10;
    }

    public static final InterfaceC1069b k(InterfaceC1069b interfaceC1069b) {
        kotlin.jvm.internal.l.g(interfaceC1069b, "<this>");
        if (!(interfaceC1069b instanceof T)) {
            return interfaceC1069b;
        }
        U uV = ((T) interfaceC1069b).V();
        kotlin.jvm.internal.l.f(uV, "getCorrespondingProperty(...)");
        return uV;
    }

    public static final Fj.f l(InterfaceC1069b interfaceC1069b) {
        kotlin.jvm.internal.l.g(interfaceC1069b, "<this>");
        i iVarL = n.L(new InterfaceC1069b[]{interfaceC1069b});
        Collection<? extends InterfaceC1069b> collectionK = interfaceC1069b.k();
        kotlin.jvm.internal.l.f(collectionK, "getOverriddenDescriptors(...)");
        return t.J(iVarL, new Fj.f(v.Q(collectionK), new c(), s.f4504a));
    }
}
