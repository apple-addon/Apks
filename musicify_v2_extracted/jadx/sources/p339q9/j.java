package p339q9;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.collaboration.CollaborationImpl", f = "CollaborationImpl.kt", l = {480}, m = "resetPlaylistCollaborationInviteUrl")
public final class j extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f74149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f74150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f74151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f74152d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar, c cVar) {
        super(cVar);
        this.f74151c = lVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f74150b = obj;
        this.f74152d |= Integer.MIN_VALUE;
        return this.f74151c.j(0L, this);
    }
}
