package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L<K, V> extends fk.U<K, V, java.util.Map<K, ? extends V>, java.util.LinkedHashMap<K, V>> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final fk.K f58274c;

    public L(p044bk.c<K> r3, p044bk.c<V> r4) {
            r2 = this;
            java.lang.String r0 = "kSerializer"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "vSerializer"
            kotlin.jvm.internal.l.g(r4, r0)
            r2.<init>(r3, r4)
            fk.K r0 = new fk.K
            dk.e r3 = r3.getDescriptor()
            dk.e r4 = r4.getDescriptor()
            java.lang.String r1 = "keyDesc"
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.String r1 = "valueDesc"
            kotlin.jvm.internal.l.g(r4, r1)
            java.lang.String r1 = "kotlin.collections.LinkedHashMap"
            r0.<init>(r1, r3, r4)
            r2.f58274c = r0
            return
    }

    @Override // fk.AbstractC4955a
    public final java.lang.Object a() {
            r0 = this;
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            return r0
    }

    @Override // fk.AbstractC4955a
    public final int b(java.lang.Object r1) {
            r0 = this;
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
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
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            fk.K r0 = r0.f58274c
            return r0
    }

    @Override // fk.AbstractC4955a
    public final java.lang.Object h(java.lang.Object r1) {
            r0 = this;
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            return r1
    }
}
