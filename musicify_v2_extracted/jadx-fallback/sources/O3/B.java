package O3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B implements O3.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.media.MediaCodec f14430a;

    public B(android.media.MediaCodec r1) {
            r0 = this;
            r0.<init>()
            r0.f14430a = r1
            return
    }

    @Override // O3.p
    public final void a(int r8, H3.c r9, long r10, int r12) {
            r7 = this;
            android.media.MediaCodec$CryptoInfo r3 = r9.f6062i
            android.media.MediaCodec r9 = r7.f14430a
            r9.getName()
            java.util.Objects.toString(r3)
            android.media.MediaCodec r0 = r7.f14430a
            r2 = 0
            r1 = r8
            r4 = r10
            r6 = r12
            r0.queueSecureInputBuffer(r1, r2, r3, r4, r6)
            return
    }

    @Override // O3.p
    public final void b(android.os.Bundle r1) {
            r0 = this;
            android.media.MediaCodec r0 = r0.f14430a
            r0.setParameters(r1)
            return
    }

    @Override // O3.p
    public final void c(int r8, int r9, long r10, int r12) {
            r7 = this;
            r2 = 0
            android.media.MediaCodec r0 = r7.f14430a
            r1 = r8
            r3 = r9
            r4 = r10
            r6 = r12
            r0.queueInputBuffer(r1, r2, r3, r4, r6)
            return
    }

    @Override // O3.p
    public final void d() {
            r0 = this;
            return
    }

    @Override // O3.p
    public final void flush() {
            r0 = this;
            return
    }

    @Override // O3.p
    public final void shutdown() {
            r0 = this;
            return
    }

    @Override // O3.p
    public final void start() {
            r0 = this;
            return
    }
}
