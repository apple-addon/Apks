package S3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends S3.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public byte[] f19113j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile boolean f19114k;

    @Override // V3.j.d
    public final void cancelLoad() {
            r1 = this;
            r0 = 1
            r1.f19114k = r0
            return
    }

    @Override // V3.j.d
    public final void load() throws java.io.IOException {
            r6 = this;
            F3.A r0 = r6.f19112i     // Catch: java.lang.Throwable -> L2d
            F3.n r1 = r6.f19105b     // Catch: java.lang.Throwable -> L2d
            r0.b(r1)     // Catch: java.lang.Throwable -> L2d
            r0 = 0
            r1 = r0
        L9:
            r2 = -1
            if (r0 == r2) goto L2f
            boolean r0 = r6.f19114k     // Catch: java.lang.Throwable -> L2d
            if (r0 != 0) goto L2f
            byte[] r0 = r6.f19113j     // Catch: java.lang.Throwable -> L2d
            int r3 = r0.length     // Catch: java.lang.Throwable -> L2d
            int r4 = r1 + 16384
            r5 = 16384(0x4000, float:2.2959E-41)
            if (r3 >= r4) goto L21
            int r3 = r0.length     // Catch: java.lang.Throwable -> L2d
            int r3 = r3 + r5
            byte[] r0 = java.util.Arrays.copyOf(r0, r3)     // Catch: java.lang.Throwable -> L2d
            r6.f19113j = r0     // Catch: java.lang.Throwable -> L2d
        L21:
            F3.A r0 = r6.f19112i     // Catch: java.lang.Throwable -> L2d
            byte[] r3 = r6.f19113j     // Catch: java.lang.Throwable -> L2d
            int r0 = r0.read(r3, r1, r5)     // Catch: java.lang.Throwable -> L2d
            if (r0 == r2) goto L9
            int r1 = r1 + r0
            goto L9
        L2d:
            r0 = move-exception
            goto L44
        L2f:
            boolean r0 = r6.f19114k     // Catch: java.lang.Throwable -> L2d
            if (r0 != 0) goto L3e
            byte[] r0 = r6.f19113j     // Catch: java.lang.Throwable -> L2d
            r2 = r6
            L3.f$a r2 = (L3.f.a) r2     // Catch: java.lang.Throwable -> L2d
            byte[] r0 = java.util.Arrays.copyOf(r0, r1)     // Catch: java.lang.Throwable -> L2d
            r2.l = r0     // Catch: java.lang.Throwable -> L2d
        L3e:
            F3.A r6 = r6.f19112i
            F3.m.z(r6)
            return
        L44:
            F3.A r6 = r6.f19112i
            F3.m.z(r6)
            throw r0
    }
}
