package p481xg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements xg.i.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ byte[] f83884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int[] f83885b;

    public j(byte[] r1, int[] r2) {
            r0 = this;
            r0.<init>()
            r0.f83884a = r1
            r0.f83885b = r2
            return
    }

    @Override // xg.i.d
    public final void a(xg.i.c r4, int r5) throws java.io.IOException {
            r3 = this;
            int[] r0 = r3.f83885b
            byte[] r3 = r3.f83884a     // Catch: java.lang.Throwable -> L13
            r1 = 0
            r2 = r0[r1]     // Catch: java.lang.Throwable -> L13
            r4.read(r3, r2, r5)     // Catch: java.lang.Throwable -> L13
            r3 = r0[r1]     // Catch: java.lang.Throwable -> L13
            int r3 = r3 + r5
            r0[r1] = r3     // Catch: java.lang.Throwable -> L13
            r4.close()
            return
        L13:
            r3 = move-exception
            r4.close()
            throw r3
    }
}
