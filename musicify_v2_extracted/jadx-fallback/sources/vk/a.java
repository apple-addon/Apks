package vk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends vk.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final vk.b f77932a;

    public a(vk.b r2) {
            r1 = this;
            java.lang.String r0 = "trustRootIndex"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f77932a = r2
            return
    }

    @Override // vk.c
    public final java.util.List a(java.lang.String r10, java.util.List r11) throws javax.net.ssl.SSLPeerUnverifiedException {
            r9 = this;
            java.lang.String r0 = "chain"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "hostname"
            kotlin.jvm.internal.l.g(r10, r0)
            java.util.ArrayDeque r10 = new java.util.ArrayDeque
            java.util.Collection r11 = (java.util.Collection) r11
            r10.<init>(r11)
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.lang.Object r0 = r10.removeFirst()
            java.lang.String r1 = "queue.removeFirst()"
            kotlin.jvm.internal.l.f(r0, r1)
            r11.add(r0)
            r0 = 0
            r1 = r0
        L24:
            r2 = 9
            if (r0 >= r2) goto Le4
            int r2 = r11.size()
            r3 = 1
            int r2 = r2 - r3
            java.lang.Object r2 = r11.get(r2)
            java.lang.String r4 = "null cannot be cast to non-null type java.security.cert.X509Certificate"
            kotlin.jvm.internal.l.e(r2, r4)
            java.security.cert.X509Certificate r2 = (java.security.cert.X509Certificate) r2
            vk.b r5 = r9.f77932a
            r5.getClass()
            javax.security.auth.x500.X500Principal r6 = r2.getIssuerX500Principal()
            java.util.LinkedHashMap r5 = r5.f77933a
            java.lang.Object r5 = r5.get(r6)
            java.util.Set r5 = (java.util.Set) r5
            r6 = 0
            if (r5 != 0) goto L4e
            goto L6b
        L4e:
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L54:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L69
            java.lang.Object r7 = r5.next()
            r8 = r7
            java.security.cert.X509Certificate r8 = (java.security.cert.X509Certificate) r8
            java.security.PublicKey r8 = r8.getPublicKey()     // Catch: java.lang.Exception -> L54
            r2.verify(r8)     // Catch: java.lang.Exception -> L54
            r6 = r7
        L69:
            java.security.cert.X509Certificate r6 = (java.security.cert.X509Certificate) r6
        L6b:
            if (r6 == 0) goto L95
            int r1 = r11.size()
            if (r1 > r3) goto L79
            boolean r1 = r2.equals(r6)
            if (r1 != 0) goto L7c
        L79:
            r11.add(r6)
        L7c:
            java.security.Principal r1 = r6.getIssuerDN()
            java.security.Principal r2 = r6.getSubjectDN()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L8b
            goto L93
        L8b:
            java.security.PublicKey r1 = r6.getPublicKey()     // Catch: java.security.GeneralSecurityException -> L93
            r6.verify(r1)     // Catch: java.security.GeneralSecurityException -> L93
            goto Lcf
        L93:
            r1 = r3
            goto Lc9
        L95:
            java.util.Iterator r3 = r10.iterator()
            java.lang.String r5 = "queue.iterator()"
            kotlin.jvm.internal.l.f(r3, r5)
        L9e:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto Lcd
            java.lang.Object r5 = r3.next()
            kotlin.jvm.internal.l.e(r5, r4)
            java.security.cert.X509Certificate r5 = (java.security.cert.X509Certificate) r5
            java.security.Principal r6 = r2.getIssuerDN()
            java.security.Principal r7 = r5.getSubjectDN()
            boolean r6 = kotlin.jvm.internal.l.c(r6, r7)
            if (r6 != 0) goto Lbc
            goto L9e
        Lbc:
            java.security.PublicKey r6 = r5.getPublicKey()     // Catch: java.security.GeneralSecurityException -> L9e
            r2.verify(r6)     // Catch: java.security.GeneralSecurityException -> L9e
            r3.remove()
            r11.add(r5)
        Lc9:
            int r0 = r0 + 1
            goto L24
        Lcd:
            if (r1 == 0) goto Ld0
        Lcf:
            return r11
        Ld0:
            javax.net.ssl.SSLPeerUnverifiedException r9 = new javax.net.ssl.SSLPeerUnverifiedException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Failed to find a trusted cert that signed "
            r10.<init>(r11)
            r10.append(r2)
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        Le4:
            javax.net.ssl.SSLPeerUnverifiedException r9 = new javax.net.ssl.SSLPeerUnverifiedException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "Certificate chain too long: "
            r10.<init>(r0)
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            r0 = 1
            if (r3 != r2) goto L4
            return r0
        L4:
            boolean r1 = r3 instanceof vk.a
            if (r1 == 0) goto L15
            vk.a r3 = (vk.a) r3
            vk.b r3 = r3.f77932a
            vk.b r2 = r2.f77932a
            boolean r2 = kotlin.jvm.internal.l.c(r3, r2)
            if (r2 == 0) goto L15
            return r0
        L15:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r0 = this;
            vk.b r0 = r0.f77932a
            int r0 = r0.hashCode()
            return r0
    }
}
