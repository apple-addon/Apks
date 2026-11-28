package p339q9;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.collaboration.CollaborationImpl", f = "CollaborationImpl.kt", l = {BR.isSeeAllInvisible}, m = "approveCollaboration")
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f74111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f74112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f74113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f74114d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(l lVar, c cVar) {
        super(cVar);
        this.f74113c = lVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f74112b = obj;
        this.f74114d |= Integer.MIN_VALUE;
        return this.f74113c.a(0L, null, this);
    }
}
