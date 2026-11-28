package Qg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements p146ge.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f15828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f15829b;

    public b() {
            r3 = this;
            r3.<init>()
            B0.c r0 = new B0.c
            r1 = 16
            java.lang.ref.Reference[] r1 = new java.lang.ref.Reference[r1]
            r2 = 0
            r0.<init>(r2, r1)
            r3.f15828a = r0
            java.lang.ref.ReferenceQueue r0 = new java.lang.ref.ReferenceQueue
            r0.<init>()
            r3.f15829b = r0
            return
    }

    public b(p146ge.q r1, p146ge.r r2) {
            r0 = this;
            r0.<init>()
            r0.f15828a = r2
            java.util.Objects.requireNonNull(r1)
            r0.f15829b = r1
            return
    }

    public b(java.nio.channels.FileChannel r1, java.nio.channels.FileLock r2) {
            r0 = this;
            r0.<init>()
            r0.f15828a = r1
            r0.f15829b = r2
            return
    }

    public static Qg.b c(android.content.Context r3) {
            java.lang.String r0 = "generatefid.lock"
            r1 = 0
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L23
            java.io.File r3 = r3.getFilesDir()     // Catch: java.lang.Throwable -> L23
            r2.<init>(r3, r0)     // Catch: java.lang.Throwable -> L23
            java.io.RandomAccessFile r3 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L23
            java.lang.String r0 = "rw"
            r3.<init>(r2, r0)     // Catch: java.lang.Throwable -> L23
            java.nio.channels.FileChannel r3 = r3.getChannel()     // Catch: java.lang.Throwable -> L23
            java.nio.channels.FileLock r0 = r3.lock()     // Catch: java.lang.Throwable -> L21
            Qg.b r2 = new Qg.b     // Catch: java.lang.Throwable -> L25
            r2.<init>(r3, r0)     // Catch: java.lang.Throwable -> L25
            return r2
        L21:
            r0 = r1
            goto L25
        L23:
            r3 = r1
            r0 = r3
        L25:
            if (r0 == 0) goto L2a
            r0.release()     // Catch: java.io.IOException -> L2a
        L2a:
            if (r3 == 0) goto L2f
            r3.close()     // Catch: java.io.IOException -> L2f
        L2f:
            return r1
    }

    @Override // p146ge.r
    public void a(java.lang.String r11, long r12, int r14, G.b r15, long r16, long r18) {
            r10 = this;
            r0 = 0
            java.lang.Object r1 = r10.f15829b
            ge.q r1 = (p146ge.q) r1
            r1.f58797g = r0
            java.lang.Object r10 = r10.f15828a
            r0 = r10
            ge.r r0 = (p146ge.r) r0
            if (r0 == 0) goto L19
            r1 = r11
            r2 = r12
            r4 = r14
            r5 = r15
            r6 = r16
            r8 = r18
            r0.a(r1, r2, r4, r5, r6, r8)
        L19:
            return
    }

    @Override // p146ge.r
    public void b(java.lang.String r9, long r10, long r12, long r14) {
            r8 = this;
            java.lang.Object r8 = r8.f15828a
            r0 = r8
            ge.r r0 = (p146ge.r) r0
            if (r0 == 0) goto Le
            r1 = r9
            r2 = r10
            r4 = r12
            r6 = r14
            r0.b(r1, r2, r4, r6)
        Le:
            return
    }

    public void d() {
            r1 = this;
            java.lang.Object r0 = r1.f15829b     // Catch: java.io.IOException -> Le
            java.nio.channels.FileLock r0 = (java.nio.channels.FileLock) r0     // Catch: java.io.IOException -> Le
            r0.release()     // Catch: java.io.IOException -> Le
            java.lang.Object r1 = r1.f15828a     // Catch: java.io.IOException -> Le
            java.nio.channels.FileChannel r1 = (java.nio.channels.FileChannel) r1     // Catch: java.io.IOException -> Le
            r1.close()     // Catch: java.io.IOException -> Le
        Le:
            return
    }
}
