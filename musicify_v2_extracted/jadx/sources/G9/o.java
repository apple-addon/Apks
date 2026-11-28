package G9;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.anthem.AnthemSessionRepository", f = "AnthemSessionRepository.kt", l = {BR.fullName}, m = "fetchAnthemSong")
public final class o extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s f5205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f5206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f5207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5208d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(s sVar, p150gi.c cVar) {
        super(cVar);
        this.f5207c = sVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f5206b = obj;
        this.f5208d |= Integer.MIN_VALUE;
        return this.f5207c.a(null, this);
    }
}
