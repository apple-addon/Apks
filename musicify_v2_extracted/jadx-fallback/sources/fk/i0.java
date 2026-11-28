package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i0<ElementKlass, Element extends ElementKlass> extends fk.AbstractC4973p<Element, Element[], java.util.ArrayList<Element>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p445vi.d<ElementKlass> f58322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final fk.C4959c f58323c;

    public i0(p445vi.d<ElementKlass> r2, p044bk.c<Element> r3) {
            r1 = this;
            java.lang.String r0 = "kClass"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "eSerializer"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r3)
            r1.f58322b = r2
            fk.c r2 = new fk.c
            dk.e r3 = r3.getDescriptor()
            java.lang.String r0 = "elementDesc"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>(r3)
            r1.f58323c = r2
            return
    }

    @Override // fk.AbstractC4955a
    public final java.lang.Object a() {
            r0 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            return r0
    }

    @Override // fk.AbstractC4955a
    public final int b(java.lang.Object r1) {
            r0 = this;
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = r1.size()
            return r0
    }

    @Override // fk.AbstractC4955a
    public final java.util.Iterator c(java.lang.Object r1) {
            r0 = this;
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            kotlin.jvm.internal.b r0 = D1.c.s(r1)
            return r0
    }

    @Override // fk.AbstractC4955a
    public final int d(java.lang.Object r1) {
            r0 = this;
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = r1.length
            return r0
    }

    @Override // fk.AbstractC4955a
    public final java.lang.Object g(java.lang.Object r1) {
            r0 = this;
            java.lang.String r0 = "<this>"
            r1 = 0
            kotlin.jvm.internal.l.g(r1, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            p242la.C5335f0.d(r1)
            throw r1
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            fk.c r0 = r0.f58323c
            return r0
    }

    @Override // fk.AbstractC4955a
    public final java.lang.Object h(java.lang.Object r2) {
            r1 = this;
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            vi.d<ElementKlass> r1 = r1.f58322b
            java.lang.String r0 = "eClass"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.Class r1 = p287ni.a.h(r1)
            int r0 = r2.size()
            java.lang.Object r1 = java.lang.reflect.Array.newInstance(r1, r0)
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Array<E of kotlinx.serialization.internal.PlatformKt.toNativeArrayImpl>"
            kotlin.jvm.internal.l.e(r1, r0)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            java.lang.Object[] r1 = r2.toArray(r1)
            java.lang.String r2 = "toArray(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            return r1
    }

    @Override // fk.AbstractC4973p
    public final void i(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            r1.add(r2, r3)
            return
    }
}
