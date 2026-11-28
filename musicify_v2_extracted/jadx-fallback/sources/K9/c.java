package K9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements Re.InterfaceC1976s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.io.Serializable f10706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f10707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f10708c;

    public c(int r1) {
            r0 = this;
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f10706a = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f10707b = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r0.f10708c = r1
            return
    }

    public c(Re.c4 r1, java.lang.String r2, Re.h4 r3) {
            r0 = this;
            r0.<init>()
            r0.f10706a = r2
            r0.f10707b = r3
            r0.f10708c = r1
            return
    }

    @Override // Re.InterfaceC1976s0
    public void a(java.lang.String r4, int r5, java.io.IOException r6, byte[] r7, java.util.Map r8) {
            r3 = this;
            java.lang.Object r4 = r3.f10708c
            Re.c4 r4 = (Re.c4) r4
            F9.k.f(r4)
            r8 = 0
            if (r7 != 0) goto L10
            byte[] r7 = new byte[r8]     // Catch: java.lang.Throwable -> Ld
            goto L10
        Ld:
            r3 = move-exception
            goto La8
        L10:
            java.lang.Object r0 = r3.f10707b
            Re.h4 r0 = (Re.h4) r0
            r1 = 200(0xc8, float:2.8E-43)
            java.io.Serializable r3 = r3.f10706a
            java.lang.String r3 = (java.lang.String) r3
            if (r5 == r1) goto L20
            r1 = 204(0xcc, float:2.86E-43)
            if (r5 != r1) goto L6a
        L20:
            if (r6 != 0) goto L6a
            Re.o r6 = r4.f17760c     // Catch: java.lang.Throwable -> Ld
            Re.c4.t(r6)     // Catch: java.lang.Throwable -> Ld
            long r0 = r0.f17858a     // Catch: java.lang.Throwable -> Ld
            java.lang.Long r7 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> Ld
            r6.H(r7)     // Catch: java.lang.Throwable -> Ld
            Re.m0 r6 = r4.j()     // Catch: java.lang.Throwable -> Ld
            Re.o0 r6 = r6.f17987H     // Catch: java.lang.Throwable -> Ld
            java.lang.String r7 = "Successfully uploaded batch from upload queue. appId, status"
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> Ld
            r6.c(r7, r3, r5)     // Catch: java.lang.Throwable -> Ld
            Re.j r5 = r4.Y()     // Catch: java.lang.Throwable -> Ld
            Re.S<java.lang.Boolean> r6 = Re.I.f17319L0     // Catch: java.lang.Throwable -> Ld
            r7 = 0
            boolean r5 = r5.r(r7, r6)     // Catch: java.lang.Throwable -> Ld
            if (r5 == 0) goto L66
            Re.p0 r5 = r4.f17758b     // Catch: java.lang.Throwable -> Ld
            Re.c4.t(r5)     // Catch: java.lang.Throwable -> Ld
            boolean r5 = r5.r()     // Catch: java.lang.Throwable -> Ld
            if (r5 == 0) goto L66
            Re.o r5 = r4.f17760c     // Catch: java.lang.Throwable -> Ld
            Re.c4.t(r5)     // Catch: java.lang.Throwable -> Ld
            boolean r5 = r5.w0(r3)     // Catch: java.lang.Throwable -> Ld
            if (r5 == 0) goto L66
            r4.Z(r3)     // Catch: java.lang.Throwable -> Ld
            goto La2
        L66:
            r4.K()     // Catch: java.lang.Throwable -> Ld
            goto La2
        L6a:
            java.lang.String r1 = new java.lang.String     // Catch: java.lang.Throwable -> Ld
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> Ld
            r1.<init>(r7, r2)     // Catch: java.lang.Throwable -> Ld
            int r7 = r1.length()     // Catch: java.lang.Throwable -> Ld
            r2 = 32
            int r7 = java.lang.Math.min(r2, r7)     // Catch: java.lang.Throwable -> Ld
            java.lang.String r7 = r1.substring(r8, r7)     // Catch: java.lang.Throwable -> Ld
            Re.m0 r1 = r4.j()     // Catch: java.lang.Throwable -> Ld
            Re.o0 r1 = r1.l     // Catch: java.lang.Throwable -> Ld
            java.lang.String r2 = "Network upload failed. Will retry later. appId, status, error"
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> Ld
            if (r6 != 0) goto L8e
            r6 = r7
        L8e:
            r1.d(r2, r3, r5, r6)     // Catch: java.lang.Throwable -> Ld
            Re.o r3 = r4.f17760c     // Catch: java.lang.Throwable -> Ld
            Re.c4.t(r3)     // Catch: java.lang.Throwable -> Ld
            long r5 = r0.f17858a     // Catch: java.lang.Throwable -> Ld
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> Ld
            r3.b0(r5)     // Catch: java.lang.Throwable -> Ld
            r4.K()     // Catch: java.lang.Throwable -> Ld
        La2:
            r4.f17752W = r8
            r4.I()
            return
        La8:
            r4.f17752W = r8
            r4.I()
            throw r3
    }
}
