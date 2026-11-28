package p503yi;

import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.f0;
import Ei.g0;
import Gj.p;
import Ki.C1633f;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.x;
import p020ai.o;
import p042bi.v;
import p130fj.q;
import p388sj.g;
import p426uj.AbstractC6333z;
import p426uj.d0;
import p426uj.m0;
import p426uj.p0;
import p445vi.e;
import p445vi.l;
import p445vi.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e0 implements m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ l<Object>[] f85725e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC6333z f85726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0.a<Type> f85727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j0.a f85728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j0.a f85729d;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f85730a;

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
            f85730a = iArr;
        }
    }

    static {
        x xVar = new x(e0.class, "classifier", "getClassifier()Lkotlin/reflect/KClassifier;", 0);
        H h3 = G.f62970a;
        f85725e = new l[]{h3.g(xVar), H4.a.c(e0.class, "arguments", "getArguments()Ljava/util/List;", 0, h3)};
    }

    public e0(AbstractC6333z type, p308oi.a<? extends Type> aVar) {
        kotlin.jvm.internal.l.g(type, "type");
        this.f85726a = type;
        j0.a<Type> aVar2 = aVar instanceof j0.a ? (j0.a) aVar : null;
        this.f85727b = aVar2 == null ? aVar != null ? j0.a(null, aVar) : null : aVar2;
        this.f85728c = j0.a(null, new g(this, 1));
        this.f85729d = j0.a(null, new c0(this, aVar));
    }

    @Override // p445vi.p
    public final e a() {
        l<Object> lVar = f85725e[0];
        return (e) this.f85728c.invoke();
    }

    @Override // kotlin.jvm.internal.m
    public final Type b() {
        j0.a<Type> aVar = this.f85727b;
        if (aVar != null) {
            return aVar.invoke();
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return kotlin.jvm.internal.l.c(this.f85726a, e0Var.f85726a) && kotlin.jvm.internal.l.c(a(), e0Var.a()) && getArguments().equals(e0Var.getArguments());
    }

    public final e g(AbstractC6333z abstractC6333z) {
        AbstractC6333z type;
        InterfaceC1075h interfaceC1075hD = abstractC6333z.n0().d();
        if (interfaceC1075hD instanceof InterfaceC1072e) {
            Class<?> clsK = p0.k((InterfaceC1072e) interfaceC1075hD);
            if (clsK != null) {
                if (!clsK.isArray()) {
                    if (m0.e(abstractC6333z)) {
                        return new C6951y(clsK);
                    }
                    Class<? extends Object> cls = C1633f.f11241b.get(clsK);
                    if (cls != null) {
                        clsK = cls;
                    }
                    return new C6951y(clsK);
                }
                d0 d0Var = (d0) v.B0(abstractC6333z.y());
                if (d0Var == null || (type = d0Var.getType()) == null) {
                    return new C6951y(clsK);
                }
                e eVarG = g(type);
                if (eVarG != null) {
                    return new C6951y(Array.newInstance((Class<?>) p287ni.a.h(p.f(eVarG)), 0).getClass());
                }
                throw new h0("Cannot determine classifier for array element type: " + this);
            }
        } else {
            if (interfaceC1075hD instanceof g0) {
                return new f0(null, (g0) interfaceC1075hD);
            }
            if (interfaceC1075hD instanceof f0) {
                throw new o("An operation is not implemented: Type alias classifiers are not yet supported");
            }
        }
        return null;
    }

    @Override // p445vi.p
    public final List<r> getArguments() {
        l<Object> lVar = f85725e[1];
        Object objInvoke = this.f85729d.invoke();
        kotlin.jvm.internal.l.f(objInvoke, "getValue(...)");
        return (List) objInvoke;
    }

    public final int hashCode() {
        int iHashCode = this.f85726a.hashCode() * 31;
        e eVarA = a();
        return getArguments().hashCode() + ((iHashCode + (eVarA != null ? eVarA.hashCode() : 0)) * 31);
    }

    public final String toString() {
        q qVar = m0.f85768a;
        return m0.d(this.f85726a);
    }
}
