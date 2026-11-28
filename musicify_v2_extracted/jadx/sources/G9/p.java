package G9;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.anthem.AnthemSessionRepository", f = "AnthemSessionRepository.kt", l = {BR.downloaded}, m = "getPlaylistIdeas")
public final class p extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f5209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f5210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5211c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(s sVar, p150gi.c cVar) {
        super(cVar);
        this.f5210b = sVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f5209a = obj;
        this.f5211c |= Integer.MIN_VALUE;
        return this.f5210b.b(this);
    }
}
