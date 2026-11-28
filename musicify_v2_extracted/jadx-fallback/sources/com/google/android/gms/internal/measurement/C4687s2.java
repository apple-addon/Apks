package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4687s2 extends android.database.ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.C4674q2 f53874a;

    public C4687s2(com.google.android.gms.internal.measurement.C4674q2 r1) {
            r0 = this;
            r0.f53874a = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean r2) {
            r1 = this;
            com.google.android.gms.internal.measurement.q2 r1 = r1.f53874a
            java.lang.Object r2 = r1.f53856e
            monitor-enter(r2)
            r0 = 0
            r1.f53857f = r0     // Catch: java.lang.Throwable -> L2b
            java.lang.Runnable r0 = r1.f53854c     // Catch: java.lang.Throwable -> L2b
            r0.run()     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2b
            monitor-enter(r1)
            java.util.ArrayList r2 = r1.f53858g     // Catch: java.lang.Throwable -> L25
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L25
        L15:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto L27
            java.lang.Object r0 = r2.next()     // Catch: java.lang.Throwable -> L25
            com.google.android.gms.internal.measurement.v2 r0 = (com.google.android.gms.internal.measurement.InterfaceC4708v2) r0     // Catch: java.lang.Throwable -> L25
            r0.a()     // Catch: java.lang.Throwable -> L25
            goto L15
        L25:
            r2 = move-exception
            goto L29
        L27:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L25
            return
        L29:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L25
            throw r2
        L2b:
            r1 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2b
            throw r1
    }
}
