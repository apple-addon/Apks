package Xa;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.SocialHelperExt$Companion", f = "SocialHelperExt.kt", l = {BR.footnote}, m = "fetchParticipantProfiles")
public final class d extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f26108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h.a f26109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26110c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h.a aVar, p150gi.c cVar) {
        super(cVar);
        this.f26109b = aVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f26108a = obj;
        this.f26110c |= Integer.MIN_VALUE;
        return this.f26109b.a(null, this);
    }
}
