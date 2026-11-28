package G9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.anthem.AnthemSessionRepository", f = "AnthemSessionRepository.kt", l = {53}, m = "initializeExplicitAnthem")
public final class q extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s f5212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f5213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f5214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5215d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(s sVar, p150gi.c cVar) {
        super(cVar);
        this.f5214c = sVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f5213b = obj;
        this.f5215d |= Integer.MIN_VALUE;
        return this.f5214c.c(null, null, null, null, this);
    }
}
