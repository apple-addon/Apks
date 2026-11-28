package N5;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.work.impl.WorkerWrapper", f = "WorkerWrapper.kt", l = {BR.needsInputCode}, m = "runWorker")
public final class m0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f13085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j0 f13086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13087c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(j0 j0Var, p150gi.c cVar) {
        super(cVar);
        this.f13086b = j0Var;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f13085a = obj;
        this.f13087c |= Integer.MIN_VALUE;
        return j0.a(this.f13086b, this);
    }
}
