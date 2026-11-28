package p518zd;

/* JADX INFO: renamed from: zd.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7075p extends p518zd.T<java.net.InetAddress> implements p478xd.h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f87418c;

    public C7075p(boolean r2) {
            r1 = this;
            java.lang.Class<java.net.InetAddress> r0 = java.net.InetAddress.class
            r1.<init>(r0)
            r1.f87418c = r2
            return
    }

    @Override // p478xd.h
    public final p303od.l<?> a(p303od.w r2, p303od.c r3) throws p303od.i {
            r1 = this;
            java.lang.Class<T> r0 = r1.f87388a
            hd.i$d r2 = p518zd.U.k(r2, r3, r0)
            if (r2 == 0) goto L16
            hd.i$c r2 = r2.f59204b
            boolean r3 = r2.a()
            if (r3 != 0) goto L14
            hd.i$c r3 = p164hd.InterfaceC5015i.c.ARRAY
            if (r2 != r3) goto L16
        L14:
            r2 = 1
            goto L17
        L16:
            r2 = 0
        L17:
            boolean r3 = r1.f87418c
            if (r2 == r3) goto L20
            zd.p r1 = new zd.p
            r1.<init>(r2)
        L20:
            return r1
    }

    @Override // p303od.l
    public final /* bridge */ /* synthetic */ void f(java.lang.Object r1, com.fasterxml.jackson.core.f r2, p303od.w r3) throws java.io.IOException {
            r0 = this;
            java.net.InetAddress r1 = (java.net.InetAddress) r1
            r0.o(r1, r2)
            return
    }

    @Override // p518zd.T, p303od.l
    public final void g(java.lang.Object r2, com.fasterxml.jackson.core.f r3, p303od.w r4, p440vd.d r5) throws java.io.IOException {
            r1 = this;
            java.net.InetAddress r2 = (java.net.InetAddress) r2
            com.fasterxml.jackson.core.k r4 = com.fasterxml.jackson.core.k.VALUE_STRING
            md.a r4 = r5.d(r2, r4)
            java.lang.Class<java.net.InetAddress> r0 = java.net.InetAddress.class
            r4.f65460b = r0
            md.a r4 = r5.e(r3, r4)
            r1.o(r2, r3)
            r5.f(r3, r4)
            return
    }

    public final void o(java.net.InetAddress r2, com.fasterxml.jackson.core.f r3) throws java.io.IOException {
            r1 = this;
            boolean r1 = r1.f87418c
            if (r1 == 0) goto L9
            java.lang.String r1 = r2.getHostAddress()
            goto L26
        L9:
            java.lang.String r1 = r2.toString()
            java.lang.String r1 = r1.trim()
            r2 = 47
            int r2 = r1.indexOf(r2)
            if (r2 < 0) goto L26
            if (r2 != 0) goto L21
            r2 = 1
            java.lang.String r1 = r1.substring(r2)
            goto L26
        L21:
            r0 = 0
            java.lang.String r1 = r1.substring(r0, r2)
        L26:
            r3.o0(r1)
            return
    }
}
