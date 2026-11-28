package K3;

/* JADX INFO: renamed from: K3.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1614q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.os.Handler f10418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.media3.exoplayer.c.b f10419b;

    public C1614q(android.os.Handler r1, androidx.media3.exoplayer.c.b r2) {
            r0 = this;
            r0.<init>()
            r0.f10418a = r1
            r0.f10419b = r2
            return
    }

    public final void a(I3.C1284e r4) {
            r3 = this;
            monitor-enter(r4)
            monitor-exit(r4)
            android.os.Handler r0 = r3.f10418a
            if (r0 == 0) goto Lf
            J4.E1 r1 = new J4.E1
            r2 = 1
            r1.<init>(r3, r2, r4)
            r0.post(r1)
        Lf:
            return
    }
}
