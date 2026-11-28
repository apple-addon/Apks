package I9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl", f = "MediaApiPlaylistSessionImpl.kt", l = {847}, m = "resolveSocialProfileId")
public final class q extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f7511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p243lb.b f7512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f7513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f7514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7515e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(d dVar, p150gi.c cVar) {
        super(cVar);
        this.f7514d = dVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f7513c = obj;
        this.f7515e |= Integer.MIN_VALUE;
        return d.N(this.f7514d, this);
    }
}
