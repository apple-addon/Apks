package Y9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController", f = "WranglerPlayerController.kt", l = {1052}, m = "fetchMissingMetadata")
public final class l extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f26892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f26893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26894c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(f fVar, p150gi.c cVar) {
        super(cVar);
        this.f26893b = fVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f26892a = obj;
        this.f26894c |= Integer.MIN_VALUE;
        return this.f26893b.c(null, null, this);
    }
}
