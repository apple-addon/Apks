package Lg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends java.io.OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f11738a;

    @Override // java.io.OutputStream
    public final void write(int r5) {
            r4 = this;
            long r0 = r4.f11738a
            r2 = 1
            long r0 = r0 + r2
            r4.f11738a = r0
            return
    }

    @Override // java.io.OutputStream
    public final void write(byte[] r5) {
            r4 = this;
            long r0 = r4.f11738a
            int r5 = r5.length
            long r2 = (long) r5
            long r0 = r0 + r2
            r4.f11738a = r0
            return
    }

    @Override // java.io.OutputStream
    public final void write(byte[] r3, int r4, int r5) {
            r2 = this;
            if (r4 < 0) goto L14
            int r0 = r3.length
            if (r4 > r0) goto L14
            if (r5 < 0) goto L14
            int r4 = r4 + r5
            int r3 = r3.length
            if (r4 > r3) goto L14
            if (r4 < 0) goto L14
            long r3 = r2.f11738a
            long r0 = (long) r5
            long r3 = r3 + r0
            r2.f11738a = r3
            return
        L14:
            java.lang.IndexOutOfBoundsException r2 = new java.lang.IndexOutOfBoundsException
            r2.<init>()
            throw r2
    }
}
