package D8;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.download.v3.lyrics.OfflineLyricsDownloaderWrapper", f = "OfflineLyricsDownloaderWrapper.kt", l = {BR.imageWidth}, m = "updateLyricsStateInMediaLibrary")
public final class h extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f2787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f2789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f2790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2791e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(f fVar, p150gi.c cVar) {
        super(cVar);
        this.f2790d = fVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f2789c = obj;
        this.f2791e |= Integer.MIN_VALUE;
        f fVar = f.f2775a;
        return this.f2790d.e(null, null, this);
    }
}
