package G4;

/* JADX INFO: renamed from: G4.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1135c implements Z3.r, J4.i4.c, Dh.h, Ve.InterfaceC2599b, Dh.e {
    public static p400tb.b d(java.lang.String r0, java.nio.charset.Charset r1, java.lang.String r2, tb.c.a r3) {
            byte[] r0 = r0.getBytes(r1)
            kotlin.jvm.internal.l.f(r0, r2)
            r3.b(r0)
            tb.b r0 = r3.a()
            return r0
    }

    public static void e(int r0, H0.h r1, p506z0.C6994q r2, boolean r3, boolean r4) {
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.invoke(r2, r0)
            r2.Y(r3)
            r2.Y(r4)
            return
    }

    public static void f(long r0, java.lang.String r2, java.lang.StringBuilder r3) {
            java.lang.String r0 = V0.C2558y.i(r0)
            r3.append(r0)
            r3.append(r2)
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r9) {
            r8 = this;
            java.lang.Integer r9 = (java.lang.Integer) r9
            java.lang.Class<s8.k> r8 = p379s8.k.class
            monitor-enter(r8)
            java.lang.String r9 = "0"
            java.io.File r9 = p379s8.k.a(r9)     // Catch: java.lang.Throwable -> L35
            if (r9 == 0) goto L5f
            java.io.File[] r0 = r9.listFiles()     // Catch: java.lang.Throwable -> L35
            if (r0 != 0) goto L14
            goto L5f
        L14:
            java.io.File[] r9 = r9.listFiles()     // Catch: java.lang.Throwable -> L35
            int r0 = r9.length     // Catch: java.lang.Throwable -> L35
            r1 = 0
            r2 = r1
        L1b:
            if (r2 >= r0) goto L3d
            r3 = r9[r2]     // Catch: java.lang.Throwable -> L35
            java.io.File[] r4 = r3.listFiles()     // Catch: java.lang.Throwable -> L35
            if (r4 == 0) goto L37
            java.io.File[] r4 = r3.listFiles()     // Catch: java.lang.Throwable -> L35
            int r5 = r4.length     // Catch: java.lang.Throwable -> L35
            r6 = r1
        L2b:
            if (r6 >= r5) goto L37
            r7 = r4[r6]     // Catch: java.lang.Throwable -> L35
            r7.delete()     // Catch: java.lang.Throwable -> L35
            int r6 = r6 + 1
            goto L2b
        L35:
            r9 = move-exception
            goto L61
        L37:
            r3.delete()     // Catch: java.lang.Throwable -> L35
            int r2 = r2 + 1
            goto L1b
        L3d:
            java.lang.String r9 = "1"
            java.io.File r9 = p379s8.k.a(r9)     // Catch: java.lang.Throwable -> L35
            if (r9 == 0) goto L5d
            java.io.File[] r0 = r9.listFiles()     // Catch: java.lang.Throwable -> L35
            if (r0 != 0) goto L4c
            goto L5d
        L4c:
            java.io.File[] r9 = r9.listFiles()     // Catch: java.lang.Throwable -> L35
            int r0 = r9.length     // Catch: java.lang.Throwable -> L35
        L51:
            if (r1 >= r0) goto L5b
            r2 = r9[r1]     // Catch: java.lang.Throwable -> L35
            r2.delete()     // Catch: java.lang.Throwable -> L35
            int r1 = r1 + 1
            goto L51
        L5b:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L35
            return
        L5d:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L35
            return
        L5f:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L35
            return
        L61:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L35
            throw r9
    }

    @Override // J4.i4.c
    public void b(J4.n4 r1, J4.C1452q2.e r2, java.util.List r3) {
            r0 = this;
            r1.c0(r3)
            return
    }

    @Override // Ve.InterfaceC2599b
    public java.lang.Object c(Ve.k r1) {
            r0 = this;
            java.lang.Integer r0 = com.google.firebase.messaging.FcmBroadcastProcessor.d(r1)
            return r0
    }

    @Override // Z3.r
    public Z3.InterfaceC2806n[] createExtractors() {
            r2 = this;
            G4.d r2 = new G4.d
            r2.<init>()
            r0 = 1
            Z3.n[] r0 = new Z3.InterfaceC2806n[r0]
            r1 = 0
            r0[r1] = r2
            return r0
    }

    @Override // Dh.h
    public boolean test(java.lang.Object r2) {
            r1 = this;
            v6.e r2 = (p434v6.e) r2
            if (r2 == 0) goto L1a
            com.apple.android.medialibrary.results.SVMediaError r1 = r2.f77408a
            com.apple.android.medialibrary.results.SVMediaError$a r1 = r1.code()
            com.apple.android.medialibrary.results.SVMediaError$a r0 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
            if (r1 != r0) goto L1a
            java.lang.String r1 = r2.f77409b
            if (r1 == 0) goto L1a
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L1a
            r1 = 1
            return r1
        L1a:
            r1 = 0
            return r1
    }
}
