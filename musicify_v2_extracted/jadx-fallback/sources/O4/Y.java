package O4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Y extends O4.N<java.lang.String> {
    @Override // O4.N
    public final java.lang.Object a(java.lang.String r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r1 = "bundle"
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.String r1 = "key"
            kotlin.jvm.internal.l.g(r2, r1)
            boolean r1 = r3.containsKey(r2)
            r0 = 0
            if (r1 == 0) goto L23
            boolean r1 = p218k5.b.d(r2, r3)
            if (r1 == 0) goto L18
            goto L23
        L18:
            java.lang.String r1 = r3.getString(r2)
            if (r1 == 0) goto L1f
            return r1
        L1f:
            B3.h.n(r2)
            throw r0
        L23:
            return r0
    }

    @Override // O4.N
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = "string"
            return r0
    }

    @Override // O4.N
    public final java.lang.String d(java.lang.String r1) {
            r0 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "null"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lf
            r0 = 0
            return r0
        Lf:
            return r1
    }

    @Override // O4.N
    public final void e(android.os.Bundle r1, java.lang.String r2, java.lang.String r3) {
            r0 = this;
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r3 == 0) goto Ld
            r1.putString(r2, r3)
            return
        Ld:
            p218k5.f.a(r2, r1)
            return
    }

    @Override // O4.N
    public final java.lang.String f(java.lang.String r1) {
            r0 = this;
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L14
            java.lang.String r0 = "s"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 0
            java.lang.String r0 = android.net.Uri.encode(r1, r0)
            java.lang.String r1 = "encode(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            return r0
        L14:
            java.lang.String r0 = "null"
            return r0
    }
}
