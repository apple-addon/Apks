package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4722x2 implements com.google.android.gms.internal.measurement.InterfaceC4715w2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static com.google.android.gms.internal.measurement.C4722x2 f53925d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f53926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.C4729y2 f53927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f53928c;

    public C4722x2() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f53928c = r0
            r0 = 0
            r1.f53926a = r0
            r1.f53927b = r0
            return
    }

    public C4722x2(android.content.Context r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f53928c = r0
            r1.f53926a = r2
            com.google.android.gms.internal.measurement.y2 r2 = new com.google.android.gms.internal.measurement.y2
            r0 = 0
            r2.<init>(r0)
            r1.f53927b = r2
            return
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4715w2
    public final java.lang.Object n(java.lang.String r9) {
            r8 = this;
            android.content.Context r0 = r8.f53926a
            if (r0 == 0) goto L75
            boolean r1 = com.google.android.gms.internal.measurement.C4660o2.f53831b
            r2 = 1
            if (r1 == 0) goto La
            goto L4e
        La:
            java.lang.Class<com.google.android.gms.internal.measurement.o2> r1 = com.google.android.gms.internal.measurement.C4660o2.class
            monitor-enter(r1)
            boolean r3 = com.google.android.gms.internal.measurement.C4660o2.f53831b     // Catch: java.lang.Throwable -> L13
            if (r3 == 0) goto L15
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L13
            goto L4e
        L13:
            r8 = move-exception
            goto L73
        L15:
            r3 = r2
        L16:
            r4 = 2
            r5 = 0
            r6 = 0
            if (r3 > r4) goto L44
            android.os.UserManager r4 = com.google.android.gms.internal.measurement.C4660o2.f53830a     // Catch: java.lang.Throwable -> L13
            if (r4 != 0) goto L29
            java.lang.Class<android.os.UserManager> r4 = android.os.UserManager.class
            java.lang.Object r4 = r0.getSystemService(r4)     // Catch: java.lang.Throwable -> L13
            android.os.UserManager r4 = (android.os.UserManager) r4     // Catch: java.lang.Throwable -> L13
            com.google.android.gms.internal.measurement.C4660o2.f53830a = r4     // Catch: java.lang.Throwable -> L13
        L29:
            android.os.UserManager r4 = com.google.android.gms.internal.measurement.C4660o2.f53830a     // Catch: java.lang.Throwable -> L13
            if (r4 != 0) goto L2e
            goto L49
        L2e:
            boolean r7 = r4.isUserUnlocked()     // Catch: java.lang.Throwable -> L13 java.lang.NullPointerException -> L3f
            if (r7 != 0) goto L45
            android.os.UserHandle r7 = android.os.Process.myUserHandle()     // Catch: java.lang.Throwable -> L13 java.lang.NullPointerException -> L3f
            boolean r0 = r4.isUserRunning(r7)     // Catch: java.lang.Throwable -> L13 java.lang.NullPointerException -> L3f
            if (r0 != 0) goto L44
            goto L45
        L3f:
            com.google.android.gms.internal.measurement.C4660o2.f53830a = r5     // Catch: java.lang.Throwable -> L13
            int r3 = r3 + 1
            goto L16
        L44:
            r2 = r6
        L45:
            if (r2 == 0) goto L49
            com.google.android.gms.internal.measurement.C4660o2.f53830a = r5     // Catch: java.lang.Throwable -> L13
        L49:
            if (r2 == 0) goto L4d
            com.google.android.gms.internal.measurement.C4660o2.f53831b = r2     // Catch: java.lang.Throwable -> L13
        L4d:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L13
        L4e:
            if (r2 != 0) goto L51
            goto L75
        L51:
            V.P r0 = new V.P     // Catch: java.lang.Throwable -> L75
            r0.<init>()     // Catch: java.lang.Throwable -> L75
            r0.f23050a = r8     // Catch: java.lang.Throwable -> L75
            r0.f23051b = r9     // Catch: java.lang.Throwable -> L75
            java.lang.Object r8 = r0.b()     // Catch: java.lang.SecurityException -> L5f java.lang.Throwable -> L75 java.lang.Throwable -> L75
            goto L6b
        L5f:
            long r8 = android.os.Binder.clearCallingIdentity()     // Catch: java.lang.Throwable -> L75 java.lang.Throwable -> L75 java.lang.Throwable -> L75
            java.lang.Object r0 = r0.b()     // Catch: java.lang.Throwable -> L6e
            android.os.Binder.restoreCallingIdentity(r8)     // Catch: java.lang.Throwable -> L75 java.lang.Throwable -> L75 java.lang.Throwable -> L75
            r8 = r0
        L6b:
            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Throwable -> L75 java.lang.Throwable -> L75 java.lang.Throwable -> L75
            return r8
        L6e:
            r0 = move-exception
            android.os.Binder.restoreCallingIdentity(r8)     // Catch: java.lang.Throwable -> L75 java.lang.Throwable -> L75 java.lang.Throwable -> L75
            throw r0     // Catch: java.lang.Throwable -> L75 java.lang.Throwable -> L75 java.lang.Throwable -> L75
        L73:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L13
            throw r8
        L75:
            r8 = 0
            return r8
    }
}
