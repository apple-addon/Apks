package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C4694t2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f53883a;

    public void a() {
            r0 = this;
            java.lang.Object r0 = r0.f53883a
            z0.x r0 = (p506z0.AbstractC7007x) r0
            r0.getClass()
            return
    }

    public java.lang.Object b() {
            r8 = this;
            java.lang.Object r8 = r8.f53883a
            com.google.android.gms.internal.measurement.q2 r8 = (com.google.android.gms.internal.measurement.C4674q2) r8
            android.content.ContentResolver r0 = r8.f53852a
            android.net.Uri r1 = r8.f53853b
            android.content.ContentProviderClient r2 = r0.acquireUnstableContentProviderClient(r1)
            if (r2 != 0) goto L11
            java.util.Map r8 = java.util.Collections.EMPTY_MAP
            return r8
        L11:
            android.net.Uri r3 = r8.f53853b     // Catch: java.lang.Throwable -> L26 android.os.RemoteException -> L86
            java.lang.String[] r4 = com.google.android.gms.internal.measurement.C4674q2.f53851i     // Catch: java.lang.Throwable -> L26 android.os.RemoteException -> L86
            r5 = 0
            r6 = 0
            r7 = 0
            android.database.Cursor r8 = r2.query(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L26 android.os.RemoteException -> L86
            if (r8 != 0) goto L30
            java.util.Map r0 = java.util.Collections.EMPTY_MAP     // Catch: java.lang.Throwable -> L2d
            if (r8 == 0) goto L29
            r8.close()     // Catch: java.lang.Throwable -> L26 android.os.RemoteException -> L86
            goto L29
        L26:
            r0 = move-exception
            r8 = r0
            goto L8c
        L29:
            r2.release()
            return r0
        L2d:
            r0 = move-exception
            r1 = r0
            goto L7a
        L30:
            int r0 = r8.getCount()     // Catch: java.lang.Throwable -> L2d
            if (r0 != 0) goto L3f
            java.util.Map r0 = java.util.Collections.EMPTY_MAP     // Catch: java.lang.Throwable -> L2d
            r8.close()     // Catch: java.lang.Throwable -> L26 android.os.RemoteException -> L86
            r2.release()
            return r0
        L3f:
            r1 = 256(0x100, float:3.59E-43)
            if (r0 > r1) goto L49
            F.a r1 = new F.a     // Catch: java.lang.Throwable -> L2d
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L2d
            goto L50
        L49:
            java.util.HashMap r1 = new java.util.HashMap     // Catch: java.lang.Throwable -> L2d
            r3 = 1065353216(0x3f800000, float:1.0)
            r1.<init>(r0, r3)     // Catch: java.lang.Throwable -> L2d
        L50:
            boolean r0 = r8.moveToNext()     // Catch: java.lang.Throwable -> L2d
            if (r0 == 0) goto L64
            r0 = 0
            java.lang.String r0 = r8.getString(r0)     // Catch: java.lang.Throwable -> L2d
            r3 = 1
            java.lang.String r3 = r8.getString(r3)     // Catch: java.lang.Throwable -> L2d
            r1.put(r0, r3)     // Catch: java.lang.Throwable -> L2d
            goto L50
        L64:
            boolean r0 = r8.isAfterLast()     // Catch: java.lang.Throwable -> L2d
            if (r0 != 0) goto L73
            java.util.Map r0 = java.util.Collections.EMPTY_MAP     // Catch: java.lang.Throwable -> L2d
            r8.close()     // Catch: java.lang.Throwable -> L26 android.os.RemoteException -> L86
            r2.release()
            return r0
        L73:
            r8.close()     // Catch: java.lang.Throwable -> L26 android.os.RemoteException -> L86
            r2.release()
            return r1
        L7a:
            if (r8 == 0) goto L85
            r8.close()     // Catch: java.lang.Throwable -> L80
            goto L85
        L80:
            r0 = move-exception
            r8 = r0
            r1.addSuppressed(r8)     // Catch: java.lang.Throwable -> L26 android.os.RemoteException -> L86
        L85:
            throw r1     // Catch: java.lang.Throwable -> L26 android.os.RemoteException -> L86
        L86:
            java.util.Map r8 = java.util.Collections.EMPTY_MAP     // Catch: java.lang.Throwable -> L26
            r2.release()
            return r8
        L8c:
            r2.release()
            throw r8
    }
}
