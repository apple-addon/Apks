package I9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl", f = "MediaApiPlaylistSessionImpl.kt", l = {1630}, m = "executeAnthemQuery")
public final class g extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f7464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f7465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f7466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7467d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(d dVar, p150gi.c cVar) {
        super(cVar);
        this.f7466c = dVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f7465b = obj;
        this.f7467d |= Integer.MIN_VALUE;
        return d.J(this.f7466c, null, null, null, null, null, this);
    }
}
