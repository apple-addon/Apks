package G9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.anthem.AnthemSessionRepository", f = "AnthemSessionRepository.kt", l = {94}, m = "queryAnthem")
public final class r extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s f5216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f5217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f5218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5219d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar, p150gi.c cVar) {
        super(cVar);
        this.f5218c = sVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f5217b = obj;
        this.f5219d |= Integer.MIN_VALUE;
        return this.f5218c.e(null, null, null, null, null, null, null, null, null, this);
    }
}
