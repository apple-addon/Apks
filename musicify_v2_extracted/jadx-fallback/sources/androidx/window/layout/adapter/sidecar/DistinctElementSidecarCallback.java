package androidx.window.layout.adapter.sidecar;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class DistinctElementSidecarCallback implements androidx.window.sidecar.SidecarInterface.SidecarCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f34014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.window.sidecar.SidecarDeviceState f34015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.WeakHashMap f34016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final J5.e f34017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.window.sidecar.SidecarInterface.SidecarCallback f34018e;

    public DistinctElementSidecarCallback(J5.e r2, androidx.window.sidecar.SidecarInterface.SidecarCallback r3) {
            r1 = this;
            r1.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r1.f34014a = r0
            java.util.WeakHashMap r0 = new java.util.WeakHashMap
            r0.<init>()
            r1.f34016c = r0
            r1.f34017d = r2
            r1.f34018e = r3
            return
    }

    public void onDeviceStateChanged(androidx.window.sidecar.SidecarDeviceState r4) {
            r3 = this;
            if (r4 != 0) goto L3
            return
        L3:
            java.lang.Object r0 = r3.f34014a
            monitor-enter(r0)
            J5.e r1 = r3.f34017d     // Catch: java.lang.Throwable -> L23
            androidx.window.sidecar.SidecarDeviceState r2 = r3.f34015b     // Catch: java.lang.Throwable -> L23
            r1.getClass()     // Catch: java.lang.Throwable -> L23
            boolean r1 = kotlin.jvm.internal.l.c(r2, r4)     // Catch: java.lang.Throwable -> L23
            if (r1 == 0) goto L14
            goto L21
        L14:
            if (r2 != 0) goto L17
            goto L25
        L17:
            int r1 = J5.e.a.b(r2)     // Catch: java.lang.Throwable -> L23
            int r2 = J5.e.a.b(r4)     // Catch: java.lang.Throwable -> L23
            if (r1 != r2) goto L25
        L21:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L23
            return
        L23:
            r3 = move-exception
            goto L2e
        L25:
            r3.f34015b = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L23
            androidx.window.sidecar.SidecarInterface$SidecarCallback r3 = r3.f34018e
            r3.onDeviceStateChanged(r4)
            return
        L2e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L23
            throw r3
    }

    public void onWindowLayoutChanged(android.os.IBinder r4, androidx.window.sidecar.SidecarWindowLayoutInfo r5) {
            r3 = this;
            java.lang.Object r0 = r3.f34014a
            monitor-enter(r0)
            java.util.WeakHashMap r1 = r3.f34016c     // Catch: java.lang.Throwable -> L30
            java.lang.Object r1 = r1.get(r4)     // Catch: java.lang.Throwable -> L30
            androidx.window.sidecar.SidecarWindowLayoutInfo r1 = (androidx.window.sidecar.SidecarWindowLayoutInfo) r1     // Catch: java.lang.Throwable -> L30
            J5.e r2 = r3.f34017d     // Catch: java.lang.Throwable -> L30
            r2.getClass()     // Catch: java.lang.Throwable -> L30
            boolean r2 = kotlin.jvm.internal.l.c(r1, r5)     // Catch: java.lang.Throwable -> L30
            if (r2 == 0) goto L18
            r1 = 1
            goto L2c
        L18:
            r2 = 0
            if (r1 != 0) goto L1d
        L1b:
            r1 = r2
            goto L2c
        L1d:
            if (r5 != 0) goto L20
            goto L1b
        L20:
            java.util.List r1 = J5.e.a.c(r1)     // Catch: java.lang.Throwable -> L30
            java.util.List r2 = J5.e.a.c(r5)     // Catch: java.lang.Throwable -> L30
            boolean r1 = J5.e.b(r1, r2)     // Catch: java.lang.Throwable -> L30
        L2c:
            if (r1 == 0) goto L32
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
            return
        L30:
            r3 = move-exception
            goto L3e
        L32:
            java.util.WeakHashMap r1 = r3.f34016c     // Catch: java.lang.Throwable -> L30
            r1.put(r4, r5)     // Catch: java.lang.Throwable -> L30
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
            androidx.window.sidecar.SidecarInterface$SidecarCallback r3 = r3.f34018e
            r3.onWindowLayoutChanged(r4, r5)
            return
        L3e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
            throw r3
    }
}
