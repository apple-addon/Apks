package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC4183x0 implements java.lang.Runnable {
    public static void a(java.io.File r4) {
            if (r4 == 0) goto L1b
            boolean r0 = r4.isDirectory()
            if (r0 == 0) goto L18
            java.io.File[] r0 = r4.listFiles()
            int r1 = r0.length
            r2 = 0
        Le:
            if (r2 >= r1) goto L18
            r3 = r0[r2]
            a(r3)
            int r2 = r2 + 1
            goto Le
        L18:
            r4.delete()
        L1b:
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r6 = this;
            ja.u0 r6 = p202ja.C5143u0.f60961a
            r6.getClass()
            ja.E0 r0 = p202ja.C5143u0.j()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r2 = p202ja.C5143u0.f60965e
            java.lang.Object r0 = r0.d(r2, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L7e
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            java.io.File r1 = new java.io.File
            java.io.File r3 = r0.getCacheDir()
            java.lang.String r4 = "assets"
            r1.<init>(r3, r4)
            java.io.File r3 = new java.io.File
            java.io.File r4 = r0.getCacheDir()
            java.lang.String r5 = "hls"
            r3.<init>(r4, r5)
            java.io.File r4 = new java.io.File
            java.io.File r0 = r0.getNoBackupFilesDir()
            java.lang.String r5 = "metadata"
            r4.<init>(r0, r5)
            boolean r0 = r4.exists()
            if (r0 != 0) goto L48
            r0 = 0
            goto L4f
        L48:
            java.io.File r0 = new java.io.File
            java.lang.String r5 = "q.bin"
            r0.<init>(r4, r5)
        L4f:
            a(r1)
            a(r3)
            a(r0)
            boolean r1 = r1.exists()
            if (r1 != 0) goto L6f
            boolean r1 = r3.exists()
            if (r1 != 0) goto L6f
            if (r0 == 0) goto L6d
            boolean r0 = r0.exists()
            if (r0 == 0) goto L6d
            goto L6f
        L6d:
            r0 = 0
            goto L70
        L6f:
            r0 = 1
        L70:
            r6.getClass()
            ja.E0 r6 = p202ja.C5143u0.j()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r6.h(r2, r0)
        L7e:
            return
    }
}
