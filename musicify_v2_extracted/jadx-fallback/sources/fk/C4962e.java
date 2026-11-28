package fk;

/* JADX INFO: renamed from: fk.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4962e<E> extends fk.AbstractC4974q<E, java.util.List<? extends E>, java.util.ArrayList<E>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fk.C4961d f58309b;

    public C4962e(p044bk.c<E> r2) {
            r1 = this;
            java.lang.String r0 = "element"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            fk.d r0 = new fk.d
            dk.e r2 = r2.getDescriptor()
            r0.<init>(r2)
            r1.f58309b = r0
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
    public final java.lang.Object g(java.lang.Object r1) {
            r0 = this;
            java.lang.String r0 = "<this>"
            r1 = 0
            kotlin.jvm.internal.l.g(r1, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            fk.d r0 = r0.f58309b
            return r0
    }

    @Override // fk.AbstractC4955a
    public final java.lang.Object h(java.lang.Object r1) {
            r0 = this;
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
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
