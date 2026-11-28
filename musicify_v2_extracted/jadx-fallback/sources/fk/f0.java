package fk;

import fk.d0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f0<Element, Array, Builder extends fk.d0<Array>> extends fk.AbstractC4973p<Element, Array, Builder> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fk.e0 f58313b;

    public f0(p044bk.c<Element> r2) {
            r1 = this;
            java.lang.String r0 = "primitiveSerializer"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            fk.e0 r0 = new fk.e0
            dk.e r2 = r2.getDescriptor()
            r0.<init>(r2)
            r1.f58313b = r0
            return
    }

    @Override // fk.AbstractC4955a
    public final java.lang.Object a() {
            r1 = this;
            java.lang.Object r0 = r1.j()
            java.lang.Object r1 = r1.g(r0)
            fk.d0 r1 = (fk.d0) r1
            return r1
    }

    @Override // fk.AbstractC4955a
    public final int b(java.lang.Object r1) {
            r0 = this;
            fk.d0 r1 = (fk.d0) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = r1.d()
            return r0
    }

    @Override // fk.AbstractC4955a
    public final java.util.Iterator<Element> c(Array r1) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "This method lead to boxing and must not be used, use writeContents instead"
            r0.<init>(r1)
            throw r0
    }

    @Override // fk.AbstractC4955a, p044bk.b
    public final Array deserialize(ek.c r2) {
            r1 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r1 = r1.e(r2)
            return r1
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            fk.e0 r0 = r0.f58313b
            return r0
    }

    @Override // fk.AbstractC4955a
    public final java.lang.Object h(java.lang.Object r1) {
            r0 = this;
            fk.d0 r1 = (fk.d0) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.Object r0 = r1.a()
            return r0
    }

    @Override // fk.AbstractC4973p
    public final void i(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            fk.d0 r1 = (fk.d0) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "This method lead to boxing and must not be used, use Builder.append instead"
            r0.<init>(r1)
            throw r0
    }

    public abstract Array j();

    public abstract void k(ek.b r1, Array r2, int r3);

    @Override // fk.AbstractC4973p, p044bk.j
    public final void serialize(ek.d r3, Array r4) {
            r2 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = r2.d(r4)
            fk.e0 r1 = r2.f58313b
            ek.b r3 = r3.t(r1)
            r2.k(r3, r4, r0)
            r3.c(r1)
            return
    }
}
