package p339q9;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.collaboration.CollaborationImpl", f = "CollaborationImpl.kt", l = {BR.topBody}, m = "changeInviteType")
public final class d extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f74119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f74120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f74121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f74122d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(l lVar, c cVar) {
        super(cVar);
        this.f74121c = lVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f74120b = obj;
        this.f74122d |= Integer.MIN_VALUE;
        return this.f74121c.c(0L, false, this);
    }
}
