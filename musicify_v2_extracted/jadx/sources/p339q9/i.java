package p339q9;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.collaboration.CollaborationImpl", f = "CollaborationImpl.kt", l = {BR.repeatActionAllowed}, m = "removeCollaboration")
public final class i extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f74145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f74146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f74147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f74148d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar, c cVar) {
        super(cVar);
        this.f74147c = lVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f74146b = obj;
        this.f74148d |= Integer.MIN_VALUE;
        return this.f74147c.i(0L, this, null);
    }
}
