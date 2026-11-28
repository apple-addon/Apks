package p339q9;

import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.collaboration.CollaborationImpl", f = "CollaborationImpl.kt", l = {81}, m = "canJoinCollaboration")
public final class c extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f74115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f74116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f74117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f74118d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(l lVar, p150gi.c cVar) {
        super(cVar);
        this.f74117c = lVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f74116b = obj;
        this.f74118d |= Integer.MIN_VALUE;
        return this.f74117c.b(null, null, this);
    }
}
