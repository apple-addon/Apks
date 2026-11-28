package Re;

/* JADX INFO: renamed from: Re.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1962p0 extends Re.Y3 {
    public static byte[] q(java.net.HttpURLConnection r4) {
            r0 = 0
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L19
            r1.<init>()     // Catch: java.lang.Throwable -> L19
            java.io.InputStream r0 = r4.getInputStream()     // Catch: java.lang.Throwable -> L19
            r4 = 1024(0x400, float:1.435E-42)
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L19
        Le:
            int r2 = r0.read(r4)     // Catch: java.lang.Throwable -> L19
            if (r2 <= 0) goto L1b
            r3 = 0
            r1.write(r4, r3, r2)     // Catch: java.lang.Throwable -> L19
            goto Le
        L19:
            r4 = move-exception
            goto L23
        L1b:
            byte[] r4 = r1.toByteArray()     // Catch: java.lang.Throwable -> L19
            r0.close()
            return r4
        L23:
            if (r0 == 0) goto L28
            r0.close()
        L28:
            throw r4
    }

    @Override // Re.Y3
    public final boolean o() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final void p(java.lang.String r10, Re.a4 r11, com.google.android.gms.internal.measurement.N1 r12, Re.InterfaceC1976s0 r13) {
            r9 = this;
            java.lang.String r0 = r11.f17703a
            r9.g()
            r9.m()
            java.net.URI r1 = new java.net.URI     // Catch: java.lang.Throwable -> L2f
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L2f
            java.net.URL r5 = r1.toURL()     // Catch: java.lang.Throwable -> L2f
            r9.h()     // Catch: java.lang.Throwable -> L2f
            byte[] r6 = r12.j()     // Catch: java.lang.Throwable -> L2f
            Re.O0 r12 = r9.k()     // Catch: java.lang.Throwable -> L2f
            Re.t0 r2 = new Re.t0     // Catch: java.lang.Throwable -> L2f
            java.util.Map<java.lang.String, java.lang.String> r11 = r11.f17704b     // Catch: java.lang.Throwable -> L2f
            if (r11 != 0) goto L24
            java.util.Map r11 = java.util.Collections.EMPTY_MAP     // Catch: java.lang.Throwable -> L2f
        L24:
            r3 = r9
            r4 = r10
            r7 = r11
            r8 = r13
            r2.<init>(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L31
            r12.p(r2)     // Catch: java.lang.Throwable -> L31
            return
        L2f:
            r3 = r9
            r4 = r10
        L31:
            Re.m0 r9 = r3.j()
            Re.n0 r10 = Re.C1947m0.m(r4)
            Re.o0 r9 = r9.f17991f
            java.lang.String r11 = "Failed to parse URL. Not uploading MeasurementBatch. appId"
            r9.c(r11, r10, r0)
            return
    }

    public final boolean r() {
            r1 = this;
            r1.m()
            Re.R0 r1 = r1.f18141a
            android.content.Context r1 = r1.f17583a
            java.lang.String r0 = "connectivity"
            java.lang.Object r1 = r1.getSystemService(r0)
            android.net.ConnectivityManager r1 = (android.net.ConnectivityManager) r1
            r0 = 0
            if (r1 == 0) goto L16
            android.net.NetworkInfo r0 = r1.getActiveNetworkInfo()     // Catch: java.lang.SecurityException -> L16
        L16:
            if (r0 == 0) goto L20
            boolean r1 = r0.isConnected()
            if (r1 == 0) goto L20
            r1 = 1
            return r1
        L20:
            r1 = 0
            return r1
    }
}
