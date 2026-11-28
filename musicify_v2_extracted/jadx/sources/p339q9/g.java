package p339q9;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.collaboration.CollaborationImpl", f = "CollaborationImpl.kt", l = {BR.isDescriptionEnabled}, m = "joinCollaboration")
public final class g extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f74137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f74138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f74139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f74140d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(l lVar, c cVar) {
        super(cVar);
        this.f74139c = lVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f74138b = obj;
        this.f74140d |= Integer.MIN_VALUE;
        return this.f74139c.g(null, null, this);
    }
}
