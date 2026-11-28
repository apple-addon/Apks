package vk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.LinkedHashMap f77933a;

    public b(java.security.cert.X509Certificate... r7) {
            r6 = this;
            java.lang.String r0 = "caCerts"
            kotlin.jvm.internal.l.g(r7, r0)
            r6.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            int r1 = r7.length
            r2 = 0
        Lf:
            if (r2 >= r1) goto L32
            r3 = r7[r2]
            javax.security.auth.x500.X500Principal r4 = r3.getSubjectX500Principal()
            java.lang.String r5 = "caCert.subjectX500Principal"
            kotlin.jvm.internal.l.f(r4, r5)
            java.lang.Object r5 = r0.get(r4)
            if (r5 != 0) goto L2a
            java.util.LinkedHashSet r5 = new java.util.LinkedHashSet
            r5.<init>()
            r0.put(r4, r5)
        L2a:
            java.util.Set r5 = (java.util.Set) r5
            r5.add(r3)
            int r2 = r2 + 1
            goto Lf
        L32:
            r6.f77933a = r0
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r2 == r1) goto L15
            boolean r0 = r2 instanceof vk.b
            if (r0 == 0) goto L13
            vk.b r2 = (vk.b) r2
            java.util.LinkedHashMap r2 = r2.f77933a
            java.util.LinkedHashMap r1 = r1.f77933a
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 == 0) goto L13
            goto L15
        L13:
            r1 = 0
            return r1
        L15:
            r1 = 1
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.util.LinkedHashMap r0 = r0.f77933a
            int r0 = r0.hashCode()
            return r0
    }
}
