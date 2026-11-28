package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Re.R0 f18137a;

    public t4(Re.R0 r1) {
            r0 = this;
            r0.<init>()
            r0.f18137a = r1
            return
    }

    public final void a(java.lang.String r4, android.os.Bundle r5) {
            r3 = this;
            Re.R0 r3 = r3.f18137a
            Re.O0 r0 = r3.f17601k
            Re.R0.h(r0)
            r0.g()
            boolean r0 = r3.i()
            if (r0 != 0) goto L6d
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L18
            r4 = 0
            goto L4c
        L18:
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L20
            java.lang.String r4 = "auto"
        L20:
            android.net.Uri$Builder r0 = new android.net.Uri$Builder
            r0.<init>()
            r0.path(r4)
            java.util.Set r4 = r5.keySet()
            java.util.Iterator r4 = r4.iterator()
        L30:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L44
            java.lang.Object r1 = r4.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = r5.getString(r1)
            r0.appendQueryParameter(r1, r2)
            goto L30
        L44:
            android.net.Uri r4 = r0.build()
            java.lang.String r4 = r4.toString()
        L4c:
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 != 0) goto L6d
            Re.x0 r5 = r3.f17597h
            Re.R0.g(r5)
            Re.A0 r0 = r5.f18194Z
            r0.b(r4)
            Re.R0.g(r5)
            se.a r3 = r3.f17572H
            r3.getClass()
            long r3 = java.lang.System.currentTimeMillis()
            Re.y0 r5 = r5.f18195a0
            r5.b(r3)
        L6d:
            return
    }

    public final boolean b() {
            r4 = this;
            Re.R0 r4 = r4.f18137a
            Re.x0 r4 = r4.f17597h
            Re.R0.g(r4)
            Re.y0 r4 = r4.f18195a0
            long r0 = r4.a()
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L15
            r4 = 1
            return r4
        L15:
            r4 = 0
            return r4
    }

    public final boolean c() {
            r4 = this;
            boolean r0 = r4.b()
            if (r0 != 0) goto L7
            goto L2d
        L7:
            Re.R0 r4 = r4.f18137a
            se.a r0 = r4.f17572H
            r0.getClass()
            long r0 = java.lang.System.currentTimeMillis()
            Re.x0 r2 = r4.f17597h
            Re.R0.g(r2)
            Re.y0 r2 = r2.f18195a0
            long r2 = r2.a()
            long r0 = r0 - r2
            r2 = 0
            Re.S<java.lang.Long> r3 = Re.I.f17370h0
            Re.j r4 = r4.f17595g
            long r2 = r4.n(r2, r3)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L2d
            r4 = 1
            return r4
        L2d:
            r4 = 0
            return r4
    }
}
