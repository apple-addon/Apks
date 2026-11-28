package p503yi;

import Ei.InterfaceC1069b;
import Ei.InterfaceC1088v;
import Ei.Q;
import Ei.U;
import Ei.n0;
import Fi.j;
import java.lang.reflect.Type;
import java.util.Arrays;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.x;
import p042bi.n;
import p087dj.f;
import p130fj.q;
import p232kj.d;
import p288nj.e;
import p426uj.AbstractC6333z;
import p445vi.k;
import p445vi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V implements k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ l<Object>[] f85685e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC6943p<?> f85686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f85687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k.a f85688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j0.a f85689d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Type {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Type[] f85690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f85691b;

        public a(Type[] types) {
            kotlin.jvm.internal.l.g(types, "types");
            this.f85690a = types;
            this.f85691b = Arrays.hashCode(types);
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                return Arrays.equals(this.f85690a, ((a) obj).f85690a);
            }
            return false;
        }

        @Override // java.lang.reflect.Type
        public final String getTypeName() {
            return n.b0(this.f85690a, ", ", "[", "]", null, 56);
        }

        public final int hashCode() {
            return this.f85691b;
        }

        public final String toString() {
            return getTypeName();
        }
    }

    static {
        x xVar = new x(V.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;", 0);
        H h3 = G.f62970a;
        f85685e = new l[]{h3.g(xVar), H4.a.c(V.class, "annotations", "getAnnotations()Ljava/util/List;", 0, h3)};
    }

    public V(AbstractC6943p<?> abstractC6943p, int i10, k.a kind, p308oi.a<? extends Q> aVar) {
        kotlin.jvm.internal.l.g(kind, "kind");
        this.f85686a = abstractC6943p;
        this.f85687b = i10;
        this.f85688c = kind;
        this.f85689d = j0.a(null, aVar);
        j0.a(null, new e(this, 1));
    }

    @Override // p445vi.k
    public final boolean d() {
        Q qG = g();
        return (qG instanceof n0) && ((n0) qG).t0() != null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof V)) {
            return false;
        }
        V v9 = (V) obj;
        if (kotlin.jvm.internal.l.c(this.f85686a, v9.f85686a)) {
            return this.f85687b == v9.f85687b;
        }
        return false;
    }

    public final Q g() {
        l<Object> lVar = f85685e[0];
        Object objInvoke = this.f85689d.invoke();
        kotlin.jvm.internal.l.f(objInvoke, "getValue(...)");
        return (Q) objInvoke;
    }

    @Override // p445vi.k
    public final int getIndex() {
        return this.f85687b;
    }

    @Override // p445vi.k
    public final k.a getKind() {
        return this.f85688c;
    }

    @Override // p445vi.k
    public final String getName() {
        Q qG = g();
        n0 n0Var = qG instanceof n0 ? (n0) qG : null;
        if (n0Var != null && !n0Var.d().e0()) {
            f name = n0Var.getName();
            kotlin.jvm.internal.l.f(name, "getName(...)");
            if (!name.f56906b) {
                return name.e();
            }
        }
        return null;
    }

    @Override // p445vi.k
    public final e0 getType() {
        AbstractC6333z type = g().getType();
        kotlin.jvm.internal.l.f(type, "getType(...)");
        return new e0(type, new j(this, 2));
    }

    public final int hashCode() {
        return Integer.hashCode(this.f85687b) + (this.f85686a.hashCode() * 31);
    }

    @Override // p445vi.k
    public final boolean l() {
        Q qG = g();
        n0 n0Var = qG instanceof n0 ? (n0) qG : null;
        if (n0Var != null) {
            return d.a(n0Var);
        }
        return false;
    }

    public final String toString() {
        String strB;
        q qVar = m0.f85768a;
        StringBuilder sb2 = new StringBuilder();
        int i10 = m0.a.f85769a[this.f85688c.ordinal()];
        if (i10 == 1) {
            sb2.append("extension receiver parameter");
        } else if (i10 == 2) {
            sb2.append("instance parameter");
        } else {
            if (i10 != 3) {
                throw new p020ai.n();
            }
            sb2.append("parameter #" + this.f85687b + ' ' + getName());
        }
        sb2.append(" of ");
        InterfaceC1069b interfaceC1069bR = this.f85686a.r();
        if (interfaceC1069bR instanceof U) {
            strB = m0.c((U) interfaceC1069bR);
        } else {
            if (!(interfaceC1069bR instanceof InterfaceC1088v)) {
                throw new IllegalStateException(("Illegal callable: " + interfaceC1069bR).toString());
            }
            strB = m0.b((InterfaceC1088v) interfaceC1069bR);
        }
        sb2.append(strB);
        return sb2.toString();
    }
}
