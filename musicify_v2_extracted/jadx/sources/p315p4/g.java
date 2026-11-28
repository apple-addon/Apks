package p315p4;

import C3.K;
import F9.k;
import com.google.android.exoplayer2.C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f68093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f68094b;

    public g(long j10, long j11) {
        this.f68093a = j10;
        this.f68094b = j11;
    }

    public static long b(long j10, K k10) {
        long jA = k10.A();
        return (128 & jA) != 0 ? 8589934591L & ((((jA & 1) << 32) | k10.C()) + j10) : C.TIME_UNSET;
    }

    @Override // p315p4.b
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
        sb2.append(this.f68093a);
        sb2.append(", playbackPositionUs= ");
        return k.b(this.f68094b, " }", sb2);
    }
}
