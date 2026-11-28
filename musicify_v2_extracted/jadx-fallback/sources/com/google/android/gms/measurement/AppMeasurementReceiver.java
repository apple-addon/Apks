package com.google.android.gms.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class AppMeasurementReceiver extends p314p3.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Re.E0 f54207c;

    public AppMeasurementReceiver() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context r5, android.content.Intent r6) {
            r4 = this;
            Re.E0 r0 = r4.f54207c
            if (r0 != 0) goto Lb
            Re.E0 r0 = new Re.E0
            r0.<init>(r4)
            r4.f54207c = r0
        Lb:
            Re.E0 r4 = r4.f54207c
            r4.getClass()
            r0 = 0
            Re.R0 r0 = Re.R0.c(r5, r0, r0)
            Re.m0 r0 = r0.f17600j
            Re.R0.h(r0)
            if (r6 != 0) goto L24
            Re.o0 r4 = r0.f17994j
            java.lang.String r5 = "Receiver called with null intent"
            r4.b(r5)
            return
        L24:
            java.lang.String r6 = r6.getAction()
            Re.o0 r1 = r0.f17987H
            java.lang.String r2 = "Local receiver got"
            r1.a(r6, r2)
            java.lang.String r1 = "com.google.android.gms.measurement.UPLOAD"
            boolean r1 = r1.equals(r6)
            if (r1 == 0) goto La2
            android.content.Intent r6 = new android.content.Intent
            r6.<init>()
            java.lang.String r1 = "com.google.android.gms.measurement.AppMeasurementService"
            android.content.Intent r6 = r6.setClassName(r5, r1)
            java.lang.String r1 = "com.google.android.gms.measurement.UPLOAD"
            r6.setAction(r1)
            Re.o0 r0 = r0.f17987H
            java.lang.String r1 = "Starting wakeful intent."
            r0.b(r1)
            java.lang.Object r4 = r4.f17234a
            com.google.android.gms.measurement.AppMeasurementReceiver r4 = (com.google.android.gms.measurement.AppMeasurementReceiver) r4
            r4.getClass()
            java.lang.String r4 = "androidx.core:wake:"
            android.util.SparseArray<android.os.PowerManager$WakeLock> r1 = p314p3.a.f68081a
            monitor-enter(r1)
            int r0 = p314p3.a.f68082b     // Catch: java.lang.Throwable -> L66
            int r2 = r0 + 1
            p314p3.a.f68082b = r2     // Catch: java.lang.Throwable -> L66
            r3 = 1
            if (r2 > 0) goto L68
            p314p3.a.f68082b = r3     // Catch: java.lang.Throwable -> L66
            goto L68
        L66:
            r4 = move-exception
            goto La0
        L68:
            java.lang.String r2 = "androidx.contentpager.content.wakelockid"
            r6.putExtra(r2, r0)     // Catch: java.lang.Throwable -> L66
            android.content.ComponentName r6 = r5.startService(r6)     // Catch: java.lang.Throwable -> L66
            if (r6 != 0) goto L75
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L66
            return
        L75:
            java.lang.String r2 = "power"
            java.lang.Object r5 = r5.getSystemService(r2)     // Catch: java.lang.Throwable -> L66
            android.os.PowerManager r5 = (android.os.PowerManager) r5     // Catch: java.lang.Throwable -> L66
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L66
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L66
            java.lang.String r4 = r6.flattenToShortString()     // Catch: java.lang.Throwable -> L66
            r2.append(r4)     // Catch: java.lang.Throwable -> L66
            java.lang.String r4 = r2.toString()     // Catch: java.lang.Throwable -> L66
            android.os.PowerManager$WakeLock r4 = r5.newWakeLock(r3, r4)     // Catch: java.lang.Throwable -> L66
            r5 = 0
            r4.setReferenceCounted(r5)     // Catch: java.lang.Throwable -> L66
            r5 = 60000(0xea60, double:2.9644E-319)
            r4.acquire(r5)     // Catch: java.lang.Throwable -> L66
            r1.put(r0, r4)     // Catch: java.lang.Throwable -> L66
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L66
            return
        La0:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L66
            throw r4
        La2:
            java.lang.String r4 = "com.android.vending.INSTALL_REFERRER"
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto Lb1
            Re.o0 r4 = r0.f17994j
            java.lang.String r5 = "Install Referrer Broadcasts are deprecated"
            r4.b(r5)
        Lb1:
            return
    }
}
