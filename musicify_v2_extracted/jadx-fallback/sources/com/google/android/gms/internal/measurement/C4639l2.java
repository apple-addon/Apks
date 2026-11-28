package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4639l2 {
    public static java.lang.String a(android.content.ContentResolver r7, java.lang.String r8) throws com.google.android.gms.internal.measurement.C4667p2 {
            android.net.Uri r2 = com.google.android.gms.internal.measurement.C4611h2.f53768a
            android.content.ContentProviderClient r1 = r7.acquireUnstableContentProviderClient(r2)
            if (r1 == 0) goto L58
            java.lang.String[] r5 = new java.lang.String[]{r8}     // Catch: java.lang.Throwable -> L27 android.os.RemoteException -> L2a
            r3 = 0
            r4 = 0
            r6 = 0
            android.database.Cursor r7 = r1.query(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L27 android.os.RemoteException -> L2a
            if (r7 == 0) goto L38
            boolean r8 = r7.moveToFirst()     // Catch: java.lang.Throwable -> L2d
            if (r8 == 0) goto L30
            r8 = 1
            java.lang.String r8 = r7.getString(r8)     // Catch: java.lang.Throwable -> L2d
            r7.close()     // Catch: java.lang.Throwable -> L27 android.os.RemoteException -> L2a
            r1.release()
            return r8
        L27:
            r0 = move-exception
            r7 = r0
            goto L54
        L2a:
            r0 = move-exception
            r7 = r0
            goto L4c
        L2d:
            r0 = move-exception
            r8 = r0
            goto L40
        L30:
            r7.close()     // Catch: java.lang.Throwable -> L27 android.os.RemoteException -> L2a
            r1.release()
            r7 = 0
            return r7
        L38:
            com.google.android.gms.internal.measurement.p2 r8 = new com.google.android.gms.internal.measurement.p2     // Catch: java.lang.Throwable -> L2d
            java.lang.String r0 = "ContentProvider query returned null cursor"
            r8.<init>(r0)     // Catch: java.lang.Throwable -> L2d
            throw r8     // Catch: java.lang.Throwable -> L2d
        L40:
            if (r7 == 0) goto L4b
            r7.close()     // Catch: java.lang.Throwable -> L46
            goto L4b
        L46:
            r0 = move-exception
            r7 = r0
            r8.addSuppressed(r7)     // Catch: java.lang.Throwable -> L27 android.os.RemoteException -> L2a
        L4b:
            throw r8     // Catch: java.lang.Throwable -> L27 android.os.RemoteException -> L2a
        L4c:
            com.google.android.gms.internal.measurement.p2 r8 = new com.google.android.gms.internal.measurement.p2     // Catch: java.lang.Throwable -> L27
            java.lang.String r0 = "ContentProvider query failed"
            r8.<init>(r0, r7)     // Catch: java.lang.Throwable -> L27
            throw r8     // Catch: java.lang.Throwable -> L27
        L54:
            r1.release()
            throw r7
        L58:
            com.google.android.gms.internal.measurement.p2 r7 = new com.google.android.gms.internal.measurement.p2
            java.lang.String r8 = "Unable to acquire ContentProviderClient"
            r7.<init>(r8)
            throw r7
    }

    public static java.util.HashMap b(android.content.ContentResolver r7, java.lang.String[] r8, com.apple.android.music.library3.X0 r9) throws com.google.android.gms.internal.measurement.C4667p2 {
            android.net.Uri r2 = com.google.android.gms.internal.measurement.C4611h2.f53769b
            android.content.ContentProviderClient r1 = r7.acquireUnstableContentProviderClient(r2)
            if (r1 == 0) goto L6f
            r6 = 0
            r3 = 0
            r4 = 0
            r5 = r8
            android.database.Cursor r7 = r1.query(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L41 android.os.RemoteException -> L44
            if (r7 == 0) goto L4f
            int r8 = r7.getCount()     // Catch: java.lang.Throwable -> L31
            java.util.HashMap r9 = new java.util.HashMap     // Catch: java.lang.Throwable -> L31
            r0 = 1065353216(0x3f800000, float:1.0)
            r9.<init>(r8, r0)     // Catch: java.lang.Throwable -> L31
        L1d:
            boolean r8 = r7.moveToNext()     // Catch: java.lang.Throwable -> L31
            if (r8 == 0) goto L34
            r8 = 0
            java.lang.String r8 = r7.getString(r8)     // Catch: java.lang.Throwable -> L31
            r0 = 1
            java.lang.String r0 = r7.getString(r0)     // Catch: java.lang.Throwable -> L31
            r9.put(r8, r0)     // Catch: java.lang.Throwable -> L31
            goto L1d
        L31:
            r0 = move-exception
            r8 = r0
            goto L57
        L34:
            boolean r8 = r7.isAfterLast()     // Catch: java.lang.Throwable -> L31
            if (r8 == 0) goto L47
            r7.close()     // Catch: java.lang.Throwable -> L41 android.os.RemoteException -> L44
            r1.release()
            return r9
        L41:
            r0 = move-exception
            r7 = r0
            goto L6b
        L44:
            r0 = move-exception
            r7 = r0
            goto L63
        L47:
            com.google.android.gms.internal.measurement.p2 r8 = new com.google.android.gms.internal.measurement.p2     // Catch: java.lang.Throwable -> L31
            java.lang.String r9 = "Cursor read incomplete (ContentProvider dead?)"
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L31
            throw r8     // Catch: java.lang.Throwable -> L31
        L4f:
            com.google.android.gms.internal.measurement.p2 r8 = new com.google.android.gms.internal.measurement.p2     // Catch: java.lang.Throwable -> L31
            java.lang.String r9 = "ContentProvider query returned null cursor"
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L31
            throw r8     // Catch: java.lang.Throwable -> L31
        L57:
            if (r7 == 0) goto L62
            r7.close()     // Catch: java.lang.Throwable -> L5d
            goto L62
        L5d:
            r0 = move-exception
            r7 = r0
            r8.addSuppressed(r7)     // Catch: java.lang.Throwable -> L41 android.os.RemoteException -> L44
        L62:
            throw r8     // Catch: java.lang.Throwable -> L41 android.os.RemoteException -> L44
        L63:
            com.google.android.gms.internal.measurement.p2 r8 = new com.google.android.gms.internal.measurement.p2     // Catch: java.lang.Throwable -> L41
            java.lang.String r9 = "ContentProvider query failed"
            r8.<init>(r9, r7)     // Catch: java.lang.Throwable -> L41
            throw r8     // Catch: java.lang.Throwable -> L41
        L6b:
            r1.release()
            throw r7
        L6f:
            com.google.android.gms.internal.measurement.p2 r7 = new com.google.android.gms.internal.measurement.p2
            java.lang.String r8 = "Unable to acquire ContentProviderClient"
            r7.<init>(r8)
            throw r7
    }
}
