package Qe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.C0 f15822a;

    /* JADX INFO: renamed from: Qe.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0171a extends Re.H1 {
    }

    public a(com.google.android.gms.internal.measurement.C0 r1) {
            r0 = this;
            r0.<init>()
            r0.f15822a = r1
            return
    }

    public final void a(Qe.a.InterfaceC0171a r5) {
            r4 = this;
            com.google.android.gms.internal.measurement.C0 r4 = r4.f15822a
            r4.getClass()
            java.util.ArrayList r0 = r4.f53400e
            monitor-enter(r0)
            r1 = 0
        L9:
            java.util.ArrayList r2 = r4.f53400e     // Catch: java.lang.Throwable -> L23
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L23
            if (r1 >= r2) goto L28
            java.util.ArrayList r2 = r4.f53400e     // Catch: java.lang.Throwable -> L23
            java.lang.Object r2 = r2.get(r1)     // Catch: java.lang.Throwable -> L23
            android.util.Pair r2 = (android.util.Pair) r2     // Catch: java.lang.Throwable -> L23
            java.lang.Object r2 = r2.first     // Catch: java.lang.Throwable -> L23
            boolean r2 = r5.equals(r2)     // Catch: java.lang.Throwable -> L23
            if (r2 == 0) goto L25
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L23
            return
        L23:
            r4 = move-exception
            goto L4b
        L25:
            int r1 = r1 + 1
            goto L9
        L28:
            com.google.android.gms.internal.measurement.C0$b r1 = new com.google.android.gms.internal.measurement.C0$b     // Catch: java.lang.Throwable -> L23
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L23
            java.util.ArrayList r2 = r4.f53400e     // Catch: java.lang.Throwable -> L23
            android.util.Pair r3 = new android.util.Pair     // Catch: java.lang.Throwable -> L23
            r3.<init>(r5, r1)     // Catch: java.lang.Throwable -> L23
            r2.add(r3)     // Catch: java.lang.Throwable -> L23
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L23
            com.google.android.gms.internal.measurement.k0 r5 = r4.f53403h
            if (r5 == 0) goto L42
            com.google.android.gms.internal.measurement.k0 r5 = r4.f53403h     // Catch: java.lang.Throwable -> L42
            r5.registerOnMeasurementEventListener(r1)     // Catch: java.lang.Throwable -> L42
            return
        L42:
            com.google.android.gms.internal.measurement.Y0 r5 = new com.google.android.gms.internal.measurement.Y0
            r5.<init>(r4, r1)
            r4.b(r5)
            return
        L4b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L23
            throw r4
    }
}
