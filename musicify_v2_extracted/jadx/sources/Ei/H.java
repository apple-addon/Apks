package Ei;

import Hi.AbstractC1217p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p426uj.C6318j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p408tj.c f3405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D f3406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p408tj.g<p087dj.c, I> f3407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p408tj.g<a, InterfaceC1072e> f3408d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p087dj.b f3409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<Integer> f3410b;

        public a(p087dj.b classId, List<Integer> list) {
            kotlin.jvm.internal.l.g(classId, "classId");
            this.f3409a = classId;
            this.f3410b = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.l.c(this.f3409a, aVar.f3409a) && kotlin.jvm.internal.l.c(this.f3410b, aVar.f3410b);
        }

        public final int hashCode() {
            return this.f3410b.hashCode() + (this.f3409a.hashCode() * 31);
        }

        public final String toString() {
            return "ClassRequest(classId=" + this.f3409a + ", typeParametersCount=" + this.f3410b + ')';
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC1217p {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f3411g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final ArrayList f3412h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final C6318j f3413j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(p408tj.c cVar, InterfaceC1074g container, p087dj.f fVar, boolean z10, int i10) {
            super(cVar, container, fVar, b0.f3431a);
            kotlin.jvm.internal.l.g(container, "container");
            this.f3411g = z10;
            p425ui.f fVarN = p425ui.j.n(0, i10);
            ArrayList arrayList = new ArrayList(p042bi.p.A(fVarN, 10));
            Iterator<Integer> it = fVarN.iterator();
            while (((p425ui.e) it).f76981c) {
                int iA = ((p042bi.D) it).a();
                arrayList.add(Hi.c0.Q0(this, p426uj.p0.INVARIANT, p087dj.f.o("T" + iA), iA, cVar));
            }
            this.f3412h = arrayList;
            this.f3413j = new C6318j(this, k0.g(this), G.b.m(p232kj.d.j(this).j().e()), cVar);
        }

        @Override // Ei.InterfaceC1076i
        public final boolean A() {
            return this.f3411g;
        }

        @Override // Ei.InterfaceC1072e
        public final InterfaceC1071d F() {
            return null;
        }

        @Override // Ei.InterfaceC1072e
        public final boolean G0() {
            return false;
        }

        @Override // Ei.InterfaceC1072e
        public final l0<p426uj.H> T() {
            return null;
        }

        @Override // Ei.A
        public final boolean X() {
            return false;
        }

        @Override // Ei.InterfaceC1072e
        public final boolean Z() {
            return false;
        }

        @Override // Ei.InterfaceC1072e
        public final boolean c0() {
            return false;
        }

        @Override // Ei.InterfaceC1072e
        public final Collection<InterfaceC1071d> f() {
            return p042bi.z.f36260a;
        }

        @Override // Fi.a
        public final Fi.g getAnnotations() {
            return Fi.g.a.f4448a;
        }

        @Override // Ei.InterfaceC1072e
        public final EnumC1073f getKind() {
            return EnumC1073f.CLASS;
        }

        @Override // Ei.InterfaceC1072e, Ei.A, Ei.InterfaceC1082o
        public final r getVisibility() {
            C1084q.h PUBLIC = C1084q.f3456e;
            kotlin.jvm.internal.l.f(PUBLIC, "PUBLIC");
            return PUBLIC;
        }

        @Override // Ei.A
        public final boolean h0() {
            return false;
        }

        @Override // Ei.InterfaceC1075h
        public final p426uj.Y i() {
            return this.f3413j;
        }

        @Override // Hi.AbstractC1217p, Ei.A
        public final boolean isExternal() {
            return false;
        }

        @Override // Ei.InterfaceC1072e
        public final boolean isInline() {
            return false;
        }

        @Override // Ei.InterfaceC1072e
        public final p288nj.l j0() {
            return nj.l.b.f66134b;
        }

        @Override // Ei.InterfaceC1072e
        public final InterfaceC1072e k0() {
            return null;
        }

        @Override // Ei.InterfaceC1072e, Ei.InterfaceC1076i
        public final List<g0> n() {
            return this.f3412h;
        }

        @Override // Ei.InterfaceC1072e, Ei.A
        public final B p() {
            return B.FINAL;
        }

        @Override // Ei.InterfaceC1072e
        public final boolean q() {
            return false;
        }

        @Override // Hi.J
        public final p288nj.l t(vj.g kotlinTypeRefiner) {
            kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
            return nj.l.b.f66134b;
        }

        public final String toString() {
            return "class " + getName() + " (not found)";
        }

        @Override // Ei.InterfaceC1072e
        public final Collection<InterfaceC1072e> z() {
            return p042bi.x.f36258a;
        }
    }

    public H(p408tj.c cVar, D module) {
        kotlin.jvm.internal.l.g(module, "module");
        this.f3405a = cVar;
        this.f3406b = module;
        int i10 = 0;
        this.f3407c = cVar.e(new F(this, i10));
        this.f3408d = cVar.e(new G(this, i10));
    }

    public final InterfaceC1072e a(p087dj.b classId, List<Integer> list) {
        kotlin.jvm.internal.l.g(classId, "classId");
        return (InterfaceC1072e) ((tj.c.k) this.f3408d).invoke(new a(classId, list));
    }
}
