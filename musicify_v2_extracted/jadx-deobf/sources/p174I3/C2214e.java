package p174I3;

import java.util.Locale;
import p000A.C0004e;
import p047C3.C0519d0;

/* JADX INFO: renamed from: I3.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2214e {

    /* JADX INFO: renamed from: a */
    public int f7103a;

    /* JADX INFO: renamed from: b */
    public int f7104b;

    /* JADX INFO: renamed from: c */
    public int f7105c;

    /* JADX INFO: renamed from: d */
    public int f7106d;

    /* JADX INFO: renamed from: e */
    public int f7107e;

    /* JADX INFO: renamed from: f */
    public int f7108f;

    /* JADX INFO: renamed from: g */
    public int f7109g;

    /* JADX INFO: renamed from: h */
    public int f7110h;

    /* JADX INFO: renamed from: i */
    public int f7111i;

    /* JADX INFO: renamed from: j */
    public int f7112j;

    /* JADX INFO: renamed from: k */
    public long f7113k;

    /* JADX INFO: renamed from: l */
    public int f7114l;

    public final String toString() {
        int i10 = this.f7103a;
        int i11 = this.f7104b;
        int i12 = this.f7105c;
        int i13 = this.f7106d;
        int i14 = this.f7107e;
        int i15 = this.f7108f;
        int i16 = this.f7109g;
        int i17 = this.f7110h;
        int i18 = this.f7111i;
        int i19 = this.f7112j;
        long j10 = this.f7113k;
        int i20 = this.f7114l;
        int i21 = C0519d0.f1713a;
        Locale locale = Locale.US;
        StringBuilder sbM31d = C0004e.m31d("DecoderCounters {\n decoderInits=", i10, ",\n decoderReleases=", i11, "\n queuedInputBuffers=");
        C2212d.m3579f(sbM31d, i12, "\n skippedInputBuffers=", i13, "\n renderedOutputBuffers=");
        C2212d.m3579f(sbM31d, i14, "\n skippedOutputBuffers=", i15, "\n droppedBuffers=");
        C2212d.m3579f(sbM31d, i16, "\n droppedInputBuffers=", i17, "\n maxConsecutiveDroppedBuffers=");
        C2212d.m3579f(sbM31d, i18, "\n droppedToKeyframeEvents=", i19, "\n totalVideoFrameProcessingOffsetUs=");
        sbM31d.append(j10);
        sbM31d.append("\n videoFrameProcessingOffsetCount=");
        sbM31d.append(i20);
        sbM31d.append("\n}");
        return sbM31d.toString();
    }
}
