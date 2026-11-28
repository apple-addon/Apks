package p339q9;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.collaboration.CollaborationImpl", f = "CollaborationImpl.kt", l = {BR.stationProviderName}, m = "endCollaboration")
public final class f extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f74133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f74134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f74135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f74136d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(l lVar, c cVar) {
        super(cVar);
        this.f74135c = lVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f74134b = obj;
        this.f74136d |= Integer.MIN_VALUE;
        return this.f74135c.e(0L, this);
    }
}
