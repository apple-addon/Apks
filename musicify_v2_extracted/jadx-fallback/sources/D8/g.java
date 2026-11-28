package D8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.download.v3.lyrics.OfflineLyricsDownloaderWrapper", f = "OfflineLyricsDownloaderWrapper.kt", l = {175}, m = "handleJobCompletion")
public final class g extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f2783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f2784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ D8.f f2785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2786d;

    public g(D8.f r1, p150gi.c r2) {
            r0 = this;
            r0.f2785c = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f2784b = r2
            int r2 = r1.f2786d
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f2786d = r2
            D8.f r2 = r1.f2785c
            r0 = 0
            java.lang.Object r1 = D8.f.a(r2, r0, r1)
            return r1
    }
}
