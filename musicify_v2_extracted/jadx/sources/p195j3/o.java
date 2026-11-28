package p195j3;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.glance.session.SessionManagerImpl$scope$1", f = "SessionManager.kt", l = {BR.hasNext, BR.hasProfile}, m = "recreateOrClose", v = 1)
public final class o extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f60097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f60098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f60099c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q qVar, c cVar) {
        super(cVar);
        this.f60098b = qVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f60097a = obj;
        this.f60099c |= Integer.MIN_VALUE;
        return this.f60098b.b(null, this);
    }
}
