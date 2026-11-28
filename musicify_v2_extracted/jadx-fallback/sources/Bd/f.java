package Bd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends java.io.InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.nio.ByteBuffer f1244a;

    public f(java.nio.ByteBuffer r1) {
            r0 = this;
            r0.<init>()
            r0.f1244a = r1
            return
    }

    @Override // java.io.InputStream
    public final int available() {
            r0 = this;
            java.nio.ByteBuffer r0 = r0.f1244a
            int r0 = r0.remaining()
            return r0
    }

    @Override // java.io.InputStream
    public final int read() throws java.io.IOException {
            r1 = this;
            java.nio.ByteBuffer r1 = r1.f1244a
            boolean r0 = r1.hasRemaining()
            if (r0 == 0) goto Lf
            byte r1 = r1.get()
            r1 = r1 & 255(0xff, float:3.57E-43)
            return r1
        Lf:
            r1 = -1
            return r1
    }

    @Override // java.io.InputStream
    public final int read(byte[] r2, int r3, int r4) throws java.io.IOException {
            r1 = this;
            java.nio.ByteBuffer r1 = r1.f1244a
            boolean r0 = r1.hasRemaining()
            if (r0 != 0) goto La
            r1 = -1
            return r1
        La:
            int r0 = r1.remaining()
            int r4 = java.lang.Math.min(r4, r0)
            r1.get(r2, r3, r4)
            return r4
    }
}
