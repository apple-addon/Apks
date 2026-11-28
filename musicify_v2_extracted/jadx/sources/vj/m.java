package vj;

import Ei.InterfaceC1075h;
import Ei.g0;
import java.util.Collection;
import java.util.List;
import p042bi.x;
import p426uj.AbstractC6333z;
import p426uj.d0;
import p426uj.o0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements p170hj.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f77917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p308oi.a<? extends List<? extends o0>> f77918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f77919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g0 f77920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f77921e;

    public m() {
        throw null;
    }

    public m(d0 projection, p308oi.a<? extends List<? extends o0>> aVar, m mVar, g0 g0Var) {
        kotlin.jvm.internal.l.g(projection, "projection");
        this.f77917a = projection;
        this.f77918b = aVar;
        this.f77919c = mVar;
        this.f77920d = g0Var;
        this.f77921e = p020ai.l.a(p020ai.m.PUBLICATION, new j(this));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p426uj.Y
    public final Collection b() {
        Collection collection = (List) this.f77921e.getValue();
        if (collection == null) {
            collection = x.f36258a;
        }
        return collection;
    }

    @Override // p170hj.b
    public final d0 c() {
        return this.f77917a;
    }

    @Override // p426uj.Y
    public final InterfaceC1075h d() {
        return null;
    }

    @Override // p426uj.Y
    public final boolean e() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!m.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedTypeConstructor");
        m mVar = (m) obj;
        m mVar2 = this.f77919c;
        if (mVar2 != null) {
            this = mVar2;
        }
        m mVar3 = mVar.f77919c;
        if (mVar3 != null) {
            obj = mVar3;
        }
        return this == obj;
    }

    @Override // p426uj.Y
    public final List<g0> getParameters() {
        return x.f36258a;
    }

    public final int hashCode() {
        m mVar = this.f77919c;
        return mVar != null ? mVar.hashCode() : super.hashCode();
    }

    @Override // p426uj.Y
    public final Bi.m j() {
        AbstractC6333z type = this.f77917a.getType();
        kotlin.jvm.internal.l.f(type, "getType(...)");
        return D1.c.m(type);
    }

    public final String toString() {
        return "CapturedType(" + this.f77917a + ')';
    }

    public /* synthetic */ m(d0 d0Var, k kVar, g0 g0Var, int i10) {
        this(d0Var, (i10 & 2) != 0 ? null : kVar, (m) null, (i10 & 8) != 0 ? null : g0Var);
    }
}
