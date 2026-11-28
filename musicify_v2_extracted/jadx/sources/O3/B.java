package O3;

import android.media.MediaCodec;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaCodec f14430a;

    public B(MediaCodec mediaCodec) {
        this.f14430a = mediaCodec;
    }

    @Override // O3.p
    public final void a(int i10, H3.c cVar, long j10, int i11) {
        MediaCodec.CryptoInfo cryptoInfo = cVar.f6062i;
        this.f14430a.getName();
        Objects.toString(cryptoInfo);
        this.f14430a.queueSecureInputBuffer(i10, 0, cryptoInfo, j10, i11);
    }

    @Override // O3.p
    public final void b(Bundle bundle) {
        this.f14430a.setParameters(bundle);
    }

    @Override // O3.p
    public final void c(int i10, int i11, long j10, int i12) {
        this.f14430a.queueInputBuffer(i10, 0, i11, j10, i12);
    }

    @Override // O3.p
    public final void d() {
    }

    @Override // O3.p
    public final void flush() {
    }

    @Override // O3.p
    public final void shutdown() {
    }

    @Override // O3.p
    public final void start() {
    }
}
