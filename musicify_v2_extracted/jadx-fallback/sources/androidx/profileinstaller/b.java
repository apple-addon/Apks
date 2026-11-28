package androidx.profileinstaller;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.Executor f33026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.profileinstaller.c.InterfaceC0396c f33027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f33028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.io.File f33029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f33030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f33031f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p029b5.b[] f33032g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f33033h;

    public b(android.content.res.AssetManager r1, java.util.concurrent.Executor r2, androidx.profileinstaller.c.InterfaceC0396c r3, java.lang.String r4, java.io.File r5) {
            r0 = this;
            r0.<init>()
            r1 = 0
            r0.f33031f = r1
            r0.f33026a = r2
            r0.f33027b = r3
            r0.f33030e = r4
            r0.f33029d = r5
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r1 < r2) goto L17
            byte[] r1 = p029b5.g.f35090a
            goto L1f
        L17:
            r2 = 30
            if (r1 == r2) goto L1d
            r1 = 0
            goto L1f
        L1d:
            byte[] r1 = p029b5.g.f35091b
        L1f:
            r0.f33028c = r1
            return
    }

    public final java.io.FileInputStream a(android.content.res.AssetManager r1, java.lang.String r2) throws java.io.IOException {
            r0 = this;
            android.content.res.AssetFileDescriptor r0 = r1.openFd(r2)     // Catch: java.io.FileNotFoundException -> L9
            java.io.FileInputStream r0 = r0.createInputStream()     // Catch: java.io.FileNotFoundException -> L9
            return r0
        L9:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            if (r0 == 0) goto L15
            java.lang.String r1 = "compressed"
            r0.contains(r1)
        L15:
            r0 = 0
            return r0
    }

    public final void b(int r2, java.io.Serializable r3) {
            r1 = this;
            b5.a r0 = new b5.a
            r0.<init>(r1, r2, r3)
            java.util.concurrent.Executor r1 = r1.f33026a
            r1.execute(r0)
            return
    }
}
