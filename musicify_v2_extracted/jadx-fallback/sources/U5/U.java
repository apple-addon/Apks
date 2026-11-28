package U5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface U {
    java.util.List<java.lang.String> a(java.lang.String r1);

    void b(U5.T r1);

    void c(java.lang.String r1);

    default void d(java.lang.String r3, java.util.Set<java.lang.String> r4) {
            r2 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "tags"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L10:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L25
            java.lang.Object r0 = r4.next()
            java.lang.String r0 = (java.lang.String) r0
            U5.T r1 = new U5.T
            r1.<init>(r0, r3)
            r2.b(r1)
            goto L10
        L25:
            return
    }
}
