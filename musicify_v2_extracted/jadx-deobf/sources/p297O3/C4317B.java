package p297O3;

import android.media.MediaCodec;
import android.os.Bundle;
import java.util.Objects;
import p154H3.C1887c;

/* JADX INFO: renamed from: O3.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4317B implements InterfaceC4333p {

    /* JADX INFO: renamed from: a */
    public final MediaCodec f14613a;

    public C4317B(MediaCodec mediaCodec) {
        this.f14613a = mediaCodec;
    }

    @Override // p297O3.InterfaceC4333p
    /* JADX INFO: renamed from: a */
    public final void mo6576a(int i10, C1887c c1887c, long j10, int i11) {
        MediaCodec.CryptoInfo cryptoInfo = c1887c.f6112i;
        this.f14613a.getName();
        Objects.toString(cryptoInfo);
        this.f14613a.queueSecureInputBuffer(i10, 0, cryptoInfo, j10, i11);
    }

    @Override // p297O3.InterfaceC4333p
    /* JADX INFO: renamed from: b */
    public final void mo6577b(Bundle bundle) {
        this.f14613a.setParameters(bundle);
    }

    @Override // p297O3.InterfaceC4333p
    /* JADX INFO: renamed from: c */
    public final void mo6578c(int i10, int i11, long j10, int i12) {
        this.f14613a.queueInputBuffer(i10, 0, i11, j10, i12);
    }

    @Override // p297O3.InterfaceC4333p
    /* JADX INFO: renamed from: d */
    public final void mo6579d() {
    }

    @Override // p297O3.InterfaceC4333p
    public final void flush() {
    }

    @Override // p297O3.InterfaceC4333p
    public final void shutdown() {
    }

    @Override // p297O3.InterfaceC4333p
    public final void start() {
    }
}
