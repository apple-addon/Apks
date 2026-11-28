package I9;

import kotlin.jvm.internal.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl", f = "MediaApiPlaylistSessionImpl.kt", l = {1166}, m = "hasPlaylistItems")
public final class k extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f7485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public B f7486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f7487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f7488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7489e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(d dVar, p150gi.c cVar) {
        super(cVar);
        this.f7488d = dVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f7487c = obj;
        this.f7489e |= Integer.MIN_VALUE;
        return d.L(this.f7488d, null, this);
    }
}
