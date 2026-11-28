package p503yi;

import E7.m;
import Ei.InterfaceC1077j;
import Ei.InterfaceC1088v;
import Ki.C1633f;
import Mi.c;
import Yi.k;
import Yi.s;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.x;
import p020ai.u;
import p021aj.g;
import p065cj.e;
import p087dj.f;
import p109ej.h;
import p308oi.p;
import p348qj.E;
import p445vi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U extends E {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class<?> f85677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f85678c;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends E.a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final /* synthetic */ l<Object>[] f85679g;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final j0.a f85680c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final j0.a f85681d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Object f85682e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Object f85683f;

        static {
            x xVar = new x(a.class, "kotlinClass", "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;", 0);
            H h3 = G.f62970a;
            f85679g = new l[]{h3.g(xVar), H4.a.c(a.class, "scope", "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0, h3), H4.a.c(a.class, "members", "getMembers()Ljava/util/Collection;", 0, h3)};
        }

        public a(U u9) {
            super(u9);
            this.f85680c = j0.a(null, new m(u9, 1));
            this.f85681d = j0.a(null, new P(this));
            p020ai.m mVar = p020ai.m.PUBLICATION;
            this.f85682e = p020ai.l.a(mVar, new Q(this, u9));
            this.f85683f = p020ai.l.a(mVar, new S(this));
            j0.a(null, new T(this, u9));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b extends C5267k implements p<E, Yi.m, Ei.U> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f85684a = new b(2, E.class, "loadProperty", "loadProperty(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;)Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;", 0);

        @Override // p308oi.p
        public final Ei.U invoke(E e10, Yi.m mVar) {
            E p8 = e10;
            Yi.m p10 = mVar;
            kotlin.jvm.internal.l.g(p8, "p0");
            kotlin.jvm.internal.l.g(p10, "p1");
            return p8.f(p10);
        }
    }

    public U(Class<?> jClass) {
        kotlin.jvm.internal.l.g(jClass, "jClass");
        this.f85677b = jClass;
        this.f85678c = p020ai.l.a(p020ai.m.PUBLICATION, new O(this));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof U) {
            return kotlin.jvm.internal.l.c(this.f85677b, ((U) obj).f85677b);
        }
        return false;
    }

    @Override // kotlin.jvm.internal.InterfaceC5260d
    public final Class<?> g() {
        return this.f85677b;
    }

    public final int hashCode() {
        return this.f85677b.hashCode();
    }

    @Override // p503yi.E
    public final Collection<InterfaceC1077j> n() {
        return p042bi.x.f36258a;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [ai.k, java.lang.Object] */
    @Override // p503yi.E
    public final Collection<InterfaceC1088v> o(f fVar) {
        a aVar = (a) this.f85678c.getValue();
        aVar.getClass();
        l<Object> lVar = a.f85679g[1];
        Object objInvoke = aVar.f85681d.invoke();
        kotlin.jvm.internal.l.f(objInvoke, "getValue(...)");
        return ((p288nj.l) objInvoke).f(fVar, c.FROM_REFLECTION);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [ai.k, java.lang.Object] */
    @Override // p503yi.E
    public final Ei.U p(int i10) {
        u uVar = (u) ((a) this.f85678c.getValue()).f85683f.getValue();
        if (uVar == null) {
            return null;
        }
        p065cj.f fVar = (p065cj.f) uVar.f29119a;
        k kVar = (k) uVar.f29120b;
        e eVar = (e) uVar.f29121c;
        h.f<k, List<Yi.m>> packageLocalVariable = p043bj.a.f36273n;
        kotlin.jvm.internal.l.f(packageLocalVariable, "packageLocalVariable");
        Yi.m mVar = (Yi.m) p021aj.e.b(kVar, packageLocalVariable, i10);
        if (mVar == null) {
            return null;
        }
        s sVar = kVar.f27200g;
        kotlin.jvm.internal.l.f(sVar, "getTypeTable(...)");
        return (Ei.U) p0.f(this.f85677b, mVar, fVar, new g(sVar), eVar, b.f85684a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [ai.k, java.lang.Object] */
    @Override // p503yi.E
    public final Class<?> s() {
        Class<?> cls = (Class) ((a) this.f85678c.getValue()).f85682e.getValue();
        return cls == null ? this.f85677b : cls;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [ai.k, java.lang.Object] */
    @Override // p503yi.E
    public final Collection<Ei.U> t(f fVar) {
        a aVar = (a) this.f85678c.getValue();
        aVar.getClass();
        l<Object> lVar = a.f85679g[1];
        Object objInvoke = aVar.f85681d.invoke();
        kotlin.jvm.internal.l.f(objInvoke, "getValue(...)");
        return ((p288nj.l) objInvoke).b(fVar, c.FROM_REFLECTION);
    }

    public final String toString() {
        return "file class " + C1633f.a(this.f85677b).a();
    }
}
