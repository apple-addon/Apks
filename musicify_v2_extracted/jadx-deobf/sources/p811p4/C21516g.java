package p811p4;

import com.google.android.exoplayer2.C16311C;
import p047C3.C0497K;
import p118F9.C1365k;

/* JADX INFO: renamed from: p4.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21516g extends AbstractC21511b {

    /* JADX INFO: renamed from: a */
    public final long f69780a;

    /* JADX INFO: renamed from: b */
    public final long f69781b;

    public C21516g(long j10, long j11) {
        this.f69780a = j10;
        this.f69781b = j11;
    }

    /* JADX INFO: renamed from: b */
    public static long m28206b(long j10, C0497K c0497k) {
        long jM870A = c0497k.m870A();
        return (128 & jM870A) != 0 ? 8589934591L & ((((jM870A & 1) << 32) | c0497k.m872C()) + j10) : C16311C.TIME_UNSET;
    }

    @Override // p811p4.AbstractC21511b
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
        sb2.append(this.f69780a);
        sb2.append(", playbackPositionUs= ");
        return C1365k.m2298b(this.f69781b, " }", sb2);
    }
}
