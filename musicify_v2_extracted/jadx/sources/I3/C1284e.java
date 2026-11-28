package I3;

import java.util.Locale;

/* JADX INFO: renamed from: I3.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1284e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7037d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7038e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7039f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7040g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7041h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7042i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f7043j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f7044k;
    public int l;

    public final String toString() {
        int i10 = this.f7034a;
        int i11 = this.f7035b;
        int i12 = this.f7036c;
        int i13 = this.f7037d;
        int i14 = this.f7038e;
        int i15 = this.f7039f;
        int i16 = this.f7040g;
        int i17 = this.f7041h;
        int i18 = this.f7042i;
        int i19 = this.f7043j;
        long j10 = this.f7044k;
        int i20 = this.l;
        int i21 = C3.d0.f1720a;
        Locale locale = Locale.US;
        StringBuilder sbD = A.e.d("DecoderCounters {\n decoderInits=", i10, ",\n decoderReleases=", i11, "\n queuedInputBuffers=");
        C1283d.f(sbD, i12, "\n skippedInputBuffers=", i13, "\n renderedOutputBuffers=");
        C1283d.f(sbD, i14, "\n skippedOutputBuffers=", i15, "\n droppedBuffers=");
        C1283d.f(sbD, i16, "\n droppedInputBuffers=", i17, "\n maxConsecutiveDroppedBuffers=");
        C1283d.f(sbD, i18, "\n droppedToKeyframeEvents=", i19, "\n totalVideoFrameProcessingOffsetUs=");
        sbD.append(j10);
        sbD.append("\n videoFrameProcessingOffsetCount=");
        sbD.append(i20);
        sbD.append("\n}");
        return sbD.toString();
    }
}
