package Ri;

import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1078k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C extends U {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Ui.t f18312n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final z f18313o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final p408tj.j<Set<String>> f18314p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final p408tj.h<a, InterfaceC1072e> f18315q;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p087dj.f f18316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ui.g f18317b;

        public a(p087dj.f name, Ui.g gVar) {
            kotlin.jvm.internal.l.g(name, "name");
            this.f18316a = name;
            this.f18317b = gVar;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                return kotlin.jvm.internal.l.c(this.f18316a, ((a) obj).f18316a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f18316a.hashCode();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final InterfaceC1072e f18318a;

            public a(InterfaceC1072e interfaceC1072e) {
                this.f18318a = interfaceC1072e;
            }
        }

        /* JADX INFO: renamed from: Ri.C$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0188b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0188b f18319a = new C0188b();
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final c f18320a = new c();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(Qi.i iVar, Ui.t tVar, z ownerDescriptor) {
        super(iVar, null);
        kotlin.jvm.internal.l.g(ownerDescriptor, "ownerDescriptor");
        this.f18312n = tVar;
        this.f18313o = ownerDescriptor;
        p408tj.c cVar = iVar.f15907a.f15874a;
        A a10 = new A(iVar, this);
        cVar.getClass();
        this.f18314p = new tj.c.f(cVar, a10);
        this.f18315q = cVar.f(new B(this, 0, iVar));
    }

    @Override // Ri.L, p288nj.m, p288nj.l
    public final Collection b(p087dj.f name, Mi.c location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        return p042bi.x.f36258a;
    }

    @Override // Ri.L, p288nj.m, p288nj.o
    public final Collection<InterfaceC1078k> d(p288nj.d kindFilter, p308oi.l<? super p087dj.f, Boolean> lVar) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        if (!kindFilter.a(p288nj.d.l | p288nj.d.f66102e)) {
            return p042bi.x.f36258a;
        }
        Collection<InterfaceC1078k> collectionInvoke = this.f18339d.invoke();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionInvoke) {
            InterfaceC1078k interfaceC1078k = (InterfaceC1078k) obj;
            if (interfaceC1078k instanceof InterfaceC1072e) {
                p087dj.f name = ((InterfaceC1072e) interfaceC1078k).getName();
                kotlin.jvm.internal.l.f(name, "getName(...)");
                if (lVar.invoke(name).booleanValue()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    @Override // p288nj.m, p288nj.o
    public final InterfaceC1075h g(p087dj.f name, Mi.a location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        return v(name, null);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // Ri.L
    public final Set h(p288nj.d kindFilter, p288nj.k kVar) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        if (!kindFilter.a(p288nj.d.f66102e)) {
            return p042bi.z.f36260a;
        }
        Set<String> setInvoke = this.f18314p.invoke();
        p308oi.l lVar = kVar;
        if (setInvoke != null) {
            HashSet hashSet = new HashSet();
            Iterator<T> it = setInvoke.iterator();
            while (it.hasNext()) {
                hashSet.add(p087dj.f.o((String) it.next()));
            }
            return hashSet;
        }
        if (kVar == null) {
            lVar = Dj.b.f2976a;
        }
        this.f18312n.B(lVar);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        p042bi.w wVar = p042bi.w.f36257a;
        while (wVar.hasNext()) {
            Ui.g gVar = (Ui.g) wVar.next();
            gVar.getClass();
            p087dj.f name = Ui.B.SOURCE == null ? null : gVar.getName();
            if (name != null) {
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // Ri.L
    public final Set i(p288nj.d kindFilter, p288nj.k kVar) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        return p042bi.z.f36260a;
    }

    @Override // Ri.L
    public final InterfaceC2024c k() {
        return InterfaceC2024c.a.f18373a;
    }

    @Override // Ri.L
    public final void m(LinkedHashSet linkedHashSet, p087dj.f name) {
        kotlin.jvm.internal.l.g(name, "name");
    }

    @Override // Ri.L
    public final Set o(p288nj.d kindFilter) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        return p042bi.z.f36260a;
    }

    @Override // Ri.L
    public final InterfaceC1078k q() {
        return this.f18313o;
    }

    public final InterfaceC1072e v(p087dj.f name, Ui.g gVar) {
        p087dj.f fVar = p087dj.h.f56909a;
        kotlin.jvm.internal.l.g(name, "name");
        String strE = name.e();
        kotlin.jvm.internal.l.f(strE, "asString(...)");
        if (strE.length() <= 0 || name.f56906b) {
            return null;
        }
        Set<String> setInvoke = this.f18314p.invoke();
        if (gVar == null && setInvoke != null && !setInvoke.contains(name.e())) {
            return null;
        }
        return this.f18315q.invoke(new a(name, gVar));
    }

    public final p065cj.e w() {
        return Bf.d.d(this.f18337b.f15907a.f15877d.c().f74443c);
    }
}
