package G9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.anthem.AnthemSessionManagerImpl", f = "AnthemSessionManagerImpl.kt", l = {51}, m = "initialize")
public final class j extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f5171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f5172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f5173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5174d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(g gVar, p150gi.c cVar) {
        super(cVar);
        this.f5173c = gVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f5172b = obj;
        this.f5174d |= Integer.MIN_VALUE;
        return this.f5173c.e(null, null, null, null, this);
    }
}
