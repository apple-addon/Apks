package D8;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.download.v3.lyrics.OfflineLyricsDownloaderWrapper", f = "OfflineLyricsDownloaderWrapper.kt", l = {BR.hideSeparatorItemAtPosition}, m = "handleJobCompletion")
public final class g extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f2784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f2785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2786d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(f fVar, p150gi.c cVar) {
        super(cVar);
        this.f2785c = fVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f2784b = obj;
        this.f2786d |= Integer.MIN_VALUE;
        return f.a(this.f2785c, null, this);
    }
}
