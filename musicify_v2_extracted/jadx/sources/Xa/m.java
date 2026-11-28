package Xa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.SocialProfileActions", f = "SocialProfileActions.kt", l = {89}, m = "readFollowState$app_fuseRelease")
public final class m extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f26150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f26151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f26152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f26153d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(p pVar, p150gi.c cVar) {
        super(cVar);
        this.f26152c = pVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f26151b = obj;
        this.f26153d |= Integer.MIN_VALUE;
        return this.f26152c.a(null, this);
    }
}
