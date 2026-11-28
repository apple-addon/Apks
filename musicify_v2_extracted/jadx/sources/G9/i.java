package G9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.anthem.AnthemSessionManagerImpl", f = "AnthemSessionManagerImpl.kt", l = {104}, m = "getPlaylistIdeas")
public final class i extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f5168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f5169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5170c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(g gVar, p150gi.c cVar) {
        super(cVar);
        this.f5169b = gVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f5168a = obj;
        this.f5170c |= Integer.MIN_VALUE;
        return this.f5169b.d(this);
    }
}
