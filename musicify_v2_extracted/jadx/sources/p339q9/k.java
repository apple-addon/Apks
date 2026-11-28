package p339q9;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.collaboration.CollaborationImpl", f = "CollaborationImpl.kt", l = {48}, m = "startCollaboration")
public final class k extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f74153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f74154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f74155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f74156d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, c cVar) {
        super(cVar);
        this.f74155c = lVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f74154b = obj;
        this.f74156d |= Integer.MIN_VALUE;
        return this.f74155c.k(0L, false, this);
    }
}
