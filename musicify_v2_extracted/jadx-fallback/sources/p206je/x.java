package p206je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class x extends p206je.u {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final java.lang.ref.WeakReference f61175i = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.lang.ref.WeakReference f61176h;

    static {
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r1 = 0
            r0.<init>(r1)
            p206je.x.f61175i = r0
            return
    }

    public x(byte[] r1) {
            r0 = this;
            r0.<init>(r1)
            java.lang.ref.WeakReference r1 = p206je.x.f61175i
            r0.f61176h = r1
            return
    }

    @Override // p206je.u
    public final byte[] A() {
            r2 = this;
            monitor-enter(r2)
            java.lang.ref.WeakReference r0 = r2.f61176h     // Catch: java.lang.Throwable -> L17
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L17
            byte[] r0 = (byte[]) r0     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L19
            byte[] r0 = r2.M3()     // Catch: java.lang.Throwable -> L17
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference     // Catch: java.lang.Throwable -> L17
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L17
            r2.f61176h = r1     // Catch: java.lang.Throwable -> L17
            goto L19
        L17:
            r0 = move-exception
            goto L1b
        L19:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            return r0
        L1b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            throw r0
    }

    public abstract byte[] M3();
}
