package p339q9;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.collaboration.CollaborationImpl", f = "CollaborationImpl.kt", l = {388}, m = "leaveCollaboration")
public final class h extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f74141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f74142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f74143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f74144d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(l lVar, c cVar) {
        super(cVar);
        this.f74143c = lVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f74142b = obj;
        this.f74144d |= Integer.MIN_VALUE;
        return this.f74143c.h(0L, this);
    }
}
