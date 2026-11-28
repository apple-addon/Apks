package I9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl", f = "MediaApiPlaylistSessionImpl.kt", l = {1608}, m = "awaitAnthemInitialization")
public final class f extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f7460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f7461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f7462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7463d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(d dVar, p150gi.c cVar) {
        super(cVar);
        this.f7462c = dVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f7461b = obj;
        this.f7463d |= Integer.MIN_VALUE;
        return d.I(this.f7462c, this);
    }
}
