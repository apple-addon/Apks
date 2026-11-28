package p503yi;

import Ei.InterfaceC1069b;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1078k;
import Ei.g0;
import Ji.f;
import L4.h;
import Ri.C2027f;
import Wi.u;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.K;
import kotlin.jvm.internal.x;
import p020ai.n;
import p388sj.o;
import p388sj.p;
import p426uj.p0;
import p445vi.l;
import p445vi.q;
import p445vi.s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f0 implements q, A {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ l<Object>[] f85732d = {G.f62970a.g(new x(f0.class, "upperBounds", "getUpperBounds()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g0 f85733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0.a f85734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g0 f85735c;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f85736a;

        static {
            int[] iArr = new int[p0.values().length];
            try {
                iArr[p0.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p0.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p0.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f85736a = iArr;
        }
    }

    public f0(g0 g0Var, g0 descriptor) {
        Class<?> cls;
        C6951y c6951yA;
        Object objD0;
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        this.f85733a = descriptor;
        this.f85734b = j0.a(null, new C2027f(this, 1));
        if (g0Var == null) {
            InterfaceC1078k interfaceC1078kD = descriptor.d();
            kotlin.jvm.internal.l.f(interfaceC1078kD, "getContainingDeclaration(...)");
            if (interfaceC1078kD instanceof InterfaceC1072e) {
                objD0 = a((InterfaceC1072e) interfaceC1078kD);
            } else {
                if (!(interfaceC1078kD instanceof InterfaceC1069b)) {
                    throw new h0("Unknown type parameter container: " + interfaceC1078kD);
                }
                InterfaceC1078k interfaceC1078kD2 = ((InterfaceC1069b) interfaceC1078kD).d();
                kotlin.jvm.internal.l.f(interfaceC1078kD2, "getContainingDeclaration(...)");
                if (interfaceC1078kD2 instanceof InterfaceC1072e) {
                    c6951yA = a((InterfaceC1072e) interfaceC1078kD2);
                } else {
                    p pVar = interfaceC1078kD instanceof p ? (p) interfaceC1078kD : null;
                    if (pVar == null) {
                        throw new h0("Non-class callable descriptor must be deserialized: " + interfaceC1078kD);
                    }
                    o oVarJ = pVar.J();
                    Wi.p pVar2 = oVarJ instanceof Wi.p ? (Wi.p) oVarJ : null;
                    u uVar = pVar2 != null ? pVar2.f25135d : null;
                    f fVar = uVar instanceof f ? (f) uVar : null;
                    if (fVar == null || (cls = fVar.f9412a) == null) {
                        throw new h0("Container of deserialized member is not resolved: " + pVar);
                    }
                    c6951yA = (C6951y) p287ni.a.k(cls);
                }
                objD0 = interfaceC1078kD.D0(new h(c6951yA), Unit.f62964a);
            }
            g0Var = (g0) objD0;
        }
        this.f85735c = g0Var;
    }

    public static C6951y a(InterfaceC1072e interfaceC1072e) {
        Class<?> clsK = p0.k(interfaceC1072e);
        C6951y c6951y = (C6951y) (clsK != null ? p287ni.a.k(clsK) : null);
        if (c6951y != null) {
            return c6951y;
        }
        throw new h0("Type parameter container is not resolved: " + interfaceC1072e.d());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return kotlin.jvm.internal.l.c(this.f85735c, f0Var.f85735c) && getName().equals(f0Var.getName());
    }

    @Override // p503yi.A
    public final InterfaceC1075h getDescriptor() {
        return this.f85733a;
    }

    @Override // p445vi.q
    public final String getName() {
        String strE = this.f85733a.getName().e();
        kotlin.jvm.internal.l.f(strE, "asString(...)");
        return strE;
    }

    @Override // p445vi.q
    public final List<p445vi.p> getUpperBounds() {
        l<Object> lVar = f85732d[0];
        Object objInvoke = this.f85734b.invoke();
        kotlin.jvm.internal.l.f(objInvoke, "getValue(...)");
        return (List) objInvoke;
    }

    public final int hashCode() {
        return getName().hashCode() + (this.f85735c.hashCode() * 31);
    }

    public final String toString() {
        s sVar;
        StringBuilder sb2 = new StringBuilder();
        int i10 = a.f85736a[this.f85733a.B().ordinal()];
        if (i10 == 1) {
            sVar = s.INVARIANT;
        } else if (i10 == 2) {
            sVar = s.IN;
        } else {
            if (i10 != 3) {
                throw new n();
            }
            sVar = s.OUT;
        }
        int i11 = K.f62972a[sVar.ordinal()];
        if (i11 == 1) {
            Unit unit = Unit.f62964a;
        } else if (i11 == 2) {
            sb2.append("in ");
        } else {
            if (i11 != 3) {
                throw new n();
            }
            sb2.append("out ");
        }
        sb2.append(getName());
        return sb2.toString();
    }
}
