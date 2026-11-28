package P7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.audioanalysis.AudioAnalysisSanitizerWorker", f = "AudioAnalysisSanitizerWorker.kt", l = {64}, m = "scanAssets")
public final class d extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f15318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.audioanalysis.AudioAnalysisSanitizerWorker f15319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15320c;

    public d(com.apple.android.music.common.audioanalysis.AudioAnalysisSanitizerWorker r1, p150gi.c r2) {
            r0 = this;
            r0.f15319b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f15318a = r2
            int r2 = r1.f15320c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f15320c = r2
            com.apple.android.music.common.audioanalysis.AudioAnalysisSanitizerWorker r2 = r1.f15319b
            java.io.Serializable r1 = com.apple.android.music.common.audioanalysis.AudioAnalysisSanitizerWorker.g(r2, r1)
            return r1
    }
}
