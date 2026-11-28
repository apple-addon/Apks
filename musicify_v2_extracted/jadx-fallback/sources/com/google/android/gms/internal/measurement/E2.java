package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class E2 implements Tf.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ android.content.Context f53428a;

    @Override // Tf.r
    public final java.lang.Object get() {
            r4 = this;
            android.content.Context r4 = r4.f53428a
            Tf.h<com.google.android.gms.internal.measurement.A2> r0 = com.google.android.gms.internal.measurement.C4736z2.a.f53933a
            if (r0 != 0) goto L51
            java.lang.Class<com.google.android.gms.internal.measurement.z2$a> r1 = com.google.android.gms.internal.measurement.C4736z2.a.class
            monitor-enter(r1)
            Tf.h<com.google.android.gms.internal.measurement.A2> r0 = com.google.android.gms.internal.measurement.C4736z2.a.f53933a     // Catch: java.lang.Throwable -> L4b
            if (r0 != 0) goto L4d
            java.lang.String r0 = android.os.Build.TYPE     // Catch: java.lang.Throwable -> L4b
            java.lang.String r2 = android.os.Build.TAGS     // Catch: java.lang.Throwable -> L4b
            F.a<java.lang.String, android.net.Uri> r3 = com.google.android.gms.internal.measurement.D2.f53424a     // Catch: java.lang.Throwable -> L4b
            java.lang.String r3 = "eng"
            boolean r3 = r0.equals(r3)     // Catch: java.lang.Throwable -> L4b
            if (r3 != 0) goto L23
            java.lang.String r3 = "userdebug"
            boolean r0 = r0.equals(r3)     // Catch: java.lang.Throwable -> L4b
            if (r0 == 0) goto L34
        L23:
            java.lang.String r0 = "dev-keys"
            boolean r0 = r2.contains(r0)     // Catch: java.lang.Throwable -> L4b
            if (r0 != 0) goto L38
            java.lang.String r0 = "test-keys"
            boolean r0 = r2.contains(r0)     // Catch: java.lang.Throwable -> L4b
            if (r0 == 0) goto L34
            goto L38
        L34:
            Tf.a<java.lang.Object> r4 = Tf.a.f21469a     // Catch: java.lang.Throwable -> L4b
        L36:
            r0 = r4
            goto L48
        L38:
            boolean r0 = r4.isDeviceProtectedStorage()     // Catch: java.lang.Throwable -> L4b
            if (r0 == 0) goto L3f
            goto L43
        L3f:
            android.content.Context r4 = r4.createDeviceProtectedStorageContext()     // Catch: java.lang.Throwable -> L4b
        L43:
            Tf.h r4 = com.google.android.gms.internal.measurement.C4736z2.a(r4)     // Catch: java.lang.Throwable -> L4b
            goto L36
        L48:
            com.google.android.gms.internal.measurement.C4736z2.a.f53933a = r0     // Catch: java.lang.Throwable -> L4b
            goto L4d
        L4b:
            r4 = move-exception
            goto L4f
        L4d:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L4b
            return r0
        L4f:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L4b
            throw r4
        L51:
            return r0
    }
}
