package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E<K, V> extends fk.U<K, V, java.util.Map<K, ? extends V>, java.util.HashMap<K, V>> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final fk.D f58266c;

    public E(p044bk.c<K> r2, p044bk.c<V> r3) {
            r1 = this;
            java.lang.String r0 = "kSerializer"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "vSerializer"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2, r3)
            fk.D r0 = new fk.D
            dk.e r2 = r2.getDescriptor()
            dk.e r3 = r3.getDescriptor()
            r0.<init>(r2, r3)
            r1.f58266c = r0
            return
    }

    @Override // fk.AbstractC4955a
    public final java.lang.Object a() {
            r0 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            return r0
    }

    @Override // fk.AbstractC4955a
    public final int b(java.lang.Object r1) {
            r0 = this;
            java.util.HashMap r1 = (java.util.HashMap) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = r1.size()
            int r0 = r0 * 2
            return r0
    }

    @Override // fk.AbstractC4955a
    public final java.util.Iterator c(java.lang.Object r1) {
            r0 = this;
            java.util.Map r1 = (java.util.Map) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.util.Set r0 = r1.entrySet()
            java.util.Iterator r0 = r0.iterator()
            return r0
    }

    @Override // fk.AbstractC4955a
    public final int d(java.lang.Object r1) {
            r0 = this;
            java.util.Map r1 = (java.util.Map) r1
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
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            fk.D r0 = r0.f58266c
            return r0
    }

    @Override // fk.AbstractC4955a
    public final java.lang.Object h(java.lang.Object r1) {
            r0 = this;
            java.util.HashMap r1 = (java.util.HashMap) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            return r1
    }
}
