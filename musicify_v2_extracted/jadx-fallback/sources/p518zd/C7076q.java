package p518zd;

/* JADX INFO: renamed from: zd.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7076q extends p518zd.T<java.net.InetSocketAddress> {
    public static void o(java.net.InetSocketAddress r4, com.fasterxml.jackson.core.f r5) throws java.io.IOException {
            java.net.InetAddress r0 = r4.getAddress()
            if (r0 != 0) goto Lb
            java.lang.String r1 = r4.getHostName()
            goto L13
        Lb:
            java.lang.String r1 = r0.toString()
            java.lang.String r1 = r1.trim()
        L13:
            r2 = 47
            int r2 = r1.indexOf(r2)
            if (r2 < 0) goto L45
            if (r2 != 0) goto L40
            boolean r0 = r0 instanceof java.net.Inet6Address
            r2 = 1
            if (r0 == 0) goto L3b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "["
            r0.<init>(r3)
            java.lang.String r1 = r1.substring(r2)
            r0.append(r1)
            java.lang.String r1 = "]"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L39:
            r1 = r0
            goto L45
        L3b:
            java.lang.String r0 = r1.substring(r2)
            goto L39
        L40:
            r0 = 0
            java.lang.String r1 = r1.substring(r0, r2)
        L45:
            java.lang.String r0 = ":"
            java.lang.StringBuilder r0 = A.e.e(r1, r0)
            int r4 = r4.getPort()
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r5.o0(r4)
            return
    }

    @Override // p303od.l
    public final /* bridge */ /* synthetic */ void f(java.lang.Object r1, com.fasterxml.jackson.core.f r2, p303od.w r3) throws java.io.IOException {
            r0 = this;
            java.net.InetSocketAddress r1 = (java.net.InetSocketAddress) r1
            o(r1, r2)
            return
    }

    @Override // p518zd.T, p303od.l
    public final void g(java.lang.Object r1, com.fasterxml.jackson.core.f r2, p303od.w r3, p440vd.d r4) throws java.io.IOException {
            r0 = this;
            java.net.InetSocketAddress r1 = (java.net.InetSocketAddress) r1
            com.fasterxml.jackson.core.k r0 = com.fasterxml.jackson.core.k.VALUE_STRING
            md.a r0 = r4.d(r1, r0)
            java.lang.Class<java.net.InetSocketAddress> r3 = java.net.InetSocketAddress.class
            r0.f65460b = r3
            md.a r0 = r4.e(r2, r0)
            o(r1, r2)
            r4.f(r2, r0)
            return
    }
}
