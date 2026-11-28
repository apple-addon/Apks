package Oc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements Ic.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Oc.m f14951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.net.URL f14952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f14953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.String f14954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.net.URL f14955f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile byte[] f14956g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14957h;

    public j(java.lang.String r2) {
            r1 = this;
            Oc.m r0 = Oc.k.f14958a
            r1.<init>(r2, r0)
            return
    }

    public j(java.lang.String r2, Oc.m r3) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f14952c = r0
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L16
            r1.f14953d = r2
            java.lang.String r2 = "Argument must not be null"
            P0.o.h(r3, r2)
            r1.f14951b = r3
            return
        L16:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Must not be null or empty"
            r1.<init>(r2)
            throw r1
    }

    public j(java.net.URL r3) {
            r2 = this;
            Oc.m r0 = Oc.k.f14958a
            r2.<init>()
            java.lang.String r1 = "Argument must not be null"
            P0.o.h(r3, r1)
            r2.f14952c = r3
            r3 = 0
            r2.f14953d = r3
            P0.o.h(r0, r1)
            r2.f14951b = r0
            return
    }

    @Override // Ic.f
    public final void b(java.security.MessageDigest r3) {
            r2 = this;
            byte[] r0 = r2.f14956g
            if (r0 != 0) goto L10
            java.lang.String r0 = r2.c()
            java.nio.charset.Charset r1 = Ic.f.f7587a
            byte[] r0 = r0.getBytes(r1)
            r2.f14956g = r0
        L10:
            byte[] r2 = r2.f14956g
            r3.update(r2)
            return
    }

    public final java.lang.String c() {
            r1 = this;
            java.lang.String r0 = r1.f14953d
            if (r0 == 0) goto L5
            return r0
        L5:
            java.net.URL r1 = r1.f14952c
            java.lang.String r0 = "Argument must not be null"
            P0.o.h(r1, r0)
            java.lang.String r1 = r1.toString()
            return r1
    }

    public final java.lang.String d() {
            r2 = this;
            java.lang.String r0 = r2.f14954e
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L23
            java.lang.String r0 = r2.f14953d
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L1b
            java.net.URL r0 = r2.f14952c
            java.lang.String r1 = "Argument must not be null"
            P0.o.h(r0, r1)
            java.lang.String r0 = r0.toString()
        L1b:
            java.lang.String r1 = "@#&=*+-_.,:!?()/~'%;$"
            java.lang.String r0 = android.net.Uri.encode(r0, r1)
            r2.f14954e = r0
        L23:
            java.lang.String r2 = r2.f14954e
            return r2
    }

    @Override // Ic.f
    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof Oc.j
            if (r0 == 0) goto L20
            Oc.j r3 = (Oc.j) r3
            java.lang.String r0 = r2.c()
            java.lang.String r1 = r3.c()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L20
            Oc.m r2 = r2.f14951b
            Oc.m r3 = r3.f14951b
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L20
            r2 = 1
            return r2
        L20:
            r2 = 0
            return r2
    }

    @Override // Ic.f
    public final int hashCode() {
            r2 = this;
            int r0 = r2.f14957h
            if (r0 != 0) goto L1b
            java.lang.String r0 = r2.c()
            int r0 = r0.hashCode()
            r2.f14957h = r0
            int r0 = r0 * 31
            Oc.m r1 = r2.f14951b
            java.util.Map<java.lang.String, java.util.List<Oc.l>> r1 = r1.f14959b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            r2.f14957h = r1
        L1b:
            int r2 = r2.f14957h
            return r2
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.c()
            return r0
    }
}
