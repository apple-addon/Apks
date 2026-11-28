package p195j3;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.glance.session.WorkManagerProxy$Companion$Default$1", f = "SessionManager.kt", l = {BR.isDarkArtwork}, m = "workerIsRunningOrEnqueued", v = 1)
public final class J extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f60038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K.a f60039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f60040c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(K.a aVar, c cVar) {
        super(cVar);
        this.f60039b = aVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f60038a = obj;
        this.f60040c |= Integer.MIN_VALUE;
        return this.f60039b.b(null, null, this);
    }
}
