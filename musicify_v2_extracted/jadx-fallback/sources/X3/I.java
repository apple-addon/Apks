package X3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.os.Handler f25572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.media3.exoplayer.c.b f25573b;

    public I(android.os.Handler r1, androidx.media3.exoplayer.c.b r2) {
            r0 = this;
            r0.<init>()
            if (r2 == 0) goto L9
            r1.getClass()
            goto La
        L9:
            r1 = 0
        La:
            r0.f25572a = r1
            r0.f25573b = r2
            return
    }

    public final void a(p509z3.W r4) {
            r3 = this;
            android.os.Handler r0 = r3.f25572a
            if (r0 == 0) goto Ld
            S5.h r1 = new S5.h
            r2 = 1
            r1.<init>(r3, r2, r4)
            r0.post(r1)
        Ld:
            return
    }
}
