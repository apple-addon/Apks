package sk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends sk.h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f75816c = false;

    static {
            java.lang.String r0 = "java.specification.version"
            java.lang.String r0 = java.lang.System.getProperty(r0)
            if (r0 == 0) goto Ld
            java.lang.Integer r0 = Gj.v.q(r0)
            goto Le
        Ld:
            r0 = 0
        Le:
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L1d
            int r0 = r0.intValue()
            r3 = 9
            if (r0 < r3) goto L1b
            goto L26
        L1b:
            r1 = r2
            goto L26
        L1d:
            java.lang.Class<javax.net.ssl.SSLSocket> r0 = javax.net.ssl.SSLSocket.class
            java.lang.String r3 = "getApplicationProtocol"
            java.lang.Class[] r4 = new java.lang.Class[r2]     // Catch: java.lang.NoSuchMethodException -> L1b
            r0.getMethod(r3, r4)     // Catch: java.lang.NoSuchMethodException -> L1b
        L26:
            sk.f.f75816c = r1
            return
    }

    @Override // sk.h
    public final void d(javax.net.ssl.SSLSocket r4, java.lang.String r5, java.util.List<jk.z> r6) {
            r3 = this;
            java.lang.String r3 = "protocols"
            kotlin.jvm.internal.l.g(r6, r3)
            javax.net.ssl.SSLParameters r3 = r4.getSSLParameters()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r6 = r6.iterator()
        L14:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L29
            java.lang.Object r0 = r6.next()
            r1 = r0
            jk.z r1 = (jk.z) r1
            jk.z r2 = jk.z.HTTP_1_0
            if (r1 == r2) goto L14
            r5.add(r0)
            goto L14
        L29:
            java.util.ArrayList r6 = new java.util.ArrayList
            r0 = 10
            int r0 = p042bi.p.A(r5, r0)
            r6.<init>(r0)
            java.util.Iterator r5 = r5.iterator()
        L38:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r5.next()
            jk.z r0 = (jk.z) r0
            java.lang.String r0 = r0.toString()
            r6.add(r0)
            goto L38
        L4c:
            r5 = 0
            java.lang.String[] r5 = new java.lang.String[r5]
            java.lang.Object[] r5 = r6.toArray(r5)
            java.lang.String[] r5 = (java.lang.String[]) r5
            r3.setApplicationProtocols(r5)
            r4.setSSLParameters(r3)
            return
    }

    @Override // sk.h
    public final java.lang.String e(javax.net.ssl.SSLSocket r1) {
            r0 = this;
            java.lang.String r0 = r1.getApplicationProtocol()     // Catch: java.lang.UnsupportedOperationException -> L12
            if (r0 != 0) goto L8
            r1 = 1
            goto Le
        L8:
            java.lang.String r1 = ""
            boolean r1 = r0.equals(r1)     // Catch: java.lang.UnsupportedOperationException -> L12
        Le:
            if (r1 == 0) goto L11
            goto L12
        L11:
            return r0
        L12:
            r0 = 0
            return r0
    }
}
