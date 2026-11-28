package N9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.navigation.deeplink.handlers.LyricsShareDeepLinkHandler", f = "LyricsShareDeepLinkHandler.kt", l = {141}, m = "awaitMediaBrowser")
public final class b extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f13316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f13317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13318c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(h hVar, p150gi.c cVar) {
        super(cVar);
        this.f13317b = hVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f13316a = obj;
        this.f13318c |= Integer.MIN_VALUE;
        h hVar = h.f13346a;
        return this.f13317b.b(this);
    }
}
