package androidx.room;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: androidx.room.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.room.InvalidationTracker$addObserver$1", f = "InvalidationTracker.android.kt", l = {BR.isSelected}, m = "invokeSuspend")
public final class C2977k extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2976j f33765b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2977k(C2976j c2976j, Continuation<? super C2977k> continuation) {
        super(2, continuation);
        this.f33765b = c2976j;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2977k(this.f33765b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C2977k) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f33764a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            C2976j c2976j = this.f33765b;
            this.f33764a = 1;
            if (c2976j.f33753c.f(this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
