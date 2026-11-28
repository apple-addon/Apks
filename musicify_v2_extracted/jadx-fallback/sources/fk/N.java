package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N<E> extends fk.AbstractC4974q<E, java.util.Set<? extends E>, java.util.LinkedHashSet<E>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fk.M f58275b;

    public N(p044bk.c<E> r3) {
            r2 = this;
            java.lang.String r0 = "eSerializer"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>(r3)
            fk.M r0 = new fk.M
            dk.e r3 = r3.getDescriptor()
            java.lang.String r1 = "elementDesc"
            kotlin.jvm.internal.l.g(r3, r1)
            r0.<init>(r3)
            r2.f58275b = r0
            return
    }

    @Override // fk.AbstractC4955a
    public final java.lang.Object a() {
            r0 = this;
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            return r0
    }

    @Override // fk.AbstractC4955a
    public final int b(java.lang.Object r1) {
            r0 = this;
            java.util.LinkedHashSet r1 = (java.util.LinkedHashSet) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = r1.size()
            return r0
    }

    @Override // fk.AbstractC4955a
    public final java.lang.Object g(java.lang.Object r1) {
            r0 = this;
            java.lang.String r0 = "<this>"
            r1 = 0
            kotlin.jvm.internal.l.g(r1, r0)
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            fk.M r0 = r0.f58275b
            return r0
    }

    @Override // fk.AbstractC4955a
    public final java.lang.Object h(java.lang.Object r1) {
            r0 = this;
            java.util.LinkedHashSet r1 = (java.util.LinkedHashSet) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            return r1
    }

    @Override // fk.AbstractC4973p
    public final void i(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            java.util.LinkedHashSet r1 = (java.util.LinkedHashSet) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            r1.add(r3)
            return
    }
}
