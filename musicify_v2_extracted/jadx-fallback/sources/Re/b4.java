package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b4 extends Re.T3 {
    public static boolean o(java.lang.String r5) {
            Re.S<java.lang.String> r0 = Re.I.f17400t
            r1 = 0
            java.lang.Object r0 = r0.a(r1)
            java.lang.String r0 = (java.lang.String) r0
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            r2 = 0
            if (r1 == 0) goto L11
            return r2
        L11:
            java.lang.String r1 = ","
            java.lang.String[] r0 = r0.split(r1)
            int r1 = r0.length
            r3 = r2
        L19:
            if (r3 >= r1) goto L2c
            r4 = r0[r3]
            java.lang.String r4 = r4.trim()
            boolean r4 = r5.equalsIgnoreCase(r4)
            if (r4 == 0) goto L29
            r5 = 1
            return r5
        L29:
            int r3 = r3 + 1
            goto L19
        L2c:
            return r2
    }

    public final boolean m(java.lang.String r7, java.lang.String r8) {
            r6 = this;
            Re.G0 r0 = r6.l()
            com.google.android.gms.internal.measurement.t1 r0 = r0.z(r7)
            r1 = 0
            if (r0 != 0) goto Lc
            return r1
        Lc:
            Re.o r2 = r6.i()
            Re.P r2 = r2.h0(r7)
            if (r2 != 0) goto L17
            return r1
        L17:
            boolean r3 = r0.N()
            r4 = 1
            r5 = 100
            if (r3 == 0) goto L2a
            com.google.android.gms.internal.measurement.y1 r3 = r0.E()
            int r3 = r3.t()
            if (r3 == r5) goto L38
        L2a:
            Re.o4 r6 = r6.e()
            java.lang.String r2 = r2.l()
            boolean r6 = r6.k0(r7, r2)
            if (r6 == 0) goto L39
        L38:
            return r4
        L39:
            boolean r6 = android.text.TextUtils.isEmpty(r8)
            if (r6 != 0) goto L54
            int r6 = r8.hashCode()
            int r6 = r6 % r5
            int r6 = java.lang.Math.abs(r6)
            com.google.android.gms.internal.measurement.y1 r7 = r0.E()
            int r7 = r7.t()
            if (r6 < r7) goto L53
            goto L54
        L53:
            return r4
        L54:
            return r1
    }

    public final java.lang.String n(java.lang.String r3) {
            r2 = this;
            Re.G0 r2 = r2.l()
            java.lang.String r2 = r2.D(r3)
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            r0 = 0
            if (r3 != 0) goto L43
            Re.S<java.lang.String> r3 = Re.I.f17396r
            java.lang.Object r3 = r3.a(r0)
            java.lang.String r3 = (java.lang.String) r3
            android.net.Uri r3 = android.net.Uri.parse(r3)
            android.net.Uri$Builder r0 = r3.buildUpon()
            java.lang.String r3 = r3.getAuthority()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r2)
            java.lang.String r2 = "."
            r1.append(r2)
            r1.append(r3)
            java.lang.String r2 = r1.toString()
            r0.authority(r2)
            android.net.Uri r2 = r0.build()
            java.lang.String r2 = r2.toString()
            return r2
        L43:
            Re.S<java.lang.String> r2 = Re.I.f17396r
            java.lang.Object r2 = r2.a(r0)
            java.lang.String r2 = (java.lang.String) r2
            return r2
    }
}
