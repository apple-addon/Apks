package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.z2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4736z2 {

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.z2$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static volatile Tf.h<com.google.android.gms.internal.measurement.A2> f53933a;

        public a() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    public static Tf.h<com.google.android.gms.internal.measurement.A2> a(android.content.Context r4) {
            android.os.StrictMode$ThreadPolicy r0 = android.os.StrictMode.allowThreadDiskReads()
            android.os.StrictMode.allowThreadDiskWrites()     // Catch: java.lang.Throwable -> L3c
            java.io.File r1 = new java.io.File     // Catch: java.lang.RuntimeException -> L24 java.lang.Throwable -> L3c
            java.lang.String r2 = "phenotype_hermetic"
            r3 = 0
            java.io.File r2 = r4.getDir(r2, r3)     // Catch: java.lang.RuntimeException -> L24 java.lang.Throwable -> L3c
            java.lang.String r3 = "overrides.txt"
            r1.<init>(r2, r3)     // Catch: java.lang.RuntimeException -> L24 java.lang.Throwable -> L3c
            boolean r2 = r1.exists()     // Catch: java.lang.Throwable -> L3c
            if (r2 == 0) goto L21
            Tf.m r2 = new Tf.m     // Catch: java.lang.Throwable -> L3c
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L3c
            goto L26
        L21:
            Tf.a<java.lang.Object> r2 = Tf.a.f21469a     // Catch: java.lang.Throwable -> L3c
            goto L26
        L24:
            Tf.a<java.lang.Object> r2 = Tf.a.f21469a     // Catch: java.lang.Throwable -> L3c
        L26:
            boolean r1 = r2.b()     // Catch: java.lang.Throwable -> L3c
            if (r1 == 0) goto L3e
            java.lang.Object r1 = r2.a()     // Catch: java.lang.Throwable -> L3c
            java.io.File r1 = (java.io.File) r1     // Catch: java.lang.Throwable -> L3c
            com.google.android.gms.internal.measurement.u2 r4 = b(r4, r1)     // Catch: java.lang.Throwable -> L3c
            Tf.m r1 = new Tf.m     // Catch: java.lang.Throwable -> L3c
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L3c
            goto L40
        L3c:
            r4 = move-exception
            goto L44
        L3e:
            Tf.a<java.lang.Object> r1 = Tf.a.f21469a     // Catch: java.lang.Throwable -> L3c
        L40:
            android.os.StrictMode.setThreadPolicy(r0)
            return r1
        L44:
            android.os.StrictMode.setThreadPolicy(r0)
            throw r4
    }

    public static com.google.android.gms.internal.measurement.C4701u2 b(android.content.Context r9, java.io.File r10) {
            java.io.BufferedReader r0 = new java.io.BufferedReader     // Catch: java.io.IOException -> L90
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.io.IOException -> L90
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.io.IOException -> L90
            r2.<init>(r10)     // Catch: java.io.IOException -> L90
            r1.<init>(r2)     // Catch: java.io.IOException -> L90
            r0.<init>(r1)     // Catch: java.io.IOException -> L90
            F.b0 r1 = new F.b0     // Catch: java.lang.Throwable -> L62
            r1.<init>()     // Catch: java.lang.Throwable -> L62
            java.util.HashMap r2 = new java.util.HashMap     // Catch: java.lang.Throwable -> L62
            r2.<init>()     // Catch: java.lang.Throwable -> L62
        L19:
            java.lang.String r3 = r0.readLine()     // Catch: java.lang.Throwable -> L62
            if (r3 == 0) goto L78
            java.lang.String r4 = " "
            r5 = 3
            java.lang.String[] r3 = r3.split(r4, r5)     // Catch: java.lang.Throwable -> L62
            int r4 = r3.length     // Catch: java.lang.Throwable -> L62
            if (r4 == r5) goto L2a
            goto L19
        L2a:
            r4 = 0
            r4 = r3[r4]     // Catch: java.lang.Throwable -> L62
            java.lang.String r5 = new java.lang.String     // Catch: java.lang.Throwable -> L62
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L62
            r4 = 1
            r4 = r3[r4]     // Catch: java.lang.Throwable -> L62
            java.lang.String r6 = new java.lang.String     // Catch: java.lang.Throwable -> L62
            r6.<init>(r4)     // Catch: java.lang.Throwable -> L62
            java.lang.String r4 = android.net.Uri.decode(r6)     // Catch: java.lang.Throwable -> L62
            r6 = 2
            r7 = r3[r6]     // Catch: java.lang.Throwable -> L62
            java.lang.Object r7 = r2.get(r7)     // Catch: java.lang.Throwable -> L62
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> L62
            if (r7 != 0) goto L64
            r3 = r3[r6]     // Catch: java.lang.Throwable -> L62
            java.lang.String r6 = new java.lang.String     // Catch: java.lang.Throwable -> L62
            r6.<init>(r3)     // Catch: java.lang.Throwable -> L62
            java.lang.String r7 = android.net.Uri.decode(r6)     // Catch: java.lang.Throwable -> L62
            int r3 = r7.length()     // Catch: java.lang.Throwable -> L62
            r8 = 1024(0x400, float:1.435E-42)
            if (r3 < r8) goto L5e
            if (r7 != r6) goto L64
        L5e:
            r2.put(r6, r7)     // Catch: java.lang.Throwable -> L62
            goto L64
        L62:
            r9 = move-exception
            goto L87
        L64:
            java.lang.Object r3 = r1.get(r5)     // Catch: java.lang.Throwable -> L62
            F.b0 r3 = (F.b0) r3     // Catch: java.lang.Throwable -> L62
            if (r3 != 0) goto L74
            F.b0 r3 = new F.b0     // Catch: java.lang.Throwable -> L62
            r3.<init>()     // Catch: java.lang.Throwable -> L62
            r1.put(r5, r3)     // Catch: java.lang.Throwable -> L62
        L74:
            r3.put(r4, r7)     // Catch: java.lang.Throwable -> L62
            goto L19
        L78:
            java.lang.String.valueOf(r10)     // Catch: java.lang.Throwable -> L62
            r9.getPackageName()     // Catch: java.lang.Throwable -> L62
            com.google.android.gms.internal.measurement.u2 r9 = new com.google.android.gms.internal.measurement.u2     // Catch: java.lang.Throwable -> L62
            r9.<init>(r1)     // Catch: java.lang.Throwable -> L62
            r0.close()     // Catch: java.io.IOException -> L90
            return r9
        L87:
            r0.close()     // Catch: java.lang.Throwable -> L8b
            goto L8f
        L8b:
            r10 = move-exception
            r9.addSuppressed(r10)     // Catch: java.io.IOException -> L90
        L8f:
            throw r9     // Catch: java.io.IOException -> L90
        L90:
            r9 = move-exception
            java.lang.RuntimeException r10 = new java.lang.RuntimeException
            r10.<init>(r9)
            throw r10
    }
}
