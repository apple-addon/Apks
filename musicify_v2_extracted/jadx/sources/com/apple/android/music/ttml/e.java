package com.apple.android.music.ttml;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ttml.LyricsController", f = "LyricsController.kt", l = {88}, m = "requestLyrics")
public final class e extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f50617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f50618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f50619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f50620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f50621e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, p150gi.c cVar) {
        super(cVar);
        this.f50620d = fVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f50619c = obj;
        this.f50621e |= Integer.MIN_VALUE;
        return this.f50620d.e(0L, null, 0L, null, this);
    }
}
