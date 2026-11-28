package Xa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.SocialProfileCache", f = "SocialProfileCache.kt", l = {256}, m = "refresh")
public final class v extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public q f26188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f26189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f26190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f26191d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(q qVar, p150gi.c cVar) {
        super(cVar);
        this.f26190c = qVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f26189b = obj;
        this.f26191d |= Integer.MIN_VALUE;
        return this.f26190c.c(this);
    }
}
